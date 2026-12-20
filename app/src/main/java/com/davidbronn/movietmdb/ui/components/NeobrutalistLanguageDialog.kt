package com.davidbronn.movietmdb.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.davidbronn.movietmdb.R
import com.davidbronn.movietmdb.ui.theme.neobrutalistShadow

@Composable
fun NeobrutalistLanguageDialog(
    onDismiss: () -> Unit,
    onLanguageSelected: (String) -> Unit
) {
    val english = stringResource(id = R.string.lang_english)
    val hindi = stringResource(id = R.string.lang_hindi)
    val marathi = stringResource(id = R.string.lang_marathi)
    val urdu = stringResource(id = R.string.lang_urdu)
    val tamil = stringResource(id = R.string.lang_tamil)
    val german = stringResource(id = R.string.lang_german)
    val korean = stringResource(id = R.string.lang_korean)
    val arabic = stringResource(id = R.string.lang_arabic)

    val languages = remember(english, hindi, marathi, urdu, tamil, german, korean, arabic) {
        listOf(
            english to "en",
            hindi to "hi",
            marathi to "mr",
            urdu to "ur",
            tamil to "ta",
            german to "de",
            korean to "ko",
            arabic to "ar"
        )
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier
            .border(2.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(4.dp))
            .neobrutalistShadow(shadowColor = MaterialTheme.colorScheme.outline, offsetX = 4.dp, offsetY = 4.dp),
        title = {
            Text(
                text = stringResource(id = R.string.language_dialog_title),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                languages.forEach { (name, tag) ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onLanguageSelected(tag) }
                            .neobrutalistShadow(
                                shadowColor = MaterialTheme.colorScheme.outline,
                                offsetX = 2.dp,
                                offsetY = 2.dp
                            ),
                        shape = RoundedCornerShape(4.dp),
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Text(
                            text = name,
                            modifier = Modifier.padding(12.dp),
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = "Cancel",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    )
}
