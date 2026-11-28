// 類別：CargoRoverTry（CargoRover 測試入口）
// 依投影片路線 A 規格逐行比對；另補負數、剛好滿載、裝貨後仍可探索等案例。
public class CargoRoverTry {
    public static void main(String[] args) {
        CargoRover c = new CargoRover(20, 0);
        check("裝 2", c.load(2) + "/" + c.getCargo(), "成功/2");
        check("再裝 2 超過剩餘貨位", c.load(2) + "/" + c.getCargo(), "已拒絕/2");
        check("裝 1 剛好滿載", c.load(1) + "/" + c.getCargo(), "成功/3");
        check("裝 0", c.load(0) + "/" + c.getCargo(), "已拒絕/3");
        check("原有三個 getter 不變", c.getEnergy() + "/" + c.getSamples() + "/" + c.getActionCount(), "20/0/0");

        CargoRover empty = new CargoRover(0, 0);
        check("能源耗盡後裝貨", empty.load(1) + "/" + empty.getCargo(), "任務已停止/0");
        CargoRover done = new CargoRover(20, 5);
        check("已達標後裝貨", done.load(1) + "/" + done.getCargo(), "任務已停止/0");

        // 自己補的案例
        CargoRover neg = new CargoRover(20, 0);
        check("負數", neg.load(-1) + "/" + neg.getCargo(), "已拒絕/0");
        check("一次裝滿 3", neg.load(3) + "/" + neg.getCargo(), "成功/3");
        check("滿載再裝 1", neg.load(1) + "/" + neg.getCargo(), "已拒絕/3");
        check("裝貨後仍可探索", neg.execute(1) + "/" + neg.getEnergy() + "/" + neg.getSamples()
                + "/" + neg.getActionCount() + "/" + neg.getCargo(), "成功/14/2/1/3");
    }

    static void check(String label, String actual, String expected) {
        String mark = actual.equals(expected) ? "相符" : "不符";
        System.out.println(label + ": " + actual + " （預期 " + expected + "） " + mark);
    }
}
