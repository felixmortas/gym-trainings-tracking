package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.C0849b;
import S5.AbstractC0891c;
import S5.InterfaceC0899k;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class P implements AbstractC0891c.InterfaceC0150c, R5.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q5.a.f f20937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0849b f20938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0899k f20939c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f20940d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20941e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C1515c f20942f;

    public P(C1515c c1515c, Q5.a.f fVar, C0849b c0849b) {
        this.f20942f = c1515c;
        this.f20937a = fVar;
        this.f20938b = c0849b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        InterfaceC0899k interfaceC0899k;
        if (!this.f20941e || (interfaceC0899k = this.f20939c) == null) {
            return;
        }
        this.f20937a.p(interfaceC0899k, this.f20940d);
    }

    @Override // R5.F
    public final void a(InterfaceC0899k interfaceC0899k, Set set) {
        if (interfaceC0899k == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            b(new C0838b(4));
        } else {
            this.f20939c = interfaceC0899k;
            this.f20940d = set;
            i();
        }
    }

    @Override // R5.F
    public final void b(C0838b c0838b) {
        M m10 = (M) this.f20942f.f20986j.get(this.f20938b);
        if (m10 != null) {
            m10.I(c0838b);
        }
    }

    @Override // S5.AbstractC0891c.InterfaceC0150c
    public final void c(C0838b c0838b) {
        this.f20942f.f20990n.post(new O(this, c0838b));
    }

    @Override // R5.F
    public final void d(int i10) {
        M m10 = (M) this.f20942f.f20986j.get(this.f20938b);
        if (m10 != null) {
            if (m10.f20928i) {
                m10.I(new C0838b(17));
            } else {
                m10.c(i10);
            }
        }
    }
}
