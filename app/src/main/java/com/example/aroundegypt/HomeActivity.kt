package com.example.aroundegypt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aroundegypt.ui.theme.AroundEgyptTheme
import com.example.aroundegypt.utils.HOME_WELCOME_DETAILS_TEXT
import com.example.aroundegypt.utils.HOME_WELCOME_TEXT

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AroundEgyptTheme {
                HomeScreen()

            }
        }
    }
}

@Composable
fun HomeScreen()
{
    Column(modifier = Modifier.padding(top = 40.dp))
    {
        Text(text = HOME_WELCOME_TEXT)
        Text(text = HOME_WELCOME_DETAILS_TEXT)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AroundEgyptTheme {
        HomeScreen()
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    AroundEgyptTheme {
//        Greeting("Android")
//    }
//}