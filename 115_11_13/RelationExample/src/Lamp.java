// 類別：Lamp（燈具）
// 依第六週投影片 C1–C3 重建。以欄位保存一顆電池 → 關聯 Lamp "0..*" --> "1" Battery。
// 契約：建構時傳入非 null 電池（多重性 1 靠這個契約維持）。
public class Lamp {
    private Battery battery;

    public Lamp(Battery battery) {
        this.battery = battery;
    }

    public boolean turnOn(int amount) {
        return battery.use(amount);
    }
}
