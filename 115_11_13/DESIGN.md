# 第六週設計說明：用類別圖分配責任

> 圖片由各活動資料夾的 `diagrams/*.puml` 產生；改圖先改 .puml 再重新產生 SVG。
> 產圖指令（在該活動資料夾執行，例如 MissionCheck；本機 jar 為 PlantUML 1.2024.7，不提交進 repo）：
> `cmd /c "java -jar C:\Users\Meat\ClassTools\plantuml.jar -charset UTF-8 -tsvg -pipe < diagrams\practice.puml > diagrams\practice.svg"`

## 1｜B2 練習圖：MissionStep（部分成員）

![practice](MissionCheck/diagrams/practice.svg)

補入 `+ getEnergy() : int`、`+ isSuccessful() : boolean`；兩者都是 public 實例方法、無參數。note 標明省略 getCommand、getResult。

## 2｜D1 四類別責任表

| 類別 | 保存什麼 | 負責什麼 | 不負責什麼 |
|---|---|---|---|
| MissionStep | command、energy、result | 一步行動後的只讀資料、isSuccessful | 推進任務、輸出 |
| Rover | 目前 energy、samples、actionCount | 執行探索／掃描／充電的規則（扣電、加樣本、充電封頂）；成功或耗盡後 execute 回「任務已停止」且不改狀態 | 讀腳本、記日誌、記住「已返回」、輸出 |
| Mission | rover、history（ArrayList&lt;MissionStep&gt;）、returned | 依序把腳本交給 Rover、每步建立快照記入 history；停止後不再讀不再記；指令 0 記錄後停止；結果判斷與統計（countOk、countRejected、countCommands、lowestEnergy） | 行動規則本身、報表格式 |
| MissionLog | 不保存物件欄位（只有區域變數） | 固定預設腳本、建立 Rover 與 Mission、呼叫 run、格式化印出報表 | 行動規則、停止規則、歷史保存 |

輸出改成另一個 Java 介面時，只需換掉 MissionLog；MissionStep、Rover、Mission 可以不動。

## 3｜D3 任務關係圖（指定成員）

![task](MissionCheck/diagrams/task_template.svg)

| 線 | 種類 | 多重性 | 程式證據 |
|---|---|---|---|
| Mission → Rover | 關聯（實線） | Rover 端 1 | `private Rover rover;` 欄位，建構子傳入 |
| Mission → MissionStep | 關聯（實線） | MissionStep 端 0..* | `private ArrayList<MissionStep> history;` |
| MissionLog → Rover | 相依（虛線） | — | runMission 的區域變數 `Rover rover = new Rover(...)` |
| MissionLog → Mission | 相依（虛線） | — | runMission 的區域變數 `mission`；printReplay／printSummary 的參數 |
| MissionLog → MissionStep | 相依（虛線） | — | printReplay 的區域變數 `MissionStep step = mission.getStep(i)` |

0..* 是模型允許的數量：空腳本或一開始就停止時是 0 筆；預設腳本剛好 3 筆只是這次的情況，不寫死。

## 4｜E1 SampleCase 初版

![samplecase](SampleCaseDesign/diagrams/samplecase_initial.svg)

| 需求句 | 初版對應 |
|---|---|
| 容量在建構時決定並修正到 1..8，新盒為空 | 建構子 `SampleCase(capacity : int)`，note 寫修正規則，count 初值 0 |
| 只接受正數且放得下的整批樣本；拒絕不改存量，呼叫端要知道成敗 | `store(amount : int) : boolean`；拒絕回 false、count 不變 |
| 能查容量、存量與剩餘空間 | `getCapacity()`、`getCount()`、`getFreeSpace()`，剩餘空間由 capacity − count 算出 |
| 一次卸空並回傳份數，空盒回傳 0 | `unload() : int` |
| 外部不能任意改寫存量 | capacity、count 皆 private，不提供 setter |

預測：容量 3，存 2 後再存 2 → 第二次失敗（false），存量維持 2。

## 5｜E2 模擬 AI 類別圖問題表

| # | 問題 | 違反哪句需求 | 哪個呼叫／情境看得出來 |
|---|---|---|---|
| 1 | `store(...) : void` | 呼叫端要知道成敗 | `boolean ok = box.store(2);` 無法編譯 |
| 2 | note 寫「直接累加、不檢查」 | 只接受放得下的整批；拒絕不改存量 | 容量 3 存 2 再存 2，存量變 4（E3 已用錯誤副本重現） |
| 3 | capacity、count 為 public | 外部不能任意改寫存量 | `box.count = -1;` 可以編譯，盒子狀態被破壞 |
| 4 | 缺 unload、缺剩餘空間與容量查詢 | 一次卸空並回傳份數；能查容量與剩餘空間 | `int n = box.unload();`、`box.getFreeSpace()` 無法編譯 |
| 5 | 建構沒有容量修正契約 | 容量修正到 1..8 | `new SampleCase(20)` 的容量無從判斷是否被修正 |

處理：以上全部拒絕，保留初版設計（boolean store、private 欄位、三個查詢、unload、建構修正）。

## 6｜F 課末檢核

1. MissionLog 沒有 Rover 欄位，仍在 runMission 以區域變數建立並使用 Rover（getEnergy 等），所以是相依而不是關聯。
2. 0..* 是所有合法任務允許的數量；空腳本可為 0 筆，長腳本可更多。3 只是預設腳本這一次的結果。
3. Rover 守住「成功／耗盡後不再改狀態」與各行動規則；Mission 守住「停止後不再讀、不再記」以及「指令 0 記錄後停止」。D3 反例顯示少了 Mission 的檢查，日誌就多出一筆「任務已停止」。
4. 不一定。若 `getHistory()` 回傳內部 ArrayList，外部可以 `mission.getHistory().clear()` 或 `add(...)` 竄改日誌；要看交出去的東西能不能被改。getStep 交出沒有 setter 的單筆快照才安全。
5. 複製整個 Rover 會讓 execute、scan、charge、停止判斷有兩份；之後修一條規則要改兩處，容易修一漏一（第七週繼承的動機）。

## 7｜選做：社團器材借用責任圖（只畫圖，不寫 Java）

![club_loan](SampleCaseDesign/diagrams/club_loan.svg)

| 類別 | 保存什麼 | 負責什麼 |
|---|---|---|
| Member | 社員編號、姓名 | 識別一位社員 |
| Equipment | 器材編號、名稱 | 識別一件器材 |
| Loan | 一位社員、一件器材、是否已歸還 | 一筆借用紀錄；建立後只能標記歸還 |
| Club | 社員、器材、全部借用紀錄 | 借出前檢查兩條規則、歸還、查詢未歸還數 |

用「借、還、再借」說明多重性（社員小明、器材相機 A）：

1. **借**：Club.lend(小明, 相機A) 建立 Loan#1。Loan#1 恰好連 1 位社員、1 件器材 → Loan 端寫 1。
2. **同時再借給別人**：Club.lend(小華, 相機A) 時 isLent(相機A) 為 true → 拒絕，不新增 Loan。「同一器材同時只借 1 人」是 lend 的行為檢查。
3. **還**：Club.giveBack(Loan#1) 只把 returned 設為 true，Loan#1 仍留在 loans（歷史永久保留）。
4. **再借**：小華再借相機 A 成功，建立 Loan#2。相機 A 現在連著 Loan#1、Loan#2 兩筆紀錄，以後還會更多 → Equipment 對 Loan 是 0..*，不是 0..1。
5. **第三件**：小明已有 2 筆未歸還時再借 → countOpenLoans(小明) >= 2，拒絕。但小明的歷史紀錄可以遠超過 2 筆 → Member 對 Loan 仍是 0..*，不是 0..2。

結論：「最多 2 件未歸還」「同時只借 1 人」限制的是**某一時刻未歸還的數量**，屬於行為約束，寫在 note 並由 Club.lend 檢查；連到歷史紀錄的多重性仍是 0..*。
