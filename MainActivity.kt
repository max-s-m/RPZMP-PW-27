package com.example.pw27

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.pw27.ui.LevelSelector
import com.example.pw27.ui.ReleaseLevel1
import com.example.pw27.ui.ReleaseLevel2
import com.example.pw27.ui.ReleaseLevel3

private val ReleaseRoyalPalette = lightColorScheme(
    primary = Color(0xFF1A237E),
    secondary = Color(0xFF00796B),
    secondaryContainer = Color(0xFFE8EAF6)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = ReleaseRoyalPalette) {
                var selectedLevel by remember { mutableStateOf(ComplexityLevel.BASIC) }
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Column {
                        LevelSelector(selected = selectedLevel, onSelect = { selectedLevel = it })
                        when (selectedLevel) {
                            ComplexityLevel.BASIC -> ReleaseLevel1()
                            ComplexityLevel.MEDIUM -> ReleaseLevel2()
                            ComplexityLevel.ADVANCED -> ReleaseLevel3()
                        }
                    }
                }
            }
        }
    }
}