import interfejs.rendering.I_material;

public class I_grass {
    I_Vertex3D[] vertices = new I_Vertex3D[] { new I_Vertex3D(-1, 0, -1), new I_Vertex3D(1, 0, -1),
            new I_Vertex3D(1, 0, 1), new I_Vertex3D(-1, 0, 1) };
    I_Vertex3D[] vertexNormals = new I_Vertex3D[] { new I_Vertex3D(0, 1, 0), new I_Vertex3D(0, 1, 0),
            new I_Vertex3D(0, 1, 0), new I_Vertex3D(0, 1, 0) };

float[] Ka = new float[] { 1.0f, 1.0f, 1.0f };  // default hermetyzacja
 float[] Kd = new float[] { 0.015866f, 0.183263f, 0.004358f };
 float[] Ks = new float[] { 0.5f, 0.5f, 0.5f };
    float Ns = 1.45f;
    float d = 1.0f;
    int illum = 2;
    String map_Kd = null;

    I_material material = new I_material("grass", Ka, Kd, Ks, Ns, d, illum, map_Kd);
    I_face f1 = null;// new I_face(vertices, vertexNormals, material);

    public I_asset3D getAsset() {
        return new I_asset3D(new I_face[] { f1 });
    }
}
