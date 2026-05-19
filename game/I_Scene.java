import java.util.ArrayList;
import java.util.List;

public class I_Scene {
    List<I_Object3d> objects = new ArrayList<I_Object3d>();
    I_Object3d camera;
    I_interfejs inter;
    int screenWidth, screenHeight;
    int frameX, frameY;

    public I_Scene(I_interfejs inter, int screenWidth, int screenHeight, int frameX, int frameY) {
        this.inter = inter;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.frameX = frameX;
        this.frameY = frameY;

        // initialize camera
        this.camera = new I_Object3d(inter, screenWidth, screenHeight, frameX, frameY);
    }

    public void addObject(I_Object3d object) {
        objects.add(object);
    }

    public void resetObjects() {
        this.objects = new ArrayList<I_Object3d>();
    }

    public void render() {
        List<Thread> threads = new ArrayList<>();

        for (I_Object3d object : objects) {
            Thread thread = new Thread(() -> {
                object.render(this.camera);
            });
            threads.add(thread);
            thread.start();
            try {
                thread.join();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        for (Thread thread : threads) {
            try {
                thread.join();
                thread = null;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.gc();
    }

    public void calculateCamDistance() {
        for (I_Object3d object : objects) {
            object.calculateDistanceToCamera(this.camera);
        }

        // trza je posortowac po odleglosci od kamery
        objects.sort((o1, o2) -> {
            if (o1.getCameraDistance() > o2.getCameraDistance()) {
                return -1;
            } else if (o1.getCameraDistance() < o2.getCameraDistance()) {
                return 1;
            } else {
                return 0;
            }
        });
    }

    public I_Object3d getFirstObject() {
        try {
            objects.get(0);
        } catch (Exception e) {
            return null;
        }
        return objects.get(0);
    }

    public void setCamera(I_Object3d camera) {
        this.camera = camera;
    }

    public void setCamPos(I_Vertex3D position) {
        this.camera.setPos(position);
    }

    public void setCamRot(I_Vertex3D rotation) {
        this.camera.setRot(rotation);
    }
}
