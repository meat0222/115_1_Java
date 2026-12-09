# 第九週設計說明：抽象類別與介面

## 1｜類別圖（TODO 1–4 完成後）

![abstract_rover](AbstractRoverCheck/diagrams/abstract_rover.svg)

- Rover 改為 «abstract»，`# {abstract} exploreYield()` 為斜體；並以虛線空心三角實作 SampleSource。
- StandardRover、HeavyRover 以實線空心三角繼承 Rover，各自覆寫 exploreYield（回 2、回 3）。
- SampleTray 只實作 SampleSource，和 Rover 之間沒有線。
- Mission → Rover 不變；SampleReport ⇢ SampleSource（print 的參數型態）。

產圖：`cmd /c "java -jar C:\Users\Meat\ClassTools\plantuml.jar -charset UTF-8 -tsvg -pipe < diagrams\abstract_rover.puml > diagrams\abstract_rover.svg"`

## 2｜第八週 → 第九週

| 類別 | 第八週 | 第九週 | 為什麼 |
|---|---|---|---|
| Rover | 普通類別；exploreYield() 預設回 2 | abstract；exploreYield() 抽象；implements SampleSource | 新車種忘了交代產量就編譯不過；讓報表能讀車 |
| StandardRover | 無（直接 new Rover） | 新增，覆寫回 2 | 抽象類別不能 new，一般車要有自己的具體類別 |
| HeavyRover、Mission、MissionStep | — | 不變 | HeavyRover 本來就有覆寫；Mission 欄位仍可宣告為抽象型態 Rover |
| MissionLog、CompareMissions | new Rover(...) | new StandardRover(...) | 唯一受抽象化影響的建立點 |
| SampleSource、SampleTray、SampleReport | 無 | 新增 | 讓不是探測車的樣本盒也能接同一份報表 |

## 3｜抽象類別 vs 介面

| | 抽象類別 Rover | 介面 SampleSource |
|---|---|---|
| 回答 | 「是什麼」：共同狀態＋共同流程 | 「能做什麼」：一個共同操作 |
| 誰使用 | Mission（需要整套探測車行為） | SampleReport（只需讀一個數） |
| 關鍵字 | extends，只能一個 | implements，可以多個 |

樣本盒沒有能源、不會探索，若 `SampleTray extends Rover`，它會帶著 execute、spendEnergy，Mission 還能拿它跑任務——能編譯但不合理。所以只讓它實作 SampleSource。

## 4｜課後作業：SampleBatch

![sample_batch](HomeWork/diagrams/sample_batch.svg)

- `SampleBatch implements SampleSource`，兩個 final 欄位 firstCount、secondCount，getSamples() 回兩批合計。
- SampleReport.print 不新增、不修改；Rover、SampleTray 的結果不變。
