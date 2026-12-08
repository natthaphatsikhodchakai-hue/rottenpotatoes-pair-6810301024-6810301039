# Review of docs/ai/l4-testcases.md
Reviewers: natthaphatsikhodchakai-hue and GunCodarith. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 22: TC-14 isAllowed(1968-11-01, null) -> false | @return ของ isAllowed สัญญาเฉพาะกรณี true ร่างคาดเดา false | แก้ contract แล้วเก็บ |
| 24: TC-16 isAllowed(1968-11-01, PG) -> true                                              | ซ้ำ partition มี rating (RT2) กับ TC-15                                                   | ตัด               |
| 34: TC-26 isAllowed(null, G) -> NullPointerException                                                                                         | ตรงตาม @throws แม้ส่ง rating มาด้วย                                                                                      | เก็บ               |
| ไม่มี (ส่วนที่ 3 บรรทัด 58–77)                                                                                                                                            | ส่วนที่ 3 ไม่ได้ระบุกรณีที่ @return ของ isAllowed ไม่สัญญากรณี false                                                                                                                 | เพิ่ม            |
    
Kept: TC-26 (บรรทัด 34) เพราะตรงตาม @throws ของ contract ที่ releaseDate เป็น null ต้องโยน NullPointerException แม้มี rating
Counts: แก้ 1 ตัด 1 เพิ่ม 1 เก็บ 1
Contract changed: แก้ @return ของ isAllowed จาก "true if" เป็น "true if and only if"