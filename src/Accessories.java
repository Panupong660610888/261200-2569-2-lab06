interface Accessories {
    String getName();
    void showAllStat(); //polymorph
    void levelUP();
}

interface Weapon extends Accessories {
    double weightCal(); //polymorph
}

interface AtkWeapon extends Weapon {
    double dmgCal(); //polymorph
}

interface DefenseWeapon extends Weapon { //polymorph
    double defCal();//polymorph
}

interface Shield extends DefenseWeapon {
    String getShieldSize();
}

class Sword implements AtkWeapon{

    private String name;
    private int level;
    private double dmg;

    public double dmgCal() {return level*5;}
    /*
    คำนวณดาเมจจากเลเวลปัจจุบันของดาบ
    requires : true
    returns : ค่าดาเมจที่เท่ากับ level ของดาบ *5
     */

    public double weightCal() {
        return level*1.5;
    }

    /*
    คำนวณน้ำหนักจากเลเวลปัจจุบันของดาบ
    requires : true
    returns : ค่าน้ำหนักที่เท่ากับ level ของดาบ *1.5
     */

    public String getName() {
        return name;
    }

    /*
    บอกชื่อของดาบที่เก็บใน
    requires : true
    returns : String ชื่อดาบ
     */

    public void showAllStat() {
        IO.println("Damage: " + dmgCal());
        IO.println("Weight: " + weightCal());
    }

    /*
    โชว์ข้อมูลของดาบ
    requires : true
    effects : แสดงข้อความ Damage: <atk ที่จะเพิ่มหลังจากใส่>
                        Weight: <น้ำหนักของดาบ>
     */

    public void levelUP() {
        level++;
        dmgCal();
        weightCal();
    }

    /*
    update level ของดาบ +1 ทุกครั้งที่เรียก
    requires : true
    effects : level ของดาบ +1
     */

    Sword (String _name){
        name = _name;
        level = 1;
    }
}

class Bow implements AtkWeapon{

    String name;
    int level;

    public double dmgCal() {
        return level*3;
    }

    /*
    คำนวณดาเมจจากเลเวลปัจจุบันของธนู
    requires : true
    returns : ค่าดาเมจที่เท่ากับ level ของธนู *3
     */

    public double weightCal() {
        return level;
    }

    /*
    คำนวณน้ำหนักจากเลเวลปัจจุบันของธนู
    requires : true
    returns : ค่าน้ำหนักที่เท่ากับ level ของธนู
     */

    public String getName() {
        return name;
    }

    /*
    บอกชื่อของธนู
    requires : true
    returns : String ชื่อธนู
     */

    public void showAllStat() {
        IO.println("Atk: " + dmgCal());
        IO.println("Weight " + weightCal());
    }
    /*
    โชว์ข้อมูลของธนู (object)
    requires : true
    effects : แสดงข้อความ Atk: <ค่า atk ที่จะเพิ่มหลังจากใส่>
                        Weight: <น้ำหนักของธนู>
     */

    public void levelUP() {
        level++;
        dmgCal();
        weightCal();
    }
    /*
    update level ของธนู +1 ทุกครั้งที่เรียก
    requires : true
    effects : เพิ่ม level ของธนู +1
     */

    Bow(String _name){
        name = _name;
        level = 1;
    }

}

class Staff implements AtkWeapon {

    String name;
    int level;

    public double dmgCal() {
        return level*2;
    }

    /*
    คำนวณดาเมจจากเลเวลปัจจุบันของคทา
    requires : true
    returns : ค่าดาเมจที่เท่ากับ level ของคทา *2
     */

    public double weightCal() {
        return level*1.2;
    }
    /*
    คำนวณน้ำหนักจากเลเวลปัจจุบันของคทา
    requires : true
    returns : ค่าน้ำหนักที่เท่ากับ level ของคทา *1.2
     */

    public String getName() {
        return name;
    }

    /*
    บอกชื่อของคทา
    requires : true
    returns : String ชื่อคฑา
     */

    public void showAllStat() {
        IO.println("Sp.Atk: " + dmgCal());
        IO.println("Weight " + weightCal());
    }

    /*
    โชว์ข้อมูลของคทา
    requires : true
    effects : แสดงข้อความ Sp.Atk: <ค่าดาเมจเวทย์ที่จะเพิ่มหลังจากใส่>
                        Weight: <ค่าน้ำหนักของคทา>
     */

    public void levelUP() {
        level++;
        dmgCal();
        weightCal();
    }

    /*
    update level คทา +1 ทุกครั้งที่เรียก
    requires : true
    effects : เพิ่ม level ของคทา +1
     */

    Staff(String _name) {
        name = _name;
        level = 1;
    }

}

class ArmShield implements Shield {

    public String getShieldSize() {
        return "Small";
    }

    /*
    บอกขนาดของ ArmShield
    requires : true
    returns : String "Small" ทุกครั้งที่เรียก
     */

    String name;
    int level;

    public double defCal() {
        return level*2.2;
    }

    /*
    คำนวณค่าป้องกันจากเลเวลปัจจุบัน
    requires : true
    returns : เลขค่าป้องกันที่เท่ากับ level *2.2
     */

    public double weightCal() {
        return level*1.2;
    }

    /*
    คำนวณน้ำหนักจากเลเวลปัจจุบันของโล่
    requires : true
    returns : ค่าน้ำหนักที่เท่ากับ level ของโล่ *1.2
     */

    public String getName() {
        return name;
    }

    /*
    บอกชื่อของโล่ที่เก็บใน name ของ object
    requires : true
    returns : ชื่อโล่
     */

    public void showAllStat() {
        IO.println("Def: " + defCal());
        IO.println("Weight " + weightCal());
    }

    /*
    โชว์ข้อมูลของ arm shield
    requires : true
    effects : แสดงข้อความ Def: <ค่าป้องกันที่จะเพิ่มหลังจากใส่โล่>
                        Weight: <ค่าน้ำหนักของโล่>
     */

    public void levelUP() {
        level++;
        defCal();
        weightCal();
    }

    /*
    update level ของโล่ +1 ทุกครั้งที่เรียก
    requires : true
    effects : เพิ่ม level ของโล่ +1
     */

    ArmShield (String _name){
        name = _name;
        level = 1;
    }
}

class LargeShield implements Shield {

    String name;
    int level;
    double dmg;


    public String getShieldSize() {
        return "Large";
    }

    /*
    บอกขนาดของ LargeShield
    requires : true
    returns : String "Large" ทุกครั้งที่เรียก
     */

    public double defCal() {
        return level*3;
    }

    /*
    คำนวณค่าป้องกันจากเลเวลปัจจุบัน
    requires : true
    returns : เลขค่าป้องกันที่เท่ากับ level *3
     */

    public double weightCal() {
        return level*2;
    }

    /*
    คำนวณน้ำหนักจากเลเวลปัจจุบันของโล่
    requires : true
    returns : ค่าน้ำหนักที่เท่ากับ level ของโล่ *2
     */

    public String getName() {
        return name;
    }

    /*
    บอกชื่อของโล่ที่เก็บใน name ของ object
    requires : true
    returns : String ชื่อโล่
     */

    public void showAllStat() {
        IO.println("Def: " + defCal());
        IO.println("Weight " + weightCal());
    }

    /*
    โชว์ข้อมูลของ Large Shield (object)
    requires : true
    effects : แสดงข้อความ Def: <ค่าป้องกันที่จะเพิ่มหลังจากใส่โล่>
                        Weight: <ค่าน้ำหนักของโล่>
     */

    public void levelUP() {
        level++;
        defCal();
        weightCal();
    }

    /*
    update level ของโล่ +1 ทุกครั้งที่เรียก
    requires : true
    effects : เพิ่ม level ของโล่ +1
     */

    LargeShield(String _name){
        name = _name;
        level = 1;
    }

}

