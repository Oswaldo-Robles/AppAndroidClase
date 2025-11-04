package com.davidchura.sistema1225.pages

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.lifecycle.lifecycleScope
import com.davidchura.sistema1225.R
import com.davidchura.sistema1225.ui.theme.Sistema1225Theme
import com.davidchura.sistema1225.utils.API_URL
import com.davidchura.sistema1225.utils.datosUser
import com.davidchura.sistema1225.utils.userStore
import kotlinx.coroutines.launch
import org.json.JSONArray
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface LoginService {
    @FormUrlEncoded
    @POST("login.php")

    suspend fun getLogin(
        @Field("correotelefono") correotelefono: String,
        @Field("clave") clave: String
    ): String
}

object RetrofitClientLogin {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(API_URL)
        .addConverterFactory(ScalarsConverterFactory.create())
        .build()
    val apiService: LoginService = RetrofitClientLogin.retrofit.create(LoginService::class.java)
}

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sistema1225Theme {

                var login_identifier by rememberSaveable { mutableStateOf("") }
                var login_password by rememberSaveable { mutableStateOf("") }
                var isCheckedChance by rememberSaveable { mutableStateOf(false) }
                var api = RetrofitClientLogin.apiService

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(dimensionResource(R.dimen.espacio_3)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(R.string.title_activity_login),
                        style = MaterialTheme.typography.headlineLarge
                    )
                    Spacer(
                        Modifier.height(dimensionResource(R.dimen.espacio_2))
                    )

                    //Correo o telefono
                    OutlinedTextField(
                        label = {
                            Text(stringResource(R.string.login_identifier))
                        },
                        placeholder = {
                            Text(stringResource(R.string.login_identifier_example))
                        },
                        value = login_identifier,
                        onValueChange = { login_identifier = it },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(
                        Modifier.height(dimensionResource(R.dimen.espacio_2))
                    )

                    //Contraseña
                    OutlinedTextField(
                        label = {
                            Text(stringResource(R.string.login_password))
                        },
                        placeholder = {
                            Text(stringResource(R.string.login_password_example))
                        },
                        value = login_password,
                        onValueChange = { login_password = it },
                        modifier = Modifier.fillMaxWidth(),

                        visualTransformation = PasswordVisualTransformation()
                    )
                    Spacer(
                        Modifier.height(dimensionResource(R.dimen.espacio_2))
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = isCheckedChance,
                            onCheckedChange = { isCheckedChance = it },

                            )

                        Text(
                            text = "Guardar sesion"
                        )

                    }



                    Button(
                        onClick = {
                            lifecycleScope.launch {
                                val respuesta = api.getLogin(login_identifier, login_password)

                                when (respuesta) {
                                    "-1" -> {
                                        Toast.makeText(
                                            this@LoginActivity,
                                            "La cuenta no existe",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }

                                    "-2" -> {
                                        Toast.makeText(
                                            this@LoginActivity,
                                            "La contraseña es incorrecta",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }

                                    else -> {
                                        Toast.makeText(
                                            this@LoginActivity,
                                            "Bienvenido",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        //Log.d("Datos del usuario", respuesta)
                                        datosUser = JSONArray(respuesta).getJSONObject(0)

                                        if (isCheckedChance) {
                                            var userStore = userStore(this@LoginActivity)
                                            userStore.guardarDatosUsuario(respuesta)
                                        }
                                        startActivity(
                                            Intent(
                                                this@LoginActivity,
                                                PerfilActivity::class.java
                                            )
                                        )
                                    }
                                }

                            }
                        }
                    ) {
                        Text(
                            stringResource(
                                R.string.title_activity_login
                            )
                        )
                    }

                }
            }
        }
    }
}
