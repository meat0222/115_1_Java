// 類別：SurveyRoverTry（SurveyRover 測試入口）
// 一律用 Rover 參考接收，任務交給 Mission；不用 if 判斷車種。
public class SurveyRoverTry {
    public static void main(String[] args) {
        Rover a = new SurveyRover(20, 0);
        Mission ma = new Mission(a);
        ma.run(new int[]{1, 1, 2});
        check("20/0 {1,1,2}", state(a) + "/" + ma.getOutcome() + "/" + ma.getStepCount() + "步", "6/3/3/任務未完成/3步");

        Rover b = new SurveyRover(6, 4);
        Mission mb = new Mission(b);
        mb.run(new int[]{1, 3});
        check("6/4 {1,3}", state(b) + "/" + mb.getOutcome() + "/" + mb.getStepCount() + "步", "0/5/1/任務成功/1步");

        Rover c = new SurveyRover(5, 0);
        check("5/0 execute(1)", c.execute(1) + "/" + state(c), "能源不足/5/0/0");

        Rover d = new SurveyRover(20, 5);
        check("20/5 execute(1)", d.execute(1) + "/" + state(d), "任務已停止/20/5/0");

        // 本人反例：抓「產量方法從未被呼叫」（父類別 explore 仍寫死 2）或「覆寫沒生效」。
        // 20/0 連續探索三次：正確應只得 3 份、尚未達標；若產量仍是 2，第三次就會變成 6 份任務成功。
        Rover e = new SurveyRover(20, 0);
        Mission me = new Mission(e);
        me.run(new int[]{1, 1, 1});
        check("反例 20/0 {1,1,1}", state(e) + "/" + me.getOutcome(), "2/3/3/任務未完成");

        // 與一般車比較：同一份腳本 {1,1,2}
        Rover n = new Rover(20, 0);
        Mission mn = new Mission(n);
        mn.run(new int[]{1, 1, 2});
        check("比較 一般車 20/0 {1,1,2}", state(n) + "/" + mn.getOutcome() + "/" + mn.getStepCount() + "步", "6/5/3/任務成功/3步");
    }

    static String state(Rover r) {
        return r.getEnergy() + "/" + r.getSamples() + "/" + r.getActionCount();
    }

    static void check(String label, String actual, String expected) {
        String mark = actual.equals(expected) ? "相符" : "不符";
        System.out.println(label + ": " + actual + " （預期 " + expected + "） " + mark);
    }
}
