package ru.foodband.jddd.core.shutdown;

public class JvmShutdownHook implements ShutdownHook {

    private static volatile boolean shuttingDown;

    public static void register() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> shuttingDown = true));
    }

    @Override
    public boolean isShuttingDown() {
        return shuttingDown;
    }

    @Override
    public void checkShuttingDown() {
        if (shuttingDown) throw new ShuttingDownException();
    }
}
