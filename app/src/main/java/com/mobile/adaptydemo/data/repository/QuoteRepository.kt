package com.mobile.adaptydemo.data.repository

import com.mobile.adaptydemo.data.Quote
import javax.inject.Inject

class QuoteRepository @Inject constructor() {
    fun getQuotes(): List<Quote> = listOf(
        Quote(1, "The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote(2, "Innovation distinguishes between a leader and a follower.", "Steve Jobs"),
        Quote(3, "Your time is limited, so don't waste it living someone else's life.", "Steve Jobs")
    )
}