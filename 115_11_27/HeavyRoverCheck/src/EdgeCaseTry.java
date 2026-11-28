// D5 邊界案例與本人反例（experiments；與 src 一起編譯：javac -d out src/*.java experiments/EdgeCaseTry.java）
// 每個案例都是新車、新任務；用 Rover 參考交給 Mission，不判斷車種。
public class EdgeCaseTry {
    public static void main(String[] args) {
        run("一般車 6/2 {1,3}", new Rover(6, 2), new int[]{1, 3});
        run("重型車 6/2 {1,3}", new HeavyRover(6, 2), new int[]{1, 3});
        run("一般車 5/0 {1}", new Rover(5, 0), new int[]{1});
        run("重型車 5/0 {1}", new HeavyRover(5, 0), new int[]{1});
        // 本人反例：能抓到「覆寫的產量方法裡多計一次行動」。
        // 重型車 20/0 只探索一次，actionCount 應為 1、samples 為 3、且還沒達標。
        run("反例 重型車 20/0 {1}", new HeavyRover(20, 0), new int[]{1});
    }

    static void run(String label, Rover rover, int[] script) {
        Mission m = new Mission(rover);
        m.run(script);
        System.out.println(label + " -> 第1步=" + m.getStep(0).getResult()
                + ", " + rover.getEnergy() + "/" + rover.getSamples() + "/" + rover.getActionCount()
                + ", " + m.getOutcome() + ", 已讀" + m.getStepCount() + "步");
    }
}
