package com.example.aroundegypt.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.aroundegypt.activities.ui.theme.AroundEgyptTheme
import com.example.aroundegypt.classes.cityName
import com.example.aroundegypt.viewmodels.SiteViewModel

class ExperienceActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //receive site id from HomeActivity
        val id = intent.getStringExtra("siteId") ?: return

        setContent {
            val siteViewModel: SiteViewModel = viewModel()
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

    if (loading) {
        Text("Loading experience...", Modifier.padding(16.dp))
        return
    }

    val site = experience ?: run {
        Text("Experience not found", Modifier.padding(16.dp))
        return
    }

    Column()
    {
        //load data from Site details
        AsyncImage(model = site.cover_photo, contentDescription = null, modifier = Modifier.fillMaxWidth().height(250.dp))

        Text(site.title, style = MaterialTheme.typography.headlineSmall)
        Text("City: ${site.cityName()}", Modifier.padding(top = 8.dp))

        Text(text = site.description, Modifier.padding(top = 16.dp))
    }
}