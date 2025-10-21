package com.example.appmobile.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.appmobile.ui.a.theme.Laranja
import com.example.appmobile.ui.a.theme.Branco

@Composable
fun BottomNavBar(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Laranja),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Home", color = Branco, fontSize = 14.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable { navController.navigate("home") })

        Text("Ofertas", color = Branco, fontSize = 14.sp, fontWeight = FontWeight.Bold)

        Text("Favoritos", color = Branco, fontSize = 14.sp, fontWeight = FontWeight.Bold)

        Text("Perfil", color = Branco, fontSize = 14.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable { navController.navigate("perfil") })
    }
}