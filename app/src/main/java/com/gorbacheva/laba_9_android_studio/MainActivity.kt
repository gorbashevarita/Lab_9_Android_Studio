package com.gorbacheva.laba_9_android_studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gorbacheva.laba_9_android_studio.data.Datasource
import com.gorbacheva.laba_9_android_studio.model.Books
import com.gorbacheva.laba_9_android_studio.ui.theme.Laba_9_Android_StudioTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Laba_9_Android_StudioTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BooksNavigation()
                }
            }
        }
    }
}
@Composable
fun BooksCard(
    books: Books,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    onNextClick: () -> Unit
) {
    Card(
        modifier = modifier
            .padding(start = 16.dp, top = 30.dp, end = 16.dp, bottom = 24.dp)
    ) {
        Column {
            Image(
                painter = painterResource(books.imageResourceId),
                contentDescription = stringResource(books.descriptionResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp)
                    .height(500.dp),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(books.descriptionResourceId),
                    style = MaterialTheme.typography.headlineSmall
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 30.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onBackClick,
                    modifier = Modifier.defaultMinSize(
                        minWidth = 140.dp,
                        minHeight = 52.dp
                    )
                ) {
                    Text("Назад")
                }
                Button(
                    onClick = onNextClick,
                    modifier = Modifier.defaultMinSize(
                        minWidth = 140.dp,
                        minHeight = 52.dp
                    )
                ) {
                    Text("Вперёд")
                }
            }
        }
    }
}

@Composable
fun BooksNavigation() {
    val booksList = remember { Datasource().loadBooksList() }
    var currentIndex by remember { mutableStateOf(0) }

    fun nextBook() {
        currentIndex = (currentIndex + 1) % booksList.size
    }

    fun previousBook() {
        currentIndex = if (currentIndex == 0) booksList.size - 1 else currentIndex - 1
    }

    BooksCard(
        books = booksList[currentIndex],
        onBackClick = { previousBook() },
        onNextClick = { nextBook() }
    )
}

@Preview
@Composable
fun BooksCardPreview() {
    Laba_9_Android_StudioTheme {
        val testBooks = Books(
            imageResourceId = R.drawable.item1,
            descriptionResourceId = R.string.author1
        )
        BooksCard(
            books = testBooks,
            onBackClick = {},
            onNextClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

