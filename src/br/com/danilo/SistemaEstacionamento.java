package br.com.danilo;

import java.util.List;

public interface SistemaEstacionamento {
    void cadastrarVeiculo(Veiculo veiculo) throws VeiculoJaExisteException;
    Veiculo buscarVeiculo(String placa);
    List<Veiculo> listarVeiculos();
    boolean removerVeiculo(String placa);
}
