package com.example.calculadoradejurossimples.juros

import android.R
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.calculadoradejurossimples.calculos.calcularJuros
import com.example.calculadoradejurossimples.calculos.calcularMontante

class JurosScreenViewModel: ViewModel() {
    private val _capitalState = MutableLiveData<String>()
    val capital: LiveData<String> = _capitalState

    private val _taxaState = MutableLiveData<String>()
    val taxa: LiveData<String> = _taxaState

    private val _tempoState = MutableLiveData<String>()
    val tempo: LiveData<String> = _tempoState

    private val _jurosState = MutableLiveData<Double>()
    val juros: LiveData<Double> = _jurosState

    private val _montanteState = MutableLiveData<Double>()
    val montante: LiveData<Double> = _montanteState

    fun onCapitalChanged(novoCapital: String){
        _capitalState.value = novoCapital
    }

    fun onTaxaChanged(novaTaxa: String){
        _taxaState.value = novaTaxa
    }

    fun onTempoChanged(novoTempo: String){
        _tempoState.value = novoTempo
    }

    fun calcularJurosInvestimento(){
        _jurosState.value = calcularJuros(
            capital = _capitalState.value!!.toDouble(),
            taxa = _taxaState.value!!.toDouble(),
            tempo = _tempoState.value!!.toDouble()
        )
    }

    fun calcularMontanteInvestimento(){
        _montanteState.value = calcularMontante(
            capital = _capitalState.value!!.toDouble(),
            juros = _jurosState.value!!
        )
    }
}