package androidx.core.app;

import android.content.res.Configuration;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f12857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Configuration f12858b;

    public t(boolean z10) {
        this.f12857a = z10;
    }

    public final boolean a() {
        return this.f12857a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(boolean z10, Configuration newConfig) {
        this(z10);
        kotlin.jvm.internal.q.g(newConfig, "newConfig");
        this.f12858b = newConfig;
    }
}
