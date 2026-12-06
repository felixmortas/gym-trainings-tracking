package com.google.android.gms.common.api.internal;

import P5.C0838b;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class l0 implements R5.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1519g f21045a;

    /* synthetic */ l0(C1519g c1519g, R5.L l10) {
        this.f21045a = c1519g;
    }

    @Override // R5.z
    public final void a(Bundle bundle) {
        this.f21045a.f21026o.lock();
        try {
            this.f21045a.f21024m = C0838b.f5742e;
            C1519g.y(this.f21045a);
        } finally {
            this.f21045a.f21026o.unlock();
        }
    }

    @Override // R5.z
    public final void b(C0838b c0838b) {
        this.f21045a.f21026o.lock();
        try {
            this.f21045a.f21024m = c0838b;
            C1519g.y(this.f21045a);
        } finally {
            this.f21045a.f21026o.unlock();
        }
    }

    @Override // R5.z
    public final void c(int i10, boolean z10) {
        this.f21045a.f21026o.lock();
        try {
            C1519g c1519g = this.f21045a;
            if (c1519g.f21025n) {
                c1519g.f21025n = false;
                C1519g.w(this.f21045a, i10, z10);
            } else {
                c1519g.f21025n = true;
                this.f21045a.f21017d.c(i10);
            }
        } finally {
            this.f21045a.f21026o.unlock();
        }
    }
}
