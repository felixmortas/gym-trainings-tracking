package com.brentvatne.exoplayer;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1362j implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f18911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O0.i f18912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18913d;

    public C1362j(Context context, Long l10) {
        kotlin.jvm.internal.q.g(context, "context");
        this.f18910a = context;
        this.f18911b = l10;
        this.f18912c = e(g());
    }

    private final O0.i e(Long l10) {
        O0.i iVarA = new O0.i.b(this.f18910a).d(l10 != null ? l10.longValue() : 1000000L).a();
        kotlin.jvm.internal.q.f(iVarA, "build(...)");
        return iVarA;
    }

    @Override // com.brentvatne.exoplayer.D
    public void a(boolean z10) {
        this.f18913d = z10;
    }

    @Override // com.brentvatne.exoplayer.D
    public O0.k b(int i10) {
        return f() ? new E(i10) : new O0.j(i10);
    }

    @Override // com.brentvatne.exoplayer.D
    public O0.i c() {
        return this.f18912c;
    }

    @Override // com.brentvatne.exoplayer.D
    public void d(long j10) {
        Long lG = g();
        if (lG != null && lG.longValue() == j10) {
            return;
        }
        h(Long.valueOf(j10));
        this.f18912c = e(Long.valueOf(j10));
    }

    public boolean f() {
        return this.f18913d;
    }

    public Long g() {
        return this.f18911b;
    }

    public void h(Long l10) {
        this.f18911b = l10;
    }

    public /* synthetic */ C1362j(Context context, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : l10);
    }
}
