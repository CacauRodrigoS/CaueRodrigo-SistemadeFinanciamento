package modelo;


public class Terreno extends Financiamento{
    protected String tipoZona;

    public Terreno(double valorImovelDesejado, int prazoFinanciamentoAnual, double taxaJurosAnual,
                   String tipoZona){
        super(valorImovelDesejado, prazoFinanciamentoAnual, taxaJurosAnual);
        this.tipoZona = tipoZona;
    }

    public double calcularPagamentoMensal(){
        return (this.valorImovel/(this.prazoFinanciamento*12))*(1+(this.taxaJurosAnual/12)) * 1.02;
    }

    public String getTipoZona(){
        return this.tipoZona;
    }

    public String toString(){
        return super.toString()+"O tipo de zona do terreno é: "+ this.getTipoZona() + "\n"+"\n";
    }

    public void salvarFinanciamento(){
        super.salvarFinanciamento();
    }

    public String lerFinanciamento(){
        return super.lerFinanciamento();
    }
}
