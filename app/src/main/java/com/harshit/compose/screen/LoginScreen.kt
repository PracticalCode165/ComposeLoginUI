package com.harshit.compose.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.harshit.compose.R

@Composable
fun LoginPage() {

    Surface(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                modifier = Modifier
                    .padding(bottom = 40.dp)
                    .size(130.dp),
                painter = painterResource(R.drawable.ic_logo),
                contentDescription = "logo"
            )

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                value = "",
                onValueChange = {},
                label = { Text(text = "Enter Email") },
                shape = RoundedCornerShape(8.dp)
            )

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 60.dp),
                value = "",
                onValueChange = {},
                label = { Text(text = "Enter Password") },
                shape = RoundedCornerShape(8.dp)
            )

            Button(modifier = Modifier.fillMaxWidth(), onClick = {}) {
                Text(text = "Login")
            }

        }

    }

}

@Preview
@Composable
fun PreviewLoginPage() {
    LoginPage()
}

