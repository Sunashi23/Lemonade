package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                LemonApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonApp() {

    var currentStep by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lemonade") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(255, 235, 59)
                )
            )
        }
    ) { paddingValues ->

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = MaterialTheme.colorScheme.background
        ) {

            when (currentStep) {

                1 -> LemonTextAndImage(
                    text = stringResource(R.string.tap_tree),
                    image = R.drawable.lemon_tree,
                    contentDescription = stringResource(R.string.lemon_tree),
                    onClick = {
                        currentStep = 2
                        squeezeCount = (2..4).random()
                    }
                )

                2 -> LemonTextAndImage(
                    text = stringResource(R.string.squeeze_lemon),
                    image = R.drawable.lemon_squeeze,
                    contentDescription = stringResource(R.string.lemon),
                    onClick = {
                        squeezeCount--
                        if (squeezeCount == 0) {
                            currentStep = 3
                        }
                    }
                )

                3 -> LemonTextAndImage(
                    text = stringResource(R.string.drink_lemonade),
                    image = R.drawable.lemon_drink,
                    contentDescription = stringResource(R.string.glass_of_lemonade),
                    onClick = { currentStep = 4 }
                )

                4 -> LemonTextAndImage(
                    text = stringResource(R.string.start_again),
                    image = R.drawable.lemon_restart,
                    contentDescription = stringResource(R.string.empty_glass),
                    onClick = { currentStep = 1 }
                )
            }
        }
    }
}

@Composable
fun LemonTextAndImage(
    text: String,
    image: Int,
    contentDescription: String,
    onClick: () -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {

        Text(text = text)

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = image),
            contentDescription = contentDescription,
            modifier = Modifier
                .border(
                    width = 2.dp,
                    color = Color(105, 205, 216),
                    shape = RoundedCornerShape(4.dp)
                )
                .clickable { onClick() }
                .padding(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LemonPreview() {
    LemonadeTheme {
        LemonApp()
    }
}