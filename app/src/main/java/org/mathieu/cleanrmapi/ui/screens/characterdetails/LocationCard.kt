package org.mathieu.cleanrmapi.ui.screens.characterdetails

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import org.mathieu.cleanrmapi.domain.models.location.LocationPreview

@Composable
fun LocationCard(location: LocationPreview, onClick: () -> Unit) =
    Card(onClick= onClick) {
        Text(text = location.name, modifier = Modifier.padding(16.dp))
        Text(text = location.type, modifier = Modifier.padding(16.dp))
    }