// 教師設計的模擬 AI 錯誤回覆，並非真實對話，也不是參考答案。
// 與完成的 Rover、HeavyRoverTry 放在獨立 ai-check 內編譯，不能和正式版混編。
// [fix] 最小修正：
//   1. 刪掉重複宣告的 energy、samples（原本一個物件裡有兩份狀態）
//   2. 刪掉建構子裡 this.energy = energy; this.samples = samples;
//   3. drill 改用 Rover 的 protected 方法 spendEnergy、addSamples、countAction
//   4. drill 最前面補上停止檢查
public class HeavyRover extends Rover {
    private int drillCount;

    public HeavyRover(int energy, int samples) {
        super(energy, samples);
        drillCount = 0;
    }

    public int getDrillCount() { return drillCount; }

    public String drill() {
        if (isStopped()) { return "任務已停止"; }
        if (!spendEnergy(8)) { return "能源不足"; }
        addSamples(3);
        countAction();
        drillCount++;
        return "成功";
    }
}
