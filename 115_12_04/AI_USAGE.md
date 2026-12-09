# 第 9 週 AI 使用紀錄

姓名／學號：陳家柔／A110223043
工具及來源：真實 AI：Claude Code（VS Code 擴充功能）；E 段 ai/SampleReport.java 為教師模擬回覆（非真實 AI）

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 【Claude Code】完成第九週作業 | 實際提問：「幫我完成WEEK8跟9」 | 回覆：確認第八週已完成；依第九週投影片完成範例實驗、TODO 1–4、B4 與 C 段反例、E 段 ai-check、SampleBatch 課後作業、類別圖與報告草稿。採納：Rover 改 abstract 並 implements SampleSource；StandardRover 覆寫 exploreYield 回 2；SampleTray 實作介面回欄位；print 參數用 SampleSource | 由 Claude Code 在本機終端機編譯執行，本人檢視輸出：CompareMissions 6/5/3、8/6/2 與第八週相同；HeavyRoverTry 15 行相符；SampleReportDemo 6、4、0；SampleBatchDemo 5 行相符；見 LAB_REPORT B、C、課後作業 |
| 【教師模擬】核對共用報表的參數 | 人工草案：無參數的 `int getSamples()`，報表讀車與樣本盒，讀取不改狀態；驗收 6、4、0（Prompt 全文見 LAB_REPORT E1，未送出給真實 AI） | 回覆 `print(String, Rover)`：輸出格式與讀取寫法可用；參數型態 Rover 會排除樣本盒，拒絕 | 預測車能通過、盒不能。編譯：`SampleTray cannot be converted to Rover`（2 個錯誤）。只把參數改為 SampleSource，重跑得 6、4、0；[AI] 與 [fix] 兩個 commit |

## 我的反思

AI 的回覆對探測車完全正確，如果驗收只放一台車就會通過。把樣本盒和空盒放進驗收案例，型別錯誤才在編譯時暴露。參數型態要寫「需要的能力」（SampleSource），不是「目前手上的類別」（Rover）。
