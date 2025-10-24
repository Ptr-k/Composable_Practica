package com.example.compose_practica

import android.graphics.fonts.Font
import android.os.Bundle
import android.text.style.BackgroundColorSpan
import android.util.Size
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose_practica.ui.theme.Compose_PracticaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Compose_PracticaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// ACTIVIDAD 1
@Composable
fun Greeting(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.perejil)

    Column {
        Image(
            painter = image,
            contentDescription = "TEXT",
            modifier = modifier.fillMaxWidth(),
            contentScale = ContentScale.FillBounds
        )

        Text(
            text = "Lorem Ipsum",
            fontSize = 30.sp,
            modifier = modifier
        )

        Text(
            text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit." +
                    "Praesent elementum eleifend nisi. Maecenas vulputate semper efficitur." +
                    " Nullam hendrerit placerat bibendum. Sed ullamcorper ullamcorper ex porta facilisis." +
                    " Etiam faucibus, urna ut feugiat aliquam, nunc diam efficitur turpis, eu commodo" +
                    " odio sapien sed orci. Praesent lacinia tempor aliquet. Ut nec tempor augue." +
                    " Pellentesque quis orci eu ex congue auctor. Ut eros neque, condimentum sit amet" +
                    " vehicula ut, tempus non erat. Morbi vitae diam ut felis commodo sollicitudin." +
                    " Aenean lectus augue, aliquet eu tincidunt in, rhoncus sed sem. " +
                    " sed orci a turpis fringilla dapibus a ut quam. Ut tempor," +
                    " nulla eu condimentum rutrum, ligula nisi congue libero," +
                    " ut vestibulum justo tortor id nunc.",
            textAlign = TextAlign.Justify,
            fontSize = 14.sp,
            modifier = Modifier.padding()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Compose_PracticaTheme {
        Greeting()
    }
}

// ACTIVIDAD 2
@Composable
fun Administrador(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.task)
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = image,
            contentDescription = "",
            modifier = modifier.padding()
                .size(150.dp),
            alignment = Alignment.Center
        )
        Text(
            text = "All tasks completed",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 15.dp)
        )
        Text(
            text = "Good work!"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AdministradorPreview() {
    Compose_PracticaTheme {
        Administrador()
    }
}

// ACTIVIDAD 3
@Composable
fun Caja(modifier: Modifier = Modifier, titulo : String, desc : String, backgroundColor : Color) {
    Box(
        modifier = Modifier.fillMaxHeight()
            .background(backgroundColor)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column {
            Text(
                text = titulo,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = desc
            )
        }
    }
}

@Composable
fun Cuadrante(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(Modifier.weight(1F)) {
            Caja(
                titulo = "Text composable",
                desc = "Displays text and follows the recommended Material Design guidelines.",
                backgroundColor = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f)

            )
            Caja(
                titulo = "Image composable",
                desc = "Creates a composable that lays out and draws a given Painter class object.",
                backgroundColor = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f)
            )
        }
        Row(Modifier.weight(1F)) {
            Caja(
                titulo = "Row composable",
                desc = "A layout composable that places its children in a horizontal sequence.",
                backgroundColor = Color(0xFFB69DF8),
                modifier = Modifier.weight(1f)
            )
            Caja(
                titulo = "Column composable",
                desc = "A layout composable that places its children in a vertical sequence.",
                backgroundColor = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CuadrantePreview() {
    Compose_PracticaTheme {
        Cuadrante()
    }
}