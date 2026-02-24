package modelo;

import util.AumentoMaiorDoQueJurosException;

public class Casa extends Financiamento{
    protected double areaConstruida;
    protected double tamanhoTerreno;

    public Casa(double valorImovelDesejado, int prazoFinanciamentoAnual, double taxaJurosAnual,
    double areaConstruida, double tamanhoTerreno){
        super(valorImovelDesejado, prazoFinanciamentoAnual, taxaJurosAnual);
        this.areaConstruida = areaConstruida;
        this.tamanhoTerreno = tamanhoTerreno;
    }

    private void verificarAumentoMaiorQueMetadeDoJuros(double valorJuros, double valorAcrescimos) throws AumentoMaiorDoQueJurosException {
        if (valorAcrescimos>valorJuros/2){
            throw new AumentoMaiorDoQueJurosException("O valor de acréscimo não pode ser maior que a metade dos juros!");
        }
    }

    public double calcularPagamentoMensal() {
        double valorAcrescimo = 80;
        double valorJuros = 100;
        try{
            if(valorAcrescimo>(valorJuros/2)) {
                verificarAumentoMaiorQueMetadeDoJuros(valorJuros, valorAcrescimo);
            }
        } catch (AumentoMaiorDoQueJurosException e){
            valorAcrescimo=valorJuros;
        }

        return (this.valorImovel/(this.prazoFinanciamento*12))*(1+(this.taxaJurosAnual/12)) + valorAcrescimo;
    }

    public double getAreaConstruida(){
        return this.areaConstruida;
    }

    public double getTamanhoTerreno(){
        return this.tamanhoTerreno;
    }

    public String toString(){
        return super.toString()+
                "O tamanho do terreno é: "+ this.getTamanhoTerreno()+"m" + "\n" +
                "O tamanho da área construída é: "+ this.getAreaConstruida()+"m"+"\n"+"\n";
    }

    public void salvarFinanciamento(){
        super.salvarFinanciamento();
    }

    public String lerFinanciamento(){
        return super.lerFinanciamento();
    }
}
