package com.example.hotel.DTOS;

import java.math.BigDecimal;
import com.example.hotel.util.RolMetodoPago;

public class PagoReservaExistenteRequest {
    private Integer idReserva;
    private BigDecimal total;
    private RolMetodoPago metodoPago;
    private String ultimoscuatrodigitos;
    private String fechaVencimiento;

    public Integer getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Integer idReserva) {
        this.idReserva = idReserva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public RolMetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(RolMetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getUltimoscuatrodigitos() {
        return ultimoscuatrodigitos;
    }

    public void setUltimoscuatrodigitos(String ultimoscuatrodigitos) {
        this.ultimoscuatrodigitos = ultimoscuatrodigitos;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
}