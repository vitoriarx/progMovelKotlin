package com.example.conectarapiraca.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.conectarapiraca.R

// Tela inicial (antiga TelaInicial da MainActivity), agora um destino do NavHost
@Composable
fun InicioScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.background))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(R.drawable.logo_arapiraca),
                contentDescription = "Logo ConectArapiraca",
                modifier = Modifier
                    .padding(top = 70.dp)
                    .size(190.dp)
            )

            Text(
                text = "ConectArapiraca",
                color = colorResource(R.color.green_dark),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 12.dp)
            )

            Text(
                text = "Tudo o que você precisa,\nmais perto de você.",
                color = colorResource(R.color.text_primary),
                fontSize = 18.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
            )

            Text(
                text = "Conectando pessoas, serviços e oportunidades na cidade.",
                color = colorResource(R.color.text_secondary),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Spacer(
                modifier = Modifier
                    .size(width = 45.dp, height = 4.dp)
                    .background(colorResource(R.color.gold_primary))
            )
        }

        Button(
            onClick = { navController.navigate("buscaCepScreen") },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.green_primary),
                contentColor = colorResource(R.color.white)
            )
        ) {
            Text(
                text = "Começar",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Arapiraca - AL",
            color = colorResource(R.color.text_secondary),
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )
    }
}
