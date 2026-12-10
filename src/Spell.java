public class Spell {

    private String name;
    private double mana;
    private int level;
    private double dmg;

    public String getName(){
        return name;
    }

    /*
    บอกชื่อของสกิลเวทมนตร์
    requires : true
    returns : String ชื่อสกิล
     */

    public double manaUsed() {
        return level*2;
    }

    /*
    คำนวณมานาในการร่ายที่ใช้จากเลเวลปัจจุบันของเวทมนตร์
    requires : true
    returns : ค่ามานาที่เท่ากับ level*2
     */

    public double getDamage(){
        return level * manaUsed();
    }

    /*
    คำนวณดาเมจจากเลเวลปัจจุบันของเวทมนตร์
    requires : true
    returns : ค่าดาเมจที่เท่ากับ level*manaUsed()
     */

    public void levelUP(){
        level++;
    }

    /*
    เพิ่มเลเวลของเวทมนตร์ +1 ทุกครั้งที่เรียก
    requires : true
    effects : เพิ่ม level + 1
     */

    Spell (String _name) {
        this.name = _name;
        this.level = 1;
        this.mana = manaUsed();
        this.dmg = getDamage();
    }
}