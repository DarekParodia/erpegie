public class I_c_view3D extends I_command {
    private I_userInput userInput;

    public I_c_view3D(I_userInput userInput) {
        super("view3d", "Renders 3d model in map and statistics area",
                "view3d [String: asset_name (cj, cube, test)], view3d (disable)",
                I_colors.Color.Cyan);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        String str;
        try {
            str = args[0];
        } catch (Exception e) {
            str = "";
        }
        I_asset3D a;
        float px = -64, py = -1, pz = 2, sx = 5, sy = 4, sz = 5;
        switch (str) {
            case "cj":
                a = I_assets.getCJ();
                userInput.addSystemMessage("3D model set to CJ");
                break;
            case "cube":
                a = I_assets.getCUBE();
                sx = 20;
                sy = 20;
                sz = 15;
                userInput.addSystemMessage("3D model set to CUBE");
                break;
            case "test":
                a = I_assets.getTEST();
                py = 0;
                sx = 7;
                userInput.addSystemMessage("3D model set to TEST");
                break;
            case "tree":
                a = I_assets.getTREE();
                userInput.addSystemMessage("3D model set to TREE");
                break;
            default:
                a = null;
                userInput.addSystemMessage("3D model disabled");
                break;
        }
        if (a == null) {
            I_prog.main.setAsset3D(null);
            return;
        }
        a.setPos(px, py, pz);
        a.setScale(sx, sy, sz);
        I_prog.main.setAsset3D(a);
    }
}
