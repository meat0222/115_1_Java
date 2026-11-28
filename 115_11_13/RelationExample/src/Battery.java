// 類別：Battery（一般電池範例）
// 依第六週投影片 B1、C1 的類別圖與規則重建（教材下載未附 examples/）。
// use：amount 大於能源就回傳 false、不扣；charge：+5 封頂 20，已滿回傳 false。
// 注意：這是一般電池，沒有「能源 0 任務結束」的規則，不能代替 Rover。
public class Battery {
    private int energy;

    public Battery(int energy) {
        this.energy = energy;
    }

    public int getEnergy() {
        return energy;
    }

    public boolean use(int amount) {
        if (amount > energy) { return false; }
        energy -= amount;
        return true;
    }

    public boolean charge() {
        if (energy == 20) { return false; }
        energy += 5;
        if (energy > 20) { energy = 20; }
        return true;
    }
}
