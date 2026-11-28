// 類別：Charger（充電器）
// 依第六週投影片 C2 重建。只在參數中使用電池，沒有欄位 → 相依 Charger ..> Battery。
public class Charger {
    public boolean refill(Battery battery) {
        return battery.charge();
    }
}
