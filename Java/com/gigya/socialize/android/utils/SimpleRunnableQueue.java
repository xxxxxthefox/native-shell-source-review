package com.gigya.socialize.android.utils;

import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class SimpleRunnableQueue {
    private boolean released = false;
    private Queue<Runnable> queue = new LinkedList();

    public void enqueue(Runnable task) {
        if (!this.released) {
            this.queue.add(task);
        } else {
            task.run();
        }
    }

    public void release() {
        this.released = true;
        Runnable task = this.queue.poll();
        while (task != null) {
            task.run();
            Runnable task2 = this.queue.poll();
            task = task2;
        }
    }
}
