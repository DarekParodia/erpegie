public class I_Vertex3D {
    private float x, y, z;

    public I_Vertex3D(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void scale(float scale) {
        this.x *= scale;
        this.y *= scale;
        this.z *= scale;
    }

    public I_Vertex3D rotateX(float angle) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);
        float y = vertex.y;
        vertex.y = (float) (y * Math.cos(angle) - vertex.z * Math.sin(angle));
        vertex.z = (float) (y * Math.sin(angle) + vertex.z * Math.cos(angle));
        return vertex;
    }

    public I_Vertex3D rotateY(float angle) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);
        float x = vertex.x;
        vertex.x = (float) (x * Math.cos(angle) + vertex.z * Math.sin(angle));
        vertex.z = (float) (-x * Math.sin(angle) + vertex.z * Math.cos(angle));
        return vertex;
    }

    public I_Vertex3D rotateZ(float angle) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);
        float x = vertex.x;
        vertex.x = (float) (x * Math.cos(angle) - vertex.y * Math.sin(angle));
        vertex.y = (float) (x * Math.sin(angle) + vertex.y * Math.cos(angle));
        return vertex;
    }

    public I_Vertex3D rotate(float x, float y, float z) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);

        // Rotate around X-axis
        float y1 = vertex.y;
        float z1 = vertex.z;
        vertex.y = (float) (y1 * Math.cos(x) - z1 * Math.sin(x));
        vertex.z = (float) (y1 * Math.sin(x) + z1 * Math.cos(x));

        // Rotate around Y-axis
        float x2 = vertex.x;
        float z2 = vertex.z;
        vertex.x = (float) (x2 * Math.cos(y) + z2 * Math.sin(y));
        vertex.z = (float) (-x2 * Math.sin(y) + z2 * Math.cos(y));

        // Rotate around Z-axis
        float x3 = vertex.x;
        float y3 = vertex.y;
        vertex.x = (float) (x3 * Math.cos(z) - y3 * Math.sin(z));
        vertex.y = (float) (x3 * Math.sin(z) + y3 * Math.cos(z));

        return vertex;
    }

    public I_Vertex3D translateX(float x) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);
        vertex.x += x;
        return vertex;
    }

    public I_Vertex3D translateY(float y) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);
        vertex.y += y;
        return vertex;
    }

    public I_Vertex3D translateZ(float z) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);
        vertex.z += z;
        return vertex;
    }

    public I_Vertex3D translate(float x, float y, float z) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);
        vertex.x += x;
        vertex.y += y;
        vertex.z += z;
        return vertex;
    }

    public I_Vertex3D calculatePerspective(float radians, float dis) {
        I_Vertex3D vertex = new I_Vertex3D(this.x, this.y, this.z);
        float factor = (float) (dis * Math.cos(radians) / vertex.z);
        vertex.x = vertex.x * factor;
        vertex.y = vertex.y * factor;
        return vertex;
    }

    public void add(I_Vertex3D vertex) {
        this.x += vertex.x;
        this.y += vertex.y;
        this.z += vertex.z;
    }

    public void subtract(I_Vertex3D vertex) {
        this.x -= vertex.x;
        this.y -= vertex.y;
        this.z -= vertex.z;
    }

    public float distance(I_Vertex3D vertex) {
        return (float) Math.sqrt(Math.pow(this.x - vertex.x, 2) + Math.pow(this.y - vertex.y, 2)
                + Math.pow(this.z - vertex.z, 2));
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

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setZ(float z) {
        this.z = z;
    }

    public String toString() {
        return "I_Vertex3D(" + this.x + ", " + this.y + ", " + this.z + ")";
    }

    public I_Vertex3D crossProduct(I_Vertex3D line2) {
        return new I_Vertex3D(this.y * line2.z - this.z * line2.y, this.z * line2.x - this.x * line2.z,
                this.x * line2.y - this.y * line2.x);
    }

    public float dotProduct(I_Vertex3D line2) {
        return this.x * line2.x + this.y * line2.y + this.z * line2.z;
    }

    public float crossProductFloat(I_Vertex3D line2) {
        return this.x * line2.x + this.y * line2.y + this.z * line2.z;
    }
}