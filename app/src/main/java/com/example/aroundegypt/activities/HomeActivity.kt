package com.example.aroundegypt.activities

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aroundegypt.ui.theme.AroundEgyptTheme
import com.example.aroundegypt.utils.Constants
import com.example.aroundegypt.utils.Dimensions
import com.example.aroundegypt.viewmodels.SiteViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.example.aroundegypt.classes.Site
import com.example.aroundegypt.viewmodels.SiteViewModelFactory

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AroundEgyptTheme { HomeScreen() } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MySearchBar(viewModel: SiteViewModel)
{
    var query by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) }

    SearchBar(
        query = query,
        modifier = Modifier.padding(15.dp),
        onQueryChange = { query = it },
        onSearch = {
            if (query.isNotBlank()) {
                viewModel.searchExperiences(query)
                active = false
            }
        },
        active = active,
        onActiveChange = { active = it },
        placeholder = { Text("Search experiences") },
        trailingIcon = {
            if (query.isNotEmpty()) {
                Text(
                    "Clear",
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .clickable {
                            query = ""
                            viewModel.clearSearch()
                        }
                )
            }
        }
    ) {
        Text("Press search to find experiences")
    }
}

@Composable
fun RecommendedExperiences(sitesViewModel: SiteViewModel)
{
    val context = LocalContext.current
    val likedIds by sitesViewModel.likedIds.observeAsState(emptySet())

    //Recommended Experiences  constant text
    Text(text = Constants.HOME_RECOMMENDED_TEXT,
        modifier = Modifier.padding(top = 30.dp, start = 15.dp),
        style = TextStyle(fontSize = 24.sp), fontWeight = FontWeight.Bold)

    val recommended by sitesViewModel.recommendedSites.observeAsState(emptyList())
    val loading by sitesViewModel.recommendedLoading.observeAsState(true)

    if (loading)
    {
        Text("Loading...", modifier = Modifier.padding(16.dp))
        return
    }

    if (recommended.isEmpty())
    {
        Column(modifier = Modifier.padding(16.dp))
        {
            Text("No recommended experiences available right now.")
        }
        return
    }

    LazyRow(modifier = Modifier.padding(15.dp))
    {
        items(recommended) {
                site -> Column(modifier = Modifier
                    .padding(end = 10.dp)
                    .clickable
                    {
                            val intent = Intent(context, ExperienceActivity::class.java)
                            intent.putExtra("siteId", site.id)
                            context.startActivity(intent)
                    })
                {

                    AsyncImage(model = ImageRequest.Builder(LocalContext.current)
                        .data(site.cover_photo)
                        .diskCachePolicy(CachePolicy.ENABLED)   // load from disk
                        .networkCachePolicy(CachePolicy.ENABLED) // save to disk
                        .build(), contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.height(150.dp).width(300.dp)
                            .clip(RoundedCornerShape(16.dp)))
//                        modifier = Modifier.size(300.dp))

                    Row()
                    {
                        Text(site.title, modifier = Modifier.padding(top = 15.dp).width(200.dp))
                        Text("  ${site.likes_no}", modifier = Modifier.padding(top = 15.dp))
                        //like button
                        IconButton(
                            onClick = {
                                if (!likedIds.contains(site.id)) {
                                    sitesViewModel.likeSite(context, site.id)
                                }
                            },
                            enabled = !likedIds.contains(site.id)
                        ) {
                            Icon(
                                imageVector = if (likedIds.contains(site.id))
                                    Icons.Filled.Favorite
                                else
                                    Icons.Outlined.FavoriteBorder,
                                contentDescription = "Like",
                                tint = if (likedIds.contains(site.id)) Color.Red else Color.Gray
                            )
                        }
                    }
                }
        }
    }
}

@Composable
fun MostRecentSites(sitesViewModel: SiteViewModel)
{
    val context = LocalContext.current
    val likedIds by sitesViewModel.likedIds.observeAsState(emptySet())

    //Most Recent Sites constant text
    Text(text = Constants.HOME_MOST_RECENT_TEXT,
        modifier = Modifier.padding(top = 20.dp, start = 15.dp),
        style = TextStyle(fontSize = 24.sp), fontWeight = FontWeight.Bold)

    val sitesLiveData = sitesViewModel.sites
    val loadingLiveData = sitesViewModel.isLoading

    val sites by sitesLiveData.observeAsState(emptyList())
    val loading by loadingLiveData.observeAsState(true)

    if (loading)
    {
        Text("Loading...", modifier = Modifier.padding(16.dp))
        return
    }

    if (sites.isEmpty())
    {
        Column(modifier = Modifier.padding(16.dp))
        {
            Text("No experiences available right now.")
            Text("Try again later.")
        }
        return
    }

    Column ()
    {
        sites.forEach { site ->
            Column(modifier = Modifier
                .padding(16.dp)
                .clickable
                {
                    val intent = Intent(context, ExperienceActivity::class.java)
                    intent.putExtra("siteId", site.id)
                    context.startActivity(intent)
                })
            {
//                AsyncImage(model = site.cover_photo, contentDescription = null, modifier = Modifier.size(80.dp))

                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(site.cover_photo)
                        .diskCachePolicy(CachePolicy.ENABLED)   // load from disk
                        .networkCachePolicy(CachePolicy.ENABLED) // save to disk
                        .build(), contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.height(150.dp).width(300.dp)
                            .clip(RoundedCornerShape(16.dp))
                )

//                Row(modifier = Modifier.padding(start = 16.dp))
                Row()
                {
                    Text(site.title, modifier = Modifier.padding(top = 15.dp).width(200.dp))
                    Text("  ${site.likes_no}", modifier = Modifier.padding(top = 15.dp))

                    //Heart Button for likes
                    IconButton(
                        onClick =
                            {
                                if (!likedIds.contains(site.id))
                                    sitesViewModel.likeSite(context, site.id)
                            },
                        enabled = !likedIds.contains(site.id)
                    ) {
                        Icon(
                            imageVector =
                                if (likedIds.contains(site.id))
                                    Icons.Filled.Favorite
                                else
                                    Icons.Outlined.FavoriteBorder,
                            contentDescription = "Like",
                            tint = if (likedIds.contains(site.id)) Color.Red else Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SearchResult(site: Site, context: Context)
{
    Column(
        modifier = Modifier
            .padding(16.dp)
            .clickable {
                val intent = Intent(context, ExperienceActivity::class.java)
                intent.putExtra("siteId", site.id)
                context.startActivity(intent)
            }
    ) {
        AsyncImage(model = site.cover_photo, contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.height(150.dp).width(300.dp)
                    .clip(RoundedCornerShape(16.dp)))

        Row(Modifier.padding(start = 16.dp)) {
            Text(site.title, modifier = Modifier.padding(top = 15.dp).width(200.dp))
            Text("  ${site.likes_no}", modifier = Modifier.padding(top = 15.dp))
        }
    }
}

@Composable
fun HomeScreen()
{
    val context = LocalContext.current
//    val sitesViewModel: SiteViewModel = viewModel(factory = SiteViewModelFactory(context))
    val application = LocalContext.current.applicationContext as Application
    val sitesViewModel: SiteViewModel = viewModel(factory = SiteViewModelFactory(application))

    LaunchedEffect(Unit)
    {
        sitesViewModel.loadSites()
        sitesViewModel.loadRecommendedSites()
    }

    Column()
    {
        //Search Text area
        MySearchBar(sitesViewModel)

        // Search results block
        val results by sitesViewModel.searchResults.observeAsState(emptyList())
        val searching by sitesViewModel.isSearching.observeAsState(false)

        //Home Screen Main Column
        LazyColumn(modifier = Modifier.padding(top = 10.dp))
        {
            //check for a search
            if (searching)
            {
                if (results.isEmpty())
                {
                    item { Text("No results found.", Modifier.padding(16.dp)) }
                } else
                {
                    items(results)
                    {
                        site -> val context = LocalContext.current
                        //search result if found
                        SearchResult(site, context)
                    }
                }

                // return so Recommended and Recent do not show in search
                return@LazyColumn
            }

            //constant Welcome texts
            item { Text(text = Constants.HOME_WELCOME_TEXT, modifier = Modifier.padding(top = 10.dp, start = 15.dp),
                style = TextStyle(fontSize = 24.sp), fontWeight = FontWeight.Bold) }
            item { Text(text = Constants.HOME_WELCOME_DETAILS_TEXT,
                modifier = Modifier.padding(top = 5.dp, start = 15.dp, end = 15.dp), style = TextStyle(fontSize = 15.sp)) }

            //Recommended Experiences horizontal scroll view
            item { RecommendedExperiences(sitesViewModel) }

            //Most Recent Sites view
            item { MostRecentSites(sitesViewModel) }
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