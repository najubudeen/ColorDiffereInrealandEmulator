package com.example.colordiffereinrealandemulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.colordiffereinrealandemulator.ui.theme.ColorDiffereInrealandEmulatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColorDiffereInrealandEmulatorTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MyBgScreen()
                }
            }
        }
    }
}

@Composable
fun MyBgScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(
                listOf(
                    Color(0xFFFBE4D8),
                    Color(0xFF854F6C),
                    Color(0xFF2B124C)

                )
            ))
    ) {

    }
}

@Preview(showBackground = true)
@Composable
fun MyBgScreenPreview() {
    ColorDiffereInrealandEmulatorTheme {
        MyBgScreen()
    }
}