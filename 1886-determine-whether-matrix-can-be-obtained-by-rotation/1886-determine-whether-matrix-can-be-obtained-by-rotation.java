class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {

        int n = mat.length;

        

        for(int r=0; r<4; r++){

            boolean match = true;

            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){

                    if(mat[i][j] != target[i][j]){

                        match = false;
                        break;
                    }
                }
            }

            if(match){
                return true;
            }

            int[][] rotate = new int[n][n];

            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){

                    rotate[j][n-1-i] = mat[i][j];
                }
            }

            mat = rotate;
        }

        
        return false;
        
    }
}