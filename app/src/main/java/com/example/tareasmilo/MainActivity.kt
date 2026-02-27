package com.example.tareasmilo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tareasmilo.ui.theme.TareasmiloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            tareasmilo()


        }


    }
}


@Composable
@Preview(showSystemUi = true, showBackground = true)
fun tareasmilo() {

    val painter = painterResource(id = R.drawable.pokemmon)
    val text = """
         $ 99.99
         
         
         es un super computador para jugar cualquier juego de pokemon"
    """.trimIndent()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
            .background(Color.White)
    ) {

        Image(
            painter, contentDescription = "Foto autor", modifier = Modifier
                .size(150.dp)
                .clip(
                    CircleShape
                )
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                "super computador pokemon ", fontWeight = FontWeight.Bold, fontSize = 26.sp,
                modifier = Modifier.padding(
                    top = 10.dp
                ),
            )

            Text(text, modifier = Modifier.padding(top = 10.dp))

            Row(
                modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
            ) {






            }

        }

    }


}