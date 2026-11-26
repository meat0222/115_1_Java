# 第六週 AI 使用紀錄

| 欄位 | 本人紀錄 |
|---|---|
| 使用工具／方式 | 真實 AI 服務：Claude Code（VS Code 擴充功能）。E2 判讀的「模擬 AI 類別圖」為教師自編，但教材下載未附該圖，問題表依投影片示範與需求句整理 |
| 目的與提問摘要 | 完成 Mission TODO 1–3；教材下載缺 examples/，請 AI 依投影片規格重建 Battery、Lamp、Charger、RelationDemo、SampleCase、SampleCaseDemo；撰寫三份 puml 與選做 club_loan、DESIGN.md（責任表、關係證據、E2 問題表、F 檢核）、E4 Prompt 與 LAB_REPORT 草稿；下載 PlantUML 產生 SVG |
| 建議與本人處理 | 採納 run 的順序：先 isStopped、execute 後才建快照、指令 0 先記再停；lowestEnergy 以第一筆為起點、不用 0。與第七週 starter 內的教師完成版比對，三個方法邏輯相同。SampleCase 初版由 AI 起草（boolean store、private 欄位、getFreeSpace 由 capacity−count 算出、不提供 setter），本人對照 E1 需求句後採納。E2 拒絕 void store、public 欄位、直接累加、缺 unload／查詢、缺容量修正 |
| 本人實際驗證 | 由 Claude Code 在本機終端機（JDK 1.8.0_302）編譯執行，本人檢視輸出：六條路線全部與投影片 D3 表一致；D3 反例 {1,1,1,1} 多出「任務已停止」，恢復後消失；E3 錯誤副本超量存放=true、存量=4，恢復後 false／2；RelationDemo、RoverDemo、SampleCaseDemo 與投影片一致。四份 puml 以 PlantUML 1.2024.7 產生 SVG，預覽確認成員、線與多重性與程式一致。詳見 LAB_REPORT |

重建的 examples/ 六檔不是教師原始檔，只以投影片的規格與預期輸出為準。AI 寫的程式皆經編譯執行確認，未上傳個資、密碼或憑證。

## 我的反思

哪一句需求幫我判斷 AI 建議：「呼叫端要知道成敗」直接否定 `store : void`；「拒絕不改存量」配合超量反例，抓出「直接累加」的錯誤。

只看類別圖還不能證明什麼：圖只看得出欄位、方法簽名與可見性，方法裡是否真的檢查超量、停止後是否不再記錄，要靠反例實際執行才知道。D3 拿掉停止檢查後最終狀態仍是「任務成功」，只有日誌多一筆，說明只看結果也可能漏掉錯誤。
