# 第八週設計說明：覆寫與多型基礎

## 1｜F1 類別圖（dispatch_practice）

![dispatch_practice](HeavyRoverCheck/diagrams/dispatch_practice.svg)

- Rover 新增 `# exploreYield() : int`（回 2），保留 `- explore() : String`。
- HeavyRover 以 @Override 覆寫 `# exploreYield()`（回 3）與 `+ execute(command : int)`（指令 4 交給 drill，其他交回 super.execute）。
- 繼承箭頭指向 Rover；Mission 的欄位仍是 Rover，不新增 Mission→HeavyRover。

產圖：`cmd /c "java -jar C:\Users\Meat\ClassTools\plantuml.jar -charset UTF-8 -tsvg -pipe < diagrams\dispatch_practice.puml > diagrams\dispatch_practice.svg"`

## 2｜流程在父類別，產量交給子類別

| 誰 | 負責 |
|---|---|
| Rover.execute | 停止檢查、指令分派 |
| Rover 的 private explore | 扣 6 格、加樣本、計次一次 |
| exploreYield() | 只回答「這台車一次得幾份」 |
| HeavyRover.exploreYield | 覆寫回 3 |
| HeavyRover.execute | 指令 4 → drill()；其餘 → super.execute(command) |

Mission 只認 Rover：`rover.execute(command)` 在編譯時看宣告型態 Rover（有 execute），執行時看實際物件，HeavyRover 就走覆寫版本。加新車種只要改新車自己，不用改 Mission。

## 3｜課後遷移：SurveyRover（路線 A）

需求：精細採樣車探索耗 6、只得 1 份；其他規則沿用。

- `SurveyRover extends Rover`，建構子 `super(energy, samples)`。
- 只覆寫 `@Override protected int exploreYield()` 回 1；不重複父類別狀態、不重寫 execute。
- 測試入口 SurveyRoverTry：一律以 Rover 參考接收、交給 Mission，不判斷車種。

| 案例 | 預期 | 實際 |
|---|---|---|
| 20/0，{1,1,2} | 6/3/3 任務未完成，3 步 | 相符 |
| 6/4，{1,3} | 0/5/1 任務成功，1 步 | 相符 |
| 5/0，execute(1) | 能源不足，5/0/0 | 相符 |
| 20/5，execute(1) | 任務已停止，20/5/0 | 相符 |
| 反例 20/0，{1,1,1} | 2/3/3 任務未完成 | 相符 |
| 比較：一般車 20/0，{1,1,2} | 6/5/3 任務成功，3 步 | 相符 |

反例能抓到什麼：若 Rover.explore 仍寫死 2（產量方法從未被呼叫）或覆寫沒生效，三次探索會得 6 份變成任務成功。已在副本把 Rover.explore 改回寫死 2 驗證：此行與前兩行都變「不符」。

產量較少不代表比較差：精細採樣三步內無法完成，是規格效果。
