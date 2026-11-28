# 第七週設計說明：繼承與新增能力

## 1｜繼承圖（heavy_practice）

![heavy_practice](HeavyRoverCheck/diagrams/heavy_practice.svg)

- `Rover <|-- HeavyRover`：空心三角形指向父類別 Rover。
- Rover 補三個本週新增的 protected 方法（UML 用 `#`）：spendEnergy、addSamples、countAction。
- HeavyRover 只列新增成員：兩個 static 常數（底線）、drillCount、建構子、getDrillCount、drill；繼承來的 execute、getter 不重畫。
- Mission 仍只關聯 Rover（`Mission --> "1" Rover`），不畫 Mission→HeavyRover：Mission 程式沒有用到 HeavyRover。

產圖：`cmd /c "java -jar C:\Users\Meat\ClassTools\plantuml.jar -charset UTF-8 -tsvg -pipe < diagrams\heavy_practice.puml > diagrams\heavy_practice.svg"`

## 2｜D1 is-a 或 has-a

| 類別 | 關係 | 理由 |
|---|---|---|
| VipMember 與 Member | is-a（繼承） | VIP 是一種會員，購物得點規則也適用 |
| HeavyRover 與 Rover | is-a（繼承） | 重型探測車是一種探測車，探索、掃描、充電、停止規則都適用 |
| Mission 與 Rover | has-a（欄位） | 任務「使用」一台車，任務不是車 |
| Mission 與 MissionStep | has-a（欄位） | 任務有 0..* 筆紀錄 |

若寫 `Mission extends Rover`，`mission.execute(1)`、`mission.getEnergy()` 都會變成合法，但任務不是一台車。

## 3｜一份狀態的設計

- energy、samples、actionCount 只在 Rover 宣告一次（private）。HeavyRover 透過 `super(energy, samples)` 交給 Rover 保存，只新增自己的 drillCount。
- 子類別要改父類別狀態，用 Rover 提供的 protected 方法：
  - `spendEnergy(amount)`：amount <= 0 或超過目前能源 → false、不變；否則扣能源回 true。
  - `addSamples(amount)`：只接受正數。
  - `countAction()`：行動次數 +1。
- 三個方法只負責一小塊，不會自動檢查停止或計次。drill 是新入口、不經過 execute，所以要自己先檢查 isStopped。

## 4｜課後獨立遷移：CargoRover（路線 A）

規格：
- `CargoRover extends Rover`，建構子第一行 `super(energy, samples)`。
- `private int cargo` 初始 0，`getCargo()`；容量固定 3（`CAPACITY`），貨物不是科學樣本。
- `load(amount)`：已停止 → 任務已停止；amount <= 0 或 amount > CAPACITY − cargo → 已拒絕；其餘 cargo += amount 回成功。
- 裝貨不耗能源、不加樣本、不加 actionCount；不覆寫 Rover 任何方法。

測試（CargoRoverTry，11 行全相符）：

| 案例 | 預期 | 類型 |
|---|---|---|
| (20,0) load(2)、load(2)、load(1) | 成功/2、已拒絕/2、成功/3 | 正常／拒絕／剛好滿載 |
| 接著 load(0) | 已拒絕/3 | 邊界 |
| 原有三個 getter | 20/0/0 | 不改父類別狀態 |
| (0,0) load(1) | 任務已停止/0 | 停止（耗盡） |
| (20,5) load(1) | 任務已停止/0 | 停止（達標） |
| load(-1) | 已拒絕/0 | 負數 |
| load(3) 再 load(1) | 成功/3、已拒絕/3 | 一次裝滿、滿載拒絕 |
| 裝滿後 execute(1) | 成功/14/2/1/3 | 繼承的探索仍正常 |

## 5｜E3 模擬 AI 的兩份狀態

一個 HeavyRover 物件（不是兩台車）裡有兩份 energy／samples：

| 動作 | Rover 那份 能源/樣本/行動 | 子類別那份 能源/樣本 | getter 讀到 |
|---|---|---|---|
| new HeavyRover(20, 0) | 20 / 0 / 0 | 20 / 0 | 20 / 0 / 0 |
| drill() | 20 / 0 / 0（沒動） | 12 / 3 | 20 / 0 / 0 |
| execute(1) | 14 / 2 / 1 | 12 / 3（沒動） | 14 / 2 / 1 |

getEnergy()、getSamples() 寫在 Rover 裡，只讀 Rover 那份；AI 的 drill 改的是子類別那份。子類別宣告同名欄位不會取代父類別欄位，而是多一份。
