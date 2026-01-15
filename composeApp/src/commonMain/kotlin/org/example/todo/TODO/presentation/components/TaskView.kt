package org.example.todo.TODO.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import cmp_todo.composeapp.generated.resources.Res
import cmp_todo.composeapp.generated.resources.delete
import org.example.todo.TODO.domain.ToDoTask
import org.example.todo.TODO.presentation.screen.home.HomeScreenCommands
import org.jetbrains.compose.resources.painterResource

@Composable
fun TaskView(
    task :  ToDoTask,
    showActive: Boolean = true,
    onSelect : (HomeScreenCommands) -> Unit,
    onComplete : (HomeScreenCommands) -> Unit,
    onFavorite : (HomeScreenCommands) -> Unit,
    onDelete : (HomeScreenCommands) -> Unit
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable{
                if(showActive) onSelect(HomeScreenCommands.onSelect(task))
                else onDelete(HomeScreenCommands.onDelete(task))
            },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            Checkbox(
                checked = task.completed,
                onCheckedChange = {
                    onComplete(HomeScreenCommands.onComplete(task))
                },
            )
                Spacer(modifier = Modifier.width(8.dp))
            Text(
                modifier = Modifier.alpha(if (showActive) 1f else 0.5f ),
                text = task.title,
                fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                textDecoration = if(showActive) TextDecoration.None else TextDecoration.LineThrough
            )
        }
        IconButton(
            onClick = {
                if (showActive) onFavorite(HomeScreenCommands.onFavourite(task))
                else onDelete(HomeScreenCommands.onDelete(task))
            }
        ){
            Icon(
                painter = painterResource(
                    if (showActive) Res.drawable.delete else
                    Res.drawable.delete
                ),
                contentDescription = "Favorite Icon",
                tint = if(task.favorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}