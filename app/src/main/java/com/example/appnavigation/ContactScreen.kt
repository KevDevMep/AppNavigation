package com.example.appnavigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appnavigation.ui.theme.AppNavigationTheme

@Composable
fun GreetingText(
    message: String,
    from: String,
    phone: String,
    modifier: Modifier = Modifier) {
    Column (
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(8.dp)
    ) {
        Text(
            text = message,
            fontSize=100.sp,
            lineHeight = 116.sp,
            color = Blue,
            textAlign = TextAlign.Center
        )
        Text(
            text = from,
            fontSize = 36.sp,
            lineHeight = 45.sp
        )
        Text(
            text = phone,
            fontSize = 30.sp,
            lineHeight = 40.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ContactScreen(
    message: String,
    from: String,
    phone: String,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val image = painterResource(R.drawable.csi_horizontal)
    Box(modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.6F
        )
        GreetingText(
            message = message,
            from = from,
            phone= phone,
            modifier = Modifier.fillMaxSize().padding(8.dp)
        )
        Button(onClick = onClick) {Text(stringResource(R.string.back))}
    }
}

@Preview(showBackground = true)
@Composable
fun ContactScreenPreview() {
    AppNavigationTheme {
        ContactScreen("Person", "person@email.com", "(123)-456-7890",{}, Modifier)
    }
}