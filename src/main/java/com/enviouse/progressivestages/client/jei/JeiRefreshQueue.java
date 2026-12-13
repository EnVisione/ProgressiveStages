package com.enviouse.progressivestages.client.jei;

import java.util.function.Consumer;

/** Keeps JEI ingredient callbacks from scheduling another refresh during a refresh. */
final class JeiRefreshQueue {
    private boolean queued;
    private long generation;

    void schedule(Consumer<Runnable> enqueue, Runnable firstPass, Runnable secondPass) {
        if (queued) return;
        queued = true;
        long ticket = generation;
        try {
            enqueue.accept(() -> {
                if (ticket != generation) return;
                try {
                    firstPass.run();
                    enqueue.accept(() -> {
                        if (ticket != generation) return;
                        try {
                            secondPass.run();
                        } finally {
                            queued = false;
                        }
                    });
                } catch (Throwable failure) {
                    queued = false;
                    throw failure;
                }
            });
        } catch (Throwable failure) {
            queued = false;
            throw failure;
        }
    }

    void reset() {
        generation++;
        queued = false;
    }
}
