# 115_11_20｜第七週：繼承與新增能力

每個活動是一個獨立資料夾（各自有 `src/`），可單獨開啟、編譯。

| 資料夾 | 內容 | 執行入口 |
|---|---|---|
| [InheritanceExample](InheritanceExample/) | 範例 B–C：Member、VipMember 的 extends、super、protected | MemberDemo |
| [HeavyRoverCheck](HeavyRoverCheck/) | D：TODO 1（spendEnergy 重構）、TODO 2–3（drillCount、drill）、舊任務路線；heavy_practice 繼承圖 | HeavyRoverTry、MissionLog |
| [AI_Check_Inheritance](AI_Check_Inheritance/) | E：模擬 AI HeavyRover（[AI] 原文與 [fix] 修正兩個 commit） | HeavyRoverTry |
| [HomeWork](HomeWork/) | 課後獨立遷移路線 A：CargoRover | CargoRoverTry |

- 設計、is-a 理由與遷移規格：[DESIGN.md](DESIGN.md)
- 實作紀錄：[LAB_REPORT.md](LAB_REPORT.md)；AI 使用紀錄：[AI_USAGE.md](AI_USAGE.md)

## 完成度

- HeavyRoverTry 十五行全「相符」；六條舊任務路線輸出不變
- AI_Check_Inheritance 修正後十五行全相符
- CargoRoverTry 十一行全相符

## 編譯與執行

```
cd HeavyRoverCheck
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out HeavyRoverTry
```

其他資料夾同樣方式。JDK：OpenJDK 1.8.0_302（Temurin）。
