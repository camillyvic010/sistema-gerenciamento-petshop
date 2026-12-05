/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service.dto;

/**
 *
 * @author aconf
 */
public class ServicoDTO {
    private String id;
    private String tipo;
    private String precoBase;
    private String precoVariavel;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(String precoBase) {
        this.precoBase = precoBase;
    }

    public String getPrecoVariavel() {
        return precoVariavel;
    }

    public void setPrecoVariavel(String precoVariavel) {
        this.precoVariavel = precoVariavel;
    }
    
    
}
