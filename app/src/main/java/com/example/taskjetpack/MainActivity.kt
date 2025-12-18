package com.example.taskjetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskjetpack.ui.navigation.AppNavHost
import com.example.taskjetpack.ui.theme.TaskJetpackTheme

val LocalInnerPadding = compositionLocalOf<PaddingValues> {
    PaddingValues(0.dp)
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TaskJetpackTheme {

                Scaffold { innerPadding ->

                    CompositionLocalProvider(
                        LocalInnerPadding provides innerPadding
                    ) {
                        Surface(
                            modifier = Modifier,
                            color = MaterialTheme.colorScheme.background
                        ) {
                            AppNavHost()
                        }
                    }
                }
            }
        }
    }
}
