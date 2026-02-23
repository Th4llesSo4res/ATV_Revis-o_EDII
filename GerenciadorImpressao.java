import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

// 1. Classe que representa o Trabalho de Impressão (Requisito 1 da tarefa)
class Trabalho {
    int idAluno;
    String nomeArquivo;
    int numeroPaginas;

    public Trabalho(int idAluno, String nomeArquivo, int numeroPaginas) {
        this.idAluno = idAluno;
        this.nomeArquivo = nomeArquivo;
        this.numeroPaginas = numeroPaginas;
    }

    // Método para formatar a exibição dos dados do objeto
    @Override
    public String toString() {
        return "[ID Aluno: " + idAluno + " | Arquivo: " + nomeArquivo + " | Páginas: " + numeroPaginas + "]";
    }
}

// 2. Classe Principal que contém a Fila e o Menu (Requisitos 2 e 3)
public class GerenciadorImpressao {

    public static void main(String[] args) {
        // Criando a fila para simular a fila de impressão
        Queue<Trabalho> fila = new LinkedList<>();
        Scanner leitor = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n-----------------------------");
            System.out.println("   SISTEMA DE IMPRESSÃO TSI");
            System.out.println("-----------------------------");
            System.out.println("1. Adicionar Trabalho (Enqueue)");
            System.out.println("2. Imprimir Próximo (Dequeue)");
            System.out.println("3. Exibir Fila Completa");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = leitor.nextInt();
            leitor.nextLine(); // Limpeza de buffer

            switch (opcao) {
                case 1:
                    // Adicionar trabalho
                    System.out.print("Digite o ID do Aluno: ");
                    int id = leitor.nextInt();
                    leitor.nextLine(); // Limpa buffer
                    
                    System.out.print("Nome do Arquivo: ");
                    String nome = leitor.nextLine();
                    
                    System.out.print("Quantidade de Páginas: ");
                    int pgs = leitor.nextInt();

                    Trabalho novo = new Trabalho(id, nome, pgs);
                    fila.add(novo); // Operação Enqueue
                    System.out.println("=> Trabalho enviado para a fila!");
                    break;

                case 2:
                    // Imprimir próximo (Verificar fila vazia - Requisito 2)
                    if (fila.isEmpty()) {
                        System.out.println("ERRO: A fila está vazia!");
                    } else {
                        // poll() remove e retorna o primeiro da fila (Dequeue)
                        Trabalho proximo = fila.poll();
                        System.out.println("IMPRIMINDO: " + proximo);
                    }
                    break;

                case 3:
                    // Exibir fila (Requisito 2)
                    if (fila.isEmpty()) {
                        System.out.println("Fila está vazia no momento.");
                    } else {
                        System.out.println("TRABALHOS AGUARDANDO:");
                        for (Trabalho t : fila) {
                            System.out.println("- " + t);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        leitor.close();
    }
}