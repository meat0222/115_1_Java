// 類別：SampleCase（樣本盒）
// 依第六週投影片 E1 需求句重建（教材下載未附 examples/SampleCase.java）：
// 容量在建構時決定並修正到 1..8，新盒為空。只接受正數且放得下的整批樣本；
// 拒絕不改存量，呼叫端要知道成敗。能查容量、存量與剩餘空間；
// 一次卸空並回傳份數，空盒卸空回傳 0。外部不能任意改寫存量。
public class SampleCase {
    private int capacity;
    private int count;

    // 建構子：容量小於 1 修正為 1，大於 8 修正為 8；新盒存量 0。
    public SampleCase(int capacity) {
        if (capacity < 1) { capacity = 1; }
        if (capacity > 8) { capacity = 8; }
        this.capacity = capacity;
        count = 0;
    }

    public int getCapacity() { return capacity; }
    public int getCount() { return count; }
    // 剩餘空間由 capacity − count 算出，不另存欄位，避免不同步。
    public int getFreeSpace() { return capacity - count; }

    // store：整批存入。非正數或放不下就回傳 false，存量不變。
    public boolean store(int amount) {
        if (amount <= 0 || amount > getFreeSpace()) { return false; }
        count += amount;
        return true;
    }

    // unload：一次卸空，回傳卸下的份數；空盒回傳 0。
    public int unload() {
        int removed = count;
        count = 0;
        return removed;
    }
}
