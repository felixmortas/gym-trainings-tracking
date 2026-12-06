package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.I;
import androidx.lifecycle.InterfaceC1211o;
import androidx.lifecycle.L;
import androidx.lifecycle.N;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import p242s.l;

/* JADX INFO: loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f14166c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1211o f14167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f14168b;

    public static class a extends u implements j0.c.b {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f14169l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Bundle f14170m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final p126j0.c f14171n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private InterfaceC1211o f14172o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private C0266b f14173p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private p126j0.c f14174q;

        a(int i10, Bundle bundle, p126j0.c cVar, p126j0.c cVar2) {
            this.f14169l = i10;
            this.f14170m = bundle;
            this.f14171n = cVar;
            this.f14174q = cVar2;
            cVar.u(i10, this);
        }

        @Override // j0.c.b
        public void a(p126j0.c cVar, Object obj) {
            if (b.f14166c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                n(obj);
                return;
            }
            if (b.f14166c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            l(obj);
        }

        @Override // androidx.lifecycle.LiveData
        protected void j() {
            if (b.f14166c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f14171n.x();
        }

        @Override // androidx.lifecycle.LiveData
        protected void k() {
            if (b.f14166c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f14171n.y();
        }

        @Override // androidx.lifecycle.LiveData
        public void m(v vVar) {
            super.m(vVar);
            this.f14172o = null;
            this.f14173p = null;
        }

        @Override // androidx.lifecycle.u, androidx.lifecycle.LiveData
        public void n(Object obj) {
            super.n(obj);
            p126j0.c cVar = this.f14174q;
            if (cVar != null) {
                cVar.v();
                this.f14174q = null;
            }
        }

        p126j0.c o(boolean z10) {
            if (b.f14166c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f14171n.c();
            this.f14171n.b();
            C0266b c0266b = this.f14173p;
            if (c0266b != null) {
                m(c0266b);
                if (z10) {
                    c0266b.d();
                }
            }
            this.f14171n.A(this);
            if ((c0266b == null || c0266b.c()) && !z10) {
                return this.f14171n;
            }
            this.f14171n.v();
            return this.f14174q;
        }

        public void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f14169l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f14170m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f14171n);
            this.f14171n.h(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f14173p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f14173p);
                this.f14173p.b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(q().e(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(g());
        }

        p126j0.c q() {
            return this.f14171n;
        }

        void r() {
            InterfaceC1211o interfaceC1211o = this.f14172o;
            C0266b c0266b = this.f14173p;
            if (interfaceC1211o == null || c0266b == null) {
                return;
            }
            super.m(c0266b);
            h(interfaceC1211o, c0266b);
        }

        p126j0.c s(InterfaceC1211o interfaceC1211o, androidx.loader.app.a.InterfaceC0265a interfaceC0265a) {
            C0266b c0266b = new C0266b(this.f14171n, interfaceC0265a);
            h(interfaceC1211o, c0266b);
            v vVar = this.f14173p;
            if (vVar != null) {
                m(vVar);
            }
            this.f14172o = interfaceC1211o;
            this.f14173p = c0266b;
            return this.f14171n;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f14169l);
            sb2.append(" : ");
            L.b.a(this.f14171n, sb2);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0266b implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p126j0.c f14175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.loader.app.a.InterfaceC0265a f14176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14177c = false;

        C0266b(p126j0.c cVar, androidx.loader.app.a.InterfaceC0265a interfaceC0265a) {
            this.f14175a = cVar;
            this.f14176b = interfaceC0265a;
        }

        @Override // androidx.lifecycle.v
        public void a(Object obj) {
            if (b.f14166c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f14175a + ": " + this.f14175a.e(obj));
            }
            this.f14176b.a(this.f14175a, obj);
            this.f14177c = true;
        }

        public void b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f14177c);
        }

        boolean c() {
            return this.f14177c;
        }

        void d() {
            if (this.f14177c) {
                if (b.f14166c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f14175a);
                }
                this.f14176b.c(this.f14175a);
            }
        }

        public String toString() {
            return this.f14176b.toString();
        }
    }

    static class c extends I {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final L.b f14178f = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private l f14179d = new l();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f14180e = false;

        static class a implements L.b {
            a() {
            }

            @Override // androidx.lifecycle.L.b
            public I a(Class cls) {
                return new c();
            }
        }

        c() {
        }

        static c h(N n10) {
            return (c) new L(n10, f14178f).a(c.class);
        }

        @Override // androidx.lifecycle.I
        protected void d() {
            super.d();
            int iL = this.f14179d.l();
            for (int i10 = 0; i10 < iL; i10++) {
                ((a) this.f14179d.m(i10)).o(true);
            }
            this.f14179d.b();
        }

        public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f14179d.l() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f14179d.l(); i10++) {
                    a aVar = (a) this.f14179d.m(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f14179d.j(i10));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.p(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void g() {
            this.f14180e = false;
        }

        a i(int i10) {
            return (a) this.f14179d.f(i10);
        }

        boolean j() {
            return this.f14180e;
        }

        void k() {
            int iL = this.f14179d.l();
            for (int i10 = 0; i10 < iL; i10++) {
                ((a) this.f14179d.m(i10)).r();
            }
        }

        void l(int i10, a aVar) {
            this.f14179d.k(i10, aVar);
        }

        void m() {
            this.f14180e = true;
        }
    }

    b(InterfaceC1211o interfaceC1211o, N n10) {
        this.f14167a = interfaceC1211o;
        this.f14168b = c.h(n10);
    }

    private p126j0.c e(int i10, Bundle bundle, androidx.loader.app.a.InterfaceC0265a interfaceC0265a, p126j0.c cVar) {
        try {
            this.f14168b.m();
            p126j0.c cVarB = interfaceC0265a.b(i10, bundle);
            if (cVarB == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (cVarB.getClass().isMemberClass() && !Modifier.isStatic(cVarB.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + cVarB);
            }
            a aVar = new a(i10, bundle, cVarB, cVar);
            if (f14166c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.f14168b.l(i10, aVar);
            this.f14168b.g();
            return aVar.s(this.f14167a, interfaceC0265a);
        } catch (Throwable th) {
            this.f14168b.g();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f14168b.f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public p126j0.c c(int i10, Bundle bundle, androidx.loader.app.a.InterfaceC0265a interfaceC0265a) {
        if (this.f14168b.j()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a aVarI = this.f14168b.i(i10);
        if (f14166c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarI == null) {
            return e(i10, bundle, interfaceC0265a, null);
        }
        if (f14166c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarI);
        }
        return aVarI.s(this.f14167a, interfaceC0265a);
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f14168b.k();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        L.b.a(this.f14167a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}
