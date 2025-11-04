package com.davidchura.sistema1225.pages

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.text.HtmlCompat
import coil3.compose.AsyncImage
import com.davidchura.sistema1225.models.Producto
import com.davidchura.sistema1225.pages.ui.theme.Sistema1225Theme
import com.davidchura.sistema1225.ui.theme.color2
import com.davidchura.sistema1225.utils.API_URL
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import com.davidchura.sistema1225.R


interface ProductoDetalleService {
    @GET("productos.php")
    suspend fun getProductos(@Query("idproducto") idproducto: Int): List<Producto>
}

object RetrofitClientProductoDetalle {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(API_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: ProductoDetalleService = retrofit.create(ProductoDetalleService::class.java)
}


class ProductoDetalleActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val bundle = intent.extras
        val idproducto = bundle?.getInt("idproducto") //lo que recibo
        val api = RetrofitClientProductoDetalle.apiService

        setContent {
            Sistema1225Theme {

                var isLoading by remember { mutableStateOf(true) }
                var productoSelecionado by remember {
                    mutableStateOf<Producto?>(null)
                }

                LaunchedEffect(Unit) {
                    productoSelecionado = api.getProductos(idproducto!!).get(0)
                    isLoading = false
                }

                if (isLoading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }


                } else {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = {
                                    Text(
                                        text = productoSelecionado!!.nombre
                                    )
                                },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    titleContentColor = color2
                                ),
                                navigationIcon = {
                                    IconButton(
                                        onClick = {
                                            finish()
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                            contentDescription = null,
                                            tint = color2
                                        )
                                    }
                                }
                            )
                        }


                    ) { innerPadding ->
                        Column(
                            Modifier.padding(innerPadding)
                                .verticalScroll(rememberScrollState())
                                .padding(horizontal = dimensionResource(R.dimen.espacio_3))
                        ) {

                            productoSelecionado?.let { iproducto ->

                                var imagenProducto = API_URL +
                                        (iproducto.imagengrande?:"imagenes/nofoto.jpg")

                                //val precioFinal = if(iproducto.preciorebajado==0f) iproducto.precio else iproducto.preciorebajado

                                val precioFinal = iproducto.preciorebajado.takeIf { it>0f } ?: iproducto.precio



                                AsyncImage(
                                    model = imagenProducto, null,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(240.dp)
                                )
                                Spacer(
                                    modifier = Modifier.height(dimensionResource(R.dimen.espacio_2))
                                )

                                HorizontalDivider(
                                    thickness = 1.dp,
                                    color = color2
                                )


                                FilaDetalle("Precio", "S/. ${"%.2f".format(precioFinal)}" )
                                FilaDetalle("Detalle", iproducto.detalle)
                                FilaDetalle("Stock", iproducto.unidadesenexistencia.toString())
                                FilaDetalle("Categoria", iproducto.categoria)
                                FilaDetalle("Proveedor", iproducto.proveedor)
                                FilaDetalle("Pais", iproducto.pais)
                                FilaDetalle("Atención al cliente", iproducto.telefono)

                                Spacer(
                                    modifier = Modifier.height(dimensionResource(R.dimen.espacio_2))
                                )

                                Text(
                                    "Descripción",
                                    style = MaterialTheme.typography.titleLarge
                                )
                                Text(
                                    HtmlCompat.fromHtml(
                                        iproducto.descripcion, HtmlCompat.FROM_HTML_MODE_LEGACY
                                    ).toString()
                                )

                            }

                        }
                    }
                }


            }
        }
    }
}


@Composable
fun FilaDetalle(etiqueta: String, valor: String){
    Row(
        Modifier.fillMaxWidth().padding(4.dp)
    ) {
        Text(
            etiqueta,
            modifier = Modifier.weight(1f),
            fontWeight = FontWeight.Bold
        )
        Text(
            valor,
            modifier = Modifier.weight(2f)

        )
    }
    HorizontalDivider(
        thickness = 1.dp,
        color = color2
    )

}