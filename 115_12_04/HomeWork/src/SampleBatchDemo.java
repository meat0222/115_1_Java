// 類別：SampleBatchDemo（課後作業入口）
// 意義：示範新的樣本來源 SampleBatch 不改報表方法就能接上 SampleReport.print。
// 作用：先用報表印出各案例，再用 check 把實際讀到的數字和預期並排比對。
public class SampleBatchDemo {
    // main：程式進入點。
    public static void main(String[] args) {
        // 主案例：兩批 3、8 份，合計 11。漏算第一批會印 8，漏算第二批會印 3。
        SampleBatch mixed = new SampleBatch(3, 8);
        SampleReport.print("兩批樣本", mixed);
        // 邊界：兩批皆 0。
        SampleBatch none = new SampleBatch(0, 0);
        SampleReport.print("兩批皆空", none);
        // 一致性：同一物件再讀一次。
        SampleReport.print("兩批樣本再讀", mixed);

        // 原本的車與樣本盒：同一個報表方法，結果不變。
        Rover heavy = new HeavyRover(20, 0);
        new Mission(heavy).run(new int[] {1, 1, 2});
        SampleReport.print("重型探測車", heavy);
        SampleReport.print("樣本盒", new SampleTray(4));

        // 選做：匿名類別提供另一組固定樣本數，和具名的 SampleTray 一樣交給同一個報表。
        SampleSource fixed = new SampleSource() {
            @Override
            public int getSamples() {
                return 7;
            }
        };
        SampleReport.print("匿名固定來源", fixed);
        SampleReport.print("具名固定來源", new SampleTray(7));

        System.out.println("--- 比對 ---");
        check("兩批 3、8", mixed.getSamples(), 11);
        check("兩批皆 0", none.getSamples(), 0);
        check("同一物件重讀", mixed.getSamples(), 11);
        check("重型探測車不變", heavy.getSamples(), 6);
        check("匿名固定來源", fixed.getSamples(), 7);
    }

    // check：印出實際值與預期值；相同印「相符」，不同印「不符」。
    static void check(String label, int actual, int expected) {
        String mark = actual == expected ? "相符" : "不符";
        System.out.println(label + ": " + actual + " （預期 " + expected + "） " + mark);
    }
}
