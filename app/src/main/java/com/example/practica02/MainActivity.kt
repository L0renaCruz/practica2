package com.example.practica02

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.practica02.ui.theme.Practica02Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica02Theme {
                PreviewPantalla()
            }
        }
    }
}

@Composable
fun PantallaBotones() {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        var mostrarDialogo by remember { mutableStateOf(false) }

        Button(
            onClick = {
                println("Botón presionado")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Botón simple")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                mostrarDialogo = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Mostrar alerta")
        }

        if (mostrarDialogo) {
            AlertDialog(
                onDismissRequest = { mostrarDialogo = false },
                title = { Text("Alerta") },
                text = { Text("Este es un mensaje importante") },
                confirmButton = {
                    Button ( onClick = { mostrarDialogo = false }) {
                        Text("Aceptar")
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla() {
    PantallaBotones()
}