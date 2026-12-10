package com.example.module2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Contact(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phone: String,
    val address: String
)

private val contacts = listOf(
    Contact(
        "Евгений",
        "Андреевич",
        "Лунин",
        "+7 495 000-00-01",
        "г. Москва, ул. Строителей, д. 25, кв. 12"
    ),
    Contact("Алексей", "Иванович", "Смирнов", "+7 495 000-00-02", "г. Москва, ул. Лесная, д. 3"),
    Contact("Николай", "Петрович", "Иванов", "+7 495 000-00-03", "г. Москва, ул. Садовая, д. 10")
)

@Composable
private fun ContactDetails(
    contact: Contact,
    modifier: Modifier = Modifier,
    centered: Boolean = false
) {
    val align = if (centered) TextAlign.Center else TextAlign.Start
    Column(
        modifier,
        horizontalAlignment = if (centered) Alignment.CenterHorizontally else Alignment.Start
    ) {
        listOf(
            "Имя: ${contact.name}",
            "Отчество: ${contact.patronymic}",
            "Фамилия: ${contact.surname}",
            "Мобильный телефон: ${contact.phone}",
            "Адрес: ${contact.address}"
        ).forEach {
            Text(it, color = Color.Black, fontSize = 12.sp, textAlign = align)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContactColumn() {
    ContactDetails(contacts.first(), Modifier
        .fillMaxWidth()
        .background(Color.White))
}

@Preview(showBackground = true)
@Composable
fun ContactListColumn() {
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        contacts.forEach {
            ContactDetails(
                it,
                Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray)
                    .padding(8.dp),
                centered = true
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContactRow() {
    Row(
        Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContactDetails(contacts.first(), Modifier.weight(1f), centered = true)
        Spacer(Modifier.width(8.dp))
        Image(painterResource(R.drawable.contact_avatar), "Аватар контакта", Modifier.size(32.dp))
    }
}
