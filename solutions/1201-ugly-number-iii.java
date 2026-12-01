class Solution {
    long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    long count(long num, long a, long b, long c) {
        long sum = num / a 
        + num / b 
        + num / c 
        - num / lcm(a, b)
        - num / lcm(c, b)
        - num / lcm(a, c)
        + num / lcm(lcm(a, b), c);
                return sum;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = (long)n * Math.min(a, Math.min(b, c));
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (count(mid,a,b,c) >= n) {
                high = mid;
            } else {
                low = mid+1;
            }
        }
        return (int)low;
    }
}