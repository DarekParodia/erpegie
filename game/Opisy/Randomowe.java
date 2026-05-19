package Opisy;
import java.util.HashMap;
public class Randomowe {
    HashMap<String,HashMap<String,String>> opisy = new HashMap<String,HashMap<String,String>>();
    void initializeHashMap () {
        HashMap<String,String> trip = new HashMap<String,String>();
        trip.put("opis","Potykasz sie o kamyk!");
        trip.put("win","Udalo ci sie jednak utrzymac rownowage.");
        trip.put("lose","Tracisz 2 HP!");
        opisy.put("trip", trip);
        HashMap<String,String> thunder = new HashMap<String,String>();
        thunder.put("opis","Nagle czujesz nienawisc tego swiata do ciebie... A nie, czekaj, moze to napiecie elektryczne?");
        thunder.put("win","Kosmicznym szczesciem udaje ci sie uniknac pioruna. Gratulacje!");
        thunder.put("lose","Trafia cie piorun, a ty tracisz 19 HP. Najwyrazniej nie bylo wiekszej roznicy.");
        opisy.put("thunder", thunder);
    }
    protected String getDesc(String event, String type) {
        initializeHashMap();
        return opisy.get(event).get(type);
    }
}