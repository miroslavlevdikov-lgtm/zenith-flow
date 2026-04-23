package com.zenithflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import com.zenithflow.app.ui.composable.approot.AppRoot
import com.zenithflow.app.ui.theme.BlueAccent
import com.zenithflow.app.ui.theme.ServiceZNFLTheme

class ZNFLMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(BlueAccent.toArgb()))
        setContent {
            ServiceZNFLTheme {
                AppRoot()
            }
        }
    }
}