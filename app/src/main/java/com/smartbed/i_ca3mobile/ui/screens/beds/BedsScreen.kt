package com.smartbed.i_ca3mobile.ui.screens.beds

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.smartbed.model.BedOut

@Composable
fun BedsScreen(
    uiState: BedsUiState,
    retryAction: () -> Unit,
    onBedClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is BedsUiState.Loading -> LoadingScreen(modifier = modifier)
        is BedsUiState.Error -> ErrorScreen(
            retryAction = retryAction,
            modifier = modifier
        )
        is BedsUiState.Success -> BedsList(
            beds = uiState.beds,
            onBedClick = onBedClick,
            modifier = modifier
        )
    }
}

@Composable
private fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorScreen(
    retryAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Couldn't reach smartBed")
        Button(onClick = retryAction) {
            Text(text = "Retry")
        }
    }
}

@Composable
fun BedsList(
    beds: List<BedOut>,
    onBedClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = beds, key = { it.id }) { bed ->
            BedCard(
                bed = bed,
                onClick = { onBedClick(bed.id) }
            )
        }
    }
}

@Composable
fun BedCard(
    bed: BedOut,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("https://ui-avatars.com/api/?name=${bed.residentName}&background=random")
                    .crossfade(true)
                    .build(),
                contentDescription = bed.residentName,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape),
                placeholder = painterResource(android.R.drawable.ic_menu_gallery),
                error = painterResource(android.R.drawable.ic_menu_report_image)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = bed.residentName,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = bed.timezone,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}