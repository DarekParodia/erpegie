public class I_Vertex2D {
    private float x, y;

    public I_Vertex2D(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public static I_Vertex2D[] sortByX(I_Vertex2D[] array) {
        if (array.length <= 1) {
            return array;
        }
        boolean isSorted = false;
        while (!isSorted) {
            isSorted = true;
            for (int i = 0; i < array.length - 1; i++) {
                if (array[i].getX() > array[i + 1].getX()) {
                    isSorted = false;
                    float tmpX = array[i + 1].getX();
                    array[i + 1].setX(array[i].getX());
                    array[i].setX(tmpX);
                }
            }
        }
        return array;
    }
}
