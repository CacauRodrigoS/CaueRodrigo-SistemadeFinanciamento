package modelo;

import java.io.*;

public abstract class Financiamento implements Serializable {

    protected double valorImovel;
    protected int prazoFinanciamento;
    protected double taxaJurosAnual;

    public Financiamento(double valorImovelDesejado, int prazoFinanciamentoAnual, double taxaJurosAnual){
        this.valorImovel = valorImovelDesejado;
        this.prazoFinanciamento = prazoFinanciamentoAnual;
        this.taxaJurosAnual = taxaJurosAnual;
    }

    // Getter que retorna o valor do imóvel.

    public double getValorImovel(){
        return this.valorImovel;
    }

    public int getPrazoFinanciamento(){
        return this.prazoFinanciamento;
    }

    public double getTaxaJurosAnual (){
        return this.taxaJurosAnual;
    }

    public abstract double calcularPagamentoMensal();

    public double calcularTotalPagamento(){
        return this.calcularPagamentoMensal()*(this.prazoFinanciamento*12);
    }

    public String toString(){
        return "Dados do financiamento: "+"\n"+
                "O valor do imóvel é: R$"+String.format("%.2f",getValorImovel()) + "\n" +
                "O prazo do financiamento, em anos, é: "+this.getPrazoFinanciamento() + "\n" +
                "A taxa de juros anual é: "+this.getTaxaJurosAnual() +"%"+ "\n"+
                "O valor do pagamento mensal é: R$"+ String.format("%.2f",calcularPagamentoMensal())+"\n"+
                "O valor total do financiamento é: R$"+String.format("%.2f",this.calcularTotalPagamento())+"\n";
    }

    public void salvarFinanciamento(){
        try{
            FileWriter escritor = new FileWriter("Financiamentos.txt", true);
            escritor.write(toString());
            escritor.flush();
            escritor.close();
        } catch (FileNotFoundException e) {
            System.out.println("Erro! o arquivo não foi encontrado!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String lerFinanciamento(){
        StringBuilder textoDoArquivo = new StringBuilder();
        int caractereAtual;
        try {
            FileReader leitor = new FileReader("Financiamentos.txt" );
            while((caractereAtual = leitor.read())!=-1){
                textoDoArquivo.append((char)caractereAtual);
            }
            System.out.println (textoDoArquivo);
            leitor.close();
        } catch(FileNotFoundException e){
            System.out.println("Erro! Arquivo não foi encontrado!");
        } catch (IOException e){
            e.printStackTrace();
        }
        return textoDoArquivo.toString();
    }
}
