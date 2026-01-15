package com.android.nav3guide.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.android.nav3guide.auth.LoginScreen
import com.android.nav3guide.auth.LoginViewModel
import com.android.nav3guide.auth.RegisterScreen
import com.android.nav3guide.auth.RegisterViewModel
import com.android.nav3guide.auth.SharedAuthViewModel
import com.android.nav3guide.navigation.Route
import com.android.nav3guide.viewmodel.TodoDetailsViewModel
import com.android.nav3guide.viewmodel.TodoListViewModel
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Composable
fun TodoNavigation(
    modifier: Modifier= Modifier
){
   //val authBackStack = rememberNavBackStack(Route.Auth) this is just for native Android,
    //for KMP it should be serializerModule
    val todoBackStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Route.Todo.TodoList::class, Route.Todo.TodoList.serializer())
                    subclass(Route.Todo.TodoDetail::class, Route.Todo.TodoDetail.serializer())
                }
            }
        },
        Route.Todo.TodoList
    )

    NavDisplay(backStack = todoBackStack,
        modifier=modifier,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator ()
        ),
        entryProvider = entryProvider {
            entry<Route.Todo.TodoList> {
                TodoListScreen(
                    viewModel = viewModel { TodoListViewModel() },
                    onTodoClick = {
                        todoBackStack.add(Route.Todo.TodoDetail(it))
                    }
                )
            }

            entry<Route.Todo.TodoDetail> {
                TodoDetailScreen(
                    todo = it.todo,
                    viewModel = viewModel { TodoDetailsViewModel(it.todo) },

                )
            }
        })
}