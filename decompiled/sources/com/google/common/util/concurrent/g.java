package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC1764t;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends AbstractC1764t implements Future {
    protected g() {
    }

    protected abstract Future c();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return c().cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return c().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return c().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return c().isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return c().get(j10, timeUnit);
    }
}
