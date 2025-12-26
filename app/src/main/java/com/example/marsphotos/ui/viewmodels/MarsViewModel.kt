package com.example.marsphotos.ui.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.marsphotos.MarsPhotoApplication
import com.example.marsphotos.data.MarsPhotosRepository
import com.example.marsphotos.ui.screens.UiState
import kotlinx.coroutines.launch
import java.io.IOException

class MarsViewModel(private val repository: MarsPhotosRepository) : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var marsUiState: UiState by mutableStateOf(UiState.Loading)
        private set
    val myData = MutableLiveData<Int>(0)
    val changeData: LiveData<Int> = myData

    fun updateData(name: Int){
        myData.postValue(name + 1)
        myData.value = name + 1
    }

    /**
     * Call getMarsPhotos() on init so we can display status immediately.
     */
    init {
        getMarsPhotos()
    }

    /**
     * Gets Mars photos information from the Mars API Retrofit service and updates the
     * [com.example.marsphotos.network.MarsPhoto] [List] [MutableList].
     */
    fun getMarsPhotos() {
        viewModelScope.launch {
            marsUiState = try {
                val listResult = repository.getMarsPhotos()
               // val totalImagesCount = repository.getMarsPhotos()
                 UiState.Success(listResult)
                // UiState.Success("These are number of mars images ${totalImagesCount.size}")
            }catch (e: IOException){
                UiState.Error
            }
        }
    }

    companion object{
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application =
                    (this[ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY] as MarsPhotoApplication)
                val marsPhotosRepository = application.container.marsPhotoRepo
                MarsViewModel(marsPhotosRepository)
            }
        }
    }
}