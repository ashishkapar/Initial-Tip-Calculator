package com.example.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.tipcalculator.ui.theme.TipCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppUI(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppUI(modifier: Modifier = Modifier){
    AppUIVal(modifier)
}

@Composable
fun AppUIVal(modifier:Modifier = Modifier){

    var amountInput by remember { mutableStateOf("") }
    val amount = amountInput.toDoubleOrNull()?: 0.00
    val tip = tipAmount(amount)

    Column (
        verticalArrangement = Arrangement.Top
        ){
        Text(
            text = "Tip Calculator",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier
                .fillMaxWidth()
                .background(color = Color(0xFFFFD700)),
            lineHeight = 100.sp,
            textAlign = TextAlign.Center
        )

        Column(
            modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            UserInputField(amountInput, onValueChange = {amountInput=it})
            Spacer(
                modifier = modifier
            )
            Text(
                text = stringResource(R.string.tip_amount,"${tip}$"),
                fontSize = 45.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

}

@Composable
fun UserInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier:Modifier = Modifier,

    ){


    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        label = {Text(stringResource(R.string.bill_amount))}
    )
}

private fun tipAmount(amount: Double, tipPercent:Double = 15.0): Double{
    return tipPercent/100*amount
}

