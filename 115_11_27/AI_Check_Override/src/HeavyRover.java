// 教師設計的模擬AI回覆，刻意有錯，不是真實服務輸出。
// 宣稱：「加同名private explore，execute就會自動使用它。」
// 依講義E先預測，再獨立編譯，使用HeavyRoverTry檢查需求。
// [fix] 最小修正：只換掉探索方法（見下），drill 與其他部分保留模擬原稿。
public class HeavyRover extends Rover {
    public static final int DRILL_COST = 8;
    public static final int DRILL_YIELD = 3;
    private int drillCount;

    public HeavyRover(int energy, int samples) {
        super(energy, samples);
        drillCount = 0;
    }

    public int getDrillCount() { return drillCount; }

    // [fix] 刪除子類別的 private explore()：private 方法不能被覆寫，Rover.execute 永遠呼叫 Rover 自己的 explore。
    // 改成覆寫父類別的產量方法；只回傳產量，不扣能源、不加樣本、不計次。
    @Override
    protected int exploreYield() {
        return 3;
    }

    // 其餘部分保留模擬原稿，供後續最小修正比較。
    public String drill() {
        if (isStopped()) { return "任務已停止"; }
        if (!spendEnergy(DRILL_COST)) { return "能源不足"; }
        addSamples(DRILL_YIELD);
        countAction();
        drillCount++;
        return "成功";
    }
}
