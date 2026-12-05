/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.entidade;

/**
 *
 * @author aconf
 */
public class Servico extends EntidadeBase {
    private String tipo;
    private float valorBase;
    private boolean precoVariavel;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public float getValorBase() {
        return valorBase;
    }

    public void setValorBase(float valorBase) {
        this.valorBase = valorBase;
    }

    public boolean isPrecoVariavel() {
        return precoVariavel;
    }

    public void setPrecoVariavel(boolean precoVariavel) {
        this.precoVariavel = precoVariavel;
    }
    
    
}
