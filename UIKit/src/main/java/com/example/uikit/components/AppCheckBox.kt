package com.example.uikit.components

import android.util.Log
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.uikit.theme.PinkEnd
import com.example.uikit.theme.White


/**
 * Универсальный компонент CheckBox.
 *
 * Дата создания: 22-12-2026
 * Автор создания: Участник №2
 */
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
            Log.i("CheckBox", "[CheckBox] - изменение ссотояния CheckBox на $newValue ")
            onCheckedChange(newValue)
        },
        colors = CheckboxDefaults.colors(
            checkedColor = PinkEnd,
            checkmarkColor = White,
            uncheckedColor = PinkEnd
        ),
    )
}