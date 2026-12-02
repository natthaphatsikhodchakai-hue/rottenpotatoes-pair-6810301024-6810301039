# Review of docs/ai/l3-draft.md
Prepared by: Codex (AI). Pair verification: A reported that A and B accepted the review. Compared with docs/intent/movie-filter.md, the worksheet, and SMART.

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด หรือเก็บ |
|---|---|---|
| 16–17 `return every catalog movie whose rating equals that rating` | การแสดงหนังตรงกับเรตที่ผู้ใช้เลือกตรงกับ Intent และตรวจได้ด้วยรายการหนังที่มีทั้งเรตตรงและไม่ตรง | **เก็บ** หลักเกณฑ์ว่าแสดงหนังที่ตรงกับเรตที่เลือกและไม่แสดงหนังเรตอื่น |
| 18, 34, 41, 93 `exactly one rating per call` | ร่างตอบคำถามเรื่องเลือกหลายเรตแทนลูกค้า และ `per call` เป็นรายละเอียดของการเรียกโค้ด | **แก้** เขียนพฤติกรรมจากมุมผู้ใช้ และถาม customer proxy ว่าเลือกหลายเรตพร้อมกันได้ไหม |
| 19–20, 54, 73, 76–77 `ordered by release date, newest first` | ลูกค้าขอให้เห็นหนังใหม่ก่อน แต่ยังไม่ได้บอกว่าใช้วันที่อะไร และร่างสมมติว่ารายการที่กรองแล้วต้องเรียงแบบเดียวกัน | **แก้** เก็บการเรียงหนังใหม่เป็น Story 2 ถามว่า newest หมายถึงวันไหนและใช้กับรายการใด ก่อนกำหนดลำดับที่คาดในเทสต์ |
| 21, 78, 100 `relative order shall be deterministic` | ร่างเพิ่มข้อกำหนดเกี่ยวกับลำดับเมื่อวันเท่ากัน โดย Intent ยังไม่ได้ระบุ | **ตัด** ออกจากเกณฑ์รอบนี้ หากลูกค้าระบุว่าลำดับกรณีวันซ้ำสำคัญ ค่อยตกลงกติกาที่ทดสอบได้ |
| 22, 40, 57–61, 92 `return an empty list and shall not throw an exception` | ร่างเลือก empty list แทนลูกค้า และอธิบายด้วย exception ซึ่งผู้ใช้ไม่ได้เห็นเป็นเกณฑ์โดยตรง | **แก้** ถามว่าผู้ใช้ควรเห็นอะไรเมื่อไม่มีหนังตรงเรต แล้วเขียนผลที่สังเกตได้เป็น Then หลังได้คำตอบ |
| 23, 39, 63–67 `error that names the five allowed ratings` | Intent ไม่ได้ขอให้พิมพ์เรตนอกชุดหรือให้ระบบแสดงข้อความผิดพลาดพร้อมรายชื่อเรต | **ตัด** scenario และเกณฑ์ที่เพิ่มสำหรับเรตนอกชุดออกจากขอบเขตที่เสนอ |
| 25 `shall not require a login` | ตรงกับข้อจำกัดเรื่องล็อกอินและข้อมูลส่วนตัว แต่ร่างตกข้อจำกัดเรื่องโปรไฟล์อายุและระบบแนะนำ | **แก้** คงข้อเดิมและระบุข้อจำกัดเรื่องโปรไฟล์อายุกับระบบแนะนำให้ครบ |
| 80–88 `Story 3: Clear empty result` | เหตุการณ์ไม่มีหนังตรงเรตเกิดจากการกรองใน Story 1 จึงใช้เป็นเกณฑ์ทดสอบของการกรองได้ | **แก้** ย้ายเป็น sad path ของ Story 1 แล้วนำเสนอเป็นบัตร sad path แยกสำหรับตรวจร่วมกัน |

Kept: เกณฑ์ที่แสดงเฉพาะหนังตรงกับเรตที่เลือก (บรรทัด 16–17) เพราะตรงกับสิ่งที่ลูกค้าต้องการและเทสต์จากผลลัพธ์ได้
Counts: แก้ 5 ตัด 2 เก็บ 1
Customer proxy: รอการยืนยันบัตรและบันทึกชื่อผู้ยืนยันกับวันที่จากการคุยจริง

Course example (L3 slides, pages 10 and 14), used provisionally:
- Select one rating at a time.
- When nothing matches, show an empty list and the message "No movies with this rating" in the Lo-Fi. The domain scenario checks that there are no movies.
- The example sort card includes newest-first and alphabetical ordering.
