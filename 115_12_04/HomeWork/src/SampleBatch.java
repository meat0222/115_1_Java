// 類別：SampleBatch（兩批樣本，課後作業）
// 意義：地面站收到的兩批樣本；不是探測車，也不是樣本盒，和它們沒有繼承關係。
// 作用：實作既有的 SampleSource 介面，讓兩批合計能交給同一個 SampleReport.print 顯示。
// 使用約定：每批是 0 至 100 的整數；建構後不再改變，所以每次讀取都得到同一個數字。
public class SampleBatch implements SampleSource {
    // firstCount：第一批的樣本數。
    private final int firstCount;
    // secondCount：第二批的樣本數。
    private final int secondCount;

    // 建構子：一次收齊兩批數量。
    public SampleBatch(int firstCount, int secondCount) {
        this.firstCount = firstCount;
        this.secondCount = secondCount;
    }

    // getSamples：實作 SampleSource，回傳兩批合計；只讀欄位、不改狀態。
    @Override
    public int getSamples() {
        return firstCount + secondCount;
    }
}
