class Solution {
    public boolean isValidSudoku(char[][] board) {
       
       for(int i=0;i<board.length;i++){
        HashSet<Character> set=new HashSet<>();
        for(int j=0;j<board[0].length;j++){
             if (board[i][j] == '.') continue;
            if(set.contains(board[i][j])){
                return false;
            }
            set.add(board[i][j]);
        }
       }
        
     for(int j = 0; j < 9; j++) {
    HashSet<Character> set1 = new HashSet<>();

    for(int i = 0; i < 9; i++) {
        char ch = board[i][j];

        if(ch == '.') continue;

        if(set1.contains(ch)) return false;

        set1.add(ch);
    }
}
        for (int r = 0; r < 9; r += 3) {
            for (int c = 0; c < 9; c += 3) {

                HashSet<Character> set2 = new HashSet<>();

                for (int i = r; i < r + 3; i++) {
                    for (int j = c; j < c + 3; j++) {

                        char ch = board[i][j];

                        if (ch == '.') continue;

                        if (set2.contains(ch)) {
                            return false;
                        }

                        set2.add(ch);
                    }
                }
            }
        }
       return true;
    }
}