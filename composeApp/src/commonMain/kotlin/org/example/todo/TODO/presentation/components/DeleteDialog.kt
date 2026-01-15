package org.example.todo.TODO.presentation.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import cmp_todo.composeapp.generated.resources.Res
import org.example.todo.TODO.domain.ToDoTask
import org.example.todo.TODO.presentation.screen.home.HomeScreen
import org.example.todo.TODO.presentation.screen.home.HomeScreenCommands
import org.example.todo.TODO.presentation.screen.home.HomeScreenEvents
import org.jetbrains.compose.resources.stringResource

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun DeleteDialog(
    taskToDelete: ToDoTask,
    onDeleteTask: (HomeScreenCommands) -> Unit,
    showDeleteDialog: (HomeScreenCommands) -> Unit
) {
    AlertDialog(
        title = {
            Text(
                text = "Delete", fontSize = MaterialTheme.typography.titleLarge.fontSize
            )
        },
        text = {
            Text(
                text = "Are you sure you want to remove ${taskToDelete.title}"
            )
        },
        confirmButton = {
            Button(
                onClick = {
                    onDeleteTask(HomeScreenCommands.onDelete(taskToDelete))
                    showDeleteDialog(HomeScreenCommands.displayDialog)
                }) {
                Text(text = "Yes")
            }
        },

        dismissButton = {
            TextButton(
                onClick = {
                    showDeleteDialog(HomeScreenCommands.displayDialog)
                }
            ) {
                Text(text = "Cancel")
            }
        },
        onDismissRequest = {
            showDeleteDialog(HomeScreenCommands.displayDialog)
        }
    )
}


