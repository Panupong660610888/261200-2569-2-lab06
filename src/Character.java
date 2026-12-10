interface Character {
    String getName();//polymorph
    void getAttacked(double dmg);
    void equip (Accessories acc); //polymorph
    void unequip (Accessories acc); //polymorph
    void showAllStat();
    void levelUP();
    double updateBaseSpd();
    double updateMaxHP();
    void spdCal(Accessories acc);
}

interface Melee extends Character {
    void defCal(DefenseWeapon acc);
    void useShield (DefenseWeapon acc); //polymorph
}

interface Range extends Character {
    void charge (double time_sec); //polymorph
}

interface Physical extends Character {
    void attack (Character enemy);
    void atkCal (AtkWeapon acc);
}

interface Magic extends Character {
    void castSpell (Spell spell, Character enemy);
    double updateMaxMana ();
    void sp_atkCal (AtkWeapon acc);
}

class Swordman implements Melee,Physical {

    public String name;
    public int level;
    private double hp;
    private double atk;
    private double def;
    private double baseSpd;
    private boolean swordEquip;
    private boolean shieldEquip;
    private double spd;

    public void useShield(DefenseWeapon acc) {
        if (acc instanceof ArmShield) {
            equip(acc);
            IO.println(" equip " + acc.getName() + " complete.");
            defCal(acc);
        } else {
            IO.println("Can equip shield only.");
            IO.println();
        }
    }

    /*
    สวมโล่ให้ Swordman
    requires : true
    effects : ถ้า acc เป็น ArmShield สวมใส่ Armshield ค่า def เพิ่มขึ้นตาม def ของ ArmShield
              then แสดงข้อความ " equip <ชื่อโล่> complete.
              ถ้าไม่ใช่ ArmShield แสดงข้อความ Can equip shield only.
    */

    public void attack(Character enemy) {
        enemy.getAttacked(atk);
    }

    /*
    โจมตีศัตรูด้วยค่า atk ของ Swordman
    requires : enemy ต้องไม่เป็น null
    effects : ศัตรู hp ลดลงหลังจากผ่านการคำนวณ
    */

    public void atkCal(AtkWeapon acc) {
        if (acc instanceof Sword) {
            if (swordEquip) {
                atk = atk + ((Sword) acc).dmgCal();
            }
            if (!swordEquip) {
                atk = atk - ((Sword) acc).dmgCal();
            }
        }
    }

    /*
    update atk
    requires : true
    effects : ถ้า acc เป็น Sword และ swordEquip เป็น true, เพิ่มดาเมจ Swordman เมื่อสวมดาบ
              ถ้า acc เป็น Sword และ swordEquip เป็น false, ลบดาเมจ Swordman ถอดดาบออก
              ถ้า acc ไม่ใช่ Sword ไม่ทำอะไร
    */

    public String getName() {return name;}

    /*
    บอกชื่อของ Swordman
    requires : true
    returns : String ชื่อ Swordman
    */

    public void getAttacked(double dmg) {
        hp = (hp + def) - dmg;

        IO.println(this.name + " is attacked by " + dmg);
        IO.println(this.name + " get " + dmg + " damages.");
        IO.println();
    }

    /*
    รับดาเมจจากการโจมตีของ Character
    requires : true
    effects : update hp ที่ลดลงหลังจากโดนโจมตี
              แสดงข้อความ <name> is attacked by <dmg> then <name> get <dmg> damages.
    */

    public void equip(Accessories acc) {
        if (acc instanceof Sword) {
            if (swordEquip) {
                IO.println("you can't equip this sword, you have sword in slot. ");
                IO.println();
            }
            if (!swordEquip) {
                swordEquip = true;
                atkCal(((Sword) acc));

                IO.println(this.name + " equip " + ((Sword) acc).getName());
                IO.println();
            }
        }else{
            IO.println("Can equip sword only.");
            IO.println();
        }
    }

    /*
    สวมใส่ดาบ
    requires : true
    effects : ถ้า acc เป็น Sword และ swordEquip = false เปลี่ยนเป็น swordEquip = true
              ,  atk เพิ่มขึ้นตามดาเมจของดาบ แสดงข้อความ "<name> equip <ชื่อดาบ>"
              ถ้า acc เป็น Sword และ swordEquip = true : แสดงข้อความ "you can't equip this sword, you have sword in slot."
              ถ้า acc ไม่เป็น Sword print "Can equip sword only."
    */

    public void unequip(Accessories acc) {
        if (acc instanceof Sword) {
            if (!swordEquip) {
                IO.println("you dont have this sword, you can't unequip.");
                IO.println();
            }
            if (swordEquip) {
                swordEquip = false;
                atkCal(((Sword) acc));

                IO.println(this.name + " unequip " + ((Sword) acc).getName());
                IO.println();
            }
        }
        if (acc instanceof ArmShield) {
            if (!shieldEquip) {
                IO.println("you can't unequip.");
                IO.println();
            }
            if (shieldEquip) {
                shieldEquip = false;
                defCal(((ArmShield) acc));
                IO.println(this.name + " unequip " + ((ArmShield) acc).getName());
                IO.println();
            }
        }
    }

    /*
    ถอดดาบหรือโล่ของ Swordman
    requires : acc เป็น Sword หรือ ArmShield
    effects : ถ้า acc เป็น Sword และสวมดาบอยู่, swordEquip = false,อัพเดท atk ลดลงตามดาเมจของดาบ แล้ว print "<name> unequip <ชื่อดาบ>"
              ถ้า acc เป็น Sword แต่ไม่ได้สวมดาบ print "you dont have this sword, you can't unequip."
              ถ้า acc เป็น ArmShield และสวมโล่อยู่, shieldEquip = false, อัพเดทค่า def ลดลงตามดาเมจของโล่ แล้ว print "<name> unequip <ชื่อโล่>"
              ถ้า acc เป็น ArmShield แต่ไม่ได้สวมโล่อยู่ print "you can't unequip."

    */

    public void showAllStat() {
        IO.println("Name: "+ name);
        IO.println("Character Level: " + level);
        IO.println("HP: " + hp + "/" + updateMaxHP());
        IO.println("Speed: " + spd );
        IO.println("Atk: " + atk);
        IO.println("Def: " + def);
        IO.println();
    }

    /*
    โชว์ข้อมูลของ Swordman
    requires : true
    effects : แสดงข้อความ Name: <name>
                        Character Level: <level>
                        HP: <hp/hp สูงสุด>
                        Speed: <speed ตัวละคร>
                        Atk: <atk>
                        Def: <def>
    */

    public void levelUP() {
        level++;
        hp = updateMaxHP();
        baseSpd = updateBaseSpd();
        spd = baseSpd;

        IO.println(this.name + " level up to level " + this.level);
        IO.println();
    }

    /*
    เพิ่มเลเวลของ Swordman
    requires : true
    effects : level เพิ่มขึ้น 1, hp เต็มเท่ากับ hp สูงสุดใหม่, spd เท่ากับความเร็วพื้นฐานใหม่
              แสดงข้อความ "<name> level up to level <level>"
    */

    public double updateBaseSpd() {return 100 + 2 * level;}

    /*
    คำนวณความเร็วพื้นฐานของ Swordman
    requires : true
    returns : 100 + 2 * level
    */

    public double updateMaxHP() {return 100 + 10 * level;}

    /*
    คำนวณ HP สูงสุดของ Swordman
    requires : true
    returns : 100 + 10 * level
    */

    public void defCal(DefenseWeapon acc) {
        if (acc instanceof ArmShield) {
            if (shieldEquip) {
                def = def + ((ArmShield) acc).defCal();
            }
            if (!shieldEquip) {
                def = def - ((ArmShield) acc).defCal();
            }
        }
    }

    /*
    update def
    requires : acc ที่เป็น ArmShield
    effects : ถ้า shieldEquip เป็น true, def เพิ่มขึ้นเท่ากับค่าป้องกันของโล่
              ถ้า shieldEquip เป็น false, def ลดลงเท่ากับค่าป้องกันของโล่

    */

    public void spdCal(Accessories acc) {
        if (acc instanceof Sword){
            if (swordEquip){
                spd = spd - ((Sword) acc).weightCal();
            }else{
                spd = spd + ((Sword) acc).weightCal();
            }
        }if (acc instanceof ArmShield){
            if (shieldEquip){
                spd = spd - ((ArmShield) acc).weightCal();
            }else{
                spd = spd + ((ArmShield) acc).weightCal();
            }
        }

    }

    /*
    update spd ตามน้ำหนักอุปกรณ์
    requires : acc เป็น Sword หรือ Shield
    effects : ถ้า acc เป็น Sword และ swordEquip เป็น true, spd ลดลงเท่ากับน้ำหนักของดาบ
              ถ้า acc เป็น Sword และ swordEquip เป็น false, spd เพิ่มขึ้นเท่ากับน้ำหนักของดาบ
              ถ้า acc เป็น ArmShield และ shieldEquip เป็น true, spd ลดลงเท่ากับน้ำหนักของโล่
              ถ้า acc เป็น ArmShield และ shieldEquip เป็น false, spd เพิ่มขึ้นเท่ากับน้ำหนักของโล่
    */

    Swordman (String _name) {
        this.name = _name;
        this.level = 1;
        this.hp = updateMaxHP();
        this.def = 0;
        this.atk = 5;
        this.swordEquip = false;
        this.shieldEquip = false;
        this.baseSpd = 100.0;
        this.spd = baseSpd;
    }

}

class Mage implements Range, Magic {

    public String name;
    public int level;
    private double hp;
    private double sp_atk;
    private double mana;
    private double def;
    private double baseSpd;
    private double spd;
    private boolean isCharge;
    private boolean staffEquip;

    public void castSpell(Spell spell, Character enemy) {
        if (spell.manaUsed() <= mana) {
            enemy.getAttacked(spell.getDamage() + sp_atk);
            if (isCharge) {
                isCharge = false;
                sp_atk /= 2;
            }
        } else {
            IO.println("mana don't enough for use this skill");
            IO.println();
        }
    }

    /*
    ใช้เวทมนตร์โจมตีศัตรู
    requires : spell และ enemy ต้องไม่เป็น null
    effects : ถ้ามานาที่ใช้เมื่อใช้สกิล <= mana, ศัตรูได้รับดาเมจเท่ากับดาเมจสกิล + ดาเมจของ Mage
              และถ้าชาร์จไว้อยู่ (isCharge เป็น true) จะหยุดชาร์จและ sp_atk ลดลงตามที่เพิ่มมาตอนชาร์จ
              ถ้า mana ไม่พอ แสดงข้อความ "mana don't enough for use this skill"
    */

    public double updateMaxMana() {
        return 100 + 2 * level;
    }

    /*
    คำนวณมานาสูงสุดของ Mage
    requires : true
    returns : 100 + 2 * level
    */

    public void sp_atkCal(AtkWeapon acc) {
        if (acc instanceof Staff) {
            if (staffEquip) {
                sp_atk = sp_atk + ((Staff) acc).dmgCal();
            } else {
                sp_atk = sp_atk - ((Staff) acc).dmgCal();
            }
        }
    }

    /*
    update sp_atk
    requires : acc เป็น Staff
    effects : staffEquip เป็น true, sp_atk เพิ่มขึ้นเท่ากับดาเมจของคทา
              staffEquip เป็น false, sp_atk ลดลงเท่ากับดาเมจของคทา
    */

    public void charge(double time_sec) {
        if (time_sec >= 5) {
            sp_atk = sp_atk * 2;
            isCharge = true;
        } else {
            IO.println("Charge canceled");
            IO.println();
        }
    }

    /*
    ชาร์จพลังเวท
    requires : true
    effects : ถ้าชาร์จ 5 วิ, sp_atk เพิ่มเป็น 2 เท่า และเข้าสถานะชาร์จ (isCharge = true)
              ถ้าชาร์จน้อยกว่า 5 วิ แสดงข้อความ "Charge canceled"
    */

    public String getName() {
        return name;
    }

    /*
    บอกชื่อของ Mage
    requires : true
    returns : String ชื่อ Mage
    */

    public void getAttacked(double dmg) {
        hp = (hp + def) - dmg;

        IO.println(this.name + " is attacked by " + dmg);
        IO.println(this.name + " get " + dmg + " damages.");
        IO.println();
    }

    /*
    รับดาเมจจากการโจมตีของ Character
    requires : true
    effects : update hp ที่ลดลงหลังจากโดนโจมตี
              แสดงข้อความ <name> is attacked by <dmg> then <name> get <dmg> damages.
    */

    public void equip(Accessories acc) {
        if (acc instanceof Staff) {
            if (staffEquip) {
                IO.println("you can't equip this staff, you have staff in slot. ");
                IO.println();
            }
            if (!staffEquip) {
                staffEquip = true;
                sp_atkCal(((Staff) acc));

                IO.println(this.name + " equip " + ((Staff) acc).getName());
                IO.println();
            }
        }else{
            IO.println("Can equip staff only.");
            IO.println();
        }
    }

    /*
    สวมใส่คทา
    requires : true
    effects : ถ้า staffEquip = false เปลี่ยนเป็น staffEquip = true, sp_atk เพิ่มขึ้นตามดาเมจของคทา
              แล้วแสดงข้อความ "<name> equip <ชื่อคทา>"
              ถ้า staffEquip = true แสดงข้อความ "you can't equip this staff, you have staff in slot."
              ถ้า acc ไม่ใช่ Staff แสดงข้อความ "Can equip staff only."
*/

    public void unequip(Accessories acc) {
        if (acc instanceof Staff) {
            if (!staffEquip) {
                IO.println("you dont have this staff, you can't unequip.");
                IO.println();
            }
            if (staffEquip) {
                staffEquip = false;
                sp_atkCal(((Staff) acc));

                IO.println(this.name + " unequip " + ((Staff) acc).getName());
                IO.println();
            }
        }
    }

    /*
    ถอดคทาของ Mage
    requires : acc เป็น Staff
    effects : ถ้าสวมคทาอยู่, staffEquip = false, sp_atk ลดลงตามดาเมจของคทา แล้วแสดงข้อความ "<name> unequip <ชื่อคทา>"
              ถ้าไม่ได้สวมคทา แสดงข้อความ "you dont have this staff, you can't unequip."
*/

    public void showAllStat() {
        IO.println("Name: " + name);
        IO.println("Character Level: " + level);
        IO.println("HP: " + hp + "/" + updateMaxHP());
        IO.println("Speed: " + spd);
        IO.println("Mana: " + mana + "/" + updateMaxMana());
        IO.println("Sp.Atk: " + sp_atk);
        IO.println("Def: " + def);
        IO.println();

    }

    /*
    โชว์ข้อมูลของ Mage
    requires : true
    effects : แสดงข้อความ Name: <name>
                        Character Level: <level>
                        HP: <hp/hp สูงสุด>
                        Speed: <speed ตัวละคร>
                        Mana: <mana/mana สูงสุด>
                        Sp.Atk: <atk>
                        Def: <def>
    */

    public void levelUP() {
        level++;
        hp = updateMaxHP();
        mana = updateMaxMana();
        baseSpd = updateBaseSpd();
        spd = baseSpd;
    }

    /*
    เพิ่มเลเวลของ Mage
    requires : true
    effects : level เพิ่มขึ้น 1, hp และ mana เต็มตาม hp สูงสุดใหม่ mana สูงสุดใหม่ , spd เท่ากับความเร็วพื้นฐานใหม่
    */

    public double updateBaseSpd() {
        return 100 + 1.2 * level;
    }

    /*
    คำนวณความเร็วพื้นฐานของ Mage
    requires : true
    returns : 100 + 1.2 * level
    */

    public double updateMaxHP() {
        return 100 + 5 * level;
    }

    /*
    คำนวณ HP สูงสุดของ Mage
    requires : true
    returns : 100 + 5 * level
    */

    public void spdCal(Accessories acc) {
        if (acc instanceof Staff) {
            if (staffEquip) {
                spd = spd - ((Staff) acc).weightCal();
            } else {
                spd = spd + ((Staff) acc).weightCal();
            }
        }
    }

    /*
    update spd ตามน้ำหนักของคทา
    requires : acc เป็น Staff
    effects : staffEquip เป็น true, spd ลดลงเท่ากับน้ำหนักของคทา
              staffEquip เป็น false, spd เพิ่มขึ้นเท่ากับน้ำหนักของคทา

*/
    Mage (String _name) {
        this.name = _name;
        this.level = 1;
        this.hp = updateMaxHP();
        this.mana = updateMaxMana();
        this.def = 0;
        this.sp_atk = 5;
        this.staffEquip = false;
        this.baseSpd = 100.0;
        this.spd = baseSpd;
        this.isCharge = false;
    }
}

class Archer implements Range,Physical {

    public String name;
    public int level;
    private double hp;
    private double atk;
    private double def;
    private double baseSpd;
    private boolean bowEquip;
    private double spd;
    private boolean isCharge;

    public void attack(Character enemy) {
        enemy.getAttacked(atk);
        if (isCharge) {
            isCharge = false;
            atk = atk/1.5;
        }
    }

    /*
    โจมตีศัตรูด้วยค่า atk ของ Archer
    requires : enemy ต้องไม่เป็น null
    effects : ศัตรู hp ลดลงหลังจากผ่านการคำนวณ
              ถ้าชาร์จไว้อยู่ (isCharge เป็น true) จะหยุดชาร์จและ atk ลดลงตามที่เพิ่มมาตอนชาร์จ
    */

    public void atkCal(AtkWeapon acc) {
        if (acc instanceof Bow) {
            if (bowEquip) {
                atk = atk + ((Bow) acc).dmgCal();
            }
            if (!bowEquip) {
                atk = atk - ((Bow) acc).dmgCal();
            }
        }
    }
    /*
    update atk
    requires : acc เป็น Bow
    effects : bowEquip เป็น true, atk เพิ่มขึ้นตามดาเมจของธนู
              bowEquip เป็น false, atk ลดลงตามดาเมจของธนู
    */

    public void charge(double time_sec) {
        if (time_sec >= 3) {
            atk = atk * 1.5;
            isCharge = true;
        } else {
            IO.println("Charge canceled");
            IO.println();
        }
    }

    /*
    ชาร์จพลัง
    requires : true
    effects : ถ้าชาร์จตั้งแต่ 3 วิขึ้นไป, atk เพิ่มเป็น 1.5 เท่า และเข้าสถานะชาร์จ (isCharge = true)
              ถ้าชาร์จน้อยกว่า 3 วิ แสดงข้อความ "Charge canceled"
    */

    public String getName() {
        return name;
    }

    /*
    บอกชื่อของ Archer
    requires : true
    returns : String ชื่อ Archer
    */

    public void getAttacked(double dmg) {
        hp = (hp + def) - dmg;

        IO.println(this.name + " is attacked by " + dmg);
        IO.println(this.name + " get " + dmg + " damages.");
        IO.println();
    }
    /*
    รับดาเมจจากการโจมตีของ Character
    requires : true
    effects : update hp ที่ลดลงหลังจากโดนโจมตี
              แสดงข้อความ <name> is attacked by <dmg> และ <name> get <dmg> damages.
    */

    public void equip(Accessories acc) {
        if (acc instanceof Bow) {
            if (bowEquip) {
                IO.println("you can't equip this bow, you have bow in slot. ");
                IO.println();
            }
            if (!bowEquip) {
                bowEquip = true;
                atkCal(((Bow) acc));

                IO.println(this.name + " equip " + ((Bow) acc).getName());
                IO.println();
            }
        } else {
            IO.println("Can equip bow only.");
            IO.println();
        }
    }

    /*
    สวมใส่ธนู
    requires : true
    effects : ถ้า acc เป็น Bow และ bowEquip = false เปลี่ยนเป็น bowEquip = true, atk เพิ่มขึ้นตามดาเมจของธนู
          แล้วแสดงข้อความ "<name> equip <ชื่อธนู>"
          ถ้า acc เป็น Bow และ bowEquip = true แสดงข้อความ "you can't equip this bow, you have bow in slot."
          ถ้า acc ไม่ใช่ Bow แสดงข้อความ "Can equip bow only."
    */

    public void unequip(Accessories acc) {
        if (acc instanceof Bow) {
            if (!bowEquip) {
                IO.println("you dont have this bow, you can't unequip.");
                IO.println();
            }
            if (bowEquip) {
                bowEquip = false;
                atkCal(((Bow) acc));

                IO.println(this.name + " unequip " + ((Bow) acc).getName());
                IO.println();
            }
        }
    }

    /*
    ถอดธนู
    requires : acc เป็น Bow
    effects : ถ้าสวมธนูอยู่, bowEquip = false, atk ลดลงตามดาเมจของธนู แล้วแสดงข้อความ "<name> unequip <ชื่อธนู>"
              ถ้าไม่ได้สวมธนู แสดงข้อความ "you dont have this bow, you can't unequip."
    */

    public void showAllStat() {
        IO.println("Name: " + name);
        IO.println("Character Level: " + level);
        IO.println("HP: " + hp + "/" + updateMaxHP());
        IO.println("Speed: " + spd);
        IO.println("Atk: " + atk);
        IO.println("Def: " + def);
        IO.println();
    }

    /*
    โชว์ข้อมูลของ Archer
    requires : true
    effects : แสดงข้อความ Name: <name>
                        Character Level: <level>
                        HP: <hp/hp สูงสุด>
                        Speed: <speed ตัวละคร>
                        Atk: <atk>
                        Def: <def>
    */

    public void levelUP() {
        level++;
        hp = updateMaxHP();
        baseSpd = updateBaseSpd();
        spd = baseSpd;
    }
    /*
    เพิ่มเลเวลของ Archer
    requires : true
    effects : level เพิ่มขึ้น 1, hp เต็มเท่ากับ hp สูงสุดใหม่, spd เท่ากับความเร็วพื้นฐานใหม่
    */

    public double updateBaseSpd() {return 100 + 10 * level;}

    /*
    คำนวณความเร็วพื้นฐานของ Archer
    requires : true
    returns : 100 + 10 * level
    */

    public double updateMaxHP() {return 100 + 5 * level;}

    /*
    คำนวณ HP สูงสุดของ Archer
    requires : true
    returns : 100 + 5 * level
    */

    public void spdCal(Accessories acc) {
        if (acc instanceof Bow) {
            if (bowEquip) {
                spd = spd - ((Bow) acc).weightCal();
            } else {
                spd = spd + ((Bow) acc).weightCal();
            }

        }
    }

    /*
    update spd ตามน้ำหนักของธนู
    requires : acc เป็น Bow
    effects : bowEquip เป็น true, spd ลดลงเท่ากับน้ำหนักของธนู
              bowEquip เป็น false, spd เพิ่มขึ้นเท่ากับน้ำหนักของธนู
    */

    Archer (String _name) {
        this.name = _name;
        this.level = 1;
        this.hp = updateMaxHP();
        this.def = 0;
        this.atk = 5;
        this.bowEquip = false;
        this.baseSpd = 100.0;
        this.spd = baseSpd;
    }
}

