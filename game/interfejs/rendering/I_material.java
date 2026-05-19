package interfejs.rendering;

public class I_material {
    public I_nameholder nh = new I_nameholder();
    protected float[] Ka = new float[3];// protected
    protected float[] Kd = new float[3];
    protected float[] Ks = new float[3];
    protected float Ns;
    protected float d;
    protected int illum;
    protected String map_Kd;

    public I_material(String name, float[] Ka, float[] Kd, float[] Ks, float Ns, float d, int illum, String map_Kd) {
        this.nh.name = name; // default
        this.Ka = Ka;
        this.Kd = Kd;
        this.Ks = Ks;
        this.Ns = Ns;
        this.d = d;
        this.illum = illum;
        this.map_Kd = map_Kd;
    }

    public I_material() {

    }
}
