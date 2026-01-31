package com.example.implicitintent

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.implicitintent.ui.theme.ImplicitIntentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ImplicitIntentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ImplicitIntentDemo(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ImplicitIntentDemo(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Implicit Intent Demo", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        // 1. Action: View a Website
        Button(onClick = {
            /* CONCEPT: ACTION_VIEW + URI
               We don't tell Android WHICH browser to use.
               We just say "View this URL" and the system finds a capable app.
            */
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            context.startActivity(intent)
        }) {
            Text("Open Browser")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 2. Action: Dial a Number
        Button(onClick = {
            /* CONCEPT: ACTION_DIAL
               This opens the dialer with the number prepopulated.
            */
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:123456789"))
            context.startActivity(intent)
        }) {
            Text("Dial Number")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 3. Action: Share Text
        Button(onClick = {
            /* CONCEPT: ACTION_SEND + MIME Type
               Used for sharing data across apps (Email, WhatsApp, Messaging).
            */
            val sendIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "Check out this cool Android tutorial!")
                type = "text/plain"
            }
            // Create a chooser to let the user pick their favorite app
            val shareIntent = Intent.createChooser(sendIntent, "Share via...")
            context.startActivity(shareIntent)
        }) {
            Text("Share Content")
        }
    }
}