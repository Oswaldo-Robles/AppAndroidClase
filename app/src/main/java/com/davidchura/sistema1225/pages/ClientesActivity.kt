package com.davidchura.sistema1225.pages

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.lifecycleScope
import com.davidchura.sistema1225.R
import com.davidchura.sistema1225.ui.theme.Sistema1225Theme
import com.davidchura.sistema1225.utils.datosUser
import com.davidchura.sistema1225.utils.userStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.json.JSONArray

class ClientesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sistema1225Theme {
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = stringResource(R.string.title_activity_clientes),
                        style = MaterialTheme.typography.headlineLarge
                    )

                    Button(onClick = {
                        lifecycleScope.launch {
                            val userStore = userStore(this@ClientesActivity)
                            val data = userStore.leerDatosUsuario.first()

                            if(data == ""){
                                startActivity(
                                    Intent(
                                        this@ClientesActivity, LoginActivity::class.java
                                    )
                                )
                            } else {

                                datosUser = JSONArray(data).getJSONObject(0)
                                startActivity(
                                    Intent(
                                        this@ClientesActivity, PerfilActivity::class.java
                                    )
                                )
                            }

                        }
                    }) {
                        Text("Ingrese al área de clientes")
                    }
                }

            }
        }
    }
}

