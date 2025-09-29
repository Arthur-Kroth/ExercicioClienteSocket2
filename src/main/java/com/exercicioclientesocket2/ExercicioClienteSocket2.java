package com.exercicioclientesocket2;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.JOptionPane;

public class ExercicioClienteSocket2 {
    public static void main(String args[]) {
        try {
            // Entrada do endereço e da porta
            String endereco = JOptionPane.showInputDialog("Digite o endereço do servidor (ex: localhost):");
            int porta = Integer.parseInt(JOptionPane.showInputDialog("Digite a porta do servidor:"));

            Socket servidor = new Socket(endereco, porta);
            PrintWriter out = new PrintWriter(servidor.getOutputStream(), true);

            String mensagem = "";
            while (!mensagem.equalsIgnoreCase("fim")) {
                mensagem = JOptionPane.showInputDialog("Digite a mensagem (ou 'fim' para sair):");
                out.println(mensagem);
            }

            servidor.close();

        } catch (IOException io) {
            System.err.println("Problemas de IO");
        }
    }
}