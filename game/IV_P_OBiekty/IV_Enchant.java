package IV_P_OBiekty;

public class IV_Enchant {
    //protected
    protected int weight; // Nie ustalone | Możliwe że będzie używane przy ataku
    //DEAFULT
    int sloty; // Ilość miejsca jaką zajmuje przedmiot w ekwipunku
    public int price; // Koszt przedmiotu
    public int damage;
    public int defence;
    public int minLvl; // Minimalny poziom do używania przedmiotu
    public boolean isLightSource=false;
    public int durability = 100; //Żywotność przedmiotów

    public IV_Enchant(){
        this.damage = 0;
        this.durability = 0;
        this.minLvl = 0;
        this.sloty = 0;
        this.weight = 0;
    }

}
