import javax.swing.*;
import javax.swing.JOptionPane;
import java.util.Arrays;

public class Pilha {
        public static void main(String[] args) {
            int capacidade = 5;
            int[] pilha = new int[capacidade];
            int topo = -1;
            int opcao;

            do {
                String menu = """
                    --- MENU PILHA ---
                    1 - Adicionar (push)
                    2 - Remover (pop)
                    3 - Mostrar pilha
                    0 - Sair
                    """;

                String input = JOptionPane.showInputDialog(menu);
                if (input == null) break;
                opcao = Integer.parseInt(input);

                if (opcao == 1) {
                    if (topo < capacidade - 1) {
                        String valorStr = JOptionPane.showInputDialog("Digite o valor para empilhar:");
                        if (valorStr != null) {
                            int valor = Integer.parseInt(valorStr);
                            pilha[++topo] = valor;
                            JOptionPane.showMessageDialog(null, "Valor adicionado.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Erro: Pilha cheia!");
                    }
                }
                else if (opcao == 2) {
                    if (topo >= 0) {
                        JOptionPane.showMessageDialog(null, "Valor removido: " + pilha[topo--]);
                    } else {
                        JOptionPane.showMessageDialog(null, "Erro: Pilha vazia!");
                    }
                }
                else if (opcao == 3) {
                    if (topo >= 0) {
                        StringBuilder sb = new StringBuilder("Pilha: ");
                        for (int i = 0; i <= topo; i++) {
                            sb.append(pilha[i]).append(" ");
                        }
                        JOptionPane.showMessageDialog(null, sb.toString());
                    } else {
                        JOptionPane.showMessageDialog(null, "Pilha vazia!");
                    }
                } else if (opcao == 4) {
                    JOptionPane.showMessageDialog(null, Arrays.toString(pilha));
                }
            } while (opcao != 0);

            JOptionPane.showMessageDialog(null, "Programa encerrado.");
        }
    }

