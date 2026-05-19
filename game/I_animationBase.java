public interface I_animationBase {
    public static final double deltaTime = 0.0;
    public static final double startTime = (double) System.currentTimeMillis();
    public static final boolean hasEnded = false;

    void run();

    boolean hasEnded();
}
