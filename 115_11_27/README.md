# 115_11_27｜第八週：覆寫與多型基礎

每個活動是一個獨立資料夾（各自有 `src/`），可單獨開啟、編譯。

| 資料夾 | 內容 | 執行入口 |
|---|---|---|
| [OverrideExample](OverrideExample/) | 範例 B–C：describe() 覆寫、@Override、父類別參考 | MemberDemo |
| [HeavyRoverCheck](HeavyRoverCheck/) | D：TODO 1–3（exploreYield、CompareMissions）、D5 邊界與反例；dispatch_practice 類別圖 | HeavyRoverTry、CompareMissions、EdgeCaseTry、MissionLog |
| [DrillMissionCheck](DrillMissionCheck/) | D6：TODO 4，任務腳本指令 4 | DrillMissionTry |
| [AI_Check_Override](AI_Check_Override/) | E：模擬 AI 的 private explore（[AI] 原文與 [fix] 修正兩個 commit） | HeavyRoverTry |
| [HomeWork](HomeWork/) | 課後作業路線 A：SurveyRover | SurveyRoverTry |

- 設計與遷移規格：[DESIGN.md](DESIGN.md)
- 實作紀錄：[LAB_REPORT.md](LAB_REPORT.md)；AI 使用紀錄：[AI_USAGE.md](AI_USAGE.md)
- 教材下載的 starter 只附 CompareMissions.java。Mission、MissionStep、MissionLog 依投影片「與第七週逐位元組相同」取自第七週；Rover、HeavyRover、HeavyRoverTry 由第七週完成版依投影片修改；DrillMissionTry 依投影片 D6 規格與答案表重建。

## 完成度

- HeavyRoverTry 15 行、DrillMissionTry 14 行、SurveyRoverTry 6 行全「相符」
- CompareMissions：一般車 6/5/3、重型車 8/6/2，皆任務成功
- AI_Check_Override 修正後 15 行全相符

## 編譯與執行

```
cd HeavyRoverCheck
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out CompareMissions
```

其他資料夾同樣方式。JDK：OpenJDK 1.8.0_302（Temurin）。
