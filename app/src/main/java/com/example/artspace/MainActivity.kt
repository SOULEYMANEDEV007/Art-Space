package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.model.Artwork
import com.example.artspace.ui.theme.ArtSpaceTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp() {
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(3000) // Réduit à 3 secondes pour une meilleure expérience
        isLoading = false
    }

    if (isLoading) {
        EnhancedLoadingScreen()
    } else {
        ArtSpaceScreen()
    }
}

@Composable
fun EnhancedLoadingScreen() {
    val infiniteTransition = rememberInfiniteTransition()
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.05f),
                        MaterialTheme.colorScheme.background
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(40.dp)
                .scale(scale),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo/Icone animé
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground), // Remplace par ton icône
                contentDescription = stringResource(R.string.app_name),
                modifier = Modifier
                    .size(120.dp)
                    .alpha(alpha),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Titre principal avec animation
            Text(
                text = stringResource(R.string.welcome_title),
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.alpha(alpha)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.welcome_subtitle),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                modifier = Modifier.alpha(alpha * 0.9f)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Features avec animation en cascade
            AnimatedFeatures()

            Spacer(modifier = Modifier.height(40.dp))

            // Indicateur de chargement moderne
            ModernLoadingIndicator()

            Spacer(modifier = Modifier.height(24.dp))

            // Message de chargement
            Text(
                text = stringResource(R.string.loading_message),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                modifier = Modifier.alpha(alpha)
            )
        }
    }
}

@Composable
fun AnimatedFeatures() {
    val features = listOf(
        stringResource(R.string.feature1),
        stringResource(R.string.feature2),
        stringResource(R.string.feature3),
        stringResource(R.string.feature4)
    )

    Column(
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.padding(horizontal = 20.dp)
    ) {
        features.forEachIndexed { index, feature ->
            var animatedAlpha by remember { mutableStateOf(0f) }

            LaunchedEffect(key1 = index) {
                delay(index * 300L) // Délai progressif pour chaque élément
                animatedAlpha = 1f
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(vertical = 12.dp)
                    .alpha(animatedAlpha)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = feature.takeWhile { it != ' ' }, // Prend l'emoji
                            fontSize = 16.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = feature,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun ModernLoadingIndicator() {
    var progress by remember { mutableStateOf(0f) }
    val infiniteTransition = rememberInfiniteTransition()

    val pulseColor by infiniteTransition.animateColor(
        initialValue = MaterialTheme.colorScheme.primary,
        targetValue = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    LaunchedEffect(Unit) {
        for (i in 0..100) {
            delay(30L) // 3000ms / 100 = 30ms par étape
            progress = i / 100f
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth(0.8f)
    ) {
        // Barre de progression principale
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = pulseColor,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Pourcentage avec animation
        Text(
            text = "${(progress * 100).toInt()}%",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = pulseColor
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Points animés
        LoadingDots()
    }
}

@Composable
fun LoadingDots() {
    val infiniteTransition = rememberInfiniteTransition()

    val dot1Alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 1200
                0.3f at 0
                1f at 400
                0.3f at 1200
            }
        )
    )

    val dot2Alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 1200
                0.3f at 200
                1f at 600
                0.3f at 1200
            }
        )
    )

    val dot3Alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 1200
                0.3f at 400
                1f at 800
                0.3f at 1200
            }
        )
    )

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Dot(alpha = dot1Alpha)
        Dot(alpha = dot2Alpha)
        Dot(alpha = dot3Alpha)
    }
}

@Composable
fun Dot(alpha: Float) {
    Box(
        modifier = Modifier
            .size(8.dp)
            .background(
                color = MaterialTheme.colorScheme.primary.copy(alpha = alpha),
                shape = RoundedCornerShape(50)
            )
    )
}

@Composable
fun ArtSpaceScreen() {
    // Liste des œuvres d'art utilisant les strings
    val artworks = listOf(
        Artwork(
            title = stringResource(R.string.artwork1_title),
            artist = stringResource(R.string.artwork1_artist),
            year = stringResource(R.string.artwork1_year),
            imageRes = R.drawable.artwork1
        ),
        Artwork(
            title = stringResource(R.string.artwork2_title),
            artist = stringResource(R.string.artwork2_artist),
            year = stringResource(R.string.artwork2_year),
            imageRes = R.drawable.artwork2
        ),
        Artwork(
            title = stringResource(R.string.artwork3_title),
            artist = stringResource(R.string.artwork3_artist),
            year = stringResource(R.string.artwork3_year),
            imageRes = R.drawable.artwork3
        ),
        Artwork(
            title = stringResource(R.string.artwork4_title),
            artist = stringResource(R.string.artwork4_artist),
            year = stringResource(R.string.artwork4_year),
            imageRes = R.drawable.artwork4
        ),
        Artwork(
            title = stringResource(R.string.artwork5_title),
            artist = stringResource(R.string.artwork5_artist),
            year = stringResource(R.string.artwork5_year),
            imageRes = R.drawable.artwork5
        ),
        Artwork(
                title = stringResource(R.string.artwork6_title),
        artist = stringResource(R.string.artwork6_artist),
        year = stringResource(R.string.artwork6_year),
        imageRes = R.drawable.artwork6
        ),
        Artwork(
        title = stringResource(R.string.artwork7_title),
        artist = stringResource(R.string.artwork7_artist),
        year = stringResource(R.string.artwork7_year),
        imageRes = R.drawable.artwork7
        )
    )

    var currentArtworkIndex by remember { mutableStateOf(0) }
    val currentArtwork = artworks[currentArtworkIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.weight(0.1f))

        ArtworkDisplay(
            artwork = currentArtwork,
            modifier = Modifier.weight(0.7f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        ArtworkDescription(
            artwork = currentArtwork,
            modifier = Modifier.weight(0.1f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        ArtworkController(
            currentIndex = currentArtworkIndex,
            totalArtworks = artworks.size,
            onPreviousClick = {
                currentArtworkIndex = if (currentArtworkIndex == 0) {
                    artworks.size - 1
                } else {
                    currentArtworkIndex - 1
                }
            },
            onNextClick = {
                currentArtworkIndex = (currentArtworkIndex + 1) % artworks.size
            },
            modifier = Modifier.weight(0.1f)
        )

        Spacer(modifier = Modifier.weight(0.1f))
    }
}

@Composable
fun ArtworkDisplay(
    artwork: Artwork,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 16.dp,
                shape = RoundedCornerShape(8.dp),
                clip = true
            )
            .clip(RoundedCornerShape(8.dp)),
        color = Color.White
    ) {
        Image(
            painter = painterResource(id = artwork.imageRes),
            contentDescription = "Œuvre d'art: ${artwork.title}",
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
fun ArtworkDescription(
    artwork: Artwork,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(12.dp),
                clip = true
            ),
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = artwork.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${artwork.artist} (${artwork.year})",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun ArtworkController(
    currentIndex: Int,
    totalArtworks: Int,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onPreviousClick,
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = stringResource(R.string.button_previous),
                fontSize = 16.sp
            )
        }

        Text(
            text = "${currentIndex + 1}/$totalArtworks",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Button(
            onClick = onNextClick,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = stringResource(R.string.button_next),
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceTheme {
        ArtSpaceScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun LoadingScreenPreview() {
    ArtSpaceTheme {
        EnhancedLoadingScreen()
    }
}