class Solution {
    public double myPow(double x, int n) {
        
        // 2 ^ 8;

        // 2 ^ 2 -> 4    base:4  power: 2
        // 4 ^ 2 -> 16   base:16 power : 2 * 2 = 4
        // 16 ^ 16 -> 256  base:32 power: 8
        // 256

        // 2 ^ 10
        // 4, 5
        // 8, 4
        //64, 2
        //64



        if (n == 0) return 1;
        if (n == 1) return x;
        if (n == - 1) return 1/x ;
        long power = Math.abs((long) n);                        
        double res = 1.0; 
        double base = x; 

        while (power > 1){
            if (power % 2 != 0){
                power--;
                res *= base;
            }
            base *= base;
            power /= 2;
        }
        return (n > 0 ) ? res * base : 1/(res * base);
    }
}