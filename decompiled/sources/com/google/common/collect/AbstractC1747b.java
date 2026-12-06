package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1747b extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f23128a = a.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f23129b;

    /* JADX INFO: renamed from: com.google.common.collect.b$a */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC1747b() {
    }

    private boolean e() {
        this.f23128a = a.FAILED;
        this.f23129b = b();
        if (this.f23128a == a.DONE) {
            return false;
        }
        this.f23128a = a.READY;
        return true;
    }

    protected abstract Object b();

    protected final Object d() {
        this.f23128a = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        K6.m.p(this.f23128a != a.FAILED);
        int iOrdinal = this.f23128a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return e();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f23128a = a.NOT_READY;
        Object objA = M.a(this.f23129b);
        this.f23129b = null;
        return objA;
    }
}
