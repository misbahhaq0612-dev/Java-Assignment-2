public class Row_operationa {
    public static void main(String[] args) {
        double[][] A = {{1,0,5},{9,6,4},{2,8,2}};
                        
            for(int j=0;j<3;j++){
            A[1][j] = A[1][j] - 9*A[0][j];
        }
            for(int j=0;j<3;j++){
            A[2][j] = A[2][j] - 2*A[0][j];
        }
            for(int j=0;j<3;j++){
            A[1][j] = A[1][j]/6;
        }
            for(int j=0;j<3;j++){
            A[2][j] = A[2][j] - 8*A[1][j];
        }
                         
            for(int j=0;j<3;j++){
            A[2][j] = 3.0/140.*A[2][j];
        }
            for(int j=0;j<3;j++){
            A[1][j] = A[1][j] + (41.0/6.0)*A[2][j];
        }
            for(int j=0;j<3;j++){
            A[0][j] = A[0][j] - 5*A[2][j];
        }
                        
            for( int i=0;i<A.length;i++){
                for(int j=0;j<A[i].length;j++){
            System.out.printf("%.2f ", A[i][j]);
        }
            System.out.println();
        }
    }}

