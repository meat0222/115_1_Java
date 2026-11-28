# 第七週學生實作：繼承與新增能力

姓名：陳家柔　學號：A110223043　實際上課日期：11/20　實際 JDK：java 1.8.0_302、javac 1.8.0_302（Temurin）

A–G 必做。先預測再執行；教師示範觀察與本人實測分開。

## A｜先備診斷（A1–A4）

1. Rover 保存目前狀態與行動規則；Mission 依序執行腳本並保存紀錄、算結果；MissionStep 是一步的只讀快照；MissionLog 是入口與報表。
2. 目前 energy 在 Rover 裡會一直變；某一步的 energy 是 MissionStep 建立當下抄下的數值，之後不變。
3. {1,1,2} → 6/5/3，任務成功。
4. 起始時 MemberDemo、MissionLog 已完整；HeavyRoverTry 尚未完成（鑽探回「尚未完成」，多行不符）。

## B｜會員範例

### B1 建構順序（MemberDemo）

| 項目 | 預測 | 實際 |
|---|---|---|
| 建立 Bob 的輸出 | 先 `Member 建構子: Bob`，再 `VipMember 建構子: Bob` | 相同 |
| Amy 點數 | 120/10 = 12 | Amy 的點數=12 |
| Bob 點數／加贈 | 85/10 = 8，+20 = 28；1 次 | Bob 的點數=28、Bob 的獎勵次數=1 |

```
Member 建構子: Amy
Member 建構子: Bob
VipMember 建構子: Bob
Amy 的點數=12
Bob 的點數=28
Bob 的獎勵次數=1
```

super(name) 先執行 Member 的建構子初始化「會員那部分」，只有一個 Bob 物件。

### B2 能不能編譯（紙上推論）

| 呼叫 | 判斷 |
|---|---|
| `bob.buy(50);` | 能：繼承自 Member 的 public 方法 |
| `bob.claimBonus();` | 能：VipMember 新增的方法 |
| `amy.claimBonus();` | 不能：Member 沒有子類別新增的方法 |
| `bob.points = 99;` | 不能：points 是 Member 的 private |

### B3–B4

- B3：全新 Bob buy(85) 後連續 claimBonus 兩次 → 8 + 20 + 20 = 48 點，bonusCount 2。規格沒有限制次數，不能自己補規則。
- B4：buy 由 Member 實作並被繼承，更新的是 Member 宣告的 points；private 不被繼承，但 Bob 物件仍有那份資料。

## C｜三個隔離實驗（在 repo 外副本，做完即還原）

| 實驗 | 預測 | 實際 |
|---|---|---|
| C1 註解 super(name) | 編譯錯誤：找不到 Member() | 編譯錯誤（如下） |
| C2 `points += 20;` | 編譯錯誤：private | 編譯錯誤（如下） |
| C3 兩次 buy 前加 `bob.addPoints(5);` | 能編譯，Bob 33 點 | 能編譯，Bob 的點數=33 |

```
VipMember.java:10: error: constructor Member in class Member cannot be applied to given types;
    public VipMember(String name) {
                                  ^
  required: String
  found: no arguments
  reason: actual and formal argument lists differ in length
1 error
```

```
VipMember.java:21: error: points has private access in Member
        points += 20;
        ^
1 error
```

- C1：沒寫 super 時編譯器自動補 super()，但 Member 只有 Member(String)。正解是寫回 super(name)。
- C2：物件有這份資料，不代表子類別程式能直接存取；改用 addPoints。
- C3：MemberDemo 不是子類別，但和 Member 同一套件，protected 可用。5 + 8 + 20 = 33。

## D｜作業主線

### D1 is-a／has-a

見 [DESIGN.md](DESIGN.md) 第 2 節。`Mission extends Rover` 會讓 `mission.execute(1)` 變成合法。

### D2 TODO 1：spendEnergy 與重構

```java
protected boolean spendEnergy(int amount) {
    if (amount <= 0 || amount > energy) { return false; }
    energy -= amount;
    return true;
}
private String explore() {
    if (!spendEnergy(6)) { return "能源不足"; }
    addSamples(2);
    countAction();
    return "成功";
}
private String scan() {
    if (!spendEnergy(2)) { return "能源不足"; }
    addSamples(1);
    countAction();
    return "成功";
}
```

D2-2：scan 改完後任務輸出和改之前一模一樣，不能證明真的改了，保留舊寫法也會通過；要直接看 explore、scan 的程式結構。

### D3 TODO 2

`private int drillCount;`，建構子在 super(energy, samples) 之後設 0，getDrillCount 回傳它。super 傳入的能源與樣本由 Rover 保存。

D3-1：另外宣告 energy、samples 會變成一個物件裡兩份狀態，getter 讀 Rover 那份、子類別改另一份（E 段就是這個錯）。

### D4 TODO 3：drill

```java
public String drill() {
    if (isStopped()) { return "任務已停止"; }
    if (!spendEnergy(DRILL_COST)) { return "能源不足"; }
    addSamples(DRILL_YIELD);
    countAction();
    drillCount++;
    return "成功";
}
```

D4-1 追蹤 HeavyRover(20, 0)：

| 呼叫 | 回傳 | energy | samples | actionCount | drillCount |
|---|---|---|---|---|---|
| drill() | 成功 | 12 | 3 | 1 | 1 |
| execute(1) | 成功 | 6 | 5 | 2 | 1 |
| drill() | 任務已停止 | 6 | 5 | 2 | 1 |

D4-2 自己的反例：抓「只回成功卻沒更新狀態」。HeavyRover(16, 0) 連續 drill 三次，預期 成功 8/3/1/1 → 成功 0/6/2/2 → 任務已停止。在副本把 drill 改成只檢查能源就回成功：

```
正確版
第一次鑽探=成功, 8/3/1/1 （預期 成功, 8/3/1/1）
第二次鑽探=成功, 0/6/2/2 （預期 成功, 0/6/2/2）
第三次鑽探=任務已停止 （預期 任務已停止）
錯誤副本
第一次鑽探=成功, 16/0/0/0 （預期 成功, 8/3/1/1）
第二次鑽探=成功, 16/0/0/0 （預期 成功, 0/6/2/2）
第三次鑽探=成功 （預期 任務已停止）
```

理由：只看回傳字串都是「成功」，要同時檢查四個狀態值；連續兩次剛好把 16 格用完，還能順便檢查耗盡後停止。

### D5 行為與圖

HeavyRoverTry 完整輸出（十五行全相符）：

```
鑽探: 成功 （預期 成功） 相符
鑽探後: 12/3/1/1 （預期 12/3/1/1） 相符
探索: 成功 （預期 成功） 相符
探索後: 6/5/2/1 （預期 6/5/2/1） 相符
任務完成後鑽探: 任務已停止 （預期 任務已停止） 相符
完成後狀態維持: 6/5/2/1 （預期 6/5/2/1） 相符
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

六條舊路線（每條從 20/0 在副本改 script 執行，main 維持 {1,1,2}）：

| script | energy/samples/actionCount | 結果 | 步數/成功/拒絕/略過 | 指令次數 | 最低能源 | 電量 | 相符 |
|---|---|---|---|---|---|---|---|
| {1,1,2} | 6/5/3 | 任務成功 | 3/3/0/0 | [0,2,1,0] | 6 | 30.0 | 是 |
| {3,9,0} | 20/0/0 | 已返回 | 3/0/2/0 | [1,0,0,1] | 20 | 100.0 | 是 |
| {0} | 20/0/0 | 已返回 | 1/0/0/0 | [1,0,0,0] | 20 | 100.0 | 是 |
| {2,2,2,2,2} | 10/5/5 | 任務成功 | 5/5/0/0 | [0,0,5,0] | 10 | 50.0 | 是 |
| {1,1,1,1} | 2/6/3 | 任務成功 | 3/3/0/1 | [0,3,0,0] | 2 | 10.0 | 是 |
| {2,1} | 12/3/2 | 任務未完成 | 2/2/0/0 | [0,1,1,0] | 12 | 60.0 | 是 |

```
--- {1,1,2}
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0
--- {3,9,0}
=== 任務回放 ===
步驟 1: 指令=3, 結果=能源已滿, 能源=20
步驟 2: 指令=9, 結果=無效指令, 能源=20
步驟 3: 指令=0, 結果=返回, 能源=20
指令次數[0..3]=[1, 0, 0, 1]
步數=3, 成功=0, 拒絕=2, 略過=0
最低能源=20
最終能源=20, 樣本數=0, 行動次數=0 -> 已返回
電量百分比=100.0
```

繼承圖：`HeavyRoverCheck/diagrams/heavy_practice.puml` 已補繼承線、三個 # 方法、HeavyRover 常數／欄位／建構子／兩個方法，以 PlantUML 1.2024.7 產生 SVG（結束碼 0），見 DESIGN.md 第 1 節。

## E｜模擬 AI 回覆追蹤（ai/HeavyRover.java，教師設計，非真實 AI）

### E1 預測

能編譯（子類別宣告自己的 private 欄位是合法的）。第一次 drill() 之後 getEnergy() 仍讀到 20：getter 讀 Rover 那份，drill 改的是子類別那份。

### E2 AI_Check_Inheritance 實際執行（AI 原文）

```
鑽探: 成功 （預期 成功） 相符
鑽探後: 20/0/0/1 （預期 12/3/1/1） 不符
探索: 成功 （預期 成功） 相符
探索後: 14/2/1/1 （預期 6/5/2/1） 不符
任務完成後鑽探: 成功 （預期 任務已停止） 不符
完成後狀態維持: 14/2/1/2 （預期 6/5/2/1） 不符
能源不足: 能源不足 （預期 能源不足） 相符
能源不足時狀態維持: 7/0/0/0 （預期 7/0/0/0） 相符
能源剛好足夠: 成功 （預期 成功） 相符
能源剛好足夠時的狀態: 8/0/0/1 （預期 0/3/1/1） 不符
能源耗盡後無法充電: 成功 （預期 任務已停止） 不符
初始能源為零: 能源不足 （預期 任務已停止） 不符
耗盡後狀態維持: 0/0/0/0 （預期 0/0/0/0） 相符
初始已達標: 成功 （預期 任務已停止） 不符
達標後狀態維持: 20/5/0/1 （預期 20/5/0/0） 不符
```

| 行 | 實際 | 與預測差在哪 |
|---|---|---|
| 鑽探後 | 20/0/0/1 | 符合預測：getter 讀不到子類別那份；另外行動數從沒加過 |
| 任務完成後鑽探 | 成功 | 預測只想到兩份狀態，漏了 drill 沒有停止檢查；且 Rover 那份只有 14/2，根本沒達標 |
| 能源耗盡後無法充電 | 成功 | 8 格車 drill 後 Rover 那份仍是 8，所以 execute(3) 充電成功，本應已耗盡回「任務已停止」 |

### E3 兩份狀態

見 DESIGN.md 第 5 節的追蹤表。

### E4 最小修正

在 `AI_Check_Inheritance/src/HeavyRover.java`：刪掉重複的 energy、samples 欄位與建構子中的設定；drill 改用 isStopped、spendEnergy、addSamples、countAction。只刪欄位、不改 drill 時會看到：

```
HeavyRover.java:14: error: energy has private access in Rover
HeavyRover.java:15: error: energy has private access in Rover
HeavyRover.java:16: error: samples has private access in Rover
3 errors
```

這是提示改用 protected 方法，不是把欄位改成 protected。修正後重測 HeavyRoverTry 十五行全相符。commit：[AI] 原文、[fix] 修正兩個 commit 可比較。

### E5 補強 Prompt

```
請寫 HeavyRover extends Rover，新增 drill()：耗 8 格能源得 3 份樣本，並記錄鑽探次數。
Rover 的 energy、samples、actionCount 是 private，狀態只能有一份：不可在子類別重新宣告，請改用 Rover 提供的 public isStopped()、getEnergy() 與 protected spendEnergy(int)、addSamples(int)、countAction()。
規則：已停止回「任務已停止」且優先判斷；能源不足回「能源不足」且狀態全部不變；成功才同時更新能源、樣本、行動次數與鑽探次數。
不可覆寫 Rover 既有方法、不可新增 setter。請附至少三個反例（含達標後鑽探、能源剛好 8、耗盡後充電）與預期值。
```

來源：教師模擬回覆，此 Prompt 未送出給真實 AI。

## F｜課末檢核

1. private 欄位不被繼承，但物件仍有父類別那份狀態；getEnergy() 是 Rover 的方法，讀的就是 Rover 那份。
2. 不會。protected 方法各自只負責一小塊；停止檢查與計次要由 drill 自己按順序呼叫。
3. 不會。子類別要寫自己的建構子，第一行用 super(...) 呼叫父類別的。
4. 能。Java 的 protected 包含同套件，所以 MissionLog 等也呼叫得到；課程限制只在行動方法裡使用，避免外部繞過完整規則（只扣能源不計次）。
5. execute(1) 仍得 2 份。本週只新增 drill，沒有改探索產量，所以不算達成「探索一次得 3 份」，那要等第八週覆寫。

F2：三角形指 Rover、# 與 protected 一致、HeavyRover 只列新增成員、Mission 仍只關聯 Rover，已檢查。
F3：選路線 A CargoRover：新增 cargo 狀態與 load 規則，見 DESIGN.md 第 4 節。

## 課後獨立遷移：CargoRover

```
裝 2: 成功/2 （預期 成功/2） 相符
再裝 2 超過剩餘貨位: 已拒絕/2 （預期 已拒絕/2） 相符
裝 1 剛好滿載: 成功/3 （預期 成功/3） 相符
裝 0: 已拒絕/3 （預期 已拒絕/3） 相符
原有三個 getter 不變: 20/0/0 （預期 20/0/0） 相符
能源耗盡後裝貨: 任務已停止/0 （預期 任務已停止/0） 相符
已達標後裝貨: 任務已停止/0 （預期 任務已停止/0） 相符
負數: 已拒絕/0 （預期 已拒絕/0） 相符
一次裝滿 3: 成功/3 （預期 成功/3） 相符
滿載再裝 1: 已拒絕/3 （預期 已拒絕/3） 相符
裝貨後仍可探索: 成功/14/2/1/3 （預期 成功/14/2/1/3） 相符
```

## G｜繳交與保存

- [x] 重編譯，跑 MemberDemo、MissionLog、HeavyRoverTry；script 為預設 {1,1,2}
- [x] puml 與 SVG 同步
- [x] [AI] 原文 `fdee402` 與 [fix] 修正 `8206989` 兩個 commit 可比較
- [x] 已 push 到 origin/main；clone 取回確認程式與 heavy_practice.svg 都在，本人到 GitHub 確認 DESIGN.md 的圖顯示正常
- [x] 另一位置 clone，編譯並跑 HeavyRoverTry 15/15、AI_Check_Inheritance 15/15

不提交：out/、.class、jar、.idea/、*.iml、C 段錯誤副本。
