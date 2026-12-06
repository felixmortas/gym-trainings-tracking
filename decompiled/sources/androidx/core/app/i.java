package androidx.core.app;

import android.content.res.Configuration;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f12717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Configuration f12718b;

    public i(boolean z10) {
        this.f12717a = z10;
    }

    public final boolean a() {
        return this.f12717a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(boolean z10, Configuration newConfig) {
        this(z10);
        kotlin.jvm.internal.q.g(newConfig, "newConfig");
        this.f12718b = newConfig;
    }
}
