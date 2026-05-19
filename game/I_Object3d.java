public class I_Object3d {
    private I_Vertex3D position = new I_Vertex3D(0, 0, 0);
    private I_Vertex3D rotation = new I_Vertex3D(0, 0, 0);
    private I_Vertex3D scale = new I_Vertex3D(5, 5, 5);
    private int screenWidth, screenHeight;
    private int frameX, frameY;
    private I_asset3D asset;
    private I_interfejs inter;
    private boolean culling = true;
    private float distanceToCamera = 0;

    // used for camera
    public I_Object3d(I_interfejs inter, int screenWidth, int screenHeight,
            int frameX, int frameY) {
        this.inter = inter;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.frameX = frameX;
        this.frameY = frameY;
    }

    // used for objects
    public I_Object3d(I_asset3D asset, I_Vertex3D position, I_Vertex3D rotation, I_Vertex3D scale) {
        this.asset = asset;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
    }

    public I_Object3d(I_Vertex3D position, I_Vertex3D rotation, I_Vertex3D scale) {
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
    }

    // specific use case
    public I_Object3d(I_asset3D asset, I_Vertex3D position, I_Vertex3D rotation, I_Vertex3D scale, boolean culling) {
        this.asset = asset;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
        this.culling = culling;
    }

    /*
     * gdy byl robiony render 3d nie wzieto pod uwage tego ze kiedys moze przyjsc
     * tryb pierwszoosobowy i asset dziala jak obiekt 3d wiec trzeba mu zmienić
     * pozycje itp ale trzeba je przywrócić po renderze bo inne obiekty korzystają z
     * tego samegoa assetu aby ramu nie zabierać bo kazdy asset musi byc wczytany z
     * pliku i wogole
     */
    public void render(I_Object3d camera, I_asset3D asset) {
        I_Vertex3D calculatedPos = new I_Vertex3D(0, 0, 0);
        I_Vertex3D calculatedRot = new I_Vertex3D(0, 0, 0);

        // oblicz pozycje w odniesieniu do kamery
        calculatedPos.add(this.position);
        calculatedPos.subtract(camera.getPos());
        calculatedPos = this.calculateRelatedPos(calculatedPos, camera.getRot());

        // ustaw zmienne finalne aby wątki miały do nich dostęp i nie mogły ulec zmianie
        final I_Vertex3D cp = calculatedPos;
        final I_Vertex3D cr = calculatedRot;
        final I_Vertex3D cs = this.scale;

        // substact a constant value, to center object on camera because
        // I_interfejs.render3d doesn't include camera
        calculatedPos.subtract(new I_Vertex3D(0, 0, 10));

        // te watki to po to ze jak za dlugo renderuje to sie zatrzymuje
        Thread renderThread = new Thread(() -> {
            camera.renderAsset(asset, cp, cr, cs);
        });

        renderThread.start();
        try {
            renderThread.join(30); // Wait
            if (renderThread.isAlive()) {
                renderThread.interrupt(); // Interrupt the thread if it's still running
            }
            renderThread = null;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void render(I_Object3d camera) {
        this.render(camera, this.asset);
    }

    public I_Vertex3D calculateRelatedPos(I_Vertex3D position, I_Vertex3D rotation) {
        float cosX = (float) Math.cos(rotation.getX());
        float sinX = (float) Math.sin(rotation.getX());
        float cosY = (float) Math.cos(rotation.getY());
        float sinY = (float) Math.sin(rotation.getY());
        float cosZ = (float) Math.cos(rotation.getZ());
        float sinZ = (float) Math.sin(rotation.getZ());

        float newX = position.getX() * cosY * cosZ + position.getY() * (cosZ * sinX * sinY - cosX * sinZ)
                + position.getZ() * (cosX * cosZ * sinY + sinX * sinZ);
        float newY = position.getX() * cosY * sinZ + position.getY() * (cosX * cosZ + sinX * sinY * sinZ)
                + position.getZ() * (cosX * sinY * sinZ - cosZ * sinX);
        float newZ = -position.getX() * sinY + position.getY() * cosY * sinX + position.getZ() * cosX * cosY;

        return new I_Vertex3D(newX, newY, newZ);
    }

    public I_Vertex3D calculateRealtedRot(I_Vertex3D rotation, I_Object3d camera) {
        I_Vertex3D calculatedRot = new I_Vertex3D(0, 0, 0);

        calculatedRot.setX(rotation.getX() + camera.getRot().getX());
        calculatedRot.setY(rotation.getY() + camera.getRot().getY());
        calculatedRot.setZ(rotation.getZ() + camera.getRot().getZ());

        return calculatedRot;
    }

    float a = 90;

    public void renderAsset(I_asset3D asset) {
        this.renderAsset(asset, this.position, this.rotation, this.scale);
    }

    public void renderAsset(I_asset3D asset, I_Vertex3D position, I_Vertex3D rotation, I_Vertex3D scale) {
        float fov = (float) Math.toRadians(270 - a);// (float) (1 / Math.tan(Math.toRadians(10) / 2.0f));
        inter.render3D(position, rotation, scale, asset, fov, this.screenWidth, this.screenHeight, this.frameX,
                this.frameY,
                false, false, this.culling);
        // a += 0.1f;
    }

    public void calculateDistanceToCamera(I_Object3d camera) {
        this.distanceToCamera = this.position.distance(camera.getPos());
    }

    public void setPos(I_Vertex3D position) {
        this.position = position;
    }

    public void setRot(I_Vertex3D rotation) {
        this.rotation = rotation;
    }

    public void setScale(I_Vertex3D scale) {
        this.scale = scale;
    }

    public void setAsset(I_asset3D asset) {
        this.asset = asset;
    }

    public void setDimensions(int screenWidth, int screenHeight, int frameX, int frameY) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.frameX = frameX;
        this.frameY = frameY;
    }

    public I_interfejs getInterfejs() {
        return inter;
    }

    public int getScreenWidth() {
        return screenWidth;
    }

    public int getScreenHeight() {
        return screenHeight;
    }

    public int getFrameX() {
        return frameX;
    }

    public int getFrameY() {
        return frameY;
    }

    public I_Vertex3D getPos() {
        return position;
    }

    public I_Vertex3D getRot() {
        return rotation;
    }

    public I_Vertex3D getScale() {
        return scale;
    }

    public float getCameraDistance() {
        return distanceToCamera;
    }

    public I_asset3D getCopyAsset() {
        return this.asset.copy();
    }
}
