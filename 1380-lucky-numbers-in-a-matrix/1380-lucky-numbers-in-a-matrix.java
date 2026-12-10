class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {

        List<Integer> result = new ArrayList<>();

        int rows = matrix.length;
        int col = matrix[0].length;

        for(int i=0; i<rows; i++){

            int mincol=0;


            for(int j=0; j<col; j++){

                if(matrix[i][j] < matrix[i][mincol]){

                    mincol = j;
                }
            }
        

        int lucky = matrix[i][mincol];
        Boolean isLucky = true;


        for(int k=0; k<matrix.length; k++){

            if(matrix[k][mincol] > lucky ){

                isLucky = false;
                break;
            }
        }
        if(isLucky){

            result.add(lucky);
        }
    }
        return result;
    }
}