# 第八週學生實作：覆寫與多型基礎

姓名：陳家柔　學號：A110223043　實際上課日期：11/27　實際 JDK：java 1.8.0_302、javac 1.8.0_302（Temurin）

A–G 必做。先預測再執行；教師示範觀察與本人實測分開。

## A｜前週診斷

1. 第七週 HeavyRover 的 execute(1) 只得 2 份。drill() 是另一個新入口，explore() 是 Rover 的 private 方法、產量 2 寫死在裡面，所以 drill 改變不了探索。
2. Rover 保存目前狀態與行動規則；Mission 執行腳本、保存紀錄；MissionStep 是一步的只讀快照。目前狀態會變，歷史快照建立後不變。
3. 子類別不能直接讀寫 Rover 的 private samples，要透過 protected 方法。protected 在 Java 包含同套件，不是「只有子類別能用」。
4. java 1.8.0_302、javac 1.8.0_302；五個入口：MemberDemo、MissionLog、HeavyRoverTry、CompareMissions、DrillMissionTry。

## B｜會員覆寫

### B1 MemberDemo

| 項目 | 預測 | 實際 |
|---|---|---|
| 建構訊息 | Member: Amy → Member: Bob → VipMember: Bob（三行） | 相同 |
| 點數 | Amy 12；Bob 80/10 = 8，+20 = 28 | 相同 |
| memberView.describe() | 實際物件是 VipMember → VIP 版 | 相同 |

```
Member 建構子: Amy
Member 建構子: Bob
VipMember 建構子: Bob
會員 Amy / 點數=12
VIP 會員 Bob / 點數=28 / 獎勵次數=1
VIP 會員 Bob / 點數=28 / 獎勵次數=1
```

`memberView = bob` 只多一個參考、指向同一物件，不會再跑建構子、不會複製點數。

### B2 @Override 在檢查什麼（experiments 副本，已還原）

方法名改成 describeVIP、保留 @Override：

```
VipMember.java:19: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

拿掉 @Override：能編譯，但 describeVIP 只是新方法，三次 describe 都是父類別版本：

```
會員 Amy / 點數=12
會員 Bob / 點數=28
會員 Bob / 點數=28
```

@Override 不製造多型，它把「打錯簽名」變成編譯錯誤。

### B3 super.describe()

改成 `return super.describe() + " / VIP";`，預期與實際：

```
會員 Amy / 點數=12
會員 Bob / 點數=28 / VIP
會員 Bob / 點數=28 / VIP
```

super.describe() 沒有建立另一個 Member 物件；父類別版本讀的 name、points 就存在 Bob 這個物件裡。

## C｜宣告型態 vs 實際物件

### C1

| 變數 | 宣告型態 | 實際物件 | 能呼叫 describe？ | 執行哪個 |
|---|---|---|---|---|
| bob | VipMember | VipMember | 能 | VIP 版 |
| memberView | Member | VipMember | 能 | VIP 版 |

### C2 三個單獨實驗

| 實驗 | 預測 | 實際 |
|---|---|---|
| `memberView.claimBonus();` | 編譯錯誤 | `cannot find symbol ... location: variable memberView of type Member` |
| `memberView.describe();` | 能編譯，VIP 版 | 即 B1 第 6 行 |
| VIP 改成 `describe(int amount)` 保留 @Override | 編譯錯誤 | `method does not override or implement a method from a supertype` |

### C3

編譯時看宣告型態有沒有宣告這個方法；執行時看實際物件選可覆寫實例方法的版本。只適用可覆寫的實例方法，欄位、static、private 方法不依實際物件選版本。

## D｜作業主線

### D1 追蹤

Mission 的 rover 欄位是 Rover、實際放 HeavyRover：execute(1)（Rover）→ explore()（Rover private，扣 6）→ exploreYield()（依實際物件，HeavyRover 回 3）→ addSamples(3)、countAction()（Rover）。只有第 3 步因車種而不同。

D1-1 預測：在 HeavyRover 加同名 private explore() 不會被走到，因為 private 方法不能覆寫，Rover.execute 只會呼叫 Rover 自己的 explore（E 段驗證）。

### D2 TODO 1

```java
private String explore() {
    if (!spendEnergy(6)) { return "能源不足"; }
    addSamples(exploreYield());
    countAction();
    return "成功";
}
```

檢查點：MissionLog 仍是 `最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功`。此時（HeavyRover 尚未覆寫）HeavyRoverTry 兩行不符，符合預期：

```
探索後: 6/5/2/1 （預期 6/6/2/1） 不符
完成後狀態維持: 6/5/2/1 （預期 6/6/2/1） 不符
```

陷阱驗證：只做 TODO 2、不做 TODO 1（副本把 explore 改回 addSamples(2)），一樣是這兩行不符：父流程沒問產量方法，覆寫了也沒人呼叫。

### D3 TODO 2

```java
@Override
protected int exploreYield() {
    return 3;
}
```

| 呼叫 | 回傳 | energy | samples | actionCount | drillCount |
|---|---|---|---|---|---|
| h.drill() | 成功 | 12 | 3 | 1 | 1 |
| h.execute(1) | 成功 | 6 | 6 | 2 | 1 |
| h.drill() | 任務已停止 | 6 | 6 | 2 | 1 |

HeavyRoverTry 完整輸出（15 行全相符）：

```
鑽探: 成功 （預期 成功） 相符
鑽探後: 12/3/1/1 （預期 12/3/1/1） 相符
探索: 成功 （預期 成功） 相符
探索後: 6/6/2/1 （預期 6/6/2/1） 相符
任務完成後鑽探: 任務已停止 （預期 任務已停止） 相符
完成後狀態維持: 6/6/2/1 （預期 6/6/2/1） 相符
能源不足: 能源不足 （預期 能源不足） 相符
能源不足時狀態維持: 7/0/0/0 （預期 7/0/0/0） 相符
能源剛好足夠: 成功 （預期 成功） 相符
能源剛好足夠時的狀態: 0/3/1/1 （預期 0/3/1/1） 相符
能源耗盡後無法充電: 任務已停止 （預期 任務已停止） 相符
初始能源為零: 任務已停止 （預期 任務已停止） 相符
耗盡後狀態維持: 0/0/0/0 （預期 0/0/0/0） 相符
初始已達標: 任務已停止 （預期 任務已停止） 相符
達標後狀態維持: 20/5/0/0 （預期 20/5/0/0） 相符
```

### D4–D5 TODO 3：CompareMissions

兩個參考都宣告為 Rover，各配新車、新 Mission，不判斷車種：

```
=== 一般探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0
=== 重型探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
指令次數[0..3]=[0, 2, 0, 0]
步數=2, 成功=2, 拒絕=0, 略過=1
最低能源=8
最終能源=8, 樣本數=6, 行動次數=2 -> 任務成功
電量百分比=40.0
```

重型車第二次探索後已 6 份，Mission 下一輪先查停止，不讀掃描，所以指令次數、最低能源、電量都不同。

### D5 邊界案例與本人反例（HeavyRoverCheck/src/EdgeCaseTry.java）

| 案例 | 預測 一般車 | 預測 重型車 | 實際 |
|---|---|---|---|
| 6/2，{1,3} | 成功 0/4/1，能源耗盡，1 步 | 成功 0/5/1，任務成功（成功優先），1 步 | 相同 |
| 5/0，{1} | 能源不足 5/0/0，任務未完成 | 能源不足 5/0/0，任務未完成 | 相同 |
| 本人反例：重型車 20/0，{1} | — | 成功 14/3/1，任務未完成 | 相同 |

```
一般車 6/2 {1,3} -> 第1步=成功, 0/4/1, 能源耗盡, 已讀1步
重型車 6/2 {1,3} -> 第1步=成功, 0/5/1, 任務成功, 已讀1步
一般車 5/0 {1} -> 第1步=能源不足, 5/0/0, 任務未完成, 已讀1步
重型車 5/0 {1} -> 第1步=能源不足, 5/0/0, 任務未完成, 已讀1步
反例 重型車 20/0 {1} -> 第1步=成功, 14/3/1, 任務未完成, 已讀1步
```

反例能抓到「覆寫的產量方法裡多計一次行動」：只探索一次，actionCount 必須是 1。在副本的 exploreYield 裡加 countAction() 後實際變成 `14/3/2`，被抓到。

### D6 TODO 4：指令 4

```java
@Override
public String execute(int command) {
    if (command == 4) { return drill(); }
    return super.execute(command);
}
```

預測 {4,1}：一般車第 1 步無效指令，最終 14/2/1，任務未完成 2 步；重型車第 1 步成功（鑽探），最終 6/6/2、鑽探 1 次，任務成功 2 步。

DrillMissionTry（14 行全相符）：

```
一般車 第1步: 無效指令 （預期 無效指令） 相符
一般車 第2步: 成功 （預期 成功） 相符
一般車 最終狀態: 14/2/1 （預期 14/2/1） 相符
一般車 結果: 任務未完成 （預期 任務未完成） 相符
一般車 步數: 2 （預期 2） 相符
一般車 拒絕筆數: 1 （預期 1） 相符
重型車 第1步（鑽探）: 成功 （預期 成功） 相符
重型車 第1步能源: 12 （預期 12） 相符
重型車 第2步: 成功 （預期 成功） 相符
重型車 最終狀態: 6/6/2 （預期 6/6/2） 相符
重型車 鑽探次數: 1 （預期 1） 相符
重型車 結果: 任務成功 （預期 任務成功） 相符
重型車 步數: 2 （預期 2） 相符
重型車 指令次數只計0..3: [0, 1, 0, 0] （預期 [0, 1, 0, 0]） 相符
```

（教材下載未附 DrillMissionTry，本檔依投影片 D6 規格與答案表重建。）

- Mission 一行都沒改：rover.execute(4) 編譯時看宣告型態 Rover，執行時選到 HeavyRover.execute。
- 若改在 Mission.run 判斷車種，再加一種有特殊指令的車就要改 Mission 和新車，還要轉型；覆寫 execute 只要改新車自己。

## E｜AI Code Review（ai/HeavyRover.java，教師設計的模擬回覆，非真實 AI）

### E1 預測

能編譯（子類別可以宣告自己的 private 方法）。鑽探後再 execute(1)，samples 是 3 + 2 = 5：execute 是 Rover 的方法，只會呼叫 Rover 自己的 private explore（得 2），不會走子類別的。

### E2 AI_Check_Override 重現

```
鑽探: 成功 （預期 成功） 相符
鑽探後: 12/3/1/1 （預期 12/3/1/1） 相符
探索: 成功 （預期 成功） 相符
探索後: 6/5/2/1 （預期 6/6/2/1） 不符
任務完成後鑽探: 任務已停止 （預期 任務已停止） 相符
完成後狀態維持: 6/5/2/1 （預期 6/6/2/1） 不符
能源不足: 能源不足 （預期 能源不足） 相符
能源不足時狀態維持: 7/0/0/0 （預期 7/0/0/0） 相符
能源剛好足夠: 成功 （預期 成功） 相符
能源剛好足夠時的狀態: 0/3/1/1 （預期 0/3/1/1） 相符
能源耗盡後無法充電: 任務已停止 （預期 任務已停止） 相符
初始能源為零: 任務已停止 （預期 任務已停止） 相符
耗盡後狀態維持: 0/0/0/0 （預期 0/0/0/0） 相符
初始已達標: 任務已停止 （預期 任務已停止） 相符
達標後狀態維持: 20/5/0/0 （預期 20/5/0/0） 相符
```

與預測一致：13 行相符、2 行不符。編譯成功、drill 也正確，5 份和 6 份都達標，只看「任務成功」抓不到，要看精確的 samples。

### E3 為什麼 private explore 沒被用到

在副本的 AI explore() 前加 @Override，只編譯：

```
HeavyRover.java:17: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

證明它不是覆寫，已還原。文字判讀：把父類別產量方法改成 static 不行，已在副本驗證：

```
HeavyRover.java:26: error: exploreYield() in HeavyRover cannot override exploreYield() in Rover
    protected int exploreYield() {
                  ^
  overridden method is static
```

static 方法不能被實例方法覆寫，也不依實際物件選版本。

### E4 最小修正

在 `AI_Check_Override/src/HeavyRover.java`：刪除子類別的 private explore()，改成 `@Override protected int exploreYield() { return 3; }`；不重寫 execute、不改 drill、不改 Rover。重測同一個 HeavyRoverTry，15 行全相符。commit 順序：[AI] 原文 → [fix] 修正。

### E5 補強 Prompt

```
請在 HeavyRover extends Rover 中覆寫 Rover 的 protected int exploreYield()，加上 @Override，名稱、無參數、回傳 int 都要與父類別一致，固定回傳 3。
不要在子類別新增 private explore()，也不要重寫 execute；這個方法只回傳產量，不扣能源、不加樣本、不呼叫 countAction()。
請附預期案例：HeavyRover 20/0 跑 {1,1,2} 應為 8/6/2 任務成功、已讀 2 步；6/2 跑 {1,3} 應為 0/5/1 任務成功、已讀 1 步。
```

來源：教師模擬回覆，此 Prompt 未送出給真實 AI。

## F｜UML 與課末檢核

F1：`HeavyRoverCheck/diagrams/dispatch_practice.puml` 已補兩個 # exploreYield、HeavyRover 的 + execute 與覆寫註記，以 PlantUML 1.2024.7 產生 SVG（結束碼 0），見 DESIGN.md。

F2：
1. 不會。Rover 參考只決定能呼叫哪些方法，物件仍是 HeavyRover，execute(1) 仍得 3 份。
2. 能。`Member memberView = bob;` 中 bob（VipMember）和 memberView（Member）指向同一個 VipMember。
3. 因為產量交給可覆寫的 exploreYield()，private explore 只負責流程並呼叫它，子類別覆寫那一小塊就好。
4. 計次已由父類別 explore 做一次，產量方法再 countAction() 會多計一次（D5 反例 14/3/2）。
5. 抄一份 switch 後，Rover 改任何指令規則都要改兩處，容易修一漏一。

F3：課後遷移選路線 A SurveyRover，探索產量 1，見 DESIGN.md 第 3 節。

## 課後作業：SurveyRover

```
20/0 {1,1,2}: 6/3/3/任務未完成/3步 （預期 6/3/3/任務未完成/3步） 相符
6/4 {1,3}: 0/5/1/任務成功/1步 （預期 0/5/1/任務成功/1步） 相符
5/0 execute(1): 能源不足/5/0/0 （預期 能源不足/5/0/0） 相符
20/5 execute(1): 任務已停止/20/5/0 （預期 任務已停止/20/5/0） 相符
反例 20/0 {1,1,1}: 2/3/3/任務未完成 （預期 2/3/3/任務未完成） 相符
比較 一般車 20/0 {1,1,2}: 6/5/3/任務成功/3步 （預期 6/5/3/任務成功/3步） 相符
```

反例驗證：副本把 Rover.explore 改回寫死 2，前兩行與反例行變不符（例如反例變 `2/6/3/任務成功`）。

## G｜保存及取回

- [x] 正式 src 重新編譯；MemberDemo、MissionLog、HeavyRoverTry、CompareMissions、DrillMissionTry 符合規格
- [x] README 寫入口、JDK、完成度；puml 與 SVG 同步
- [x] AI_Check_Override 單獨編譯與重測
- [x] commit → push：主線 `8a55251`、[AI] `ebe557a`、[fix] `b99e5a0`；clone 取回確認程式與 dispatch_practice.svg 都在，本人到 GitHub 確認 DESIGN.md 的圖顯示正常
- [x] 新位置 clone，編譯 HeavyRoverCheck，執行 CompareMissions（一般車 6/5/3、重型車 8/6/2 皆任務成功）；AI_Check_Override 15/15
