package br.fiap.util;
import br.fiap.carga.Carga;
import br.fiap.cliente.Cliente;
import br.fiap.viagem.Viagem;

import static javax.swing.JOptionPane.*; //para importar janela grafica
import static java.lang.Integer.parseInt;

public class Util {
    private Viagem viagem = new Viagem();
    public void menu(){
        int opcao;
        do {
            String aux = "Reserva de Cargas\n";
            aux += "[1] Reserva\n";
            aux += "[2] Pesquisar reserva\n";
            aux += "[3] Visualizar reserva\n";
            aux += "[4] Capacidade reservada\n";
            aux += "[5] Cancelar reserva\n";
            aux += "[6] Finalizar\n";
            opcao = parseInt(showInputDialog(aux));
            if (opcao < 1 || opcao > 6){
                showMessageDialog(null, "Opção Inválida");
            }
            else{
                switch (opcao){
                    case 1 -> reservar();
                    case 4 -> capacidadeReservada();
                }
            }
        } while(opcao != 6);

    }
    private void capacidadeReservada(){
        showMessageDialog(null, "Cpacidade atual: " + viagem.capacidadeReservada());
    }
    private void reservar(){
        int cnpj;
        String destino, nomecliente;

        cnpj = parseInt(showInputDialog("CNPJ"));
        destino = showInputDialog("Destino da carga: ");
        nomecliente = showInputDialog("Nome do cliente: ");
        Cliente cliente = new Cliente(cnpj, nomecliente);
        Carga carga = new Carga(destino, cliente);
        if (viagem.reservar(carga)) {
            showMessageDialog(null, "Carga reservada com sucesso");
        }
        else{
            showMessageDialog(null, "Entre em contato com a  administração");
        }
    }
}
