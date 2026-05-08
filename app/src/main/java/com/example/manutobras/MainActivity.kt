package com.example.manutobras

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val BlueDark = Color(0xFF034977)

val BlueDarkLine = Color(0xFF2E4961)

val GrayLight = Color(0xFFE5E5E5)

val OrangeMain = Color(0xFFF47A20)

val GrayTransparent = Color(0xFFD9D9D9)


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LoginScreen()
            QuemEvCScreen()
            CadastroClienteScreen()
            CadastroProfissionalScreen()
        }
    }
}


// Tela de Login

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreen() {
    Column(
        modifier = Modifier
            .width(390.dp)
            .height(844.dp)
            .background(GrayLight)
    ) {
        Row(
            modifier = Modifier
                .background(BlueDark)
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = null,
                Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Login",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = BlueDarkLine
            )

            Spacer(modifier = Modifier.height(40.dp))


            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Usuário", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(224.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = GrayTransparent,
                    unfocusedIndicatorColor =GrayTransparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))


            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Senha", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(224.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier
                .height(32.dp))


            Button(
                onClick = { },
                modifier = Modifier.width(197.dp).height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OrangeMain)
            ) {
                Text("Entrar", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = BlueDarkLine)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(BlueDark)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Não tem conta? Cadastre-se!",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}


// Tela de Derecionamento para cadastro

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuemEvCScreen() {

    Column(
        modifier = Modifier
            .width(390.dp)
            .height(844.dp)
            .background(GrayLight)
    )  {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BlueDark)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = null,
                Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Quem é você?",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = BlueDarkLine
            )

            Spacer(modifier = Modifier
                .height(40.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .width(197.dp)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GrayTransparent)

            ) {
                Text("Cliente",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BlueDarkLine)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .width(197.dp)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GrayTransparent)
            ) {
                Text(
                    "Profissional",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BlueDarkLine
                )
            }

        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(BlueDark)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ){}
    }
}


// Tela de cadastro cliente

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CadastroClienteScreen(){
    Column(Modifier
        .width(390.dp)
        .height(844.dp)
        .background(GrayLight)
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BlueDark)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = null,
                Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        Column(Modifier
            .fillMaxHeight()
            .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center){

            Row(Modifier
                ){
                Text(
                    text = "Cadastro de Cliente",
                    color = BlueDarkLine,
                    fontSize = 32.sp
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Nome Completo", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("CPF ou CNPJ", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Data de Nascimento", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Endereço", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("E-mail", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Telefone", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .width(197.dp)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OrangeMain)
            ) {
                Text(
                    "Cadastrar",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BlueDarkLine
                )
            }
            Spacer(modifier = Modifier.height(130.dp))

            Box(Modifier
                .background(BlueDark)
                .fillMaxWidth()
                .height(60.dp)){

            }

        }

    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CadastroProfissionalScreen(){
    Column(Modifier
        .width(390.dp)
        .height(844.dp)
        .background(GrayLight)
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BlueDark)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = null,
                Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        Column(Modifier
            .fillMaxHeight()
            .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center){

            Row(Modifier
            ){
                Text(
                    text = "Cadastro de Profissional",
                    color = BlueDarkLine,
                    fontSize = 32.sp
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Nome Completo", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("CPF ou CNPJ", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Data de Nascimento", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Endereço", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("E-mail", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Telefone", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Validação Documental", modifier = Modifier
                    .fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = BlueDarkLine) },
                modifier = Modifier
                    .width(277.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFD1D5D8),
                    unfocusedContainerColor = Color(0xFFD1D5D8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .width(197.dp)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OrangeMain)
            ) {
                Text(
                    "Cadastrar",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BlueDarkLine
                )
            }
            Spacer(modifier = Modifier.height(60.dp))

            Box(Modifier
                .background(BlueDark)
                .fillMaxWidth()
                .height(60.dp)){

            }

        }

    }
}
