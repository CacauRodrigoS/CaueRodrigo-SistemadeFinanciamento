package main;
import modelo.Apartamento;
import modelo.Casa;
import modelo.Financiamento;
import modelo.Terreno;
import util.InterfaceUsuario;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        InterfaceUsuario interfaceusuario = new InterfaceUsuario();
        List<Financiamento> listaDeFinanciamentos = new ArrayList<>();
        ObjectOutputStream outputStream = null;
        ObjectInputStream inputStream = null;
        double valorImovel = interfaceusuario.solicitarValorImovel();
        int prazoFinanciamento = interfaceusuario.solicitarPrazoFinanciamento();
        double taxaJuros = interfaceusuario.solicitarTaxaJuros();
        int tipoImovel = interfaceusuario.solicitarTipoImovel();

        if (tipoImovel == 1) {
            double tamanhoTerreno = interfaceusuario.solicitarTamanhoTerreno();
            double areaConstruida = interfaceusuario.solicitarAreaConstruida(tamanhoTerreno);
            Casa casa = new Casa(valorImovel, prazoFinanciamento, taxaJuros, areaConstruida, tamanhoTerreno);
            listaDeFinanciamentos.add(casa);
            casa.salvarFinanciamento();
            casa.lerFinanciamento();
        } else if (tipoImovel == 2) {
            String tipoZona;
            tipoZona = interfaceusuario.solicitarTipoZona();
            Terreno terreno = new Terreno(valorImovel, prazoFinanciamento, taxaJuros, tipoZona);
            listaDeFinanciamentos.add(terreno);
            terreno.salvarFinanciamento();
            terreno.lerFinanciamento();
        } else if (tipoImovel == 3) {
            int numeroVagasGaragem = interfaceusuario.solicitarNumeroVagasGaragem();
            int numeroAndar = interfaceusuario.solicitarNumeroAndar();
            Apartamento apartamento = new Apartamento(valorImovel, prazoFinanciamento, taxaJuros, numeroVagasGaragem, numeroAndar);
            listaDeFinanciamentos.add(apartamento);
            apartamento.salvarFinanciamento();
            apartamento.lerFinanciamento();
        }

        try {
            outputStream = new ObjectOutputStream(new FileOutputStream("ListadeFinanciamentos.test"));
            outputStream.writeObject(listaDeFinanciamentos);
            outputStream.flush();
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            inputStream = new ObjectInputStream(new FileInputStream("ListadeFinanciamentos.test"));
            ArrayList<Financiamento> listaReferencia = (ArrayList<Financiamento>)inputStream.readObject();
            for (Financiamento financiamentoReferencia : listaReferencia){
                System.out.println(financiamentoReferencia.toString());
                System.out.println("\n");
            }
            inputStream.close();
        } catch (RuntimeException e) {
            System.out.println("Erro!");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não foi encontrado!");
        } catch (ClassNotFoundException e) {
            System.out.println("Classe não foi encontrada!");
        } catch (IOException e) {
            System.out.println("Erro!A leitura/escrita falhou!");
        }
    }
}