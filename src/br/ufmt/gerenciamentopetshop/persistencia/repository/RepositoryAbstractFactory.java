/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository;

import br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql.AgendamentoRepositoryImplPg;
import br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql.ClienteRepositoryImplPg;
import br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql.FuncionarioRepositoryImplPg;
import br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql.PetRepositoryImplPg;
import br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql.ServicoRepositoryImplPg;

/**
 *
 * @author aconf
 */
public class RepositoryAbstractFactory {
    
    public static ClienteRepository criarClienteRepository() {
        return new ClienteRepositoryImplPg();
    }
    
    public static FuncionarioRepository criarFuncionarioRepository() {
        return new FuncionarioRepositoryImplPg();
    }
    
    public static PetRepository criarPetRepository() {
        return new PetRepositoryImplPg();
    }
    
    public static ServicoRepository criarServicoRepository() {
        return new ServicoRepositoryImplPg();
    }
    
    public static AgendamentoRepository criarAgendamentoRepository() {
        return new AgendamentoRepositoryImplPg();
    }
    
}
