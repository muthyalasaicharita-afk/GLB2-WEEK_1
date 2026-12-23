class CountPrimes{
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }

        boolean[] isComposite = new boolean[n];
        for (int i = 2; (long) i * i < n; i++) {
            if (!isComposite[i]) {
                for (int multiple = i * i; multiple < n; multiple += i) {
                    isComposite[multiple] = true;
                }
            }
        }

        int count = 0;
        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) {
                count++;
            }
        }
        return count;
    }
}