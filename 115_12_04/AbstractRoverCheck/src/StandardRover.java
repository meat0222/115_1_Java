// 類別：StandardRover（一般探測車）
// 意義：一種具體的探測車（extends Rover），探索一次得 2 份樣本。
// 作用：Rover 改成抽象類別後，用來建立「一般車」的物件；建構資料仍交給父類別 Rover 保存。
public class StandardRover extends Rover {
    // 建構子：能源與樣本交給父類別 Rover 保存。
    public StandardRover(int energy, int samples) {
        super(energy, samples);
    }

    // exploreYield：覆寫 Rover 的抽象產量方法（TODO 1），一般車探索一次得 2 份。
    // 簽名與 HeavyRover 相同：protected、int、無參數；@Override 讓編譯器檢查有沒有寫錯名字。
    @Override
    protected int exploreYield() {
        return 2;
    }
}
