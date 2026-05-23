package com.example.demo.controller;

import java.time.LocalDate;

public class FaturamentoEstatistica {

    // Data referente ao faturamento
    private LocalDate data;

    // Valor total faturado na data
    private double total;

    // Construtor da classe com data e total
    public FaturamentoEstatistica(LocalDate data, double total) {
        this.data = data;
        this.total = total;
    }

    // Retorna a data como string
    public String getData() {
        return data.toString();
    }

    // Retorna o valor bruto do total faturado
    public double getTotal() {
        return total;
    }

    // Retorna o valor total formatado com duas casas decimais e símbolo de euro
    public String getTotalFormatado() {
        return String.format("%.2f €", total);
    }
}
