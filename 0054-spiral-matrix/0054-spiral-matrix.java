class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        if(matrix.length == 0 || matrix[0].length == 0){
            return new ArrayList<>();
        }
        List<Integer> Order = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length -1;
        int left = 0;
        int right = matrix[0].length-1;
        while(top<=bottom && left<=right){
            for(int col=left; col<=right; col++){
                Order.add(matrix[top][col]);
            }
            top++;
            for(int row=top; row<=bottom; row++){
                Order.add(matrix[row][right]);
            }
            right--;
            if(top<=bottom){
                for(int col=right; col>=left; col--){
                    Order.add(matrix[bottom][col]);
                }
                bottom--;
            }
            if(left<=right){
                for(int row=bottom; row>=top; row--){
                    Order.add(matrix[row][left]);
                }
                left++;
            }
        }
        return Order;
    }
}