package com.google.android.gms.common.api.internal;

import P5.C0838b;
import android.os.Bundle;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1537z implements R5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f21086a;

    public C1537z(G g10) {
        this.f21086a = g10;
    }

    @Override // R5.s
    public final void a(Bundle bundle) {
    }

    @Override // R5.s
    public final void b() {
        Iterator it = this.f21086a.f20903f.values().iterator();
        while (it.hasNext()) {
            ((Q5.a.f) it.next()).disconnect();
        }
        this.f21086a.f20911p.f20886p = Collections.EMPTY_SET;
    }

    @Override // R5.s
    public final void d() throws Throwable {
        this.f21086a.o();
    }

    @Override // R5.s
    public final void e(int i10) {
    }

    @Override // R5.s
    public final AbstractC1514b f(AbstractC1514b abstractC1514b) {
        this.f21086a.f20911p.f20878h.add(abstractC1514b);
        return abstractC1514b;
    }

    @Override // R5.s
    public final boolean g() {
        return true;
    }

    @Override // R5.s
    public final AbstractC1514b h(AbstractC1514b abstractC1514b) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // R5.s
    public final void c(C0838b c0838b, Q5.a aVar, boolean z10) {
    }
}
