import br.com.desafio.models.Automovel;
import br.com.desafio.models.Estacionamento;
import java.util.Scanner;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        int escolha = 0;
        String menu = """
            ====ESTACIONAMENTO====\n     
                1 - Entrada
                2 - Saída
                3 - Listar carros
                4 - Mostrar vagas
                5 - Buscas carro
                6 - Sair
                
                Informe uma das opções:
                        
                        """;;
        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento(10);

        while(escolha != 6) {
            System.out.print(menu);
            escolha = scanner.nextInt();
            scanner.nextLine();
            if (escolha == 1) {
                System.out.println("Informe o modelo do carro: ");
                String modelo = scanner.nextLine();
                System.out.println("Informe a cor do carro: ");
                String cor = scanner.nextLine();
                System.out.println("Informe a placa do carro: ");
                String placa = scanner.nextLine();
                Automovel carro = new Automovel(modelo, cor, placa);
                estacionamento.entradaCarro(carro);

            }else if (escolha == 2){
                System.out.println("Informe a placa do carro");
                String placa = scanner.nextLine();
                estacionamento.saidaCarro(placa);
            }else if(escolha == 3){
                estacionamento.listarCarros();
            }else if(escolha == 4){
                estacionamento.mostrarVagas();
            }else if(escolha == 5){
                System.out.println("Informe a placa do carro: ");
                String placa = scanner.nextLine();
                estacionamento.buscarCarro(placa);
            }

              
        }

    }
}
