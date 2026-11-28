# 第六週學生實作：用類別圖分配責任

姓名：陳家柔　學號：A110223043　實際上課日期：11/13　實際 JDK：java 1.8.0_302、javac 1.8.0_302（Temurin）

A–G 必做。先預測再執行；教師示範觀察與本人實測分開。

## A｜先備診斷（A1–A4）

1. MissionStep 保存的是**已發生的某一步**（行動後快照），不是目前狀態。
2. energy、samples、actionCount 原本是第五週 `MissionLog.runMission` 裡的區域變數。
3. `history.add(step)` 複製的是參考值，不會複製整個物件。
4. {1,1,2} → 最終 6／5／3，任務成功。

## B｜類別圖

### B1 只看 MissionStep 圖，判斷能不能呼叫（紙上推論，未實測）

| 呼叫 | 能否編譯／理由 |
|---|---|
| `first.getEnergy();` | 能：public（+）實例方法 |
| `first.energy = 99;` | 不能：energy 是 private（-） |
| `MissionStep.getEnergy();` | 不能：getEnergy 沒有底線，不是 static |
| `new MissionStep();` | 不能：圖上唯一的建構子要三個參數 |

範例 Battery 同四題：能／不能／不能／不能（理由同上，Battery 唯一建構子要一個 int）。

### B2–B3 第一張圖

- `MissionCheck/diagrams/practice.puml` 補入 `+ getEnergy() : int`、`+ isSuccessful() : boolean`，保留欄位、建構子與省略 note。
- B3 產圖：jar 位置 `C:\Users\Meat\ClassTools\plantuml.jar`（PlantUML 1.2024.7，由 Claude Code 下載，repo 外不提交）；在 MissionCheck 資料夾執行 `cmd /c "java -jar C:\Users\Meat\ClassTools\plantuml.jar -charset UTF-8 -tsvg -pipe < diagrams\practice.puml > diagrams\practice.svg"`，結束碼 0。
- 圖中看見：MissionStep 三個 private 欄位、三參數建構子、`+getEnergy() : int`、`+isSuccessful() : boolean`，note 標明省略 getCommand、getResult；中文顯示正常。第一次產圖即符合，未修改（理由：可見性、參數、回傳型態皆與 MissionStep.java 一致）。

## C｜關係與多重性

### C1 共享電池（RelationDemo）

| 輸出 | 預測 | 實際 |
|---|---|---|
| A 用 6 格 | true | 燈具 A=true |
| B 用 6 格 | false（共用電池只剩 2） | 燈具 B=false |
| C 用 6 格 | true（自己的電池） | 燈具 C=true |
| shared 剩幾格 | 2 | 共用電池能源=2 |
| 充電 | true（2→7） | 充電=true |
| B 再用 6 格 | true | 燈具 B 再開啟=true |
| shared 剩幾格 | 1 | 共用電池能源=1 |

A、B 的欄位指向同一顆電池；B 第一次失敗是因為它知道的電池已被 A 用掉。

### C2 線的種類

| 從 → 到 | 關係 | 證據 |
|---|---|---|
| Lamp → Battery | 關聯 | `private Battery battery;` 欄位 |
| Charger → Battery | 相依 | `refill(Battery battery)` 參數 |
| RelationDemo → Lamp | 相依 | main 的區域變數 a、b、c |

### C3 多重性

`Lamp "0..*" --> "1" Battery`：一支燈連 1 顆電池；一顆電池可被 0..* 支燈使用。RelationDemo 這次剛好 2 支，但圖不寫死 2。

## D｜責任配置與 Mission

### D1 Rover

RoverDemo 預測與實際（RoverCheck 資料夾，`javac -encoding UTF-8 -d out src/*.java`）：

| 操作 | 預測 | 實際 |
|---|---|---|
| 初始 20/0 探索一次 | 成功/14/2/1 | 成功/14/2/1 |
| 初始 0/0 直接充電 | 任務已停止/0 | 任務已停止/0 |
| 初始 20/5 直接探索 | 任務已停止/20 | 任務已停止/20 |

四類別責任表見 [DESIGN.md](DESIGN.md) 第 2 節。

IntelliJ IDEA：本機未安裝 IDEA，未操作，待補。已用 VS Code 終端機（CLI）編譯並執行 MissionLog，但 CLI 成功不代表 IDE 成功。

### D2 Mission 三組 TODO

- TODO 1 `run`：for 迴圈每輪先 `rover.isStopped()` 就 break；讀指令 → `rover.execute(command)` → 用**行動後** `rover.getEnergy()` 建 `new MissionStep(command, energy, result)` 加入 history；指令 0 記錄後設 `returned = true` 並 break。
- TODO 2 `countOk`：走訪 history，以 `isSuccessful()` 計數。
- TODO 3 `lowestEnergy`：空清單回 -1；否則以第一筆為起點走訪求最小（不用 0 當起點）。

為什麼沒有 getHistory()：若回傳內部 ArrayList，外部可寫 `mission.getHistory().clear();` 破壞日誌。

### D3 行為比對：六條路線（每條從 20/0 獨立執行）

| script | energy/samples/actionCount | 結果 | 步數/成功/拒絕/略過 | 指令次數 | 最低能源 | 電量 | 相符 |
|---|---|---|---|---|---|---|---|
| **{1,1,2}** | 6/5/3 | 任務成功 | 3/3/0/0 | [0,2,1,0] | 6 | 30.0 | 是 |
| **{3,9,0}** | 20/0/0 | 已返回 | 3/0/2/0 | [1,0,0,1] | 20 | 100.0 | 是 |
| {0} | 20/0/0 | 已返回 | 1/0/0/0 | [1,0,0,0] | 20 | 100.0 | 是 |
| {2,2,2,2,2} | 10/5/5 | 任務成功 | 5/5/0/0 | [0,0,5,0] | 10 | 50.0 | 是 |
| {1,1,1,1} | 2/6/3 | 任務成功 | 3/3/0/1 | [0,3,0,0] | 2 | 10.0 | 是 |
| {2,1} | 12/3/2 | 任務未完成 | 2/2/0/0 | [0,1,1,0] | 12 | 60.0 | 是 |

完整輸出：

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
--- {0}
=== 任務回放 ===
步驟 1: 指令=0, 結果=返回, 能源=20
指令次數[0..3]=[1, 0, 0, 0]
步數=1, 成功=0, 拒絕=0, 略過=0
最低能源=20
最終能源=20, 樣本數=0, 行動次數=0 -> 已返回
電量百分比=100.0
--- {2,2,2,2,2}
=== 任務回放 ===
步驟 1: 指令=2, 結果=成功, 能源=18
步驟 2: 指令=2, 結果=成功, 能源=16
步驟 3: 指令=2, 結果=成功, 能源=14
步驟 4: 指令=2, 結果=成功, 能源=12
步驟 5: 指令=2, 結果=成功, 能源=10
指令次數[0..3]=[0, 0, 5, 0]
步數=5, 成功=5, 拒絕=0, 略過=0
最低能源=10
最終能源=10, 樣本數=5, 行動次數=5 -> 任務成功
電量百分比=50.0
--- {1,1,1,1}
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=1, 結果=成功, 能源=2
指令次數[0..3]=[0, 3, 0, 0]
步數=3, 成功=3, 拒絕=0, 略過=1
最低能源=2
最終能源=2, 樣本數=6, 行動次數=3 -> 任務成功
電量百分比=10.0
--- {2,1}
=== 任務回放 ===
步驟 1: 指令=2, 結果=成功, 能源=18
步驟 2: 指令=1, 結果=成功, 能源=12
指令次數[0..3]=[0, 1, 1, 0]
步數=2, 成功=2, 拒絕=0, 略過=0
最低能源=12
最終能源=12, 樣本數=3, 行動次數=2 -> 任務未完成
電量百分比=60.0
```

日誌中沒有出現「任務已停止」。測完 main 維持 {1,1,2}（各路線在 repo 外的副本修改 script）。

### D3 反例：拿掉 run 的停止檢查

在副本刪掉 `if (rover.isStopped()) break;`，跑 {1,1,1,1}：

```
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=1, 結果=成功, 能源=2
步驟 4: 指令=1, 結果=任務已停止, 能源=2
指令次數[0..3]=[0, 4, 0, 0]
步數=4, 成功=3, 拒絕=1, 略過=0
最低能源=2
最終能源=2, 樣本數=6, 行動次數=3 -> 任務成功
```

最終狀態仍是任務成功（Rover 守住狀態），但日誌多一筆「任務已停止」、拒絕變 1、略過變 0。恢復後即為上表 {1,1,1,1} 的正確輸出。預設 {1,1,2} 剛好用完指令，抓不到這個錯。

### D3 任務關係圖

`MissionCheck/diagrams/task_template.puml` 已補 Mission 三欄位、run／countOk／lowestEnergy、兩條關聯（Rover 端 1、MissionStep 端 0..*）與 MissionLog 三條相依；證據表見 DESIGN.md 第 3 節。已用同一方式產生 `task_template.svg`，結束碼 0，圖中五條線、兩個多重性與標籤皆出現。

## E｜SampleCase 設計與 AI 審查

- E1 初版：`SampleCaseDesign/diagrams/samplecase_initial.puml`；需求對照見 DESIGN.md 第 4 節。預測：容量 3，存 2 再存 2 → false、存量 2。初版已單獨 commit：`bb47154`（Week06 E1 SampleCase 人工初版設計），之後才提交 E2 問題表與其餘檔案。
- E2 問題表（五項）：見 DESIGN.md 第 5 節。
- E3 超量反例（副本暫刪 `|| amount > getFreeSpace()`，保留 `amount <= 0`）：

| 行 | 正確版 | 錯誤副本 |
|---|---|---|
| 1 | 第一次=true, 存量=2 | 第一次=true, 存量=2 |
| 2 | 超量存放=false, 存量=2 | 超量存放=true, 存量=4 |
| 3 | 剛好裝滿=true, 存量=3 | 剛好裝滿=true, 存量=5 |
| 4 | 卸載=3 | 卸載=5 |
| 5 | 空盒卸載=0 | 空盒卸載=0 |

需求缺口：「只接受放得下的整批」。最小修正：恢復該條件。恢復後重跑 SampleCaseDemo 與正確版一致，並重跑 D3 兩條主路線 {1,1,2}、{3,9,0}，結果同上表。此實驗只檢驗超量一項。

- E4 Prompt：

```
請依下列需求與我的人工初版，輸出 PlantUML 類別圖，再列出設計理由與不確定處。
需求：容量在建構時決定並修正到 1..8，新盒為空；只接受正數且放得下的整批樣本，拒絕不改存量且呼叫端要知道成敗；能查容量、存量與剩餘空間；一次卸空並回傳份數，空盒回傳 0；外部不能任意改寫存量。
設計：欄位 capacity、count 皆 private int；方法 SampleCase(capacity:int)、getCapacity():int、getCount():int、getFreeSpace():int、store(amount:int):boolean（拒絕時回 false 且 count 不變）、unload():int；不新增任意 setter。
限制：不用繼承、介面、例外處理、record 或 Lambda。
請提出測試預期：容量 3 先存 2 再存 2、剛好填滿、非正數、卸空、空盒。
不能聲稱我已實測。我的初版：（貼 diagrams/samplecase_initial.puml）
```

## F｜修圖與課末檢核

五題答案見 DESIGN.md 第 6 節。三份 puml 皆已重新產生 SVG（practice、task_template、samplecase_initial，結束碼皆 0），並對照 Mission.java、MissionStep.java、SampleCase.java 確認成員一致。

## 選做｜社團器材借用

已畫 `SampleCaseDesign/diagrams/club_loan.puml`（並產生 SVG），責任表與「借、還、再借」多重性說明見 DESIGN.md 第 7 節。只畫圖，不寫 Java。

## G｜繳交與保存

- [x] main 預設腳本為 {1,1,2}
- [x] 改圖後都重新產生 SVG
- [x] commit → push：初版 `bb47154`、完成版 `177871b`，已推送到 origin/main
- [x] 遠端已有四份 SVG（clone 取回確認），本人到 GitHub 開 DESIGN.md 確認圖顯示正常
- [x] 另一位置 clone，重編譯並跑 MissionLog（6/5/3 任務成功）與 SampleCaseDemo（超量存放=false, 存量=2）

不提交：out/、.class、.idea/、*.iml、PlantUML jar。
