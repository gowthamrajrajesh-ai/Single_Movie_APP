package com.example.movieapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.movieapp.viewmodel.MovieViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//               movieui()
            MovieUI()
            }
        }
    }


@Composable()

//  sample ui for testing  fetch movie show...
fun movieui(viewModel: MovieViewModel = viewModel()){

    val movies by viewModel.movie.observeAsState()
    Log.d("model",movies.toString())
    Column(modifier = Modifier.fillMaxSize()) {
        Spacer(modifier = Modifier.height(50.dp))
        AsyncImage(movies?.poster,contentDescription = null, modifier = Modifier.size(400.dp)
            .align(alignment = Alignment.CenterHorizontally))
        Spacer(modifier = Modifier.height(17.dp))

        Column(modifier = Modifier.fillMaxSize().background(Color.White),Arrangement.Center) {
            Card(modifier = Modifier.fillMaxSize().align(alignment = Alignment.Start)) {

                Text(" TITLE :  ${movies?.title}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" YEAR  :  ${movies?.year}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" RATED  : ${movies?.rated}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" RELEASED : ${movies?.released}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" RUNTIME  : ${movies?.runtime}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" GENRE  :   ${movies?.genre}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" DIRECTOR  :   ${movies?.director}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" WRITER  :   ${movies?.writer}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" ACTORS  :   ${movies?.actors}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" PLOT  :    ${movies?.plot}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" AWARDS  :   ${movies?.awards}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" BOXOFFICE  :   ${movies?.boxOffice}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)
                Text(" DVD  :   ${movies?.dvd}", modifier = Modifier.fillMaxWidth().align(alignment = Alignment.CenterHorizontally), fontSize = 19.sp)


            }
        }
    }
}

@Composable
fun MovieUI(viewModel: MovieViewModel = viewModel()) {

    val movie by viewModel.movie.observeAsState()

    if (movie == null) return

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        contentPadding = PaddingValues(16.dp)
    )
    {
        // 🎬 Poster
        item {
            AsyncImage(
                model = movie!!.poster,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
                    .clip(RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        //  Title
        item {
            Text(
                text = movie!!.title,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "${movie!!.year} • ${movie!!.rated} • ${movie!!.runtime}",
                color = Color.Gray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        //
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    InfoRow("Genre:", movie!!.genre)
                    InfoRow("Released:", movie!!.released)
                    InfoRow("Director:", movie!!.director)
                    InfoRow("Writer:", movie!!.writer)
                    InfoRow("Actors:", movie!!.actors)
                    InfoRow("Box Office:", movie!!.boxOffice)
                    InfoRow("Awards:", movie!!.awards)
                }
            }
        }

        //
        item {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Plot",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = movie!!.plot,
                fontSize = 15.sp,
                color = Color.DarkGray,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun InfoRow(label: String, value: String?) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(
            text = label,
            fontSize = 13.sp,
            color = Color.Gray
        )


        Text(
            text = value ?: "-",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}





