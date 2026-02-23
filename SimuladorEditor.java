import java.util.Stack;
import java.util.Scanner;

// 1. Classe que representa uma Operação (para guardar o que foi feito)
class Operacao {
    String comando; // INSERIR ou REMOVER
    String textoAfetado; // O texto que foi inserido ou removido

    public Operacao(String comando, String textoAfetado) {
        this.comando = comando;
        this.textoAfetado = textoAfetado;
    }
}

// 2. Classe Principal
public class SimuladorEditor {
    // Texto atual do editor
    private static String textoAtual = "";
    
    // Pilhas para gerenciar o histórico (Requisito: push, pop, peek, isEmpty)
    private static Stack<Operacao> pilhaDesfazer = new Stack<>();
    private static Stack<Operacao> pilhaRefazer = new Stack<>();

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String comandoFull = "";

        System.out.println("Editor Iniciado. Comandos: INSERIR <t>, REMOVER <n>, DESFAZER, REFAZER, IMPRIMIR, SAIR");

        while (!comandoFull.equalsIgnoreCase("SAIR")) {
            System.out.print("> ");
            comandoFull = leitor.nextLine();
            
            // Divide o comando pelo espaço (ex: "INSERIR Hello" vira ["INSERIR", "Hello"])
            String[] partes = comandoFull.split(" ", 2);
            String acao = partes[0].toUpperCase();

            switch (acao) {
                case "INSERIR":
                    String novoTexto = partes[1];
                    inserir(novoTexto, true);
                    break;

                case "REMOVER":
                    int n = Integer.parseInt(partes[1]);
                    remover(n, true);
                    break;

                case "DESFAZER":
                    desfazer();
                    break;

                case "REFAZER":
                    refazer();
                    break;

                case "IMPRIMIR":
                    System.out.println(">> " + textoAtual);
                    break;
            }
        }
        leitor.close();
    }

    // Método para Inserir Texto
    private static void inserir(String texto, boolean novaAcao) {
        textoAtual += texto;
        if (novaAcao) {
            pilhaDesfazer.push(new Operacao("INSERIR", texto));
            pilhaRefazer.clear(); // Nova ação limpa o refazer
        }
    }

    // Método para Remover Caracteres
    private static void remover(int n, boolean novaAcao) {
        if (n > textoAtual.length()) n = textoAtual.length();
        
        // Guarda o que será removido para poder desfazer depois
        String removido = textoAtual.substring(textoAtual.length() - n);
        textoAtual = textoAtual.substring(0, textoAtual.length() - n);
        
        if (novaAcao) {
            pilhaDesfazer.push(new Operacao("REMOVER", removido));
            pilhaRefazer.clear();
        }
    }

    // Lógica de Desfazer
    private static void desfazer() {
        if (pilhaDesfazer.isEmpty()) {
            System.out.println("Nada para desfazer.");
            return;
        }

        Operacao op = pilhaDesfazer.pop();
        pilhaRefazer.push(op);

        if (op.comando.equals("INSERIR")) {
            // Para desfazer uma inserção, removemos o texto inserido
            int tamanho = op.textoAfetado.length();
            textoAtual = textoAtual.substring(0, textoAtual.length() - tamanho);
        } else if (op.comando.equals("REMOVER")) {
            // Para desfazer uma remoção, adicionamos o texto de volta
            textoAtual += op.textoAfetado;
        }
    }

    // Lógica de Refazer
    private static void refazer() {
        if (pilhaRefazer.isEmpty()) {
            System.out.println("Nada para refazer.");
            return;
        }

        Operacao op = pilhaRefazer.pop();
        pilhaDesfazer.push(op);

        if (op.comando.equals("INSERIR")) {
            textoAtual += op.textoAfetado;
        } else if (op.comando.equals("REMOVER")) {
            int tamanho = op.textoAfetado.length();
            textoAtual = textoAtual.substring(0, textoAtual.length() - tamanho);
        }
    }
}