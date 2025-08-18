package com.adm.newsapp.presentation.onboarding

import androidx.annotation.DrawableRes
import com.adm.newsapp.R

data class Page(
    val title: String,
    val description: String,
    @DrawableRes val image: Int
)

val pages = listOf(
    Page(
        title = "Welcome to NewsApp",
        description = "Stay updated with the latest news from around the world.",
        image = R.drawable.onboarding1
    ),
    Page(
        title = "Personalized Experience",
        description = "Get news tailored to your interests and preferences.",
        image = R.drawable.onboarding2
    ),
    Page(
        title = "Easy Navigation",
        description = "Navigate through categories and topics effortlessly.",
        image = R.drawable.onboarding3
    )
)

