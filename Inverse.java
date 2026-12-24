public class Inverse {
    public static void main(String[] args) {
        int a[][] = {{4, 7}, {2, 6}};
        double b = (a[0][0] * a[1][1]) -
                     (a[0][1] * a[1][0]);
        if(b == 0) {
            System.out.println("Inverse does not exist");
        }
        else {
            double inv[][] = new double[2][2];

            inv[0][0] = a[1][1] / b;
            inv[0][1] = -a[0][1] / b;
            inv[1][0] = -a[1][0] / b;
            inv[1][1] = a[0][0] / b;

            for(int i=0; i<2; i++) {
                for(int j=0; j<2; j++) {
                    System.out.print(inv[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}

