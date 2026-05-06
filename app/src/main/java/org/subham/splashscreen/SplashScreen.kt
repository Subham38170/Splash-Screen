//package org.subham.splashscreen
//
//import android.content.Intent
//import android.os.Bundle
//import android.os.Handler
//import android.os.Looper
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.lifecycle.lifecycleScope
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//import org.subham.splashscreen.ui.theme.SplashScreenTheme
//import java.util.logging.Logger
//
//class SplashScreen : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        //Old method
////        Handler(Looper.getMainLooper()).postDelayed(
////            {
////                startActivity(Intent(this, MainActivity::class.java))
////                finish()
////            },
////            1000
////        )
//
//
//        lifecycleScope.launch {
//            delay(1000)
//            startActivity(Intent(this@SplashScreen, MainActivity::class.java))
//            finish()
//        }
//        enableEdgeToEdge()
//        setContent {
//            SplashScreenTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Column(
//
//                        modifier = Modifier.fillMaxSize()
//                            .padding(innerPadding)
//                            .padding(top = 200.dp),
//                        horizontalAlignment = Alignment.CenterHorizontally,
//                        verticalArrangement = Arrangement.SpaceBetween
//                    ) {
//                        Image(
//                            painter = painterResource(id = R.drawable.img),
//                            contentDescription = null,
//                            modifier = Modifier
//                                .size(260.dp)
//                                .clip(CircleShape),
//                            contentScale = ContentScale.Crop
//                        )
//                        Text(
//
//                            text = "Designed by Subham",
//                            style = MaterialTheme.typography.titleLarge
//                        )
//                    }
//                }
//            }
//        }
//    }
//}
