package com.ramiro.lottery;

public interface CustomerLottery { // Interface "sorteoClientes"
    void enrollData(String name, String phone); // Metodo "inscribirDatos() (nombre y telefono)"
    void announceResult(int winningNumber); //Metodo "comunicarResultado()"
}
