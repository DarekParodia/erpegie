public abstract class I_animation {
    public I_main main;
    public int maxFPS;

    public I_animation(final int maxFPS, final I_main main) {
        this.main = main;
        this.maxFPS = maxFPS;
    }

    public abstract void run();

    public abstract boolean hasEnded();
}
