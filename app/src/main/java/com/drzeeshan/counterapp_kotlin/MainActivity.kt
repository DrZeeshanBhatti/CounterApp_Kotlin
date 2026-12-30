package com.drzeeshan.counterapp_kotlin

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.drzeeshan.counterapp_kotlin.ui.theme.CounterApp_KotlinTheme

import com.drzeeshan.counterapp_kotlin.databinding.ActivityMainBinding

class MainActivity : ComponentActivity() {

    // Use viewBinding for safer, null-safe view accesses
    private lateinit var binding: ActivityMainBinding

    // Keep the count as an integer property
     var count: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterApp_KotlinTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }

        // Initialize viewBinding and set the layout
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnIncrement.setOnClickListener{
            count += 1

            // Use binding.tvCount to set the text
            binding.tvCount.text = count.toString()
        }

        binding.btnReset.setOnClickListener {
            count = 0;
            binding.tvCount.text = count.toString()
            Toast.makeText(this, "Count reset to 0", Toast.LENGTH_LONG).show()
        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CounterApp_KotlinTheme {
        Greeting("Android")
    }
}