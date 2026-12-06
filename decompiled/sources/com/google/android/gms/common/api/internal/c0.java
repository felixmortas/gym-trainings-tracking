package com.google.android.gms.common.api.internal;

import P5.C0838b;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class c0 implements Q5.f.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q5.f f20993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q5.f.c f20994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ d0 f20995d;

    public c0(d0 d0Var, int i10, Q5.f fVar, Q5.f.c cVar) {
        this.f20995d = d0Var;
        this.f20992a = i10;
        this.f20993b = fVar;
        this.f20994c = cVar;
    }

    @Override // R5.InterfaceC0856i
    public final void a(C0838b c0838b) {
        Log.d("AutoManageHelper", "beginFailureResolution for ".concat(String.valueOf(c0838b)));
        this.f20995d.s(c0838b, this.f20992a);
    }
}
