import java.util.Scanner;

public class LabirintoMinotauro {

    public static void main(String[] args) {
        // Labirinto do exemplo (Matriz 5x5)
        char[][] labirinto = {
            {'#', '#', '#', '#', '#'},
            {'#', 'E', '.', '.', '#'},
            {'#', '#', '#', '.', '#'},
            {'#', '.', '.', 'S', '#'},
            {'#', '#', '#', '#', '#'}
        };

        // Encontrar as coordenadas de Entrada (E)
        int linhaInicio = -1, colunaInicio = -1;
        for (int i = 0; i < labirinto.length; i++) {
            for (int j = 0; j < labirinto[i].length; j++) {
                if (labirinto[i][j] == 'E') {
                    linhaInicio = i;
                    colunaInicio = j;
                }
            }
        }

        // Chamar a função recursiva
        if (resolver(labirinto, linhaInicio, colunaInicio)) {
            imprimirLabirinto(labirinto);
        } else {
            System.out.println("Labirinto sem saída.");
        }
    }

    // Função recursiva para explorar o labirinto
    public static boolean resolver(char[][] mapa, int l, int c) {
        // 1. Verificar limites da matriz
        if (l < 0 || l >= mapa.length || c < 0 || c >= mapa[0].length) {
            return false;
        }

        // 2. Se for a Saída, encontramos o caminho!
        if (mapa[l][c] == 'S') {
            return true;
        }

        // 3. Verificar se a célula é válida para pisar (caminho '.' ou entrada 'E')
        // Se for parede '#' ou já visitado '*', retornamos falso
        if (mapa[l][c] != '.' && mapa[l][c] != 'E') {
            return false;
        }

        // 4. Marcar como visitado (exceto se for a entrada para não sumir com o 'E')
        char original = mapa[l][c];
        if (mapa[l][c] == '.') {
            mapa[l][c] = '*';
        }

        // 5. Explorar as 4 direções (Cima, Baixo, Esquerda, Direita)
        // Se qualquer uma delas encontrar a saída, retornamos true
        if (resolver(mapa, l - 1, c) || // Cima
            resolver(mapa, l + 1, c) || // Baixo
            resolver(mapa, l, c - 1) || // Esquerda
            resolver(mapa, l, c + 1)) { // Direita
            return true;
        }

        // 6. Backtracking: Se chegou aqui, não há saída por este caminho.
        // Desmarcamos a célula (volta a ser '.') para tentar outros caminhos
        if (original == '.') {
            mapa[l][c] = '.';
        }
        
        return false;
    }

    // Função auxiliar para imprimir a matriz no console
    public static void imprimirLabirinto(char[][] mapa) {
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                System.out.print(mapa[i][j] + " ");
            }
            System.out.println();
        }
    }
}