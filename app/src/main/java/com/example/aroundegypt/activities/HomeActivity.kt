package com.example.aroundegypt.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aroundegypt.ui.theme.AroundEgyptTheme
import com.example.aroundegypt.utils.Constants
import com.example.aroundegypt.utils.Dimensions
import com.example.aroundegypt.viewmodels.SiteViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AroundEgyptTheme { SiteScreen() } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MySearchBar()
{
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
}

@Composable
fun RecommendedExperiences()
{
    //Recommended Experiences  constant text
    Text(text = Constants.HOME_RECOMMENDED_TEXT, modifier = Modifier.padding(Dimensions.DEFAULT_PADDING))
    val itemsList = listOf("Item 1", "Item 2", "Item 3", "Item 4", "Item 5", "Item 6", "Item 7", "Item 8")

    //Recommended Experiences horizontal row
    LazyRow(modifier = Modifier.padding(16.dp)
    ) {
        items(itemsList) { item ->
            Text(text = item, modifier = Modifier.padding(horizontal = 8.dp))
        }
    }
}

@Composable
fun MostRecentSites()
{
    //Most Recent Sites constant text
    Text(text = Constants.HOME_MOST_RECENT_TEXT, modifier = Modifier.padding(Dimensions.DEFAULT_PADDING))

    //Most Recent Sites view
    Column(modifier = Modifier.fillMaxSize().padding(16.dp))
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

@Composable
fun HomeScreen()
{
    Column()
    {
        val vScrollState = rememberScrollState()

        //Search Text area
        MySearchBar()

        //Home Screen Main Column
        Column(modifier = Modifier.padding(top = 10.dp).verticalScroll(vScrollState))
        {
            //constant Welcome texts
            Text(text = Constants.HOME_WELCOME_TEXT, modifier = Modifier.padding(Dimensions.DEFAULT_PADDING))
            Text(text = Constants.HOME_WELCOME_DETAILS_TEXT, modifier = Modifier.padding(Dimensions.DEFAULT_PADDING))

            //Recommended Experiences horizontal scroll view
            RecommendedExperiences()

            //Most Recent Sites view
            MostRecentSites()
        }
    }

}

@Composable
fun SiteScreen(sitesViewModel: SiteViewModel = viewModel()) {

    val sites by sitesViewModel.sites.observeAsState(emptyList())
    val loading by sitesViewModel.isLoading.observeAsState(true)

    LaunchedEffect(Unit) {
        sitesViewModel.loadSites()
    }

    if (loading) {
        Text("Loading...")
    }else {
        if (sites.isEmpty()) {
            // friendly fallback when no data
            Column(modifier = Modifier.padding(16.dp)) {
                Text("No experiences available right now.")
                Text("Try the Home screen for recommendations.")
            }
        } else {
            LazyColumn {
                items(sites) { site ->
                    Row(modifier = Modifier.padding(16.dp)) {
//                    AsyncImage(
//                        model = site.cover_photo,
//                        contentDescription = null,
//                        modifier = Modifier.size(80.dp)
//                    )

                        Column(modifier = Modifier.padding(start = 16.dp)) {
                            Text(site.title)
//                        Text("Likes: ${site.likes}")
                        }
                    }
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