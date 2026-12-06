package com.facebook.imagepipeline.producers;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Deque f19941c;

    public q0(Executor executor) {
        kotlin.jvm.internal.q.g(executor, "executor");
        this.f19939a = executor;
        this.f19941c = new ArrayDeque();
    }

    @Override // com.facebook.imagepipeline.producers.p0
    public synchronized void a(Runnable runnable) {
        kotlin.jvm.internal.q.g(runnable, "runnable");
        this.f19941c.remove(runnable);
    }

    @Override // com.facebook.imagepipeline.producers.p0
    public synchronized void b(Runnable runnable) {
        try {
            kotlin.jvm.internal.q.g(runnable, "runnable");
            if (this.f19940b) {
                this.f19941c.add(runnable);
            } else {
                this.f19939a.execute(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
