package com.example.appmobile.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appmobile.ui.a.theme.Laranja
import com.example.appmobile.ui.a.theme.Branco

@Composable
fun SearchBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Laranja)
            .padding(8.dp)
    ) {
        TextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Aperte aqui para pesquisar...") },
            modifier = Modifier
                .fillMaxWidth()
                .background(Branco)
        )
    }
}