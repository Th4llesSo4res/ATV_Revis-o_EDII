import java.util.Stack;
import java.util.Scanner;


class Operacao {
    String comando; 
    String textoAfetado;

    public Operacao(String comando, String textoAfetado) {
        this.comando = comando;
        this.textoAfetado = textoAfetado;
    }
}


public class SimuladorEditor {
   
    private static String textoAtual = "";
    
   
    private static Stack<Operacao> pilhaDesfazer = new Stack<>();
    private static Stack<Operacao> pilhaRefazer = new Stack<>();

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String comandoFull = "";

        System.out.println("Editor Iniciado. Comandos: INSERIR <t>, REMOVER <n>, DESFAZER, REFAZER, IMPRIMIR, SAIR");

        while (!comandoFull.equalsIgnoreCase("SAIR")) {
            System.out.print("> ");
            comandoFull = leitor.nextLine();
            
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

    
    private static void inserir(String texto, boolean novaAcao) {
        textoAtual += texto;
        if (novaAcao) {
            pilhaDesfazer.push(new Operacao("INSERIR", texto));
            pilhaRefazer.clear();
        }
    }

    
    private static void remover(int n, boolean novaAcao) {
        if (n > textoAtual.length()) n = textoAtual.length();
        
       
        String removido = textoAtual.substring(textoAtual.length() - n);
        textoAtual = textoAtual.substring(0, textoAtual.length() - n);
        
        if (novaAcao) {
            pilhaDesfazer.push(new Operacao("REMOVER", removido));
            pilhaRefazer.clear();
        }
    }

   
    private static void desfazer() {
        if (pilhaDesfazer.isEmpty()) {
            System.out.println("Nada para desfazer.");
            return;
        }

        Operacao op = pilhaDesfazer.pop();
        pilhaRefazer.push(op);

        if (op.comando.equals("INSERIR")) {
           
            int tamanho = op.textoAfetado.length();
            textoAtual = textoAtual.substring(0, textoAtual.length() - tamanho);
        } else if (op.comando.equals("REMOVER")) {
            
            textoAtual += op.textoAfetado;
        }
    }

    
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