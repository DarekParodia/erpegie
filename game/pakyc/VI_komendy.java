package pakyc;
import java.util.ArrayList;
import java.util.List;


public class VI_komendy {
    // I_userInput usr; // usr.goLeft();

    public List<String> validComm = new ArrayList<String>();
    public List<String> invalidComm = new ArrayList<String>();

    public List<String> commGora = new ArrayList<String>();

    public void commGoraINIT() {
        commGora.add("gor");
        commGora.add("up");
        commGora.add("przod");
        commGora.add("forward");
    };

   public List<String> commDol = new ArrayList<String>();

    public void commDolINIT() {
        commDol.add("dol");
        commDol.add("Dol");
        commDol.add("tyl");
        commDol.add("back");
        commDol.add("Tyl");
        commDol.add("Back");
    };

     public List<String> commPrawo = new ArrayList<String>();

    public void commPrawoINIT() {
        commPrawo.add("parw");
        commPrawo.add("praw");
        commPrawo.add("prawo");
        commPrawo.add("prow");
        commPrawo.add("idym w prow");//
        commPrawo.add("idym w praw");//
        commPrawo.add("przejdem sie w praw");//
        commPrawo.add("przejdem sie w prow");//
        commPrawo.add("idz w praw");/// zzych napidalaa
        commPrawo.add("idz w prow");/// zzych napidalaa
        commPrawo.add("idym w praw");//
        commPrawo.add("idym w prow");//
        commPrawo.add("przejde sie w praw");//
        commPrawo.add("przejde sie w prow");//
        commPrawo.add("wschod");//
        commPrawo.add("wschód");//
        commPrawo.add("wschud");//
        commPrawo.add("east");

    };

    public List<String> commLewo = new ArrayList<String>();

    public void commLewoINIT() {
        commLewo.add("lewo");
        commLewo.add("lew");
        commLewo.add("pojde lew");// bafia byl
        commLewo.add("pojde w lew");// bafia byl
        commLewo.add("chodze w lew");// bafia byl
        commLewo.add("ide lew");// bafia byl
        commLewo.add("idem le");// bafia byl
        commLewo.add("ide w lew");// bafia byl
        commLewo.add("idem w lew");// bafia byl
        commLewo.add("zachod");// bafia byl
        commLewo.add("zachód");// bafia byl
        commLewo.add("zachud");// bafia byl
        commLewo.add("zachot");// bafia byl
        commLewo.add("zahod");// bafia byl
        commLewo.add("zahód");// bafia byl
        commLewo.add("pojde w lew");// bafia byl
        commLewo.add("pojde lew");// bafia byl
        commLewo.add("do lew");// bafia byl
        commLewo.add("na lew");// bafia byl

    }

    public List<String> commeq = new ArrayList<String>();

    public void commEqINIT() {
        commeq.add("eq");
        commeq.add("ekw");
        commeq.add("plecak");
        commeq.add("wyposazenie");
        commeq.add("wyposażenie");
        commeq.add("wyposarzenie");
        commeq.add("otwórz ekw");
        commeq.add("otwórz wyp");
        commeq.add("otworz wyp");
        commeq.add("otwuż wyp");
        commeq.add("otwóarz ekw");
        commeq.add("otworz examin");
        commeq.add("otwurz ekw");
        commeq.add("otwurz ek");
        commeq.add("plecakpelenkmeszhu");
        commeq.add("ekwpinuku");
        commeq.add("sprawdź ekw");
        commeq.add("zobacz ekw");
        commeq.add("keszu");
    }

    public List<String> commAtak = new ArrayList<String>();

    public void commAtakINIT() {
        commAtak.add("atak");
        commAtak.add("bij");
        commAtak.add("wal");
        commAtak.add("klep");
    }

    List<String> commUnik = new ArrayList<String>();

    public void commUnikINIT() {
        commUnik.add("unik");
        commUnik.add("dodge");
        commUnik.add("slip");
        commUnik.add("roll");
        commUnik.add("uchyl");
        commUnik.add("przesun");
    }

    public List<String> commBlok = new ArrayList<String>();

    public void commBlokINIT() {
        commBlok.add("blok");
        commBlok.add("block");
        commBlok.add("tarczuj");
        commBlok.add("protek");
        commBlok.add("paruj");
        commBlok.add("parowa");
    }

    public List<String> commKulaOgn = new ArrayList<String>();

    public void commKulaOgnINIT() {
        commKulaOgn.add("kula ognia");
        commKulaOgn.add("kula og");
        commKulaOgn.add("kulaog");
    }

    public List<String> commScianaOgn = new ArrayList<String>();

    public void commScianaOgnINIT() {
        commScianaOgn.add("sciana ognia");
        commScianaOgn.add("sciana og");
        commScianaOgn.add("scianaog");
    }

    public List<String> commKulaLod = new ArrayList<String>();

    public void commKulaLodINIT() {
        commKulaLod.add("kula lodowa");
        commKulaLod.add("kula lod");
        commKulaLod.add("kulalod");
    }

    public List<String> commKulaWod = new ArrayList<String>();

    public void commKulaWodINIT() {
        commKulaWod.add("kula wodna");
        commKulaWod.add("kula wo");
        commKulaWod.add("kulawo");
    }

    public List<String> commWypar = new ArrayList<String>();

    public void commWyparINIT() {
        commWypar.add("kula wodna");
        commWypar.add("kula wo");
        commWypar.add("kulawo");
    }

    public List<String> commLecz = new ArrayList<String>();

    public void commLeczINIT() {
        commLecz.add("lecz");
        commLecz.add("heal");
    }

    public List<String> commInter = new ArrayList<String>();

    public void commInterINIT() {
        commInter.add("gada");
        commInter.add("mow");
        commInter.add("rozmaw");
    }

    // zych
    public List<String> commPatrzPodSiebie = new ArrayList<String>();// patrzenie patrzenie pod siebie

    public void commPatrzPodSiebieINIT() {
        commPatrzPodSiebie.add("under");// !!
        commPatrzPodSiebie.add("spójrz pod siebie");
        commPatrzPodSiebie.add("popatrz pod siebie");
        commPatrzPodSiebie.add("co wid podemna");
        commPatrzPodSiebie.add("rozgl pod siebie");
        commPatrzPodSiebie.add("rozgl pod");
        commPatrzPodSiebie.add("rozej pod");
    }

    public List<String> commPatrzWLewo = new ArrayList<String>();

    public void commPatrzWLewoINIT() {
        commPatrzWLewo.add("left");// !!
        commPatrzWLewo.add("patrz lewy");
        commPatrzWLewo.add("spójrz w lewo");
        commPatrzWLewo.add("popatrz w lewo");
        commPatrzWLewo.add("co widac lewo");
        commPatrzWLewo.add("rozgl w lewo");
        commPatrzWLewo.add("rozej w lewo");
    }

    public List<String> commPatrzWGore = new ArrayList<String>();// patrzenie przed siebie

    public void commPatrzWGoreINIT() {
        commPatrzWGore.add("patrz gora");// !!
        commPatrzWGore.add("spójrz przed siebie");
        commPatrzWGore.add("popatrz przed siebie");
        commPatrzWGore.add("co wid");
        commPatrzWGore.add("rozgl");
        commPatrzWGore.add("rozej");
    }

    public List<String> commPatrzWDol = new ArrayList<String>();// patrzenie w dol

    public void commPatrzWDolINIT() {
        commPatrzWDol.add("down");// !!
        commPatrzWDol.add("spójrz przed si");
        commPatrzWDol.add("za mna");
        commPatrzWDol.add("co wid za siebie");
        commPatrzWDol.add("rozgl za siebie");
        commPatrzWDol.add("rozej za siebie");
    }

    public List<String> commPatrzWPrawo = new ArrayList<String>();// patrzenie w prawo

    public void commPatrzWPrawoINIT() {
        commPatrzWPrawo.add("right");
        commPatrzWPrawo.add("patrz w prawo");
        commPatrzWPrawo.add("spójrz w prawo");
        commPatrzWPrawo.add("popatrz w prawo");
        commPatrzWPrawo.add("co widac prawo");
        commPatrzWPrawo.add("rozgl w prawo");
        commPatrzWPrawo.add("rozej w prawo");
    }

    public List<String> commPodnies = new ArrayList<String>();// podnoszenia kamienia

    public void commPodniesINIT() {
        commPodnies.add("podnies przedmiot");
    }

    public List<String> commUsun = new ArrayList<String>();// podnoszenia kamienia

    public void commUsunINIT() {
        commUsun.add("usun");
    }

    public VI_komendy() {
        commGoraINIT();
        commDolINIT();
        commPrawoINIT();
        commLewoINIT();
        commEqINIT();
        commInterINIT();
        commAtakINIT();
        commUnikINIT();
        commBlokINIT();
        commKulaOgnINIT();
        commScianaOgnINIT();
        commKulaLodINIT();
        commKulaWodINIT();
        commWyparINIT();
        commLeczINIT();
        commPatrzWLewoINIT();
        commPatrzWGoreINIT();
        commPodniesINIT();
        commPatrzWDolINIT();
        commPatrzWPrawoINIT();
        commPatrzPodSiebieINIT();
        commUsunINIT();
        // this.usr = sr;
    }
}
