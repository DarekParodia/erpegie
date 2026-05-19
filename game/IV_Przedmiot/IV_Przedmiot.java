package IV_Przedmiot;

//PROTECTED
class IV_Przedmiot {
    protected String nazwa; // Nazwa przedmiotu w grze
    public int waga; // Nie ustalone | Możliwe że będzie używane przy ataku
    public int sloty; // Ilość miejsca jaką zajmuje przedmiot w ekwipunku
    public int rzadkosc; // Im wyższa rzadkość tym lepszy przedmiot | Używane do generowania skrzyni
    public int price; // Koszt przedmiotu
    int minLvl; // Minimalny poziom do używania przedmiotu
    public boolean isLightSource=false;
    public int durability = 100; //Żywotność przedmiotów

    public String wyswietlPrzedmioty(IV_Przedmiot przedmiot) {

        this.nazwa = przedmiot.nazwa;
        this.price = przedmiot.price;
        this.minLvl = przedmiot.minLvl;
        this.durability = przedmiot.durability;
        this.rzadkosc = przedmiot.rzadkosc;
        this.sloty = przedmiot.sloty;

        return "Przed " + this.nazwa + " Jego Cena To: " + this.price + " Jego Minimalny poziom to: " + this.minLvl + " Jego Zuzycie to: " + this.durability + " Jego rzadkość to: " + this.rzadkosc + " Jego sloty to: " + this.sloty;
    }
    
    }
