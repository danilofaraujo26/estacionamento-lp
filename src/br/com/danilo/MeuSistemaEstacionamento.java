package br.com.danilo;

import java.util.ArrayList;
import java.util.List;

public class MeuSistemaEstacionamento implements SistemaEstacionamento {
    private List<Veiculo> veiculos = new ArrayList<>();

    @Override
    public void cadastrarVeiculo(Veiculo veiculo) throws VeiculoJaExisteException {
        if (veiculos.contains(veiculo)) {
            throw new VeiculoJaExisteException("Veículo já cadastrado com essa placa.");
        }
        veiculos.add(veiculo);
    }

    @Override
    public Veiculo buscarVeiculo(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca() != null && v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    @Override
    public List<Veiculo> listarVeiculos() {
        return veiculos;
    }

    @Override
    public boolean removerVeiculo(String placa) {
        Veiculo encontrado = buscarVeiculo(placa);
        if (encontrado != null) {
            return veiculos.remove(encontrado);
        }
        return false;
    }
}
