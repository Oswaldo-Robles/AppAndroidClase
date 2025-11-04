package com.davidchura.sistema1225

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.davidchura.sistema1225.pages.ClientesActivity
import com.davidchura.sistema1225.pages.DirectoresActivity
import com.davidchura.sistema1225.pages.EmpleadosActivity
import com.davidchura.sistema1225.pages.ProveedoresActivity
import com.davidchura.sistema1225.pages.TiendaActivity
import com.davidchura.sistema1225.ui.theme.Sistema1225Theme

class InicioActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val titulos = arrayOf(
            "Proveedores", "Empleados", "Tienda",
            "Clientes", "Directores", "Salir"
        )

        val iconosCard = arrayOf(
            R.drawable.logo_proveedor, R.drawable.logo_empleado, R.drawable.logo_tienda,
            R.drawable.logo_cliente, R.drawable.logo_director, R.drawable.logo_salida
        )

        enableEdgeToEdge()
        setContent {
            Sistema1225Theme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    text = stringResource(
                                        R.string.title_activity_inicio
                                    )
                                )
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.secondary,
                                titleContentColor = Color.White
                            )
                        )
                    }
                ) {
                    Column(
                        modifier = Modifier.padding(it)
                    )
                    {
                        AsyncImage(
                            model = "https://images.pexels.com/photos/264507/pexels-photo-264507.jpeg",
                            contentDescription = ""
                        )
                        LazyVerticalGrid(
                            modifier = Modifier.padding(dimensionResource(R.dimen.espacio_3)),
                            columns = GridCells.Fixed(2),
                            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.espacio_2)),
                            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.espacio_2))
                        ) {
                            items(titulos.size) { index ->
                                Card(modifier = Modifier.clickable {
                                    seleccionarCard(index)
                                }) {
                                    Column(
                                        modifier = Modifier
                                            .padding(dimensionResource(R.dimen.espacio_4))
                                            .fillMaxWidth(),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        //Icon(iconosCard[index], contentDescription = null)
                                        Image(
                                            modifier = Modifier.height(60.dp),
                                            painter = painterResource(
                                                iconosCard[index]
                                            ),
                                            colorFilter = ColorFilter.tint(Color.White),
                                            contentDescription = null
                                        )
                                        Text(text = titulos[index])
                                    }
                                }
                            }
                        }
                    }//Column
                }
            }
        }
    }//onCreate

    fun seleccionarCard(index: Int) {
        Log.d("Posicion", index.toString())
        when (index) {
            0 -> startActivity(Intent(this, ProveedoresActivity::class.java))
            1 -> startActivity(Intent(this, EmpleadosActivity::class.java))
            2 -> startActivity(Intent(this, TiendaActivity::class.java))
            3 -> startActivity(Intent(this, ClientesActivity::class.java))
            4 -> startActivity(Intent(this, DirectoresActivity::class.java))
            5 -> finish()
        }
    }
}//class
