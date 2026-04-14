package com.example.firstcompose

import android.R
import android.media.Image
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.input.nestedscroll.nestedScrollModifierNode
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalMapOf
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.NEXUS_5
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstcompose.ui.theme.FirstComposeTheme
import java.nio.file.WatchEvent
import kotlin.coroutines.coroutineContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstComposeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ){
                    Box(
                        modifier = Modifier
                            .padding(it)
                            .fillMaxSize()
                    )
                }
                    SignUpUI()


                }
            }
        }
    }
    @Composable
    fun SignUpUI(){
        val context = LocalContext.current
        val name = remember {
            mutableStateOf<String>(value = "")
        }
        val email = remember {
            mutableStateOf<String>(value = "")
        }
        val password = remember {
            mutableStateOf<String>(value ="")

        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding()
                .background(
                    color = Color.Red.copy(alpha = 0.1f)
                )
                .verticalScroll(rememberScrollState()),
            verticalArrangement  = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "welcome to android world",
                color = Color.White,
                fontStyle = FontStyle.Italic,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
                )
            Spacer(modifier = Modifier.height(20.dp))
            Image(
                painter =painterResource(com.example.firstcompose.R.drawable.ic_launcher_foreground),
                contentDescription = "Image",
                modifier = Modifier
                    .size(200.dp)
                    .border(
                        width = 3.dp,
                        color = Color.Blue,
                        shape = CircleShape,
                    )
                )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = name.value,
                onValueChange = {
                    name.value= it
                },
                label = {Text(text = "ENTER YOUR NAME")},

            )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = email.value,
                onValueChange = {
                    email.value=it
                },
                label = {Text(text = "ENTER YOUR EMAIL")},

                )
            OutlinedTextField(
                value = password.value,
                onValueChange = {
                    password.value=it
                },
                label = {Text(text = "ENTER YOUR PASSWORD")},
                )
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {
                Toast.makeText(context, "Your Name Is ${name.value} And Email Is ${email.value}And Password Is ${password.value} ", Toast.LENGTH_SHORT).show()
            },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 60.dp)) {
                Text(text = "Sign Up")
            }

        }
    }
