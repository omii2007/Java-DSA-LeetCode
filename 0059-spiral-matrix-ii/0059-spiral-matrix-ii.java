class Solution {
    public int[][] generateMatrix(int n) {

        int[][] result = new int[n][n];

        int top = 0;
        int bottom = n-1;

        int left=0;
        int right = n-1;

        int num=1;

        // top=0; bottom=2; left=0; right=2;

        while(left<=right && top <= bottom){
            
            for(int i=left; i<=right; i++){

                result[top][i] = num++; // 1 2 3
            }
            top++;

        // top=1; bottom=2; left=0; right=2;

            for(int i=top; i<=bottom; i++){

                result[i][right] = num++; // 4 5
            }
            right--;

        // top=1; bottom=2; left=0; right=1;

            if(left<=right){

                for(int i=right; i>=left; i--){

                    result[bottom][i]=num++;
                }
            }
            bottom--;

            // top=1; bottom=1; left=0; right=1;

            if(top<=bottom){

                for(int i=bottom; i>=top; i--){

                    result[i][left]=num++;
                }
            }
            left++;
            
        }



        return result;
    }
}