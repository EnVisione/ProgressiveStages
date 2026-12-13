package com.enviouse.progressivestages.client.jei;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JeiRefreshQueueTest {
    @Test
    void ingredientCallbacksDuringBothPassesDoNotStartAnotherRefresh() {
        JeiRefreshQueue refreshes = new JeiRefreshQueue();
        Deque<Runnable> pending = new ArrayDeque<>();
        AtomicInteger passes = new AtomicInteger();
        Runnable[] callback = new Runnable[1];
        Runnable pass = () -> {
            passes.incrementAndGet();
            callback[0].run();
        };
        callback[0] = () -> refreshes.schedule(pending::addLast, pass, pass);

        callback[0].run();
        assertEquals(1, pending.size());
        pending.removeFirst().run();
        assertEquals(1, pending.size());
        pending.removeFirst().run();
        assertEquals(0, pending.size());
        assertEquals(2, passes.get());

        callback[0].run();
        assertEquals(1, pending.size());
    }

    @Test
    void stoppedRuntimeCannotRunOrReleaseAnOlderPendingPass() {
        JeiRefreshQueue refreshes = new JeiRefreshQueue();
        Deque<Runnable> pending = new ArrayDeque<>();
        AtomicInteger passes = new AtomicInteger();

        refreshes.schedule(pending::addLast, passes::incrementAndGet, passes::incrementAndGet);
        pending.removeFirst().run();
        refreshes.reset();
        refreshes.schedule(pending::addLast, passes::incrementAndGet, passes::incrementAndGet);

        pending.removeFirst().run();
        assertEquals(1, passes.get());
        pending.removeFirst().run();
        pending.removeFirst().run();
        assertEquals(3, passes.get());
        assertEquals(0, pending.size());
    }

    @Test
    void synchronousExecutorAlsoRejectsReentrantCallbacks() {
        JeiRefreshQueue refreshes = new JeiRefreshQueue();
        AtomicInteger passes = new AtomicInteger();
        Runnable[] callback = new Runnable[1];
        Runnable pass = () -> {
            passes.incrementAndGet();
            callback[0].run();
        };
        callback[0] = () -> refreshes.schedule(Runnable::run, pass, pass);

        callback[0].run();
        assertEquals(2, passes.get());
    }
}
