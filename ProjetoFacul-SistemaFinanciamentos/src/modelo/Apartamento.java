package modelo;

public class Apartamento extends Financiamento{
    protected int numeroVagasGaragem;
    protected int numeroAndar;

    public Apartamento(double valorImovelDesejado, int prazoFinanciamentoAnual,
                       double taxaJurosAnual, int numeroVagasGaragem, int numeroAndar){
        super(valorImovelDesejado, prazoFinanciamentoAnual, taxaJurosAnual);
        this.numeroVagasGaragem= numeroVagasGaragem;
        this.numeroAndar=numeroAndar;
    }

    public double calcularPagamentoMensal() {
        double taxaJurosMensal = taxaJurosAnual/12;
        int meses = prazoFinanciamento*12;
        return (valorImovel*Math.pow(1+taxaJurosMensal, meses)/Math.pow(1+taxaJurosMensal, meses)-1);
    }

    public int getNumeroVagasGaragem(){
        return this.numeroVagasGaragem;
    }

    public int getNumeroAndar(){
        return this.numeroAndar;
    }

    public String toString(){
        return super.toString()+ "O número do andar é: "+this.getNumeroAndar() + "\n" +
                "O número de vagas na garagem é: "+this.getNumeroVagasGaragem()+"\n"+"\n";
    }

    public void salvarFinanciamento(){
        super.salvarFinanciamento();
    }

    public String lerFinanciamento(){
        return super.lerFinanciamento();
    }
}
