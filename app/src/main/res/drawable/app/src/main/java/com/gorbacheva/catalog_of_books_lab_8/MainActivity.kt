package com.gorbacheva.catalog_of_books_lab_8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gorbacheva.catalog_of_books_lab_8.data.Datasource
import com.gorbacheva.catalog_of_books_lab_8.model.Books
import com.gorbacheva.catalog_of_books_lab_8.ui.theme.Catalog_of_books_Lab_8Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Catalog_of_books_Lab_8Theme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize(),
                    color =  MaterialTheme.colorScheme.background
                ) {
                    BooksCatalogApp()
                }
            }
        }
    }
}
@Composable
fun BookCard(book: Books, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column{
            Image(
                painter = painterResource(book.imageResourceId),
                contentDescription = stringResource(book.titleResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(book.titleResourceId),
                modifier = Modifier
                    .padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = stringResource(book.descriptionResourceId),
                modifier = Modifier
                    .padding( start = 16.dp, end = 16.dp, bottom = 16.dp)
            )
        }
    }
}
@Composable
fun BooksList(bookslist: List<Books>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(bookslist) { book ->
            BookCard(
                book = book,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}
@Composable
fun BooksCatalogApp() {
    BooksList(
        bookslist = Datasource().loadBooksList()
    )
}
@Preview(showBackground = true)
@Composable
private fun BooksCatalogPreview() {
    Catalog_of_books_Lab_8Theme{
        BookCard(
            Books(
                R.string.name1,
                R.string.author1,
                R.drawable.item1
            )
        )
    }
}