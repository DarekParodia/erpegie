import interfejs.rendering.I_material;

public class I_texture extends I_material {
    public I_texture(String name, float[] Ka, float[] Kd, float[] Ks, float Ns, float d, int illum, String map_Kd) {
        super(name, Ka, Kd, Ks, Ns, d, illum, map_Kd);
    }

    public String getName() {
        return this.nh.getName();
    }

    public float[] getKa() {
        return this.Ka;
    }

    public float[] getKd() {
        return this.Kd;
    }

}
