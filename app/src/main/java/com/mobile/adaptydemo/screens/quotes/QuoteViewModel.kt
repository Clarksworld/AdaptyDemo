package com.mobile.adaptydemo.screens.quotes

import androidx.lifecycle.ViewModel
import com.mobile.adaptydemo.data.Quote
import com.mobile.adaptydemo.data.repository.QuoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class QuoteViewModel @Inject constructor(
    private val repository: QuoteRepository
) : ViewModel() {

    private val _quotes = MutableStateFlow<List<Quote>>(emptyList())
    val quotes: StateFlow<List<Quote>> = _quotes.asStateFlow()

    init {
        loadQuotes()
    }

    private fun loadQuotes() {
        _quotes.value = repository.getQuotes()
    }
}