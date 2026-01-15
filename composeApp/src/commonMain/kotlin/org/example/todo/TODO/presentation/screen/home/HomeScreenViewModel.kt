package org.example.todo.TODO.presentation.screen.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeScreenViewModel : ViewModel() {

   private  val state = MutableStateFlow<HomeScreenState>(

    )

    val _state = state.asStateFlow()


    fun HomeScreenCommandHandler(homeScreenCommands: HomeScreenCommands){
        when(homeScreenCommands){
            is HomeScreenCommands.onComplete -> {

            }
            is HomeScreenCommands.onDelete -> {

            }
            is HomeScreenCommands.onFavourite -> {

            }
            is HomeScreenCommands.onSelect -> {

            }
        }
    }
}