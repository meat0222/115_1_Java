# 115_12_04｜第九週：抽象類別與介面

每個活動是一個獨立資料夾（各自有 `src/`），可單獨開啟、編譯。

| 資料夾 | 內容 | 執行入口 |
|---|---|---|
| [AbstractInterfaceExample](AbstractInterfaceExample/) | 第一部分範例一～三：抽象類別 Parcel、介面 Weighable、巢狀與匿名類別 | ParcelDemo、ScaleDemo、FixtureDemo |
| [AbstractRoverCheck](AbstractRoverCheck/) | A–C：TODO 1–4（StandardRover、抽象 Rover、SampleSource、SampleTray、SampleReport）；類別圖 | MissionLog、CompareMissions、HeavyRoverTry、SampleReportDemo |
| [AI_Check_Interface](AI_Check_Interface/) | E：模擬 AI 的 `print(String, Rover)`（[AI] 原文與 [fix] 修正兩個 commit） | SampleReportDemo |
| [HomeWork](HomeWork/) | 課後作業：SampleBatch 接上同一份報表＋選做匿名來源；類別圖 | SampleBatchDemo |

- 設計說明：[DESIGN.md](DESIGN.md)
- 實作紀錄：[LAB_REPORT.md](LAB_REPORT.md)；AI 使用紀錄：[AI_USAGE.md](AI_USAGE.md)
- starter 12 檔取自教材 `week09/starter/`，範例 9 檔取自 `week09/examples/`。

## 完成度

- CompareMissions：一般車 6/5/3、重型車 8/6/2，與第八週基準相同；HeavyRoverTry 15 行全相符
- SampleReportDemo：`重型探測車 樣本數=6`、`樣本盒 樣本數=4`、`空盒 樣本數=0`
- AI_Check_Interface 修正後同樣印 6、4、0
- SampleBatchDemo：比對 5 行全相符

## 編譯與執行

```
cd AbstractRoverCheck
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out SampleReportDemo
```

其他資料夾同樣方式。JDK：OpenJDK 1.8.0_302（Temurin）。
