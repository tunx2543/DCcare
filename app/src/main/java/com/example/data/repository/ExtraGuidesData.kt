package com.example.data.repository

import com.example.data.model.DailyTip
import com.example.data.model.FirstAidGuide
import com.example.data.model.FoodItem
import com.example.data.model.FoodSafetyLevel
import com.example.data.model.PetSpecies
import com.example.data.model.SeverityLevel
import com.example.data.model.VaccineScheduleItem

object ExtraGuidesData {
    val dailyTips: List<DailyTip> = listOf(
        DailyTip(
            id = "tip_1",
            title = "เช็กความชุ่มชื้นของเหงือกและจมูก",
            body = "เหงือกสุขภาพดีควรมีสีชมพูระเรื่อและชุ่มชื้น หากกดเบาๆ แล้วปล่อย สีชมพูควรกลับมาภายใน 2 วินาที",
            species = PetSpecies.ALL
        ),
        DailyTip(
            id = "tip_2",
            title = "เปลี่ยนน้ำดื่มอย่างน้อยวันละ 1–2 ครั้ง",
            body = "น้ำที่วางไว้นานจะมีคราบเมือกและแบคทีเรีย การล้างชามด้วยน้ำอุ่นทุกวันช่วยลดกลิ่นและกระตุ้นให้ดื่มมากขึ้น",
            species = PetSpecies.CAT
        ),
        DailyTip(
            id = "tip_3",
            title = "หลีกเลี่ยงพื้นร้อนตอนบ่าย",
            body = "ก่อนพาเดิน ลองวางหลังมือบนพื้นถนน 5 วินาที ถ้าร้อนจนมือทนไม่ได้ อุ้งเท้าน้องหมาก็อาจพองได้เช่นกัน",
            species = PetSpecies.DOG
        )
    )

    val foods: List<FoodItem> = listOf(
        FoodItem("f_choc", "ช็อกโกแลต / โกโก้", PetSpecies.ALL, FoodSafetyLevel.TOXIC, "มีสารธีโอโบรมีนและคาเฟอีน ทำให้หัวใจเต้นผิดจังหวะ อาเจียน ชัก และอาจเสียชีวิต", "ห้ามให้เด็ดขาดทุกปริมาณ"),
        FoodItem("f_onion", "หัวหอม / กระเทียม / ต้นหอม", PetSpecies.ALL, FoodSafetyLevel.TOXIC, "ทำลายเม็ดเลือดแดง ทำให้เกิดภาวะโลหิตจางรุนแรง ทั้งแบบดิบ สุก และแบบผง", "ห้ามปรุงรวมในอาหารสัตว์"),
        FoodItem("f_grape", "องุ่น / ลูกเกด", PetSpecies.ALL, FoodSafetyLevel.TOXIC, "อาจก่อให้เกิดภาวะไตวายเฉียบพลันในสุนัขและเป็นอันตรายต่อแมว", "ห้ามให้แม้เพียง 1–2 ผล"),
        FoodItem("f_xylitol", "ไซลิทอล (สารให้ความหวาน)", PetSpecies.DOG, FoodSafetyLevel.TOXIC, "พบในหมากฝรั่ง ลูกอม และเบเกอรี่สูตรไร้น้ำตาล ทำให้น้ำตาลในเลือดตกฮวบและตับวาย", "ห้ามให้เด็ดขาด"),
        FoodItem("f_caffeine", "กาแฟ / ชา / เครื่องดื่มชูกำลัง", PetSpecies.ALL, FoodSafetyLevel.TOXIC, "กระตุ้นหัวใจและระบบประสาทเกินขนาด ทำให้กระสับกระส่าย หายใจเร็ว และชัก", "ห้ามให้ทุกชนิด"),
        FoodItem("f_alcohol", "แอลกอฮอล์ / แป้งขนมปังดิบ", PetSpecies.ALL, FoodSafetyLevel.TOXIC, "เป็นพิษต่อระบบประสาทและตับ แป้งดิบจะพองตัวและผลิตก๊าซในกระเพาะ", "เก็บให้พ้นระยะเอื้อม"),
        FoodItem("f_lily", "ดอกลิลลี่ (พืชประดับ)", PetSpecies.CAT, FoodSafetyLevel.TOXIC, "แม้เพียงละอองเกสรหรือน้ำในแจกันก็ทำให้แมวเกิดไตวายเฉียบพลันได้", "หลีกเลี่ยงการปลูกหรือวางในบ้านที่มีแมว"),
        FoodItem("f_macadamia", "ถั่วแมคคาเดเมีย", PetSpecies.DOG, FoodSafetyLevel.TOXIC, "ทำให้อ่อนแรง ขาหลังไม่มีแรง สั่น และอาเจียนภายใน 12 ชั่วโมง", "ห้ามให้เด็ดขาด"),
        FoodItem("f_chicken", "อกไก่ต้มสุกไม่ปรุงรส", PetSpecies.ALL, FoodSafetyLevel.SAFE, "แหล่งโปรตีนย่อยง่าย ไขมันต่ำ เหมาะสำหรับเสริมมื้ออาหารหรือช่วงพักฟื้น", "ต้มสุก ฉีกชิ้นเล็ก ไม่มีหนังและกระดูก"),
        FoodItem("f_pumpkin", "ฟักทองต้มสุก", PetSpecies.ALL, FoodSafetyLevel.SAFE, "อุดมด้วยไฟเบอร์และเบตาแคโรทีน ช่วยปรับสมดุลการขับถ่ายทั้งท้องผูกและท้องเสียเล็กน้อย", "นึ่งหรือต้มเปล่า ไม่เติมเกลือหรือน้ำตาล"),
        FoodItem("f_salmon", "ปลาแซลมอนปรุงสุก", PetSpecies.ALL, FoodSafetyLevel.SAFE, "มีกรดไขมันโอเมก้า-3 ช่วยบำรุงผิวหนัง ขน และข้อต่อ", "ต้องสุกสนิท ก้างออกหมด และไม่ปรุงรส"),
        FoodItem("f_carrot", "แครอทต้มหรือหั่นชิ้นเล็ก", PetSpecies.DOG, FoodSafetyLevel.SAFE, "แคลอรีต่ำ อุดมด้วยไฟเบอร์และวิตามินเอ ใช้เป็นขนมทดแทนได้", "หั่นพอดีคำป้องกันติดคอ"),
        FoodItem("f_egg", "ไข่ต้มสุก", PetSpecies.ALL, FoodSafetyLevel.SAFE, "แหล่งโปรตีนและไบโอตินที่ดีต่อเส้นขน", "ห้ามให้ไข่ดิบ เสี่ยงแบคทีเรียซัลโมเนลลา"),
        FoodItem("f_cucumber", "แตงกวาปอกเปลือก", PetSpecies.DOG, FoodSafetyLevel.SAFE, "มีน้ำสูงและแคลอรีต่ำ เหมาะเป็นของว่างช่วยเพิ่มความสดชื่นให้สุนัขควบคุมน้ำหนัก", "หั่นบางๆ และไม่ปรุงรส"),
        FoodItem("f_milk", "นมวัว / ชีส", PetSpecies.ALL, FoodSafetyLevel.CAUTION, "สุนัขและแมวโตส่วนใหญ่ขาดเอนไซม์ย่อยแลคโตส อาจทำให้ท้องอืดและท้องเสีย", "ควรใช้นมแพะหรือนมสูตรสำหรับสัตว์เลี้ยงแทน"),
        FoodItem("f_bones", "กระดูกไก่หรือกระดูกสุก", PetSpecies.ALL, FoodSafetyLevel.TOXIC, "กระดูกที่ผ่านความร้อนจะเปราะและแตกเป็นเสี้ยนคม ทิ่มเหงือก กระเพาะ หรือลำไส้ทะลุได้", "ห้ามให้กระดูกสุกเด็ดขาด"),
        FoodItem("f_banana", "กล้วยหอม", PetSpecies.DOG, FoodSafetyLevel.CAUTION, "มีโพแทสเซียมและไฟเบอร์ดี แต่น้ำตาลค่อนข้างสูง", "ให้ได้เพียง 1–2 ชิ้นเล็กนานๆ ครั้ง"),
        FoodItem("f_tuna_can", "ทูน่ากระป๋องของคน", PetSpecies.CAT, FoodSafetyLevel.CAUTION, "มีโซเดียมสูงและขาดสารอาหารจำเป็นสำหรับแมว เช่น ทอรีน", "หากจำเป็นให้เฉพาะสูตรในน้ำแร่และแต่น้อย")
    )

    val vaccines: List<VaccineScheduleItem> = listOf(
        // Dogs
        VaccineScheduleItem("v_d1", PetSpecies.DOG, "6–8 สัปดาห์", "วัคซีนรวมสุนัข เข็มที่ 1", "วัคซีนหลัก", true, "ป้องกันไข้หัดสุนัข ลำไส้อักเสบ ตับอักเสบ และหลอดลมอักเสบ + เริ่มถ่ายพยาธิ"),
        VaccineScheduleItem("v_d2", PetSpecies.DOG, "10–12 สัปดาห์", "วัคซีนรวมสุนัข เข็มที่ 2", "วัคซีนหลัก", true, "กระตุ้นภูมิคุ้มกันต่อเนื่อง และตรวจสุขภาพทั่วไป"),
        VaccineScheduleItem("v_d3", PetSpecies.DOG, "12–16 สัปดาห์", "วัคซีนพิษสุนัขบ้า เข็มแรก", "จำเป็นตามกฎหมาย", true, "ควรฉีดเมื่ออายุ 3 เดือนขึ้นไป พร้อมวัคซีนรวมเข็มที่ 3"),
        VaccineScheduleItem("v_d4", PetSpecies.DOG, "16 สัปดาห์", "วัคซีนฉี่หนู / พิษสุนัขบ้ากระตุ้น", "วัคซีนเสริม/หลัก", false, "สัตวแพทย์จะพิจารณาตามความเสี่ยงในพื้นที่และพฤติกรรมการออกนอกบ้าน"),
        VaccineScheduleItem("v_d5", PetSpecies.DOG, "ทุกๆ 1 ปี", "กระตุ้นวัคซีนรวม และพิษสุนัขบ้า", "ประจำปี", true, "ควรตรวจสุขภาพประจำปี และป้องกันเห็บหมัด/พยาธิหนอนหัวใจทุกเดือน"),
        // Cats
        VaccineScheduleItem("v_c1", PetSpecies.CAT, "8 สัปดาห์", "วัคซีนรวมแมว (FVRCP) เข็มที่ 1", "วัคซีนหลัก", true, "ป้องกันไข้หัดแมวและโรคทางเดินหายใจแมว + เริ่มถ่ายพยาธิ"),
        VaccineScheduleItem("v_c2", PetSpecies.CAT, "12 สัปดาห์", "วัคซีนรวมแมว เข็มที่ 2 + พิษสุนัขบ้า", "วัคซีนหลัก", true, "กระตุ้นภูมิคุ้มกันและเริ่มฉีดวัคซีนพิษสุนัขบ้าเข็มแรก"),
        VaccineScheduleItem("v_c3", PetSpecies.CAT, "12–16 สัปดาห์", "วัคซีนลิวคีเมียแมว (FeLV)", "แนะนำ/เสริม", false, "ควรตรวจเลือดหาเชื้อ FeLV/FIV ก่อนฉีด โดยเฉพาะแมวที่มีโอกาสสัมผัสแมวตัวอื่น"),
        VaccineScheduleItem("v_c4", PetSpecies.CAT, "16 สัปดาห์", "วัคซีนรวมแมว เข็มที่ 3 (ตามดุลยพินิจแพทย์)", "วัคซีนหลัก", true, "เพิ่มภูมิคุ้มกันให้ครบสมบูรณ์ในลูกแมว"),
        VaccineScheduleItem("v_c5", PetSpecies.CAT, "ทุกๆ 1 ปี", "กระตุ้นวัคซีนรวม พิษสุนัขบ้า และลิวคีเมีย", "ประจำปี", true, "พร้อมตรวจร่างกายและถ่ายพยาธิตามรอบทุก 3–6 เดือน")
    )

    val firstAidGuides: List<FirstAidGuide> = listOf(
        FirstAidGuide(
            id = "fa_toxin",
            title = "กินสารพิษหรืออาหารต้องห้าม",
            summary = "รับมือเมื่อสัตว์เลี้ยงเผลอกินยาคน ช็อกโกแลต ผลิตภัณฑ์ทำความสะอาด หรือพืชมีพิษ",
            urgency = SeverityLevel.EMERGENCY,
            steps = listOf(
                "กันสัตว์เลี้ยงออกจากบริเวณที่พบสารพิษ และล้างบริเวณปาก/ขนหากเปื้อนสารเคมี",
                "เก็บซอง บรรจุภัณฑ์ หรือถ่ายรูปสารที่กินเข้าไป พร้อมกะปริมาณและเวลา",
                "โทรปรึกษาโรงพยาบาลสัตว์ฉุกเฉินทันทีและรีบนำส่งแพทย์"
            ),
            warningNote = "ห้ามบังคับให้สัตว์อาเจียนเองด้วยการกรอกน้ำเกลือหรือยา เว้นแต่สัตวแพทย์สั่งเท่านั้น"
        ),
        FirstAidGuide(
            id = "fa_bleeding",
            title = "แผลฉีกขาดและเลือดออก",
            summary = "วิธีห้ามเลือดอย่างปลอดภัยก่อนเคลื่อนย้ายไปเย็บแผล",
            urgency = SeverityLevel.EMERGENCY,
            steps = listOf(
                "ตั้งสติและป้องกันการถูกกัดหากสัตว์เจ็บปวดมาก",
                "ใช้ผ้าก๊อซสะอาดกดลงบนแผลโดยตรงอย่างมั่นคงต่อเนื่อง 5–10 นาที",
                "หากเลือดซึมทะลุผ้า ให้วางผ้าก๊อซชั้นใหม่ทับลงไปโดยไม่ดึงชั้นแรกออก",
                "รีบนำส่งสัตวแพทย์เพื่อทำความสะอาดและตรวจแผล"
            ),
            warningNote = "หลีกเลี่ยงการรัดสายยางห้ามเลือดนานเกินไปเพราะอาจทำให้เนื้อเยื่อขาดเลือด"
        ),
        FirstAidGuide(
            id = "fa_heatstroke",
            title = "ฮีทสโตรก / เป็นลมแดด",
            summary = "การลดอุณหภูมิร่างกายอย่างถูกวิธีเมื่อหอบจัด อ่อนแรงในที่ร้อน",
            urgency = SeverityLevel.EMERGENCY,
            steps = listOf(
                "ย้ายเข้าที่ร่มหรือห้องแอร์ที่มีลมถ่ายเททันที",
                "ใช้ผ้าชุบน้ำอุณหภูมิห้องเช็ดบริเวณท้อง รักแร้ ขาหนีบ และอุ้งเท้า",
                "ให้จิบน้ำเย็นเล็กน้อยถ้ายังรู้สึกตัวดี ไม่ฝืนกรอก",
                "รีบพาไปพบสัตวแพทย์แม้ดูเหมือนอาการดีขึ้นแล้ว"
            ),
            warningNote = "ห้ามใช้น้ำแข็งจัดราดตัวโดยตรง อาจเกิดภาวะช็อกและทำให้หลอดเลือดหดตัวจนระบายความร้อนช้าลง"
        ),
        FirstAidGuide(
            id = "fa_choking",
            title = "สิ่งแปลกปลอมติดคอ / สำลัก",
            summary = "เมื่อสัตว์ไอถี่ๆ ตะกุยปาก หรือหายใจลำบากหลังเล่นของเล่นหรือกินอาหาร",
            urgency = SeverityLevel.EMERGENCY,
            steps = listOf(
                "เปิดปากดูอย่างระมัดระวัง หากมองเห็นและหยิบออกง่ายด้วยนิ้วโดยไม่ดันลึกลงไป ให้ค่อยๆ นำออก",
                "ถ้าหยิบไม่ได้หรือสัตว์หายใจไม่ออก ให้รีบพาไปโรงพยาบาลสัตว์ใกล้ที่สุดทันที"
            ),
            warningNote = "อย่าเอานิ้วควานสุ่มในลำคอ เพราะอาจดันของติดแน่นลึกกว่าเดิมหรือถูกกัดโดยไม่ตั้งใจ"
        ),
        FirstAidGuide(
            id = "fa_bug_bite",
            title = "โดนผึ้ง ต่อย หรือแมลงกัดหน้าบวม",
            summary = "การสังเกตอาการแพ้เฉียบพลันหลังโดนแมลงสัตว์กัดต่อย",
            urgency = SeverityLevel.SOON,
            steps = listOf(
                "หากเห็นเหล็กในผึ้ง ให้ใช้ขอบบัตรแข็งๆ ขูดออกเบาๆ แทนการบีบด้วยแหนบ",
                "ประคบเย็นด้วยผ้าห่อน้ำแข็งตรงบริเวณที่บวม 5–10 นาที",
                "เฝ้าดูอาการแพ้รุนแรง เช่น หน้าบวม ลมพิษ หอบ อาเจียน และรีบพบแพทย์ทันทีหากมีอาการ"
            ),
            warningNote = "ห้ามป้อนยาแก้แพ้ของคนเองก่อนปรึกษาสัตวแพทย์เพื่อคำนวณขนาดยา"
        ),
        FirstAidGuide(
            id = "fa_vet_prep",
            title = "เช็กลิสต์เตรียมพร้อมก่อนไปหาสัตวแพทย์",
            summary = "ข้อมูลที่ช่วยให้สัตวแพทย์วินิจฉัยได้รวดเร็วและแม่นยำยิ่งขึ้น",
            urgency = SeverityLevel.MONITOR,
            steps = listOf(
                "สมุดวัคซีน ประวัติการแพ้ยา และรายชื่อยาที่กินประจำ",
                "คลิปวิดีโออาการผิดปกติ (เช่น ตอนไอ ชัก หรือเดินกะเผลก)",
                "ข้อมูลเวลาเริ่มมีอาการ จำนวนครั้งที่อาเจียน/ท้องเสีย และอาหารล่าสุดที่กิน",
                "กรงหรือตะกร้าใส่สัตว์ที่แข็งแรง ปิดล็อกแน่นหนา เพื่อลดความตื่นตระหนกระหว่างเดินทาง"
            ),
            warningNote = "บันทึกเบอร์โรงพยาบาลสัตว์ฉุกเฉิน 24 ชม. ใกล้บ้านไว้ในโทรศัพท์ล่วงหน้าเสมอ"
        )
    )

    val referenceSources: List<com.example.data.model.ReferenceSource> = listOf(
        com.example.data.model.ReferenceSource(
            id = "ref_wsava",
            name = "WSAVA Global Vaccination Guidelines",
            organization = "สมาคมสัตวแพทย์สัตว์เลี้ยงโลก (WSAVA)",
            description = "แนวทางการฉีดวัคซีนหลักและวัคซีนเสริมสำหรับสุนัขและแมวที่ใช้กันทั่วโลก",
            url = "https://wsava.org/global-guidelines/vaccination-guidelines/"
        ),
        com.example.data.model.ReferenceSource(
            id = "ref_aspca",
            name = "ASPCA Animal Poison Control",
            organization = "ASPCA",
            description = "ฐานข้อมูลอาหารและพืชที่ปลอดภัยและเป็นพิษต่อสุนัขและแมว",
            url = "https://www.aspca.org/pet-care/animal-poison-control"
        ),
        com.example.data.model.ReferenceSource(
            id = "ref_aaha",
            name = "AAHA Pet Care Guidelines",
            organization = "American Animal Hospital Association",
            description = "คู่มือมาตรฐานการดูแลสุขภาพ โภชนาการ และสัตว์เลี้ยงสูงวัย",
            url = "https://www.aaha.org/resources/"
        ),
        com.example.data.model.ReferenceSource(
            id = "ref_dld",
            name = "กรมปศุสัตว์ ประเทศไทย",
            organization = "Department of Livestock Development",
            description = "ข้อมูลการป้องกันโรคพิษสุนัขบ้าและสุขอนามัยสัตว์เลี้ยงในประเทศไทย",
            url = "https://www.dld.go.th/"
        ),
        com.example.data.model.ReferenceSource(
            id = "ref_chula_vet",
            name = "โรงพยาบาลสัตว์เล็ก จุฬาลงกรณ์มหาวิทยาลัย",
            organization = "คณะสัตวแพทยศาสตร์ จุฬาฯ",
            description = "บทความเผยแพร่ความรู้สู่ประชาชนและการเตรียมตัวก่อนพบสัตวแพทย์",
            url = "https://www.vet.chula.ac.th/"
        ),
        com.example.data.model.ReferenceSource(
            id = "ref_ku_vet",
            name = "โรงพยาบาลสัตว์ มหาวิทยาลัยเกษตรศาสตร์",
            organization = "คณะสัตวแพทยศาสตร์ ม.เกษตรฯ",
            description = "คำแนะนำด้านการดูแลสุขภาพสุนัขและแมว โภชนาการ และการปฐมพยาบาลเบื้องต้น",
            url = "https://hospital.vet.ku.ac.th/"
        )
    )
}
