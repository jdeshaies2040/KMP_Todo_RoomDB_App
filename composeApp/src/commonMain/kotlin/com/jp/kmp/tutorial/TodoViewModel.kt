package com.jp.kmp.tutorial

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jp.kmp.tutorial.db.TodoDAO
import com.jp.kmp.tutorial.network.Response
import com.jp.kmp.tutorial.network.TodoApiService
import com.jp.kmp.tutorial.network.TodoApiServiceImpl
import com.jp.kmp.tutorial.network.TodoDTO
import com.jp.kmp.tutorial.network.TodoNetwork
import com.jp.kmp.tutorial.network.toEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.text.insert

/*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.tc.kmp.tutorial.db.TodoDao
import com.tc.kmp.tutorial.db.TodoEntity
import com.tc.kmp.tutorial.network.Response
import com.tc.kmp.tutorial.network.TodoApiServiceImpl
import com.tc.kmp.tutorial.network.TodoDTO
import com.tc.kmp.tutorial.network.TodoNetwork
import com.tc.kmp.tutorial.network.TodopApiService
import com.tc.kmp.tutorial.network.toEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
 */

sealed class TodoScreenState{
    data object Loading : TodoScreenState()
    data class Error (val msg : String) : TodoScreenState()
    data class Success(val todos : List<TodoDTO>) : TodoScreenState()

    object Nothing : TodoScreenState()
}

class TodoViewModel(private val apiService: TodoApiService) : ViewModel() {

    private lateinit var todoDao: TodoDAO
    //private val apiService = TodoApiServiceImpl(TodoNetwork.networkClinet)
    private val _uiState = MutableStateFlow<TodoScreenState>(TodoScreenState.Nothing)
    val uiState get() = _uiState.asStateFlow()

    val todos by lazy { todoDao.getAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),emptyList()) }

    fun loadTodos() {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.update {
                TodoScreenState.Loading
            }
            val response = apiService.getTodos()
            when(response) {
                is Response.Error -> {
                    _uiState.update {
                        //_uiState.value = TodoScreenState.Error(response.msg)
                        TodoScreenState.Error(response.msg)
                    }
                }

                is Response.Success<*> -> {
                    _uiState.update {
                        com.jp.kmp.tutorial.TodoScreenState.Success(response.result as List<TodoDTO>)
                    }
                    val todos = response.result as List<TodoDTO>
                    todoDao.insert(todos.map { it.toEntity() })
                }
           }
        }
    }

    fun setTodoDao(todoDao: TodoDAO){
        this.todoDao = todoDao
    }
}

val todoModelFactory = viewModelFactory {
    initializer {
        TodoViewModel(TodoApiServiceImpl(TodoNetwork.networkClient))
    }
}
