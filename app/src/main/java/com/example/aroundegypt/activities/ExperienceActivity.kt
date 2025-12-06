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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.aroundegypt.activities.ui.theme.AroundEgyptTheme
import com.example.aroundegypt.classes.cityName
import com.example.aroundegypt.utils.Constants
import com.example.aroundegypt.utils.Dimensions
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
//        val imageUrl = "https://fls-9ff553c9-95cd-4102-b359-74ad35cdc461.367be3a2035528943240074d0096e0cd.r2.cloudflarestorage.com/2/buEw5QAr0MJf8HCLqd3TdlbJ8ETZOP-metaZnZDMUhJMjBNNkM3T1ZaVmVwak1sSWxpdEJPR2VvSzZ1WHJoaVQydC5qcGVn-.jpg?X-Amz-Content-Sha256=UNSIGNED-PAYLOAD&X-Amz-Algorithm=AWS4-HMAC-SHA256&X-Amz-Credential=c1450316125e7da31ad41a64b276dcc3%2F20251206%2Fauto%2Fs3%2Faws4_request&X-Amz-Date=20251206T173504Z&X-Amz-SignedHeaders=host&X-Amz-Expires=172800&X-Amz-Signature=635a1844f0d8a95d7f4d79d1303cc2228be6a125930dd900aa71f0aa4c0a79b0"
//        AsyncImage(model = imageUrl, contentDescription = null, modifier = Modifier.size(120.dp))
//
//        Text(text = "Abu Simple", modifier = Modifier.padding(Dimensions.DEFAULT_PADDING))
//        Text(text = "Aswan", modifier = Modifier.padding(Dimensions.DEFAULT_PADDING))
//        Text(text = Constants.EXPERIENCE_DETAILS_TEXT, modifier = Modifier.padding(Dimensions.DEFAULT_PADDING))
//        Text(text = "The museum includes some rooms of Cavafys house and some staff and books of the great poet. It is located in a narrow road at the centre of Alexandria! It is small but deserves a visit to see the place where the poet spent his last 25 years", modifier = Modifier.padding(Dimensions.DEFAULT_PADDING))

        AsyncImage(
            model = site.cover_photo,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(250.dp)
        )

        Text(site.title, style = MaterialTheme.typography.headlineSmall)
        Text("City: ${site.cityName()}", Modifier.padding(top = 8.dp))

        Text(
            text = site.description,
            Modifier.padding(top = 16.dp)
        )
    }
}