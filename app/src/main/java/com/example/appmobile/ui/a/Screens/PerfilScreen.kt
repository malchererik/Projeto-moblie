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
import com.example.appmobile.ui.a.theme.Ciano
import com.example.appmobile.ui.a.theme.Branco
import com.example.appmobile.ui.a.theme.Laranja

@Composable
fun PerfilScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Ciano),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        Text("Bem-vindo, Ronaldo", color = Branco, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("email.blablabla@gmail.com", color = Branco, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            listOf("Meus Dados", "Meus Pedidos", "Avaliações", "Sobre a Empresa").forEach {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .background(Laranja)
                        .padding(16.dp)
                ) {
                    Text(it, color = Branco, fontSize = 16.sp)
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        BottomNavBar(navController)
    }
}