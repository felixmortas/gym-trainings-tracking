package com.google.android.gms.common.api.internal;

import P5.C0838b;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class k0 implements R5.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1519g f21043a;

    /* synthetic */ k0(C1519g c1519g, R5.K k10) {
        this.f21043a = c1519g;
    }

    @Override // R5.z
    public final void a(Bundle bundle) {
        this.f21043a.f21026o.lock();
        try {
            C1519g.x(this.f21043a, bundle);
            this.f21043a.f21023j = C0838b.f5742e;
            C1519g.y(this.f21043a);
        } finally {
            this.f21043a.f21026o.unlock();
        }
    }

    @Override // R5.z
    public final void b(C0838b c0838b) {
        this.f21043a.f21026o.lock();
        try {
            this.f21043a.f21023j = c0838b;
            C1519g.y(this.f21043a);
        } finally {
            this.f21043a.f21026o.unlock();
        }
    }

    @Override // R5.z
    public final void c(int i10, boolean z10) {
        this.f21043a.f21026o.lock();
        try {
            C1519g c1519g = this.f21043a;
            if (c1519g.f21025n || c1519g.f21024m == null || !c1519g.f21024m.w()) {
                this.f21043a.f21025n = false;
                C1519g.w(this.f21043a, i10, z10);
            } else {
                this.f21043a.f21025n = true;
                this.f21043a.f21018e.c(i10);
            }
        } finally {
            this.f21043a.f21026o.unlock();
        }
    }
}
