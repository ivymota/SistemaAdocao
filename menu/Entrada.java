package menu;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/*concentra o Scanner num só lugar, para os menus não repetirem esse código. */

/*Essa classe é de apoio, ela lê o que o usuário deu de entrada, todos os seus métodos tem o objetivo de
 pedir um dado e só devolver quando ele for válido*/
public class Entrada {

    /*static porque é uma única cópia e final porque ninguem substitui o scanner por outro por engano*/
    private static final Scanner scanner = new Scanner(System.in);

    //Com o construtor privado, ninguém fora da classe pode instanciar essa classe
    private Entrada() {}

    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim(); //esse método lê e retorna o que o usuário digitou
    }

    public static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    /*esse método tranforma um número em formato de String para inteiro, 
    se o usuário digitar algum texto inválido, esse método trata com a exceção*/

    public static double lerDecimal(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(",", ".")); //troca a vírgula por ponto antes de converter
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor válido.");
            }
        }
    }

    // espera o formato aaaa-MM-dd, o padrão do LocalDate
    public static LocalDate lerData(String mensagem) {
        while (true) {
            try {
                return LocalDate.parse(lerTexto(mensagem + " (aaaa-mm-dd): "));
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida.");
            }
        }

     //esse método espera uma data nesse formato aaaa-mm-dd, se não for nesse formato é lançada a exceção
    }
}

