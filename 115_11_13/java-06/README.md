# java-06｜第六週：用類別圖分配責任

## 四類別責任

| 類別 | 責任 |
|---|---|
| MissionStep | 一步行動後的只讀快照（command、energy、result） |
| Rover | 目前狀態與行動規則；成功或耗盡後拒絕行動 |
| Mission | 任務流程與歷史：執行腳本、記錄、返回、統計 |
| MissionLog | 程式入口：固定腳本、建立物件、印報表 |

設計細節與類別圖見 [DESIGN.md](DESIGN.md)。

## 檔案

- `src/`：starter 五檔（Mission、MissionLog、MissionStep、Rover、RoverDemo）＋ examples 六檔（Battery、Lamp、Charger、RelationDemo、SampleCase、SampleCaseDemo），共 11 檔。
  - 教材下載未附 examples/，這六檔依第六週投影片的類別圖、規則與預期輸出重建，輸出已與投影片核對一致。
- `diagrams/`：practice、task_template、samplecase_initial 的 .puml＋.svg；選做 club_loan。

## 入口

| 入口 | 內容 |
|---|---|
| MissionLog | 完整任務（預設腳本 {1,1,2}） |
| RoverDemo | 只示範 Rover |
| RelationDemo | 共享電池範例 |
| SampleCaseDemo | 樣本盒驗收 |

## 編譯與執行

在 java-06 目錄（JDK 8 需先建立 out）：

```
mkdir out
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
```

預設腳本結果：`最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功`、`電量百分比=30.0`。

JDK：本機 `java -version` 為 OpenJDK 1.8.0_302（Temurin）。
