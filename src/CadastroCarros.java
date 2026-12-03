import java.util.Scanner;

public class CadastroCarros {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Carro [] carros = new Carro[50];

        int quantidade;

        do{
           System.out.println("Quantos carros deseja cadastrar(1 a 50)? ");
           quantidade = entrada.nextInt();
           if (quantidade < 1 || quantidade > 50) {
               System.out.println("Preencha os campos corretamente");
           }
        } while (quantidade < 1 || quantidade > 50);

        entrada.nextLine();

        for (int i = 0; i < quantidade; i++) {

            System.out.println("\nCadastro do carro " + (i + 1));

            System.out.print("Modelo: ");
            String modelo = entrada.nextLine();

            System.out.print("Marca: ");
            String marca = entrada.nextLine();

            System.out.print("Ano: ");
            int ano = entrada.nextInt();

            System.out.print("Preço: ");
            double preco = entrada.nextDouble();

            entrada.nextLine();

            carros[i] = new Carro(modelo, marca, ano, preco);
        }

        System.out.println("\n===== RESUMO DOS CARROS =====");

        for (int i = 0; i < quantidade; i++) {

            System.out.println("\nCarro " + (i + 1));

            carros[i].exibirDados();

            System.out.println("-------------------------");
        }

        System.out.println("Total cadastrado: " + quantidade);

        entrada.close();
    }
}