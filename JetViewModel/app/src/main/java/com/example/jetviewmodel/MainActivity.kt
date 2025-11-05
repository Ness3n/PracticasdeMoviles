package com.example.jetviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetviewmodel.ui.theme.JetViewModelTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.Alignment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val counterViewModel: CounterViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            JetViewModelTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    content(
                        innerPadding, counterViewModel
                    )
                }
            }
        }
    }
}

@Composable
//padding values es para
fun content(paddingValues: PaddingValues,counterViewModel: CounterViewModel) {
    Column (
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        verticalArrangement = (Arrangement.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = "Counter: ${counterViewModel.counter.value}")
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                counterViewModel.add()
            }
        ) { Text("+")}
    }
}

//investigar para que sirve el value
//libreria swipe
// libreria para guardar datos room