import interfejs.rendering.I_material;//package

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class I_asset3D extends I_asset {
    private Scanner objScanner;
    private Scanner mtlScanner;
    private File mtlFile;
    private List<I_Vertex3D> vertices = new ArrayList<I_Vertex3D>();
    private List<I_Vertex3D> vertexNormals = new ArrayList<I_Vertex3D>();
    private List<I_Vertex2D> vertexTextures = new ArrayList<I_Vertex2D>();
    private List<I_face> faces = new ArrayList<I_face>();
    private List<I_texture> materials = new ArrayList<I_texture>();
    private float x, y, z;
    private float rx, ry, rz;
    private float scaleX, scaleY, scaleZ;

    private I_texture currentMaterial = null;

    public I_asset3D(String objFilename, String mtlFilename, boolean normalize) {
        super(objFilename);

        if (mtlFilename == null) {
            mtlFilename = objFilename.substring(0, objFilename.lastIndexOf('.')) + ".mtl";
        }
        try {
            this.mtlFile = new File(mtlFilename);
            this.mtlScanner = new Scanner(this.mtlFile);
        } catch (Exception e) {
            I_prog.logger.error("Couldn't open file: " + e.getMessage() + ", usingdefaults");
            this.mtlScanner = new Scanner(defaultMtl);
        }
        readMtl();

        try {
            this.objScanner = new Scanner(super.getFile());
        } catch (Exception e) {
            I_prog.logger.error("Couldn't open file: " + e.getMessage() + ", using defaults");
            this.objScanner = new Scanner(defaultObj);
        }
        readObj();
        if (normalize) {
            this.normalize();
        }
    }

    public I_asset3D(String objFilename, String mtlFilename) {
        this(objFilename, mtlFilename, true);
    }

    public I_asset3D(String objFilename) {
        this(objFilename, null, true);
    }

    private void readMtl() {
        while (this.mtlScanner.hasNextLine()) {
            String line = this.mtlScanner.nextLine();
            if (line.startsWith("newmtl ")) {
                String[] parts = line.split(" ");
                this.newmtl(parts[1]);

            }
        }
    }

    public I_asset3D() {
        super(defaultMtl);
    };

    public I_asset3D(I_face[] faces) {
        super("cube.obj");
        for (I_face face : faces) {
            this.faces.add(face);
        }
        this.setScale(1, 1, 1);
        this.setPos(0, 0, 0);
        this.setRot(0, 0, 0);
        this.currentMaterial = faces[0].getMaterial();
    }

    private void newmtl(String name) {
        String line = this.mtlScanner.nextLine();
        float[] Ka = new float[3];
        float[] Kd = new float[3];
        float[] Ks = new float[3];
        float Ns = 0.0f;
        float d = 0.0f;
        int illum = 0;
        String map_Kd = null;
        while (this.hasMtlKeywords(line)) {
            try {

                String[] parts = line.split(" ");
                if (line.startsWith("Ns")) {
                    Ns = Float.parseFloat(parts[1]);
                } else if (line.startsWith("Ka")) {
                    float Ka0 = Float.parseFloat(parts[1]);
                    float Ka1 = Float.parseFloat(parts[2]);
                    float Ka2 = Float.parseFloat(parts[3]);
                    Ka = new float[] { Ka0, Ka1, Ka2 };
                } else if (line.startsWith("Kd")) {
                    float Kd0 = Float.parseFloat(parts[1]);
                    float Kd1 = Float.parseFloat(parts[2]);
                    float Kd2 = Float.parseFloat(parts[3]);
                    Kd = new float[] { Kd0, Kd1, Kd2 };
                } else if (line.startsWith("Ks")) {
                    float Ks0 = Float.parseFloat(parts[1]);
                    float Ks1 = Float.parseFloat(parts[2]);
                    float Ks2 = Float.parseFloat(parts[3]);
                    Ks = new float[] { Ks0, Ks1, Ks2 };
                } else if (line.startsWith("Ke")) {
                    float Ke0 = Float.parseFloat(parts[1]);
                    float Ke1 = Float.parseFloat(parts[2]);
                    float Ke2 = Float.parseFloat(parts[3]);
                } else if (line.startsWith("Ni")) {
                    float Ni = Float.parseFloat(parts[1]);
                } else if (line.startsWith("d")) {
                    d = Float.parseFloat(parts[1]);
                } else if (line.startsWith("illum")) {
                    illum = Integer.parseInt(parts[1]);
                }
            } catch (Exception e) {
                I_prog.logger.error("Couldn't parse mtl: " + e.getMessage());
            }
            if (this.mtlScanner.hasNextLine())
                line = this.mtlScanner.nextLine();
            else
                break;
        }
        this.materials.add(new I_texture(name, Ka, Kd, Ks, Ns, d, illum, map_Kd));
    }

    private boolean hasMtlKeywords(String line) {
        if (line.startsWith("Ns"))
            return true;
        if (line.startsWith("Ka"))
            return true;
        if (line.startsWith("Kd"))
            return true;
        if (line.startsWith("Ks"))
            return true;
        if (line.startsWith("Ke"))
            return true;
        if (line.startsWith("Ni"))
            return true;
        if (line.startsWith("d"))
            return true;
        if (line.startsWith("illum"))
            return true;
        return false;
    }

    private void readObj() {
        while (this.objScanner.hasNextLine()) {
            String line = this.objScanner.nextLine();
            if (line.startsWith("v ")) {
                // vertex
                String[] parts = line.split(" ");
                float x, y, z;
                try {
                    x = Float.parseFloat(parts[1]);
                    y = Float.parseFloat(parts[2]);
                    z = Float.parseFloat(parts[3]);
                } catch (Exception e) {
                    I_prog.logger.error("Couldn't parse vertex: " + e.getMessage());
                    continue;
                }
                final I_Vertex3D vertex = new I_Vertex3D(x, y, z);
                this.vertices.add(vertex);
            } else if (line.startsWith("vn ")) {
                // vertex normal
                String[] parts = line.split(" ");
                float x, y, z;
                try {
                    x = Float.parseFloat(parts[1]);
                    y = Float.parseFloat(parts[2]);
                    z = Float.parseFloat(parts[3]);
                } catch (Exception e) {
                    I_prog.logger.error("Couldn't parse vertex normal: " + e.getMessage());
                    continue;
                }
                final I_Vertex3D vertexNormal = new I_Vertex3D(x, y, z);
                this.vertexNormals.add(vertexNormal);

            } else if (line.startsWith("vt ")) {
                // vertex texture
                String[] parts = line.split(" ");
                float x, y;
                try {
                    x = Float.parseFloat(parts[1]);
                    y = Float.parseFloat(parts[2]);
                } catch (Exception e) {
                    I_prog.logger.error("Couldn't parse vertex texture: " + e.getMessage());
                    continue;
                }
                final I_Vertex2D vertexTexture = new I_Vertex2D(x, y);
                this.vertexTextures.add(vertexTexture);
            } else if (line.startsWith("usemtl ")) {
                // use material
                String[] parts = line.split(" ");
                String materialName = parts[1];
                for (I_texture material : this.materials) {
                    if (material.getName().equals(materialName)) {
                        currentMaterial = material;
                        break;
                    }
                }
            } else if (line.startsWith("f ")) {
                // face
                String[] parts = line.split(" ");
                I_face face = new I_face();
                face.setMaterial(currentMaterial);
                for (int i = 1; i < parts.length; i++) {
                    String[] subparts = parts[i].split("/");
                    try {
                        int vertexIndex = Integer.parseInt(subparts[0]) - 1;
                        int vertexTextureIndex = Integer.parseInt(subparts[1]) - 1;
                        int vertexNormalIndex = Integer.parseInt(subparts[2]) - 1;
                        face.addVertex(this.vertices.get(vertexIndex));
                        face.addVertexTexture(this.vertexTextures.get(vertexTextureIndex));
                        face.addVertexNormal(this.vertexNormals.get(vertexNormalIndex));
                    } catch (Exception e) {
                        // I_prog.logger.error("Couldn't parse face: " + e.getMessage());
                    }
                }
                this.faces.add(face);
            }
        }

    }

    private void normalize(float targetSize) {
        float minX = Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float minZ = Float.MAX_VALUE;
        float maxX = Float.MIN_VALUE;
        float maxY = Float.MIN_VALUE;
        float maxZ = Float.MIN_VALUE;
        for (I_Vertex3D vertex : this.vertices) {
            if (vertex.getX() < minX) {
                minX = vertex.getX();
            }
            if (vertex.getY() < minY) {
                minY = vertex.getY();
            }
            if (vertex.getZ() < minZ) {
                minZ = vertex.getZ();
            }
            if (vertex.getX() > maxX) {
                maxX = vertex.getX();
            }
            if (vertex.getY() > maxY) {
                maxY = vertex.getY();
            }
            if (vertex.getZ() > maxZ) {
                maxZ = vertex.getZ();
            }
        }
        float sizeX = maxX - minX;
        float sizeY = maxY - minY;
        float sizeZ = maxZ - minZ;
        float size = Math.max(sizeX, Math.max(sizeY, sizeZ));
        float scale = targetSize / size;
        float centerX = (maxX + minX) / 2.0f;
        float centerY = (maxY + minY) / 2.0f;
        float centerZ = (maxZ + minZ) / 2.0f;
        for (I_Vertex3D vertex : this.vertices) {
            vertex.setX((vertex.getX() - centerX) * scale);
            vertex.setY((vertex.getY() - centerY) * scale);
            vertex.setZ((vertex.getZ() - centerZ) * scale);
        }
    }

    private void normalize() {
        normalize(10.0f);
    }

    public void setPos(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void setRot(float rx, float ry, float rz) {
        this.rx = (float) (rx % (2 * Math.PI));
        this.ry = (float) (ry % (2 * Math.PI));
        this.rz = (float) (rz % (2 * Math.PI));
    }

    public void setScale(float scaleX, float scaleY, float scaleZ) {
        this.scaleX = scaleX;
        this.scaleY = scaleY;
        this.scaleZ = scaleZ;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    public float getScaleZ() {
        return this.scaleZ;
    }

    public float getRx() {
        return this.rx;
    }

    public float getRy() {
        return this.ry;
    }

    public float getRz() {
        return this.rz;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getZ() {
        return this.z;
    }

    // getters
    public List<I_Vertex3D> getVertices() {
        return this.vertices;
    }

    public List<I_Vertex3D> getVertexNormals() {
        return this.vertexNormals;
    }

    public List<I_Vertex2D> getVertexTextures() {
        return this.vertexTextures;
    }

    public List<I_face> getFaces() {
        return this.faces;
    }

    public void setVertices(List<I_Vertex3D> vertices) {
        this.vertices = vertices;
    }

    public void setVertexNormals(List<I_Vertex3D> vertexNormals) {
        this.vertexNormals = vertexNormals;
    }

    public void setVertexTextures(List<I_Vertex2D> vertexTextures) {
        this.vertexTextures = vertexTextures;
    }

    public void setFaces(List<I_face> faces) {
        this.faces = faces;
    }

    // copies
    public I_asset3D copy() {
        I_asset3D copy = new I_asset3D(this.getFilename());
        copy.setVertices(this.getVertices());
        copy.setVertexNormals(this.getVertexNormals());
        copy.setVertexTextures(this.getVertexTextures());
        copy.setFaces(this.getFaces());
        return copy;
    }

    public List<I_Vertex3D> copyVertices() {
        return new ArrayList<I_Vertex3D>(this.getVertices());
    }

    public List<I_Vertex3D> copyVertexNormals() {
        return new ArrayList<I_Vertex3D>(this.getVertexNormals());
    }

    public List<I_Vertex2D> copyVertexTextures() {
        return new ArrayList<I_Vertex2D>(this.getVertexTextures());
    }

    public List<I_face> copyFaces() {
        return new ArrayList<I_face>(this.getFaces());
    }

    public void setPos(I_Vertex3D position) {
        this.setPos(position.getX(), position.getY(), position.getZ());
    }

    public void setRot(I_Vertex3D rotation) {
        this.setRot(rotation.getX(), rotation.getY(), rotation.getZ());
    }

    public void setScale(I_Vertex3D scale) {
        this.setScale(scale.getX(), scale.getY(), scale.getZ());
    }

    public final static String defaultObj = "# Blender 4.0.2\r\n" + //
            "# www.blender.org\r\n" + //
            "mtllib cube.mtl\r\n" + //
            "o Cube\r\n" + //
            "v 1.000000 1.000000 -1.000000\r\n" + //
            "v 1.000000 -1.000000 -1.000000\r\n" + //
            "v 1.000000 1.000000 1.000000\r\n" + //
            "v 1.000000 -1.000000 1.000000\r\n" + //
            "v -1.000000 1.000000 -1.000000\r\n" + //
            "v -1.000000 -1.000000 -1.000000\r\n" + //
            "v -1.000000 1.000000 1.000000\r\n" + //
            "v -1.000000 -1.000000 1.000000\r\n" + //
            "vn -0.0000 1.0000 -0.0000\r\n" + //
            "vn -0.0000 -0.0000 1.0000\r\n" + //
            "vn -1.0000 -0.0000 -0.0000\r\n" + //
            "vn -0.0000 -1.0000 -0.0000\r\n" + //
            "vn 1.0000 -0.0000 -0.0000\r\n" + //
            "vn -0.0000 -0.0000 -1.0000\r\n" + //
            "vt 0.625000 0.500000\r\n" + //
            "vt 0.875000 0.500000\r\n" + //
            "vt 0.875000 0.750000\r\n" + //
            "vt 0.625000 0.750000\r\n" + //
            "vt 0.375000 0.750000\r\n" + //
            "vt 0.625000 1.000000\r\n" + //
            "vt 0.375000 1.000000\r\n" + //
            "vt 0.375000 0.000000\r\n" + //
            "vt 0.625000 0.000000\r\n" + //
            "vt 0.625000 0.250000\r\n" + //
            "vt 0.375000 0.250000\r\n" + //
            "vt 0.125000 0.500000\r\n" + //
            "vt 0.375000 0.500000\r\n" + //
            "vt 0.125000 0.750000\r\n" + //
            "s 0\r\n" + //
            "usemtl Material\r\n" + //
            "f 1/1/1 5/2/1 7/3/1 3/4/1\r\n" + //
            "f 4/5/2 3/4/2 7/6/2 8/7/2\r\n" + //
            "f 8/8/3 7/9/3 5/10/3 6/11/3\r\n" + //
            "f 6/12/4 2/13/4 4/5/4 8/14/4\r\n" + //
            "f 2/13/5 1/1/5 3/4/5 4/5/5\r\n" + //
            "f 6/11/6 5/10/6 1/1/6 2/13/6\r\n" + //
            "";
    public final static String defaultMtl = "# Blender 4.0.2 MTL File: 'None'\r\n" + //
            "# www.blender.org\r\n" + //
            "\r\n" + //
            "newmtl Material\r\n" + //
            "Ns 250.000000\r\n" + //
            "Ka 1.000000 1.000000 1.000000\r\n" + //
            "Kd 0.800000 0.800000 0.800000\r\n" + //
            "Ks 0.500000 0.500000 0.500000\r\n" + //
            "Ke 0.000000 0.000000 0.000000\r\n" + //
            "Ni 1.450000\r\n" + //
            "d 1.000000\r\n" + //
            "illum 2\r\n" + //
            "";
}