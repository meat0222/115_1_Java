// 類別：CargoRover（貨運探測車，第 7 週課後獨立遷移：路線 A）
// 意義：一種探測車（is-a Rover），另外能裝載貨物；貨物不是科學樣本。
// 規格：貨位容量固定 3，初始 0。load(amount)：
//   已停止 → 「任務已停止」；amount <= 0 或超過剩餘貨位 → 「已拒絕」；其餘 cargo 增加，回「成功」。
//   裝貨不耗能源、不加樣本、不加 actionCount；不覆寫 Rover 任何方法。
public class CargoRover extends Rover {
    // CAPACITY：貨位容量。
    public static final int CAPACITY = 3;
    // cargo：目前裝載的貨物數（能源、樣本、行動次數仍由 Rover 保存）。
    private int cargo;

    public CargoRover(int energy, int samples) {
        super(energy, samples);   // 先建 Rover 那部分
        cargo = 0;
    }

    public int getCargo() { return cargo; }

    public String load(int amount) {
        if (isStopped()) { return "任務已停止"; }
        // 用 amount > CAPACITY - cargo，避免先相加再判斷
        if (amount <= 0 || amount > CAPACITY - cargo) { return "已拒絕"; }
        cargo += amount;
        return "成功";
    }
}
