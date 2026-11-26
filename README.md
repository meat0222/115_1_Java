# 115_1_Java

115 學年度第一學期 Java 課程作業。

| 資料夾 | 內容 |
|---|---|
| [115_09_18](115_09_18/) | HelloCourse |
| [115_10_02](115_10_02/) | GreetingApp |
| [115_10_30](115_10_30/) | 第四週：火星探測車任務日誌：陣列、ArrayList、Collections |
| [115_11_6](115_11_6/) | 第五週：任務日誌類別化：MissionStep、建構子、封裝、參考與快照 |
| [115_11_13](115_11_13/) | 第六週：用類別圖分配責任：Rover、Mission、UML 關聯與相依 |
| [115_11_20](115_11_20/) | 第七週：繼承與新增能力（HeavyRover、CargoRover）；第八週：覆寫與多型基礎（exploreYield、指令 4、SurveyRover） |

JDK 8 需先建立輸出資料夾 `out`，再編譯 `javac -encoding UTF-8 -d out src/*.java`。

## 第四週

```
cd 115_10_30/java-04
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
```

預設腳本 {1,1,2} 的結果：`final energy=6, samples=5, actionCount=3 -> SUCCESS`。
實作紀錄見 [LAB_REPORT.md](115_10_30/LAB_REPORT.md)，AI 使用紀錄見 [AI_USAGE.md](115_10_30/AI_USAGE.md)。

## 第五週

```
cd 115_11_6
mkdir out
javac -encoding UTF-8 -d out *.java
java -cp out MissionLog
```

實作紀錄見 [LAB_REPORT.md](115_11_6/LAB_REPORT.md)，AI 使用紀錄見 [AI_USAGE.md](115_11_6/AI_USAGE.md)。

## 第六週

```
cd 115_11_13/java-06
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
```

其他入口：RoverDemo、RelationDemo、SampleCaseDemo。預設腳本結果：`最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功`。
說明見 [java-06/README.md](115_11_13/java-06/README.md)、類別圖與責任表見 [DESIGN.md](115_11_13/java-06/DESIGN.md)；
實作紀錄 [LAB_REPORT.md](115_11_13/LAB_REPORT.md)、AI 使用紀錄 [AI_USAGE.md](115_11_13/AI_USAGE.md)。

## 第七週

```
cd 115_11_20/java-07
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out HeavyRoverTry
```

其他入口：MemberDemo、MissionLog、CargoRoverTry；`ai-check/` 需單獨編譯。HeavyRoverTry 十五行全「相符」。
說明見 [java-07/README.md](115_11_20/java-07/README.md)、[DESIGN.md](115_11_20/java-07/DESIGN.md)；
實作紀錄 [LAB_REPORT.md](115_11_20/LAB_REPORT.md)、AI 使用紀錄 [AI_USAGE.md](115_11_20/AI_USAGE.md)。

## 第八週

```
cd 115_11_20/java-08
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out CompareMissions
```

其他入口：MemberDemo、MissionLog、HeavyRoverTry、DrillMissionTry、SurveyRoverTry；`ai-check/` 需單獨編譯。
CompareMissions 結果：一般車 `6/5/3 任務成功`、重型車 `8/6/2 任務成功`。
說明見 [java-08/README.md](115_11_20/java-08/README.md)、[DESIGN.md](115_11_20/java-08/DESIGN.md)；
實作紀錄 [LAB_REPORT_week08.md](115_11_20/LAB_REPORT_week08.md)、AI 使用紀錄 [AI_USAGE_week08.md](115_11_20/AI_USAGE_week08.md)。
