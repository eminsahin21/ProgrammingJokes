package com.example.programmingjokes.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.programmingjokes.model.Joke

@Composable
fun JokeList(jokeList: List<Joke>){
    LazyColumn(modifier = Modifier.fillMaxSize()
        .background(color = MaterialTheme.colorScheme.primaryContainer)) {

        items(jokeList){
            Row {
                JokeRow(it)
            }
        }

    }
}

@Composable
fun JokeRow(joke: Joke){
    Column(modifier = Modifier.fillMaxWidth()
        .border(BorderStroke(2.dp, color = Color.Black))
        .background(color = MaterialTheme.colorScheme.surface)
        .padding(10.dp)) {


        var jokeText = ""
        if (joke.type == "single"){
            jokeText = joke.joke.toString()
        }else if (joke.type == "twopart"){
            jokeText = joke.setup.toString() + "\n" + joke.delivery.toString()
        }

        println("JokeText: " + jokeText )

        Text(text = jokeText,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(3.dp),
            fontWeight = MaterialTheme.typography.headlineSmall.fontWeight,
            )
    }


}