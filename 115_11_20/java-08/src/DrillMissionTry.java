// 類別：DrillMissionTry（第 8 週指令 4 檢查）
// 教材下載只附 starter/CompareMissions.java；本檔依投影片 D6 規格與答案表重建（14 行）。
// 兩台新車各交給一個新的 Mission，跑同一份腳本 {4, 1}，Mission 不判斷車種。
public class DrillMissionTry {
    public static void main(String[] args) {
        int[] script = {4, 1};

        Rover normal = new Rover(20, 0);
        Mission m1 = new Mission(normal);
        m1.run(script);
        check("一般車 第1步", m1.getStep(0).getResult(), "無效指令");
        check("一般車 第2步", m1.getStep(1).getResult(), "成功");
        check("一般車 最終狀態", state(normal), "14/2/1");
        check("一般車 結果", m1.getOutcome(), "任務未完成");
        check("一般車 步數", "" + m1.getStepCount(), "2");
        check("一般車 拒絕筆數", "" + m1.countRejected(), "1");

        HeavyRover h = new HeavyRover(20, 0);
        Rover heavy = h;                         // 交給 Mission 的是 Rover 型態參考
        Mission m2 = new Mission(heavy);
        m2.run(script);
        check("重型車 第1步（鑽探）", m2.getStep(0).getResult(), "成功");
        check("重型車 第1步能源", "" + m2.getStep(0).getEnergy(), "12");
        check("重型車 第2步", m2.getStep(1).getResult(), "成功");
        check("重型車 最終狀態", state(heavy), "6/6/2");
        check("重型車 鑽探次數", "" + h.getDrillCount(), "1");
        check("重型車 結果", m2.getOutcome(), "任務成功");
        check("重型車 步數", "" + m2.getStepCount(), "2");
        check("重型車 指令次數只計0..3", java.util.Arrays.toString(m2.countCommands()), "[0, 1, 0, 0]");
    }

    static String state(Rover r) {
        return r.getEnergy() + "/" + r.getSamples() + "/" + r.getActionCount();
    }

    static void check(String label, String actual, String expected) {
        String mark = actual.equals(expected) ? "相符" : "不符";
        System.out.println(label + ": " + actual + " （預期 " + expected + "） " + mark);
    }
}
