// 類別：SurveyRover（精細採樣車，第 8 週課後遷移：路線 A）
// 規格：探索耗 6、只得 1 份；其他規則（掃描、充電、停止、指令分派）全部沿用 Rover。
// 只覆寫 exploreYield()，不重複父類別狀態、不重寫 execute。
public class SurveyRover extends Rover {
    public SurveyRover(int energy, int samples) {
        super(energy, samples);
    }

    @Override
    protected int exploreYield() {
        return 1;
    }
}
