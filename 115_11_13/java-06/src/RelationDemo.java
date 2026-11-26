// 類別：RelationDemo（共享電池示範）
// 依第六週投影片 C1 的程式碼重建。A、B 兩支燈共用同一顆電池，C 有自己的電池。
public class RelationDemo {
    public static void main(String[] args) {
        Battery shared = new Battery(8);
        Lamp a = new Lamp(shared);
        Lamp b = new Lamp(shared);
        Lamp c = new Lamp(new Battery(8));
        System.out.println("燈具 A=" + a.turnOn(6));
        System.out.println("燈具 B=" + b.turnOn(6));
        System.out.println("燈具 C=" + c.turnOn(6));
        System.out.println("共用電池能源=" + shared.getEnergy());
        Charger charger = new Charger();
        System.out.println("充電=" + charger.refill(shared));
        System.out.println("燈具 B 再開啟=" + b.turnOn(6));
        System.out.println("共用電池能源=" + shared.getEnergy());
    }
}
