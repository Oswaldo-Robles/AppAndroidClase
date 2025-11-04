package com.davidchura.sistema1225.pages

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.lifecycleScope
import com.davidchura.sistema1225.R
import com.davidchura.sistema1225.pages.ui.theme.Sistema1225Theme
import com.davidchura.sistema1225.utils.datosUser
import com.davidchura.sistema1225.utils.userStore
import kotlinx.coroutines.launch

class PerfilActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sistema1225Theme {

                var mostrarVentana by remember {
                    mutableStateOf(false)
                }



                Column(
                    Modifier.padding(dimensionResource(R.dimen.espacio_5)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(R.string.title_activity_perfil),
                        style = MaterialTheme.typography.headlineLarge
                    )
                    Spacer(
                        Modifier.height(dimensionResource(R.dimen.espacio_3))
                    )

                    Row {
                        Text(
                            text = "Nombre del usuario: "
                        )
                        Text(
                            text = datosUser.get("nombres").toString()
                        )
                    }
                    Text(
                        datosUser.get("cargo").toString()
                    )
                    Text(
                        datosUser.get("empresa").toString()
                    )

                    Button(
                        onClick = {
                            mostrarVentana = true
                        }
                    ) {
                        Text("Cerrar sesión")
                    }

                    if (mostrarVentana) {
                        AlertDialog(
                            onDismissRequest = { /* Evita cerrar el diálogo tocando fuera */ },
                            title = {
                                Text(
                                    text = "Cerrar sesión",
                                    style = MaterialTheme.typography.titleLarge
                                )
                            },
                            text = {
                                Text(
                                    text = "¿Desea cerrar sesión y salir de su cuenta?",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            confirmButton = {
                                Button(
                                    onClick = {
                                        lifecycleScope.launch {
                                            val userStore = userStore(this@PerfilActivity)
                                            userStore.guardarDatosUsuario("")
                                            finish()
                                        }
                                    }
                                ) {
                                    Text("Sí, cerrar sesión")
                                }
                            },
                            dismissButton = {
                                Button(
                                    onClick = {
                                        mostrarVentana = false
                                    }
                                ) {
                                    Text("Cancelar")
                                }
                            }
                        )
                    }


                }


            }
        }
    }
}
