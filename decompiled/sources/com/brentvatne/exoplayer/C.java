package com.brentvatne.exoplayer;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f18771a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p243s0.r f18772b;

    private C() {
    }

    public final r0.g.a a(p230r0.r factory) {
        kotlin.jvm.internal.q.g(factory, "factory");
        if (f18772b == null) {
            return factory;
        }
        p243s0.c.C0625c c0625c = new p243s0.c.C0625c();
        p243s0.r rVar = f18772b;
        kotlin.jvm.internal.q.d(rVar);
        p243s0.c.C0625c c0625cE = c0625c.d(rVar).e(factory);
        kotlin.jvm.internal.q.f(c0625cE, "setUpstreamDataSourceFactory(...)");
        return c0625cE;
    }

    public final void b(Context context, int i10) {
        kotlin.jvm.internal.q.g(context, "context");
        if (f18772b != null || i10 <= 0) {
            return;
        }
        long j10 = 1024;
        f18772b = new p243s0.r(new File(context.getCacheDir(), "RNVCache"), new p243s0.p(((long) i10) * j10 * j10), new p217q0.c(context));
    }
}
