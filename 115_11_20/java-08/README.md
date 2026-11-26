# java-08｜第八週：覆寫與多型基礎

## 完成度

- TODO 1：Rover.explore 改用 exploreYield()
- TODO 2：HeavyRover 覆寫 exploreYield() 回 3
- TODO 3：CompareMissions 兩車各自任務、兩段報表
- TODO 4：HeavyRover 覆寫 execute，指令 4 交給 drill
- HeavyRoverTry 15 行、DrillMissionTry 14 行全「相符」
- 課後遷移：路線 A SurveyRover＋SurveyRoverTry（6 行全相符）
- E 段 ai-check：模擬 AI HeavyRover 最小修正後 15 行全相符

## 檔案

- `src/`：examples 3 檔（Member、VipMember、MemberDemo）＋ starter 8 檔（Rover、HeavyRover、HeavyRoverTry、CompareMissions、DrillMissionTry、Mission、MissionStep、MissionLog）＋ 遷移 2 檔（SurveyRover、SurveyRoverTry）。
  - 教材下載的 starter 只附 CompareMissions.java。Mission、MissionStep、MissionLog 依投影片「與第七週逐位元組相同」取自第七週 starter；Rover、HeavyRover、HeavyRoverTry 由第七週完成版依投影片修改；DrillMissionTry 依投影片 D6 規格與答案表重建。
- `experiments/EdgeCaseTry.java`：D5 邊界案例與本人反例。
- `ai-check/`：本人的 Rover、HeavyRoverTry、修正後的模擬 AI HeavyRover，單獨編譯。
- `diagrams/`：dispatch_practice.puml＋.svg。設計見 [DESIGN.md](DESIGN.md)。

## 入口

MemberDemo、MissionLog、HeavyRoverTry、CompareMissions、DrillMissionTry、SurveyRoverTry（D5：EdgeCaseTry）。

## 編譯與執行

在 java-08（JDK 8 需先建 out）：

```
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out CompareMissions
```

D5：`javac -encoding UTF-8 -d out src/*.java experiments/EdgeCaseTry.java`，再 `java -cp out EdgeCaseTry`。
ai-check：進入 ai-check 後 `javac -encoding UTF-8 -d out *.java`、`java -cp out HeavyRoverTry`。

JDK：本機 OpenJDK 1.8.0_302（Temurin）。
