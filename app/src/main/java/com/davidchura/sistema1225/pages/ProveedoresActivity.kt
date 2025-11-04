package com.davidchura.sistema1225.pages

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.davidchura.sistema1225.ui.theme.Sistema1225Theme
import com.davidchura.sistema1225.R
import com.davidchura.sistema1225.models.Proveedor
import com.davidchura.sistema1225.ui.theme.color1
import com.davidchura.sistema1225.ui.theme.color4
import com.davidchura.sistema1225.utils.API_URL
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ProveedoresService{
    @GET("proveedores")
    suspend fun getProveedores(): List<Proveedor>
}
class ProveedoresActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val api = Retrofit.Builder()
            .baseUrl(API_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProveedoresService::class.java)
        setContent {
            Sistema1225Theme {
                var isLoading by remember { mutableStateOf(true) }
                var listaProveedores by remember {
                    mutableStateOf<List<Proveedor>?>(null) }

                LaunchedEffect(Unit) {
                    listaProveedores = api.getProveedores()
                    isLoading = false
                }


                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column (modifier = Modifier.padding(innerPadding)){
                        Text(
                            text = stringResource(R.string.title_activity_proveedores),
                            style = MaterialTheme.typography.headlineLarge,
                            modifier = Modifier.padding(dimensionResource(R.dimen.espacio_1))
                        )
                        if(isLoading){
                            LinearProgressIndicator()
                        } else{
                            LazyColumn {
                                items(items = listaProveedores!!){ itemProveedor ->
                                    DibujarProveedor(itemProveedor)
                                }
                            }
                        }

                    }
                }
            }
        }
    }
}

@Composable
fun DibujarProveedor(itemProveedor: Proveedor) {
    Column (
        modifier = Modifier.fillMaxWidth()
            .padding(dimensionResource(R.dimen.espacio_2))
            .border(BorderStroke(3.dp, color4))
            .padding(dimensionResource(R.dimen.espacio_3))

    ){
        Text(
            text = itemProveedor.nombreempresa,
            style = MaterialTheme.typography.titleLarge,
            color = color1
        )
        Text(
            text = itemProveedor.nombrecontacto +
                    "(" + itemProveedor.cargocontacto + ")"
        )
        Text(text = itemProveedor.ciudad)
    }
}