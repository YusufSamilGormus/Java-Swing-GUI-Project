class AnimationTimer {
    private int startTime;
    private int totalDuration;
    private float angle;

    public AnimationTimer(int totalDuration) {
        this.totalDuration = totalDuration;
        startTime = (int) System.currentTimeMillis();
        angle = 0;
    }

    public void update() {
        int currentTime = (int) System.currentTimeMillis();
        int elapsedTime = currentTime - startTime;

        if (elapsedTime >= totalDuration) {
            elapsedTime = elapsedTime % totalDuration;
            startTime = currentTime - elapsedTime;
        }

        angle = 360 * elapsedTime / (float) totalDuration;
    }

    public float getAngle() {
        return angle;
    }
}