class Solution {
    public double ans(double x, long n) {
        if (n == 0) return 1.0;
        if (n == 1) return x;
        double half = ans(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        }
        return half * half * x;
    }

    public double myPow(double x, int n) {
        if (x == 1.0) return 1.0;
        if (x == -1.0) return (n % 2 == 0) ? 1.0 : -1.0;
        long N = n;
        double res = ans(x, Math.abs(N));
        return (N < 0) ? (1.0 / res) : res;
    }
}