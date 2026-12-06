package androidx.lifecycle;

import Tb.A0;
import java.io.Closeable;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1199c implements Closeable, Tb.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ab.g f14135a;

    public C1199c(Ab.g context) {
        kotlin.jvm.internal.q.g(context, "context");
        this.f14135a = context;
    }

    @Override // Tb.J
    public Ab.g X() {
        return this.f14135a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        A0.d(X(), null, 1, null);
    }
}
