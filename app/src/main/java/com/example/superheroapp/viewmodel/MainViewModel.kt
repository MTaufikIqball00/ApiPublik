package com.example.superheroapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.superheroapp.model.Superhero
import com.example.superheroapp.repository.SuperheroRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import com.example.superheroapp.util.Result
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: SuperheroRepository
) : ViewModel() {

    private val _superhero = MutableLiveData<Result<Superhero>>()
    val superhero: LiveData<Result<Superhero>> get() = _superhero

    fun fetchSuperhero(id: String) {
        viewModelScope.launch {
            _superhero.postValue(Result.Loading)
            val result = repository.getSuperhero(id)
            _superhero.postValue(result)
        }
    }
}