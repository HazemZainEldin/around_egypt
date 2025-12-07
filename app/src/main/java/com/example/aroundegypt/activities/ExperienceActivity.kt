package com.example.aroundegypt.activities

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.aroundegypt.activities.ui.theme.AroundEgyptTheme
import com.example.aroundegypt.classes.cityName
import com.example.aroundegypt.viewmodels.SiteViewModel
import com.example.aroundegypt.viewmodels.SiteViewModelFactory

class ExperienceActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //receive site id from HomeActivity
        val id = intent.getStringExtra("siteId") ?: return

        setContent {
//            val siteViewModel: SiteViewModel = viewModel()
            val context = LocalContext.current
//            val siteViewModel: SiteViewModel = viewModel(factory = SiteViewModelFactory(context))
            val application = LocalContext.current.applicationContext as Application
            val siteViewModel: SiteViewModel = viewModel(factory = SiteViewModelFactory(application))


            LaunchedEffect(Unit) { siteViewModel.loadExperience(id) }

            AroundEgyptTheme {
                ExperienceScreen(siteViewModel)
            }
        }
    }
}

@Composable
fun ExperienceScreen(siteViewModel: SiteViewModel)
{
    val experience by siteViewModel.experience.observeAsState()
    val loading by siteViewModel.experienceLoading.observeAsState(true)
    val context = LocalContext.current
    val likedIds by siteViewModel.likedIds.observeAsState(emptySet())

    if (loading) {
        Text("Loading experience...", Modifier.padding(16.dp))
        return
    }

    val site = experience ?: run {
        Text("Experience not found", Modifier.padding(16.dp))
        return
    }

    Column(modifier = Modifier.padding(16.dp))
    {
        //load data from Site details
        AsyncImage(model = site.cover_photo, contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.height(250.dp).width(300.dp).padding(top = 30.dp)
                .clip(RoundedCornerShape(16.dp)))

        Row()
        {
            Text(site.title, style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(top = 15.dp).width(200.dp))
            Text("  ${site.likes_no}", modifier = Modifier.padding(top = 15.dp))
            //like button
            IconButton(
                onClick = {
                    if (!likedIds.contains(site.id)) {
                        siteViewModel.likeSite(context, site.id)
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
        Text(" ${site.cityName()}", Modifier.padding(top = 8.dp))

        site.description?.let { Text(text = it, Modifier.padding(top = 16.dp)) }
    }
}