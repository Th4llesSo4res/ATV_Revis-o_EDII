import java.util.Scanner;

public class LabirintoMinotauro {

    public static void main(String[] args) {
        
        char[][] labirinto = {
            {'#', '#', '#', '#', '#'},
            {'#', 'E', '.', '.', '#'},
            {'#', '#', '#', '.', '#'},
            {'#', '.', '.', 'S', '#'},
            {'#', '#', '#', '#', '#'}
        };

        
        int linhaInicio = -1, colunaInicio = -1;
        for (int i = 0; i < labirinto.length; i++) {
            for (int j = 0; j < labirinto[i].length; j++) {
                if (labirinto[i][j] == 'E') {
                    linhaInicio = i;
                    colunaInicio = j;
                }
            }
        }

        
        if (resolver(labirinto, linhaInicio, colunaInicio)) {
            imprimirLabirinto(labirinto);
        } else {
            System.out.println("Labirinto sem saída.");
        }
    }

    
    public static boolean resolver(char[][] mapa, int l, int c) {
        
        if (l < 0 || l >= mapa.length || c < 0 || c >= mapa[0].length) {
            return false;
        }

        
        if (mapa[l][c] == 'S') {
            return true;
        }

        
        if (mapa[l][c] != '.' && mapa[l][c] != 'E') {
            return false;
        }

        
        char original = mapa[l][c];
        if (mapa[l][c] == '.') {
            mapa[l][c] = '*';
        }

        
        if (resolver(mapa, l - 1, c) || // Cima
            resolver(mapa, l + 1, c) || // Baixo
            resolver(mapa, l, c - 1) || // Esquerda
            resolver(mapa, l, c + 1)) { // Direita
            return true;
        }

       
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