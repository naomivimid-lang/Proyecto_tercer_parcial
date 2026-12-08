
package com.example.tareasapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tareasapp.ui.theme.*

@Composable
fun PantallaInicio(
    alVerTareas: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tareas App",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            color = AzulPrincipal
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Organiza tus actividades y mantén todo bajo control.",
            style = MaterialTheme.typography.bodyLarge,
            color = TextoSecundario
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = alVerTareas,
            colors = ButtonDefaults.buttonColors(
                containerColor = AzulPrincipal
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Ver mis tareas",
                color = Blanco,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}
