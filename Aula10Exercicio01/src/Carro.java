// Nome: Mateus Augusto de Mello Orlandi
// RA: 1252211623445
public class Carro {

    String marca;
    String modelo;
    int ano;
    double velocidadeAtual;

    void acelerar(double valor) {
        velocidadeAtual = velocidadeAtual + valor;
    }

    void frear(double valor) {
        velocidadeAtual = velocidadeAtual - valor;
        if (velocidadeAtual < 0) {
            velocidadeAtual = 0;
        }
    }

    void exibirDados() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Ano: " + ano + " | Velocidade: " + velocidadeAtual + " km/h");
    }



    public static void main(String[] args) {

        Carro meuCarro = new Carro();

        meuCarro.marca = "Fiat";
        meuCarro.modelo = "Uno";
        meuCarro.ano = 2019;

        meuCarro.acelerar(40);
        meuCarro.acelerar(20);

        meuCarro.exibirDados();

        meuCarro.frear(25);

        meuCarro.exibirDados();
    }
}
