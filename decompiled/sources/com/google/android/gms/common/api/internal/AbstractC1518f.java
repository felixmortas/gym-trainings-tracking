package com.google.android.gms.common.api.internal;

import P5.C0840d;
import R5.InterfaceC0858k;
import S5.AbstractC0905q;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1518f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0840d[] f21005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21007c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.f$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC0858k f21008a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0840d[] f21010c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21009b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21011d = 0;

        /* synthetic */ a(R5.H h10) {
        }

        public AbstractC1518f a() {
            AbstractC0905q.b(this.f21008a != null, "execute parameter required");
            return new U(this, this.f21010c, this.f21009b, this.f21011d);
        }

        public a b(InterfaceC0858k interfaceC0858k) {
            this.f21008a = interfaceC0858k;
            return this;
        }

        public a c(boolean z10) {
            this.f21009b = z10;
            return this;
        }

        public a d(C0840d... c0840dArr) {
            this.f21010c = c0840dArr;
            return this;
        }

        public a e(int i10) {
            this.f21011d = i10;
            return this;
        }
    }

    protected AbstractC1518f(C0840d[] c0840dArr, boolean z10, int i10) {
        this.f21005a = c0840dArr;
        boolean z11 = false;
        if (c0840dArr != null && z10) {
            z11 = true;
        }
        this.f21006b = z11;
        this.f21007c = i10;
    }

    public static a a() {
        return new a(null);
    }

    protected abstract void b(Q5.a.b bVar, p197o6.j jVar);

    public boolean c() {
        return this.f21006b;
    }

    public final int d() {
        return this.f21007c;
    }

    public final C0840d[] e() {
        return this.f21005a;
    }
}
