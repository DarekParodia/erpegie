import interfejs.rendering.I_material;

import java.util.ArrayList;
import java.util.List;

public class I_face {
    private List<I_Vertex3D> vertices = new ArrayList<>();
    private List<I_Vertex3D> vertexNormals = new ArrayList<>();
    private List<I_Vertex2D> vertexTextures = new ArrayList<>();
    private I_texture texture;

    public I_face(I_Vertex3D[] vertices, I_Vertex3D[] vertexNormals, I_texture texture) {
        for (I_Vertex3D vertex : vertices) {
            this.vertices.add(vertex);
        }
        for (I_Vertex3D vertexNormal : vertexNormals) {
            this.vertexNormals.add(vertexNormal);
        }
        this.texture = texture;
    }

    public I_face() {
    }

    public void addVertex(I_Vertex3D vertex) {
        this.vertices.add(vertex);
    }

    public void addVertexNormal(I_Vertex3D vertexNormal) {
        this.vertexNormals.add(vertexNormal);
    }

    public void addVertexTexture(I_Vertex2D vertexTexture) {
        this.vertexTextures.add(vertexTexture);
    }

    public void setMaterial(I_texture material) {
        this.texture = material;
    }

    public void setTexture(I_texture texture) {
        this.texture = texture;
    }

    public I_Vertex3D getVertex(int index) {
        return this.vertices.get(index);
    }

    public I_Vertex3D getVertexNormal(int index) {
        return this.vertexNormals.get(index);
    }

    public int getVertexCount() {
        return this.vertices.size();
    }

    // public I_material getMaterial() {
    // return this.material;
    // }

    public I_texture getMaterial() {
        return this.texture;
    }

    public I_face rotate(float angleX, float angleY, float angleZ) {
        I_face rotatedFace = new I_face();
        for (I_Vertex3D vertex : this.vertices) {
            rotatedFace.addVertex(vertex.rotate(angleX, angleY, angleZ));
        }
        for (I_Vertex3D vertexNormal : this.vertexNormals) {
            rotatedFace.addVertexNormal(vertexNormal.rotate(angleX, angleY, angleZ));
        }
        for (I_Vertex2D vertexTexture : this.vertexTextures) {
            rotatedFace.addVertexTexture(vertexTexture);
        }
        // rotatedFace.setMaterial(this.material);
        rotatedFace.setTexture(this.texture);
        return rotatedFace;
    }

}