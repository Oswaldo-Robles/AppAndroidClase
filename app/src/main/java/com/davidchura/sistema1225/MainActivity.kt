package com.davidchura.sistema1225

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.davidchura.sistema1225.ui.theme.Sistema1225Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sistema1225Theme {
                Column (modifier = Modifier.fillMaxWidth().padding(top = dimensionResource(R.dimen.espacio_4)),
                    horizontalAlignment = Alignment.CenterHorizontally){
                        Text(text = stringResource(R.string.frase),
                        //style = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold))
                        style = MaterialTheme.typography.titleLarge)
                    Text(text = stringResource(R.string.autor))
                }
                Column (modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center){
                    Image(painter = painterResource(R.drawable.logo),
                        contentDescription = stringResource(R.string.logo),
                        modifier = Modifier.height(240.dp))
                }
                Column (modifier = Modifier.fillMaxSize().padding(
                    bottom = dimensionResource(R.dimen.espacio_4)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom){
                    Text(text = stringResource(R.string.saludo),
                        style = MaterialTheme.typography.displayLarge)
                    //style = TextStyle(fontSize = 72.sp, fontWeight = FontWeight.Bold))
                    Button(onClick = {
                        startActivity(Intent(this@MainActivity, EmpezarActivity::class.java))
                    }) {
                        Text(text = stringResource(R.string.empezar))
                    }
                    Text(modifier = Modifier.padding(top = dimensionResource(R.dimen.espacio_5)),
                        text = stringResource(R.string.derechos))
                }
            }
        }
    }
}
