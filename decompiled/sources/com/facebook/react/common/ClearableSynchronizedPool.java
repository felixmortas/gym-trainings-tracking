package com.facebook.react.common;

import L.e;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class ClearableSynchronizedPool<T> implements e {
    private final Object[] pool;
    private int size;

    public ClearableSynchronizedPool(int i10) {
        this.pool = new Object[i10];
    }

    @Override // L.e
    public synchronized T acquire() {
        int i10 = this.size;
        if (i10 == 0) {
            return null;
        }
        int i11 = i10 - 1;
        this.size = i11;
        T t10 = (T) this.pool[i11];
        q.e(t10, "null cannot be cast to non-null type T of com.facebook.react.common.ClearableSynchronizedPool");
        this.pool[i11] = null;
        return t10;
    }

    public final synchronized void clear() {
        try {
            int i10 = this.size;
            for (int i11 = 0; i11 < i10; i11++) {
                this.pool[i11] = null;
            }
            this.size = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // L.e
    public synchronized boolean release(T instance) {
        q.g(instance, "instance");
        int i10 = this.size;
        Object[] objArr = this.pool;
        if (i10 == objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.size = i10 + 1;
        return true;
    }
}
