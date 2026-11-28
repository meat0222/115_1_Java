# 第八週 AI 使用紀錄

姓名／學號：陳家柔／A110223043
工具及來源：真實 AI：Claude Code（VS Code 擴充功能）；E 段 ai/HeavyRover.java 為教師模擬回覆（非真實 AI）

| 使用目的與Prompt摘要（註明來源） | 採納／拒絕與理由 | 本人驗證：預期、實際、證據位置 | 最終修改與commit |
|---|---|---|---|
| 【Claude Code】依第八週投影片完成 TODO 1–4、B／C 實驗、D5 邊界與反例、SurveyRover 遷移、UML 與 LAB_REPORT 草稿；教材下載的 starter 只附 CompareMissions，其餘依投影片從第七週完成版補齊、DrillMissionTry 依 D6 規格重建 | 採納：explore 改呼叫 exploreYield；HeavyRover 以 @Override 覆寫 exploreYield 回 3 與 execute（4 → drill，其他 super.execute）；CompareMissions 用 Rover 參考、不判斷車種 | 由 Claude Code 在本機終端機編譯執行，本人檢視輸出：HeavyRoverTry 15 行、DrillMissionTry 14 行、SurveyRoverTry 6 行全相符；CompareMissions 兩段報表與投影片一致；見 LAB_REPORT D、課後作業 | HeavyRoverCheck、DrillMissionCheck、HomeWork |
| 【教師模擬】「在子類別加同名 private explore，execute 就會自動使用它」 | 拒絕：private 方法不能覆寫，Rover.execute 只呼叫 Rover 自己的 explore | 預測 samples 為 5；實際 HeavyRoverTry 2 行不符（探索後 6/5/2/1，預期 6/6/2/1）；加 @Override 得 `method does not override` 錯誤；見 LAB_REPORT E2、E3 | 刪 private explore，改 @Override exploreYield 回 3；重測 15 行全相符；[AI] 與 [fix] 兩個 commit |
| 【Claude Code】E5 補強 Prompt | 採納：寫明精確簽名與 @Override、禁止改狀態、附預期案例 | Prompt 未送出給真實 AI | LAB_REPORT E5 |

## 我的反思

「能編譯、任務也成功」不代表符合需求：5 份和 6 份都達標，只有比對精確的 samples 才看得出 AI 的 private explore 根本沒被呼叫。@Override 讓這種錯在編譯時就暴露。
