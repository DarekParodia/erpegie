package generator.lightSourceAssets;

import java.util.ArrayList;

class vectors {
    ArrayList<double[]> getVectors() {
        return new ArrayList<double[]>();
    }
}

public class lightSourceAssets {
    vectors vectorSet = new vectors();
    ArrayList<double[]> vectorsTemp = vectorSet.getVectors();

    protected ArrayList<double[]> initialVectors(int size) {
        vectorsTemp = new ArrayList<>();
        int halfSize = (size - 1) / 2;
        for (int i = -halfSize; i <= halfSize; i++) {
            for (int j = -halfSize; j <= halfSize; j++) {
                if (i == -halfSize || i == halfSize || j == -halfSize || j == halfSize) {
                    double[] vector = { i, j };
                    vectorsTemp.add(vector);
                }
            }
        }
        return vectorsTemp;
    }
}
