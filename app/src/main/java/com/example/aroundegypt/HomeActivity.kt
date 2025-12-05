package com.example.aroundegypt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aroundegypt.ui.theme.AroundEgyptTheme
import com.example.aroundegypt.utils.Constants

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen()
{
    Column()
    {
        val defaultPadding = 5.dp
        val vScrollState = rememberScrollState()

        //Search Text area
        var query by remember { mutableStateOf("") }
        var active by remember { mutableStateOf(false) }
        SearchBar(query = query,
            onQueryChange = { query = it },
            onSearch = { /* Handle search submission */ },
            active = active,
            onActiveChange = { active = it },
            placeholder = { Text(Constants.HOME_SEARCH_RECOMMEND_TEXT) },)
        {
            Text("Search results or suggestions will appear here.")
        }

        //Home Screen Main Column
        Column(modifier = Modifier.padding(top = 10.dp).verticalScroll(vScrollState))
        {
            //constant Welcome texts
            Text(text = Constants.HOME_WELCOME_TEXT, modifier = Modifier.padding(defaultPadding))
            Text(text = Constants.HOME_WELCOME_DETAILS_TEXT, modifier = Modifier.padding(defaultPadding))


            //Recommended Experiences horizontal scroll view
            Text(text = Constants.HOME_RECOMMENDED_TEXT, modifier = Modifier.padding(defaultPadding))
            val itemsList = listOf("Item 1", "Item 2", "Item 3", "Item 4", "Item 5", "Item 6", "Item 7", "Item 8")
            LazyRow(modifier = Modifier.padding(16.dp)
            ) {
                items(itemsList) { item ->
                    Text(text = item, modifier = Modifier.padding(horizontal = 8.dp))
                }
            }

            //Most Recent Sites vertical scroll view
            Text(text = Constants.HOME_MOST_RECENT_TEXT, modifier = Modifier.padding(defaultPadding))

            Column(modifier = Modifier
                .fillMaxSize()
                .padding(16.dp))
            {
                // testing scroll view
                repeat(50) { index ->
                    Text(
                        text = "V Item $index",
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AroundEgyptTheme {
        HomeScreen()
    }
}