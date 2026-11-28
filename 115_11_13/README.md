# 115_11_13｜第六週：用類別圖分配責任

每個活動是一個獨立資料夾（各自有 `src/`），可單獨用 IntelliJ IDEA 或命令列開啟、編譯。

| 資料夾 | 內容 | 執行入口 |
|---|---|---|
| [RelationExample](RelationExample/) | 範例 B–C：Battery、Lamp、Charger 的關聯、相依與共享電池 | RelationDemo |
| [RoverCheck](RoverCheck/) | D1：本週提供的 Rover，單獨觀察 | RoverDemo |
| [MissionCheck](MissionCheck/) | D2–D3：Mission TODO 1–3 與完整任務；練習圖 practice、task_template | MissionLog |
| [SampleCaseDesign](SampleCaseDesign/) | E：樣本盒設計、超量反例；samplecase_initial 與選做 club_loan 圖 | SampleCaseDemo |

- 設計、責任表與類別圖：[DESIGN.md](DESIGN.md)
- 實作紀錄：[LAB_REPORT.md](LAB_REPORT.md)；AI 使用紀錄：[AI_USAGE.md](AI_USAGE.md)
- 教材下載未附 examples/，RelationExample 與 SampleCaseDesign 的程式依第六週投影片規格與預期輸出重建，輸出已核對一致。

## 四類別責任

| 類別 | 責任 |
|---|---|
| MissionStep | 一步行動後的只讀快照（command、energy、result） |
| Rover | 目前狀態與行動規則；成功或耗盡後拒絕行動 |
| Mission | 任務流程與歷史：執行腳本、記錄、返回、統計 |
| MissionLog | 程式入口：固定腳本、建立物件、印報表 |

## 編譯與執行

進入任一活動資料夾（JDK 8 需先建 out），例如：

```
cd MissionCheck
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
```

預設腳本結果：`最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功`。JDK：OpenJDK 1.8.0_302（Temurin）。
