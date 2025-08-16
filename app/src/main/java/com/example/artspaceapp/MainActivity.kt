package com.example.artspaceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspaceapp.ui.theme.ArtSpaceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceScreen()
                }
            }
        }
    }
}

// Class data untuk menyimpan detail setiap karya seni
data class Artwork(
    val imageResource: Int,
    val title: String,
    val artist: String,
    val year: String
)

@Composable
fun ArtSpaceScreen() {

    val artworks = remember {
        listOf(
            Artwork(R.drawable.the_scream, "The Scream", "Edvard Munch", "1893"),
            Artwork(R.drawable.meisje, "Girl with a Pearl Earring", "Johannes Vermeer", "1665"),
            Artwork(R.drawable.asunday, "A Sunday on La Grande Jatte", "Georges Seurat", "1884"),
            Artwork(R.drawable.van_gogh, "Self-Portrait", "Vincent van Gogh", "1889"),
            Artwork(R.drawable.laliberte, "Liberty Leading the People", "Eugène Delacroix", "1830"),
            Artwork(R.drawable.lembarquement, "The Embarkation for Cythera", "Jean-Antoine Watteau", "1717")
        )
    }

    var currentIndex by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween // Mendorong UI ke atas dan bawah
    ) {
        ArtworkDisplay(artwork = artworks[currentIndex])
        NavigationControls(
            onPreviousClick = {
                currentIndex = (currentIndex - 1 + artworks.size) % artworks.size
            },
            onNextClick = {
                currentIndex = (currentIndex + 1) % artworks.size
            }
        )
    }
}

@Composable
fun ArtworkDisplay(artwork: Artwork, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        // Permukaan untuk bingkai gambar dengan bayangan
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(elevation = 8.dp, shape = RectangleShape),
            color = Color.White,
        ) {
            Image(
                painter = painterResource(id = artwork.imageResource),
                contentDescription = artwork.title,
                modifier = Modifier.padding(30.dp) // Padding internal untuk membuat batas putih
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        // Permukaan untuk deskripsi teks
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surfaceVariant, // Warna latar belakang abu-abu muda
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = artwork.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Light,
                )
                Text(
                    text = "${artwork.artist} (${artwork.year})",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
fun NavigationControls(
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(
            onClick = onPreviousClick,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(text = "Previous")
        }
        Spacer(modifier = Modifier.width(24.dp))
        Button(
            onClick = onNextClick,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(text = "Next")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceAppTheme {
        ArtSpaceScreen()
    }
}