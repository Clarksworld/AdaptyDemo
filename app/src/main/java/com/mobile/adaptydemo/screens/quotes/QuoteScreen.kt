package com.mobile.adaptydemo.screens.quotes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.getValue
import androidx.compose.foundation.lazy.items
@Composable
fun QuoteScreen(viewModel: QuoteViewModel = hiltViewModel()) {
    val quotes by viewModel.quotes.collectAsState()

    Scaffold(
        topBar = { Text("AdaptyDemo Quotes", modifier = Modifier.padding(16.dp)) }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(quotes) { quote ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "\"${quote.text}\"", style = MaterialTheme.typography.bodyLarge)
                        Text(text = "- ${quote.author}", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}