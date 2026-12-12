class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        // 1. change direction 
        // 2. when to change directioo, define border, border is shrinking
        // 3.  r,c,dr,dc, row, cols，boolean 


        List<Integer> res = new ArrayList<>();
        int left = 0;
        int right = matrix[0].length - 1;
        int top = 0;
        int bottom = matrix.length - 1;
        while(left <= right && top <= bottom){
            
            //right
            for(int i = left; i <= right; i++ ){
                res.add(matrix[top][i]);
                // System.out.print(matrix[top][i]);
                
            }
            top++; 
            //down
            for(int i = top; i <= bottom; i++){
                res.add(matrix[i][right]);
                // System.out.print(matrix[i][right]);
            }
            right--;

            //left
            if (left <= right && top <= bottom){
                for(int i = right; i >= left; i-- ){
                                res.add(matrix[bottom][i]);
                                System.out.print(matrix[bottom][i]);
                            }
                            bottom--;
            }
            
            //up
            if (left <= right && top <= bottom){
                for(int i = bottom; i >= top; i--){
                    res.add(matrix[i][left]);
                }
                left++;
            }
            
        }
        return res;
    }
   

}