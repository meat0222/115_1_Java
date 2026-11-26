# java-07｜第七週：繼承與新增能力

## 完成度

- TODO 1：Rover.spendEnergy，並用它重構 explore、scan（charge 不改）
- TODO 2、3：HeavyRover 的 drillCount 與 drill
- HeavyRoverTry 十五行全「相符」；六條舊任務路線輸出不變
- 課後獨立遷移：路線 A CargoRover＋CargoRoverTry（11 行全相符）
- E 段 ai-check：模擬 AI HeavyRover 的最小修正，HeavyRoverTry 十五行全相符

## 檔案

- `src/`：examples 3 檔（Member、VipMember、MemberDemo）＋ starter 6 檔（Rover、HeavyRover、HeavyRoverTry、Mission、MissionStep、MissionLog）＋ 自己的 2 檔（CargoRover、CargoRoverTry），共 11 檔。
- `ai-check/`：完成的 Rover、修正後的 AI HeavyRover、HeavyRoverTry。與 src 分開編譯（兩邊都有 HeavyRover）。
- `diagrams/`：heavy_practice.puml＋.svg。
- 設計與規格見 [DESIGN.md](DESIGN.md)。

## 入口

| 入口 | 內容 |
|---|---|
| MemberDemo | 會員繼承範例 |
| MissionLog | 完整任務（預設 {1,1,2}） |
| HeavyRoverTry | HeavyRover 十五行檢查 |
| CargoRoverTry | CargoRover 檢查 |

## 編譯與執行

在 java-07（JDK 8 需先建 out）：

```
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out HeavyRoverTry
```

ai-check 單獨編譯：

```
cd ai-check
mkdir out
javac -encoding UTF-8 -d out *.java
java -cp out HeavyRoverTry
```

JDK：本機 OpenJDK 1.8.0_302（Temurin）。
