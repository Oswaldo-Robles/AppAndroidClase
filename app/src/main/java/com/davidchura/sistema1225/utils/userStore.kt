package com.davidchura.sistema1225.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class userStore (private val  context: Context){

    companion object{
        val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "data")
        val DATA_USER = stringPreferencesKey("data_user")
    }

    val leerDatosUsuario: Flow<String> = context.dataStore.data
        .map { preferences ->
            preferences[DATA_USER] ?:""
        }

    suspend fun guardarDatosUsuario(datosUsuario: String){
        context.dataStore.edit {
            it[DATA_USER] = datosUsuario
        }

    }



}