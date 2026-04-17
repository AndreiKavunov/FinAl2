package com.example.final2.androidMain

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arkivanov.decompose.defaultComponentContext
import com.example.final2.commonMain.AppRoot
import com.example.final2.commonMain.DefaultRootComponent
import com.example.final2.ui.theme.FinAl2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val rootComponent = DefaultRootComponent(componentContext = defaultComponentContext())
        setContent {
            FinAl2Theme {
                AppRoot(rootComponent)
            }
        }
    }
}

