// 類別：SampleCaseDemo（樣本盒驗收）
// 依第六週投影片 E3 的「正確」輸出重建：容量 3，存 2、再存 2、再存 1、卸載、空盒卸載。
public class SampleCaseDemo {
    public static void main(String[] args) {
        SampleCase box = new SampleCase(3);
        System.out.println("第一次=" + box.store(2) + ", 存量=" + box.getCount());
        System.out.println("超量存放=" + box.store(2) + ", 存量=" + box.getCount());
        System.out.println("剛好裝滿=" + box.store(1) + ", 存量=" + box.getCount());
        System.out.println("卸載=" + box.unload());
        System.out.println("空盒卸載=" + box.unload());
    }
}
