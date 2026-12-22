package com.example.uikit.components

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.uikit.theme.PinkEnd
import com.example.uikit.theme.White

@Preview(showBackground = true)
@Composable
fun PRAppCheckBox(){
    AppCheckbox(
        true,
        onCheckedChange = {}
    )
}

@Composable
fun AppCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit

){

    Checkbox(
        checked = checked,
        onCheckedChange = { newValue ->
            onCheckedChange(newValue)
        },
        colors = CheckboxDefaults.colors(
            checkedColor = PinkEnd,
            checkmarkColor = White,
            uncheckedColor = PinkEnd
        ),

        )
}