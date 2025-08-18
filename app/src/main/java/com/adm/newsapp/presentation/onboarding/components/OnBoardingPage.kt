package com.adm.newsapp.presentation.onboarding.components

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.adm.newsapp.R
import com.adm.newsapp.presentation.Dimens.MediumPadding1
import com.adm.newsapp.presentation.Dimens.MediumPadding2
import com.adm.newsapp.presentation.onboarding.Page
import com.adm.newsapp.ui.theme.AppTheme
import com.adm.newsapp.ui.theme.AppTypography

@Composable
fun OnBoardingPage(
    page: Page,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = page.image),
            contentDescription = page.description,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(fraction = 0.6f),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(MediumPadding1))
        Text(
            page.title,
            modifier = Modifier.padding(horizontal = MediumPadding2),
            style = AppTypography.displaySmall,

        )
        Spacer(modifier = Modifier.height(MediumPadding1))
        Text(
            page.description,
            modifier = Modifier.padding(horizontal = MediumPadding2),
            style = AppTypography.bodyMedium,
        )
    }
}

