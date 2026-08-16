package com.example.actividad1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.text.KeyboardOptions

import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.actividad1.ui.theme.Actividad1Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividad1Theme()  {
                Principal()
            }

            }
        }
    }

@Composable
fun Principal() {
    var mostrarRegistro by remember {mutableStateOf(value = false)}
    if (mostrarRegistro) {
        PantallaRegistro(

            alMostrarLogin = {
                mostrarRegistro = false
            }
        )
    }else{
            PantallaLogin(
                alMostrarRegistro = {
                    mostrarRegistro = true
                }
            )
    }

}

@Composable
fun PantallaLogin(alMostrarRegistro: () -> Unit) {
    var username by remember { mutableStateOf(value = "") }
    var password by remember { mutableStateOf(value = "") }

    Column() {
        Image(
            painter = painterResource( id  = R.drawable.logo),
            contentDescription = "Logo de la App"

        )

        OutlinedTextField(
            value = username,
            label = { Text("Usuario")},
            onValueChange = {textoNuevo ->
                username = textoNuevo
            }
        )
        OutlinedTextField(
            value = password,
            label = { Text("Contraseña")},
            onValueChange = {textoNuevo ->
                password = textoNuevo
            },
            visualTransformation = PasswordVisualTransformation()
        )
        Button(
            onClick = {}
        ) {
            Text("Iniciar Sesión")
        }
        TextButton(
            onClick = alMostrarRegistro
        ) {
            Text("¿No tienes cuenta?, Registrate")
        }
    }
}
@Composable
fun PantallaRegistro(alMostrarLogin: () -> Unit) {
    var username by remember { mutableStateOf(value = "") }
    var name by remember { mutableStateOf(value = "") }
    var password by remember { mutableStateOf(value = "") }

    Column() {
        Image(
            painter = painterResource( id  = R.drawable.logo),
            contentDescription = "Logo de la App"

        )

        OutlinedTextField(
            value = name,
            label = { Text("Nombre Completo")},
            onValueChange = {textoNuevo ->
                name = textoNuevo
            }
        )
        OutlinedTextField(
            value = username,
            label = { Text("Usuario")},
            onValueChange = {textoNuevo ->
                username = textoNuevo
            }
        )
        OutlinedTextField(
            value = password,
            label = { Text("Contraseña")},
            onValueChange = {textoNuevo ->
                password = textoNuevo
            },
            visualTransformation = PasswordVisualTransformation()
        )
        Button(
            onClick = {}
        ) {
            Text("Registrarme")
        }
        TextButton(
            onClick = alMostrarLogin
        ) {
            Text("¿Ya tienes una cuenta?, Inicia Sesión")
        }
    }
}


