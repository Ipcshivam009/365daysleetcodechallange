class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = (long) n * Math.min(a, Math.min(b, c));

        while (low < high) {

            long mid = low + (high - low) / 2;

            long ab = lcm(a, b, high + 1);
            long bc = lcm(b, c, high + 1);
            long ac = lcm(a, c, high + 1);

            long abc = lcm(ab, c, high + 1);

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return (int) low;
    }
    long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    long lcm(long a, long b, long cap) {
        if (a >= cap || b >= cap) return cap;

        long g = gcd(a, b);

        if (a / g > cap / b) return cap;

        return Math.min(cap, (a / g) * b);
    }
}