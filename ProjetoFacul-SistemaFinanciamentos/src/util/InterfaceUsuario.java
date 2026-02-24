package util;

import java.util.Scanner;

public class InterfaceUsuario{
    Scanner scanner = new Scanner(System.in);

    public double solicitarValorImovel() {
        double valorImovel;
        while(true) {
            try {
                System.out.print("Por favor, digite o valor do imóvel: ");
                valorImovel = scanner.nextDouble();
                if (valorImovel <= 0 || valorImovel>1000000){
                    System.out.println("O imóvel não pode ser negativo e nem maior que um milhão!");
                    continue;
                }
                return valorImovel;
            } catch (Exception e) {
                System.out.println("Erro! Por favor, digite um valor válido!");
                scanner.nextLine();
            }

        }
    }

    public int solicitarPrazoFinanciamento(){
        int prazoFinanciamento = 0;
        while(true) {
            try {
                System.out.print("Por favor, digite o prazo do financiamento do imóvel: ");
                prazoFinanciamento = scanner.nextInt();
                if(prazoFinanciamento<=0 || prazoFinanciamento>35){
                    System.out.println("O prazo não pode ser menor do que 0 ou maior do que 35 anos!");
                    continue;
                }
                return prazoFinanciamento;
            } catch (Exception e) {
                System.out.println("Erro! Por favor, digite um valor válido!");
                scanner.nextLine();
            }
        }

    }

    public double solicitarTaxaJuros(){
        double TaxaJuros = 0;
        while(true) {
            try {
                System.out.print("Por favor, digite a taxa de juros anual do imóvel: ");
                TaxaJuros = scanner.nextDouble();
                if(TaxaJuros<=0||TaxaJuros>15){
                    System.out.println("A taxa de juros não pode ser negativa e nem maior que 15!");
                    continue;
                }
                return TaxaJuros;
            } catch (Exception e) {
                System.out.println("Erro! por favor, digite um valor válido!");
                scanner.nextLine();
            }
        }
    }

    public String solicitarTipoZona(){
        int tipoZona;
        while(true) {
            try {
                System.out.println("Digite o tipo da zona (1-Comercial ou 2-Residencial): ");
                tipoZona = scanner.nextInt();
                if (tipoZona==1){
                    return "Comercial";
                } else if (tipoZona==2) {
                    return "Residencial";
                } else{
                    System.out.println("Valor inválido! Por favor, digite novamente!");
                    continue;
                }
            } catch (Exception e) {
                System.out.println("Erro! Por favor, digite um valor válido!");
                scanner.nextLine();
            }
        }
    }

    public int solicitarTipoImovel(){
        int tipoImovel = 0;
        while(true) {
            try {
                System.out.println("Qual o tipo do imóvel? (1 para Casa, 2 para Terreno e 3 para" +
                        " apartamento)");
                tipoImovel = scanner.nextInt();
                if (tipoImovel>3||tipoImovel<0){
                    System.out.println("Escolha uma opção válida!");
                    continue;
                }
                return tipoImovel;
            } catch (Exception e) {
                System.out.println("Erro! Por favor, digite um valor válido!");
                scanner.nextLine();
            }
        }
    }

    public double solicitarTamanhoTerreno(){
        double tamanhoTerreno;
        while(true){
            try{
                System.out.println("Qual o tamanho do terreno?");
                tamanhoTerreno = scanner.nextDouble();
                if (tamanhoTerreno<=0||tamanhoTerreno>100){
                    System.out.println("Valor inválido! Por favor, digite novamente!");
                    continue;
                }
                return tamanhoTerreno;
            } catch(Exception e){
                System.out.println("Erro! Por favor, tente novamente!");
                scanner.nextLine();
            }
        }
    }

    public double solicitarAreaConstruida(double tamanhoTerreno){
        double areaConstruida;
        while(true){
            try {
                System.out.println("Qual o tamanho da área construída?");
                areaConstruida = scanner.nextDouble();
                if (areaConstruida<=0||areaConstruida>tamanhoTerreno){
                    System.out.println("Valor inválido! Por favor, digite novamente!");
                    continue;
                }
                return areaConstruida;
            } catch (Exception e){
                System.out.println("Erro! Por favor, tente novamente!");
                scanner.nextLine();
            }
        }
    }

    public int solicitarNumeroVagasGaragem(){
        int numeroVagasGaragem;
        while(true){
            try {
                System.out.println("Qual o número de vagas na garagem?");
                numeroVagasGaragem = scanner.nextInt();
                if (numeroVagasGaragem<=0||numeroVagasGaragem>5){
                    System.out.println("Valor inválido! Por favor, digite novamente!");
                    continue;
                }
                return numeroVagasGaragem;
            } catch (Exception e){
                System.out.println("Erro! Por favor, tente novamente!");
                scanner.nextLine();
            }
        }
    }

    public int solicitarNumeroAndar(){
        int numeroAndar;
        while(true){
            try {
                System.out.println("Qual o número do andar?");
                numeroAndar = scanner.nextInt();
                if (numeroAndar<=0||numeroAndar>10){
                    System.out.println("Valor inválido! Por favor, digite novamente!");
                    continue;
                }
                return numeroAndar;
            } catch (Exception e){
                System.out.println("Erro! Por favor, tente novamente!");
                scanner.nextLine();
            }
        }
    }
}
