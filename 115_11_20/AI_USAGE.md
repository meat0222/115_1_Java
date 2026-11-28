# 第七週 AI 使用紀錄

姓名／學號：陳家柔／A110223043
工具及來源：真實 AI：Claude Code（VS Code 擴充功能）；E 段 ai/HeavyRover.java 為教師模擬回覆（非真實 AI）

## 精簡紀錄

| 使用目的與Prompt摘要（註明來源） | 採納／拒絕與理由 | 本人驗證：預期、實際、證據位置 | 最終修改與commit |
|---|---|---|---|
| 【Claude Code】依第七週投影片完成 TODO 1–3、CargoRover 遷移、C 段實驗、六條路線與 LAB_REPORT 草稿 | 採納：spendEnergy 拒絕時不改狀態；explore、scan 改用三個 protected 方法；drill 先 isStopped 再 spendEnergy，成功才更新四項 | 由 Claude Code 在本機終端機編譯執行，本人檢視輸出：HeavyRoverTry 15 行全相符、CargoRoverTry 11 行全相符、六路線與投影片一致；見 LAB_REPORT D、遷移段 | HeavyRoverCheck、HomeWork |
| 【教師模擬】HeavyRover：父類別欄位 private 就在子類別再宣告一份 | 拒絕：getter 讀 Rover 那份、drill 改子類別那份，一個物件兩份狀態；另缺停止檢查與計次 | 預期鑽探後 12/3/1/1，AI 原文 20/0/0/1，共 10 行不符；修正後 15 行全相符；見 LAB_REPORT E2、E4 | 刪重複欄位、改用 protected 方法、補停止與計次；[AI] 與 [fix] 兩個 commit |
| 【Claude Code】E5 補強 Prompt 撰寫 | 採納：明列 protected 方法、狀態只一份、停止優先、拒絕不變、要求反例 | Prompt 未送出給真實 AI，沒有真實回覆可驗證 | LAB_REPORT E5 |

## 我的反思

「可以編譯」不代表對：AI 版能編譯、drill 也回「成功」，但 getter 讀到的狀態沒變，要靠 HeavyRoverTry 逐一比對四個狀態值才看得出來。子類別宣告同名欄位不會取代父類別欄位，而是多出一份。
