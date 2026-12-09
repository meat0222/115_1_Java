# 115_1_Java

115 學年度第一學期 Java 課程作業。

| 資料夾 | 內容 |
|---|---|
| [115_09_18](115_09_18/) | HelloCourse |
| [115_10_02](115_10_02/) | GreetingApp |
| [115_10_30](115_10_30/) | 第四週：火星探測車任務日誌：陣列、ArrayList、Collections |
| [115_11_6](115_11_6/) | 第五週：任務日誌類別化：MissionStep、建構子、封裝、參考與快照 |
| [115_11_13](115_11_13/) | 第六週：用類別圖分配責任：Rover、Mission、UML 關聯與相依 |
| [115_11_20](115_11_20/) | 第七週：繼承與新增能力：HeavyRover、CargoRover |
| [115_11_27](115_11_27/) | 第八週：覆寫與多型基礎：exploreYield、指令 4、SurveyRover |
| [115_12_04](115_12_04/) | 第九週：抽象類別與介面：抽象 Rover、SampleSource 報表、SampleBatch |

JDK 8 需先建立輸出資料夾 `out`，再編譯 `javac -encoding UTF-8 -d out src/*.java`。
第六週起，每週依活動分成獨立資料夾（各自有 `src/`），進入該資料夾編譯執行。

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

## 第六週（115_11_13）

| 資料夾 | 執行入口 |
|---|---|
| RelationExample | RelationDemo |
| RoverCheck | RoverDemo |
| MissionCheck | MissionLog（`最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功`） |
| SampleCaseDesign | SampleCaseDemo |

說明見 [README](115_11_13/README.md)、[DESIGN.md](115_11_13/DESIGN.md)；實作紀錄 [LAB_REPORT.md](115_11_13/LAB_REPORT.md)、AI 使用紀錄 [AI_USAGE.md](115_11_13/AI_USAGE.md)。

## 第七週（115_11_20）

| 資料夾 | 執行入口 |
|---|---|
| InheritanceExample | MemberDemo |
| HeavyRoverCheck | HeavyRoverTry（十五行全相符）、MissionLog |
| AI_Check_Inheritance | HeavyRoverTry |
| HomeWork | CargoRoverTry |

說明見 [README](115_11_20/README.md)、[DESIGN.md](115_11_20/DESIGN.md)；實作紀錄 [LAB_REPORT.md](115_11_20/LAB_REPORT.md)、AI 使用紀錄 [AI_USAGE.md](115_11_20/AI_USAGE.md)。

## 第八週（115_11_27）

| 資料夾 | 執行入口 |
|---|---|
| OverrideExample | MemberDemo |
| HeavyRoverCheck | HeavyRoverTry、CompareMissions（一般車 6/5/3、重型車 8/6/2）、EdgeCaseTry、MissionLog |
| DrillMissionCheck | DrillMissionTry（十四行全相符） |
| AI_Check_Override | HeavyRoverTry |
| HomeWork | SurveyRoverTry |

說明見 [README](115_11_27/README.md)、[DESIGN.md](115_11_27/DESIGN.md)；實作紀錄 [LAB_REPORT.md](115_11_27/LAB_REPORT.md)、AI 使用紀錄 [AI_USAGE.md](115_11_27/AI_USAGE.md)。

## 第九週（115_12_04）

| 資料夾 | 執行入口 |
|---|---|
| AbstractInterfaceExample | ParcelDemo、ScaleDemo、FixtureDemo |
| AbstractRoverCheck | CompareMissions（一般車 6/5/3、重型車 8/6/2）、HeavyRoverTry、MissionLog、SampleReportDemo（6、4、0） |
| AI_Check_Interface | SampleReportDemo |
| HomeWork | SampleBatchDemo |

說明見 [README](115_12_04/README.md)、[DESIGN.md](115_12_04/DESIGN.md)；實作紀錄 [LAB_REPORT.md](115_12_04/LAB_REPORT.md)、AI 使用紀錄 [AI_USAGE.md](115_12_04/AI_USAGE.md)。
