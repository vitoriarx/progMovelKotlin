package com.example.conectarapiraca.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.conectarapiraca.domain.Estabelecimento
import com.example.conectarapiraca.ui.theme.GoldDark
import com.example.conectarapiraca.ui.theme.GreenDark
import com.example.conectarapiraca.ui.theme.GreenPrimary
import com.example.conectarapiraca.ui.theme.TextSecondary

@Composable
fun CardEstabelecimento(estabelecimento: Estabelecimento) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // A imagem só aparece se o db.json tiver imageUrl preenchido
            if (estabelecimento.imageUrl.isNotBlank()) {
                AsyncImage(
                    model = estabelecimento.imageUrl,
                    contentDescription = estabelecimento.nome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .padding(bottom = 8.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }
            Text(
                estabelecimento.nome,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = GreenDark
            )
            Text("★ ${estabelecimento.avaliacao}", color = GoldDark)
            Text(estabelecimento.endereco, color = TextSecondary)
            Text(estabelecimento.telefone, color = GreenPrimary)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardEstabelecimentoPreview() {
    CardEstabelecimento(
        Estabelecimento(
            id = 1,
            nome = "Restaurante Sabor Nordestino",
            categoria = "Restaurantes",
            endereco = "Centro, Arapiraca - AL",
            cep = "57300000",
            telefone = "(82) 99999-0001",
            avaliacao = 4.5
        )
    )
}
