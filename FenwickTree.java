public class FenwickTree {
    private int[] tree;

    public FenwickTree(int size) {
        this.tree = new int[size + 1];
    }

    public void build(int[] arr) {
        this.tree = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            this.tree[i + 1] = arr[i];
        }
        for (int i = 1; i < this.tree.length; i++) {
            int parent = i + (i & -i);
            if (parent < this.tree.length) {
                this.tree[parent] += this.tree[i];
            }
        }
    }

    public void update(int index, int delta) {
        index++; 
        while (index < tree.length) {
            tree[index] += delta;
            index += index & -index;
        }
    }

    public int prefixSum(int index) {
        index++;
        int sum = 0;
        while (index > 0) {
            sum += tree[index];
            index -= index & -index;
        }
        return sum;
    }

    public int rangeSum(int left, int right) {
        if (left > right) {
            throw new IllegalArgumentException("Left index cannot be greater than right index");
        }
        return prefixSum(right) - prefixSum(left - 1);
    }

    public int get(int index) {
        return rangeSum(index, index);
    }

    public void set(int index, int value) {
        int current = get(index);
        update(index, value - current);
    }

    public void scale(int factor) {
        for (int i = 1; i < tree.length; i++) {
            tree[i] *= factor;
        }
    }

    public int findLowerBound(int value) {
        int idx = 0;
        int bitMask = 1;
        while (bitMask <= tree.length) bitMask <<= 1;
        bitMask >>= 1;

        for (; bitMask > 0; bitMask >>= 1) {
            int tIdx = idx + bitMask;
            if (tIdx < tree.length && value > tree[tIdx]) {
                idx = tIdx;
                value -= tree[idx];
            }
        }
        return idx; 
    }

    public int size() {
        return tree.length - 1;
    }

    public void visualize() {
        System.out.println("Index | Value | TreeVal | Range Covered");
        System.out.println("---------------------------------------");
        for (int i = 1; i < tree.length; i++) {
            int val = get(i - 1);
            int rangeLen = i & -i;
            int rangeStart = i - rangeLen; 
            System.out.printf("%5d | %5d | %7d | [%d, %d]%n", i - 1, val, tree[i], rangeStart, i - 1);
        }
    }
}
