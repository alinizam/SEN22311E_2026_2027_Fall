package Week10Lab;

public class CoinCounting {

    public static int coinCounting(int [][] board){
        int n = board.length;
        int m = board[0].length;
        int UNREACHABLE = -1;
        int[][] coinCountHistory = new int[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(board[i][j] == -1){
                    coinCountHistory[i][j] = UNREACHABLE;
                    continue;
                }
                int up = (i > 0 ) ? coinCountHistory[i-1][j] : UNREACHABLE;
                int left = (j > 0 )  ? coinCountHistory[i][j-1] : UNREACHABLE;
                int best = (i == 0 && j == 0) ? 0 : Math.max(up, left);

                coinCountHistory[i][j] = best == UNREACHABLE ? UNREACHABLE
                        : best + board[i][j];
            }
        }
        for(int j = 0; j < n; j++){
            for(int i = 0; i < m; i++){
                System.out.print(coinCountHistory[j][i] + "    ");
            }
            System.out.println();
        }
        return coinCountHistory[n-1][m-1];
    }

    public static void main(String[] args) {

        int[][] board = {
                {0,-1,0,1,0,0},
                {1,0,0,-1,1,0},
                {0,1,0,-1,1,0},
                {0,0,0,1,0,1},
                {-1,-1,-1,0,1,0}
        };
        System.out.println("Our count value == "+ coinCounting(board));
    }

}
