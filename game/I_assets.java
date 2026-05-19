public class I_assets {
    private static I_asset3D CJ;
    private static I_asset3D CUBE;
    private static I_asset3D TEST;
    private static I_asset3D TREE;
    private static I_asset3D HOUSE;
    private static I_asset3D KASZTELAN;
    private static I_asset3D LAMPA;

    public static final I_assets_audio audio = new I_assets_audio();

    public static void load() {
        audio.load();
        CJ = new I_asset3D("./assets/3d/cj.obj");
        CUBE = new I_asset3D("./assets/3d/cube.obj");
        TEST = new I_asset3D("./assets/3d/test.obj");
        TREE = new I_asset3D("./assets/3d/tree.obj", "./assets/3d/tree.mtl");
        HOUSE = new I_asset3D("./assets/3d/house.obj", "./assets/3d/house.mtl");
        KASZTELAN = new I_asset3D("./assets/3d/kasztelan.obj", "./assets/3d/kasztelan.mtl");
        LAMPA = new I_asset3D("./assets/3d/lampa.obj", "./assets/3d/lampa.mtl");
    }

    public static I_asset3D getCJ() {
        return CJ;
    }

    public static I_asset3D getCUBE() {
        return CUBE;
    }

    public static I_asset3D getTEST() {
        return TEST;
    }

    public static I_asset3D getTREE() {
        return TREE;
    }

    public static I_asset3D getHOUSE() {
        return HOUSE;
    }

    public static I_asset3D getKASZTELAN() {
        return KASZTELAN;
    }

    public static I_asset3D getLAMPA() {
        return LAMPA;
    }
}

class I_assets_audio {
    private I_audio wolf;
    private I_audio deer;
    private I_audio typing;
    private I_audio teleport;

    public void load() {
        wolf = new I_audio("./dzwieki/wilk.wav");
        deer = new I_audio("./dzwieki/sarna.wav");
        typing = new I_audio("./dzwieki/typing/1.wav");
        teleport = new I_audio("./dzwieki/teleport.wav");
    }

    public I_audio getWolf() {
        return wolf;
    }

    public I_audio getDeer() {
        return deer;
    }

    public I_audio getTyping() {
        return typing;
    }

    public I_audio getTeleport() {
        return teleport;
    }
}
