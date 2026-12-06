package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.AbstractC1123n0;
import androidx.core.view.C1119l0;
import androidx.core.view.InterfaceC1121m0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f11001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    InterfaceC1121m0 f11002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11003e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11000b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC1123n0 f11004f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList f10999a = new ArrayList();

    class a extends AbstractC1123n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11005a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f11006b = 0;

        a() {
        }

        @Override // androidx.core.view.InterfaceC1121m0
        public void b(View view) {
            int i10 = this.f11006b + 1;
            this.f11006b = i10;
            if (i10 == h.this.f10999a.size()) {
                InterfaceC1121m0 interfaceC1121m0 = h.this.f11002d;
                if (interfaceC1121m0 != null) {
                    interfaceC1121m0.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.AbstractC1123n0, androidx.core.view.InterfaceC1121m0
        public void c(View view) {
            if (this.f11005a) {
                return;
            }
            this.f11005a = true;
            InterfaceC1121m0 interfaceC1121m0 = h.this.f11002d;
            if (interfaceC1121m0 != null) {
                interfaceC1121m0.c(null);
            }
        }

        void d() {
            this.f11006b = 0;
            this.f11005a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f11003e) {
            Iterator it = this.f10999a.iterator();
            while (it.hasNext()) {
                ((C1119l0) it.next()).c();
            }
            this.f11003e = false;
        }
    }

    void b() {
        this.f11003e = false;
    }

    public h c(C1119l0 c1119l0) {
        if (!this.f11003e) {
            this.f10999a.add(c1119l0);
        }
        return this;
    }

    public h d(C1119l0 c1119l0, C1119l0 c1119l1) {
        this.f10999a.add(c1119l0);
        c1119l1.i(c1119l0.d());
        this.f10999a.add(c1119l1);
        return this;
    }

    public h e(long j10) {
        if (!this.f11003e) {
            this.f11000b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f11003e) {
            this.f11001c = interpolator;
        }
        return this;
    }

    public h g(InterfaceC1121m0 interfaceC1121m0) {
        if (!this.f11003e) {
            this.f11002d = interfaceC1121m0;
        }
        return this;
    }

    public void h() {
        if (this.f11003e) {
            return;
        }
        for (C1119l0 c1119l0 : this.f10999a) {
            long j10 = this.f11000b;
            if (j10 >= 0) {
                c1119l0.e(j10);
            }
            Interpolator interpolator = this.f11001c;
            if (interpolator != null) {
                c1119l0.f(interpolator);
            }
            if (this.f11002d != null) {
                c1119l0.g(this.f11004f);
            }
            c1119l0.k();
        }
        this.f11003e = true;
    }
}
