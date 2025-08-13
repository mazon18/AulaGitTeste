import javax.swing.*;
import java.util.Arrays;

public class Lista {
    public static void main(String[] args) {
        int[] listaDeNumerosInteiros = new int[5];

        for(int i = 0; i < listaDeNumerosInteiros.length; i++ ) {
            listaDeNumerosInteiros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero inteiro"));
        }
        boolean vazio = true;
        for(int i = 0; i < listaDeNumerosInteiros.length; i++ ) {
            if (listaDeNumerosInteiros[i] == 0) {

            } else {
                vazio = false;
                break;
            }
        }

        if (vazio){
            System.out.println("Vazio!");
        } else {
            System.out.println("Não está vazio!");
        }

        listaDeNumerosInteiros[listaDeNumerosInteiros.length -1] = 50;

        System.out.println(Arrays.toString(listaDeNumerosInteiros));
    }
}
