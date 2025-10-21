package com.example.appmobile.ui.a.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.appmobile.ui.components.BottomNavBar
import com.example.appmobile.ui.a.theme.Branco
import com.example.appmobile.ui.a.theme.Ciano

@Composable
fun DetalhesProdutoScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Ciano)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Console Sony PlayStation 5 Slim", color = Branco, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .height(160.dp)
                    .fillMaxWidth()
                    .background(Branco)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("R$ 3.579,57", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Branco)
            Text("Em estoque", color = Branco, fontSize = 16.sp)
        }

        BottomNavBar(navController)
    }
}