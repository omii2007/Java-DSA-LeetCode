class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {


        int[][] result = new int[rows*cols][2];

        int[] dr = {0,1,0,-1};
        int[] dc = {1,0,-1,0};

        int r = rStart;
        int c = cStart;

        int direction = 0;
        int steps = 1;
        int index = 0;

        result[index++] = new int[]{r,c};

        while(index < rows * cols){

            for(int d=0; d<4; d++){

                for(int i=0; i<steps; i++){

                    r += dr[direction];
                    c += dc[direction];

                    if(r>=0 && r<rows && c>=0 && c<cols){

                        result[index++] = new int[]{r,c};

                    }
                }

                direction = (direction + 1)%4;

                if(direction % 2 == 0){

                    steps++;
                }

                if(index == rows*cols){

                    break;
                }
            }

        }

        return result;

        
    }
}