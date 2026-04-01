package com.example.final2.androidMain

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.final2.commonMain.AppRoot
import com.example.final2.ui.theme.FinAl2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinAl2Theme {
                AppRoot()
            }
        }
    }
}

