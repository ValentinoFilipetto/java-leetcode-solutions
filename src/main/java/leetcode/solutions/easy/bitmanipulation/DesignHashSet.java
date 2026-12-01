package leetcode.solutions.easy.bitmanipulation;

/**
 * Pattern: Bit Mask
 * Time complexity: O(1)
 * Space complexity: O(k)
 * Intuition: since the specs say that values will be in the range [1, 1000000], we can keep an array with a slot for each value. 
 * Using a boolean[] would take about 1 byte per value (about 1 MB in total on the JVM). Packing 32 values into each 32-bit int
 * needs only 1000001 / 32 + 1 = 31251 ints (about 125 KB), which is roughly 8 times less memory.
 */

public class DesignHashSet {
    private final int[] set;

    public DesignHashSet() {
        set = new int[1_000_001 / 32 + 1];    
    }

    public void add(int key) {
        set[key / 32] |= getMask(key);
    }

    public void remove(int key) {
        if (contains(key)) {
            set[key / 32] ^= getMask(key);
        }
    }

    /**
     * Example:
     * set[2] = ...00110010     → key 70 was never added, bit 6 is 0
     * mask   = ...01000000     → getMask(70)
     * set[2] & mask:
     *   00110010
     * & 01000000
     * ----------
     *   00000000  →  result = 0  → key 70 does not exist
     */
    public boolean contains(int key) {
        return (set[key / 32] & getMask(key)) != 0;
    }

    /**
     * Example:
     * key = 70
     * key / 32 = 2           → int at index 2. That int is the block 64..95
     * key % 32 = 6           → bit 6 within that int, 64 + 6 = 70
     * getMask(70) = 1 << 6   → 01000000
     * set[2] = ...01000000   → bit 6 is ON, meaning key 70 exists
     */
    private int getMask(int key) {
        return 1 << (key % 32);
    }
}