package com.semeiyan.mynewproject
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import coil.compose.rememberAsyncImagePainter
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                MediaScreen()
            }
        }
    }
}

@Composable
fun MediaScreen() {

    val context = LocalContext.current

    // Image URL
    val imageUrl =
        "https://images.unsplash.com/photo-1506744038136-46273834b3fb"

    // Video URL
    val videoUrl =
        "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"

    // ExoPlayer setup
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {

            val mediaItem = MediaItem.fromUri(Uri.parse(videoUrl))

            setMediaItem(mediaItem)

            prepare()

            playWhenReady = false

            repeatMode = Player.REPEAT_MODE_OFF
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // IMAGE
            Image(
                painter = rememberAsyncImagePainter(imageUrl),

                contentDescription = "Nature Image",

                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),

                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(20.dp))

            // VIDEO PLAYER
            AndroidView(
                factory = {

                    PlayerView(it).apply {
                        player = exoPlayer
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // DESCRIPTION TEXT
            Text(
                text = "This video showcases a peaceful natural environment with cinematic scenery and relaxing visuals. The image above complements the same theme by presenting a calm outdoor landscape ideal for exploration and relaxation.",

                style = MaterialTheme.typography.bodyLarge,

                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // BUTTONS
            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Button(
                    onClick = {
                        // Exit action
                    }
                ) {
                    Text("Exit Screen")
                }

                Button(
                    onClick = {
                        // Export action
                    }
                ) {
                    Text("Export Details")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MediaScreenPreview() {

    MaterialTheme {
        MediaScreen()
    }
}