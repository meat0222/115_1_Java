// 類別：SampleReport（樣本報表）
// 意義：地面站的共用報表工具。
// 作用：用一個 static 方法印出任何樣本來源的樣本數，每次一行。
public class SampleReport {
    // print：印出一行「<label> 樣本數=<數量>」（TODO 4）。
    // 參數型態是介面 SampleSource：探測車、樣本盒或任何實作者都能傳入，數量由實際物件提供。
    // 只透過 source 讀一次樣本數，不改變來源的狀態。
    public static void print(String label, SampleSource source) {
        System.out.println(label + " 樣本數=" + source.getSamples());
    }
}
