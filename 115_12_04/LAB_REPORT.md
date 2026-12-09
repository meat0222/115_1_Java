# 第九週學生實作：抽象類別與介面

姓名：陳家柔　學號：A110223043　實際上課日期：12/04　實際 JDK：java 1.8.0_302、javac 1.8.0_302（Temurin）

先預測再執行。本週程式由 Claude Code 在本機終端機編譯執行（見 AI_USAGE.md）；編譯診斷為 JDK 8 實測，字句與投影片（JDK 22）相同。IntelliJ IDEA 示範：本機未安裝，待補。

## 第一部分｜範例（AbstractInterfaceExample）

### 範例一 ParcelDemo

預測：一般包裹 60 + 3×10 = 90，快遞 60 + 3×25 = 135。兩件一樣重、運費不同，差在 ratePerKg()。books 宣告型態 Parcel、實際 NormalParcel；fee() 寫在 Parcel，ratePerKg() 執行實際物件的版本。

```
書籍 3公斤 運費=90元
藥品 3公斤 運費=135元
```

### 範例二 ScaleDemo

預測：行李箱 4+6+3 = 13；貓 5；`咪咪：喵～`；item 與 cat 指同一隻貓，讀到 5。weigh 參數型態是 Weighable，裡面只能叫 getWeight()，不能叫 pack、meow。

```
行李箱 重量=13公斤
貓 重量=5公斤
咪咪：喵～
同一隻貓用 Weighable 變數讀取：5公斤
```

### 範例三 FixtureDemo

預測兩行都是 `測試資料重量=2`；兩個 getWeight() 分別在 FixedWeight 裡和 `new Weighable() { ... }` 裡；兩者都實作 Weighable，所以都能交給 show(Weighable)。實際相同。out 資料夾出現 `FixtureDemo$FixedWeight.class` 與 `FixtureDemo$1.class`（匿名類別的編號名）。

### 範例編譯實驗（副本，一次一個）

| 改一處 | 預測 | 實際第一個診斷 |
|---|---|---|
| 取消註解 `new Parcel("未分類", 1)` | 抽象類別不能 new | `Parcel is abstract; cannot be instantiated` |
| 刪掉 ExpressParcel 的 ratePerKg() | 沒交代費率，編譯不過 | `ExpressParcel is not abstract and does not override abstract method ratePerKg() in Parcel` |
| 取消註解 `item.meow()` | Weighable 沒有 meow | `cannot find symbol ... location: variable item of type Weighable` |
| 取消註解 `weigh("包裹", new NormalParcel(...))` | Parcel 有 getWeight 但沒宣告 implements | `incompatible types: NormalParcel cannot be converted to Weighable` |
| 拿掉 Suitcase.getWeight() 的 public | 介面方法自動 public | `attempting to assign weaker access privileges; was public` |

## A｜第八週基準

1. `Rover rover = new HeavyRover(20, 0); rover.execute(1);` 宣告型態 Rover、實際物件 HeavyRover；execute 在 Rover，進入 private explore()，產量由實際物件的 HeavyRover.exploreYield() 決定，得 3 份。
2. 跑 {1,1,2}：一般車兩次探索只有 4 份，會讀到第 3 個指令（掃描）湊滿 5；重型車兩次探索已有 6 份，成功停止，掃描被略過。
3. 起始碼（未改）編譯執行：

```
=== 一般探測車 ===
步數=3, 成功=3, 拒絕=0, 略過=0
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
=== 重型探測車 ===
步數=2, 成功=2, 拒絕=0, 略過=1
最終能源=8, 樣本數=6, 行動次數=2 -> 任務成功
```

起始 HeavyRoverTry 15 行全相符；SampleReportDemo 只印 `尚未完成`。

## B｜抽象 Rover（TODO 1–2）

### B1 TODO 1：StandardRover

```java
@Override
protected int exploreYield() {
    return 2;
}
```

重新編譯、執行 CompareMissions：與 A 相同。此時 Rover 仍有預設 2，結果一樣還不能證明覆寫有被用到。

### B2 TODO 2：Rover 改抽象

`public class Rover` → `public abstract class Rover`；`protected int exploreYield() { return 2; }` → `protected abstract int exploreYield();`。欄位、建構子、execute、explore 都保留。

順序驗證（在 starter 副本先做 TODO 2、不做 TODO 1）：

```
StandardRover.java:4: error: StandardRover is not abstract and does not override abstract method exploreYield() in Rover
```

### B3 回歸檢查

| 檢查 | 預期 | 實際 |
|---|---|---|
| CompareMissions 一般車 | 6/5/3 任務成功，讀 3 步 | 相同 |
| CompareMissions 重型車 | 8/6/2 任務成功，讀 2 步、略過=1 | 相同 |
| MissionLog | 一般車同樣九行 | 相同 |
| HeavyRoverTry | 15 行相符 | 15 行相符 |

追蹤 `new StandardRover(20, 0).execute(1)`：Rover.execute → case 1 → Rover.explore 扣 6（20→14）→ addSamples(exploreYield()) 問實際物件 → StandardRover 回 2 → countAction → 回「成功」。換 HeavyRover 只有回 3 那一步不同。

### B4 編譯實驗（兩個都做，在副本）

| 實驗 | 預測 | 實際第一個診斷 |
|---|---|---|
| 一：CompareMissions 的 `new StandardRover(20, 0)` → `new Rover(20, 0)` | 抽象類別不能建立物件 | `CompareMissions.java:11: error: Rover is abstract; cannot be instantiated` |
| 二：刪除 StandardRover 的 exploreYield 覆寫 | 具體子類別沒交代產量 | `StandardRover.java:4: error: StandardRover is not abstract and does not override abstract method exploreYield() in Rover` |

原因：抽象類別是「不完整的類別」，只能建立已補齊抽象方法的具體子類別。

Mission 為何仍可把欄位宣告為 Rover？抽象類別可以當宣告型態；放進去的實際物件一定是 StandardRover 或 HeavyRover，`rover.execute(...)` 編譯時看 Rover 有 execute，執行時依實際物件選版本。Mission 一行都沒改。

正式 src 保持可編譯。

## C｜共用報表（TODO 3–4）

### C1 介面草案

| 草案問題 | 判斷 |
|---|---|
| 報表應從來源讀到什麼？需要參數嗎？ | 只讀目前樣本數，不需要參數 |
| 回傳型態與簽名 | `int getSamples()` |
| 哪兩種類別提供？讀取會改變什麼？ | Rover（探測車）與 SampleTray（樣本盒）；讀取不改任何狀態 |

為什麼不讓 SampleTray extends Rover：樣本盒沒有能源、不會探索、不會停止，「樣本盒是一種探測車」不成立；它只是「能提供樣本數」。

### C2 TODO 3

- 3a SampleSource：`int getSamples();`，契約：回傳非負數、讀取不改狀態。
- 3b Rover：`public abstract class Rover implements SampleSource`，在既有 `public int getSamples()` 上加 @Override，不用寫新方法。
- 3c SampleTray：`implements SampleSource`，`@Override public int getSamples() { return samples; }`（回欄位，不回常數）。

順序驗證（在 starter 副本先做 3b、介面還是空的）：

```
Rover.java:25: error: method does not override or implement a method from a supertype
    @Override
```

### C3 TODO 4

```java
public static void print(String label, SampleSource source) {
    System.out.println(label + " 樣本數=" + source.getSamples());
}
```

SampleReportDemo 呼叫三次、移除 `尚未完成`。預測 6（重型車 3+3）、4、0；實際：

```
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

| 呼叫 | source 宣告型態 | 實際物件 | 執行的 getSamples() |
|---|---|---|---|
| print("重型探測車", heavy) | SampleSource | HeavyRover | 繼承自 Rover 的版本，探索兩次 3+3 |
| print("樣本盒", tray) | SampleSource | SampleTray | SampleTray 的版本，建構時 4 |
| print("空盒", empty) | SampleSource | SampleTray | SampleTray 的版本，建構時 0 |

HeavyRover 沒寫 getSamples()，但繼承了 Rover 的；Rover 實作了介面，所以 HeavyRover 也是 SampleSource。

### C4 抓「寫死數字」的輸入（副本 Tray9Try）

自選案例：放 9 份的盒子，並對重型車連讀兩次。

正確版：

```
九份盒 樣本數=9
重型探測車 樣本數=6
重型探測車再讀 樣本數=6
讀取後狀態=8/6/2
```

反例：副本把 SampleTray.getSamples() 改成 `return 4;`：九份盒印 4、SampleReportDemo 的空盒也印 4。原本的 6、4 兩行看不出錯，9 份盒和空盒才抓得到。讀兩次都是 6、狀態仍 8/6/2，讀取沒有副作用。

## D｜回顧 FixtureDemo

兩行都是 `測試資料重量=2`；getWeight() 分別在 FixedWeight 與匿名類別裡；兩者都實作 Weighable，show(Weighable) 都收。和 C 段 SampleReport.print(String, SampleSource) 是同一個設計：參數用介面，不同類別共用同一段程式。

## E｜AI 回覆驗證（ai/SampleReport.java，教師模擬回覆，非真實 AI）

### E1 補齊的 Prompt（本人已送出給 Gemini，回覆與驗證見 E5）

```
請在 SampleReport 寫 public static void print(String label, SampleSource source)，同時處理探測車（Rover 的子類別）與樣本盒 SampleTray。
共用操作是介面 SampleSource 的 int getSamples()，回傳目前樣本數（非負）。
資料由各來源自己保存，讀取不可改變狀態；參數型態必須保留 SampleSource，不要改成 Rover 或 SampleTray。
驗收：HeavyRover(20,0) 跑 {1,1,2} 後印「重型探測車 樣本數=6」，SampleTray(4) 印「樣本盒 樣本數=4」，SampleTray(0) 印「空盒 樣本數=0」。
```

### E2 預測

輸出格式與 `source.getSamples()` 讀法可用；參數型態 Rover 有問題：heavy 能通過（HeavyRover 是 Rover），tray、empty 不行（SampleTray 不是 Rover），編譯失敗。

### E3 AI_Check_Interface 重現

把 AbstractRoverCheck 完成版複製過來，只換成 ai/SampleReport.java：

```
src\SampleReportDemo.java:16: error: incompatible types: SampleTray cannot be converted to Rover
        SampleReport.print("樣本盒", tray);
src\SampleReportDemo.java:17: error: incompatible types: SampleTray cannot be converted to Rover
        SampleReport.print("空盒", empty);
2 errors
```

副本只留 heavy 那一行：能編譯，印 `重型探測車 樣本數=6`。證明 AI 版只服務探測車，報表被綁死在 Rover。

### E4 最小修正與重測

只改一處：`print(String label, Rover source)` → `print(String label, SampleSource source)`；方法本體不動、不刪 SampleReportDemo 的呼叫。同一組案例重測：

```
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

commit 順序：[AI] 原文 → [fix] 修正。

### E5 真實 AI（Gemini）回覆驗證（E1 Prompt）

AI 自稱：「實作 SampleSource、HeavyRover、SampleTray 與 SampleReport.print，驗收通過（6、4、0）」。實際回覆內容：

- SampleSource：`int getSamples();`，與本人版相同。
- SampleReport.print(String, SampleSource)：簽名正確，但多了 `source == null ? 0` 和 `Math.max(0, ...)`。
- 重寫了 Rover 與 HeavyRover：Rover 只剩 `protected int samples`、`Rover(int)` 和抽象 `collect(int)`；HeavyRover 改成 `HeavyRover(double maxCapacity, int initialSamples)`。
- SampleTray 建構子用 `Math.max(0, samples)` 把負數改成 0。

預測：整份採用會和既有 Mission、CompareMissions、HeavyRoverTry 衝突（沒有 energy、execute、exploreYield）；只採用 SampleReport 能通過 6、4、0，但 null 會被印成 0。

驗證（暫存副本，與正式 src 分開）：

| 採用範圍 | 實際結果 |
|---|---|
| 整份覆蓋專案 | 編譯失敗，共 25 個錯誤，第一個是 `CompareMissions.java:30: error: cannot find symbol ... method getEnergy()`。也沒有 `Mission.run`，{1,1,2} 根本跑不起來，「驗收通過」不成立 |
| 只換 SampleReport | `重型探測車 樣本數=6`、`樣本盒 樣本數=4`、`空盒 樣本數=0` |
| 只換 SampleReport，傳入 null | `忘了建立的來源 樣本數=0`，和空盒一樣印 0；本人版會丟 NullPointerException，立刻看出來源沒建立 |

採納判斷：
- 採納：介面 `int getSamples()` 與 print 的參數型態 SampleSource，和本人版一致。
- 拒絕：重寫 Rover、HeavyRover。Prompt 沒有要求改它們，改了會失去能源、指令和探索流程，破壞第八週的行為。
- 拒絕：null 印 0 與 Math.max(0, ...)。把錯誤的來源偽裝成「0 份」，和真正的空盒分不出來；非負是介面契約，應由來源保證，報表不應偷偷修正。

最終：保留本人原碼不改，理由如上；正式 src 重跑仍為 6、4、0。Prompt 的不足：沒寫「Rover、HeavyRover、SampleTray 已存在，只能改 SampleReport」，AI 才會自己重寫整套類別。

## F｜看圖核對責任

1. Mission 欄位是 `private Rover rover`（Mission.java）；SampleReport.print 的參數是 `SampleSource source`（SampleReport.java）。
2. SampleTray 只實作 SampleSource，不是探測車（沒有能源、不會探索），所以箭頭接 SampleSource，不接 Rover。
3. 不接受：`attempting to assign weaker access privileges; was public`（範例編譯實驗第 5 項）。
4. 實線空心三角是繼承（extends），虛線空心三角是實作（implements），三角形都指向被遵守的一方。

本人類別圖：`AbstractRoverCheck/diagrams/abstract_rover.puml`，PlantUML 1.2024.7 產生 SVG（結束碼 0），見 DESIGN.md。

兩人交換答案：沒有同學可以交換，以上 1–4 題由本人獨自作答，並對照程式（Mission.java、SampleReport.java）與類別圖自行核對。

## 課後作業：SampleBatch（HomeWork）

新增 `SampleBatch implements SampleSource`（兩個 final 欄位，getSamples() 回合計）與 `SampleBatchDemo`；SampleReport.print 不新增、不修改。

自選案例：兩批 3、8 份，預期 11。

```
兩批樣本 樣本數=11
兩批皆空 樣本數=0
兩批樣本再讀 樣本數=11
重型探測車 樣本數=6
樣本盒 樣本數=4
匿名固定來源 樣本數=7
具名固定來源 樣本數=7
--- 比對 ---
兩批 3、8: 11 （預期 11） 相符
兩批皆 0: 0 （預期 0） 相符
同一物件重讀: 11 （預期 11） 相符
重型探測車不變: 6 （預期 6） 相符
匿名固定來源: 7 （預期 7） 相符
```

| 驗收 | 證據 |
|---|---|
| 同一報表入口 | 全部經 SampleReport.print；原本的車 6、樣本盒 4 不變 |
| 抓漏算 | 副本只回 firstCount 印 `兩批樣本 樣本數=3`；只回 secondCount 印 `兩批樣本 樣本數=8`；正確為 11。兩批取不同數字，才分得出漏了哪一批 |
| 額外案例 | 兩批皆 0 → 0（邊界）；同一物件讀兩次都是 11（一致性） |

責任差別：Rover 用抽象類別，因為各種車共用能源、樣本狀態與探索流程，只把產量留給子類別、且強迫每種車交代。SampleBatch 不是探測車，只需要「能提供樣本數」這一個能力，所以實作 SampleSource 介面就能接上同一份報表。

### 選做：匿名類別

```java
SampleSource fixed = new SampleSource() {
    @Override
    public int getSamples() { return 7; }
};
```

預測與具名的 `new SampleTray(7)` 一樣印 7；實際兩行都是 `樣本數=7`。編譯後出現 `SampleBatchDemo$1.class`。差別：匿名類別只在這一處建立，SampleTray 可在任何地方重複 new 不同數量。

## G｜保存及取回

- [x] 正式 src 重新編譯；CompareMissions、SampleReportDemo 符合規格
- [x] 排除 out/、.class（.gitignore）；experiments 只在暫存副本，不進 repo
- [x] README 寫入口、JDK、完成度；puml 與 SVG 同步
- [x] commit → push：主線 `de24735`、[AI] `bc79156`、[fix] `bd4d5aa`、E 段 Gemini 紀錄 `ebdc692`；本人確認後 push 到 GitHub（至 `1cdeee2`）
- [x] 新位置 clone（`1cdeee2`），重新編譯 AbstractRoverCheck、HomeWork、AI_Check_Interface：SampleReportDemo 印 `重型探測車 樣本數=6`、`樣本盒 樣本數=4`、`空盒 樣本數=0`；CompareMissions 6/5/3、8/6/2；HeavyRoverTry 15 行相符；SampleBatchDemo 5 行相符；AI_Check_Interface 6、4、0；兩張類別圖 puml／svg 都在
- [ ] 到 GitHub 網頁核對原始碼、LAB_REPORT、AI_USAGE 與 DESIGN.md 類別圖顯示：待補（本人）
