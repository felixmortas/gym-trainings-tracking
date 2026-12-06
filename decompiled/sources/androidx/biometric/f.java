package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.I;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class f extends I {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private u f11925A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f11926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BiometricPrompt.a f11927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BiometricPrompt.d f11928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BiometricPrompt.c f11929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.biometric.a f11930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f11931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DialogInterface.OnClickListener f11932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f11933k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private u f11940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u f11941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private u f11942t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private u f11943u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private u f11944v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private u f11946x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private u f11948z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11934l = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11945w = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f11947y = 0;

    class a extends BiometricPrompt.a {
        a() {
        }
    }

    private static final class b extends androidx.biometric.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f11950a;

        b(f fVar) {
            this.f11950a = new WeakReference(fVar);
        }

        @Override // androidx.biometric.a.d
        void a(int i10, CharSequence charSequence) {
            if (this.f11950a.get() == null || ((f) this.f11950a.get()).B() || !((f) this.f11950a.get()).z()) {
                return;
            }
            ((f) this.f11950a.get()).J(new androidx.biometric.c(i10, charSequence));
        }

        @Override // androidx.biometric.a.d
        void b() {
            if (this.f11950a.get() == null || !((f) this.f11950a.get()).z()) {
                return;
            }
            ((f) this.f11950a.get()).K(true);
        }

        @Override // androidx.biometric.a.d
        void c(CharSequence charSequence) {
            if (this.f11950a.get() != null) {
                ((f) this.f11950a.get()).L(charSequence);
            }
        }

        @Override // androidx.biometric.a.d
        void d(BiometricPrompt.b bVar) {
            if (this.f11950a.get() == null || !((f) this.f11950a.get()).z()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new BiometricPrompt.b(bVar.b(), ((f) this.f11950a.get()).t());
            }
            ((f) this.f11950a.get()).M(bVar);
        }
    }

    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f11951a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f11951a.post(runnable);
        }
    }

    private static class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f11952a;

        d(f fVar) {
            this.f11952a = new WeakReference(fVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f11952a.get() != null) {
                ((f) this.f11952a.get()).a0(true);
            }
        }
    }

    private static void e0(u uVar, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            uVar.n(obj);
        } else {
            uVar.l(obj);
        }
    }

    boolean A() {
        BiometricPrompt.d dVar = this.f11928f;
        return dVar == null || dVar.f();
    }

    boolean B() {
        return this.f11937o;
    }

    boolean C() {
        return this.f11938p;
    }

    LiveData D() {
        if (this.f11946x == null) {
            this.f11946x = new u();
        }
        return this.f11946x;
    }

    boolean E() {
        return this.f11945w;
    }

    boolean F() {
        return this.f11939q;
    }

    LiveData G() {
        if (this.f11944v == null) {
            this.f11944v = new u();
        }
        return this.f11944v;
    }

    boolean H() {
        return this.f11935m;
    }

    void I() {
        this.f11927e = null;
    }

    void J(androidx.biometric.c cVar) {
        if (this.f11941s == null) {
            this.f11941s = new u();
        }
        e0(this.f11941s, cVar);
    }

    void K(boolean z10) {
        if (this.f11943u == null) {
            this.f11943u = new u();
        }
        e0(this.f11943u, Boolean.valueOf(z10));
    }

    void L(CharSequence charSequence) {
        if (this.f11942t == null) {
            this.f11942t = new u();
        }
        e0(this.f11942t, charSequence);
    }

    void M(BiometricPrompt.b bVar) {
        if (this.f11940r == null) {
            this.f11940r = new u();
        }
        e0(this.f11940r, bVar);
    }

    void N(boolean z10) {
        this.f11936n = z10;
    }

    void O(int i10) {
        this.f11934l = i10;
    }

    void P(BiometricPrompt.a aVar) {
        this.f11927e = aVar;
    }

    void Q(Executor executor) {
        this.f11926d = executor;
    }

    void R(boolean z10) {
        this.f11937o = z10;
    }

    void S(BiometricPrompt.c cVar) {
        this.f11929g = cVar;
    }

    void T(boolean z10) {
        this.f11938p = z10;
    }

    void U(boolean z10) {
        if (this.f11946x == null) {
            this.f11946x = new u();
        }
        e0(this.f11946x, Boolean.valueOf(z10));
    }

    void V(boolean z10) {
        this.f11945w = z10;
    }

    void W(CharSequence charSequence) {
        if (this.f11925A == null) {
            this.f11925A = new u();
        }
        e0(this.f11925A, charSequence);
    }

    void X(int i10) {
        this.f11947y = i10;
    }

    void Y(int i10) {
        if (this.f11948z == null) {
            this.f11948z = new u();
        }
        e0(this.f11948z, Integer.valueOf(i10));
    }

    void Z(boolean z10) {
        this.f11939q = z10;
    }

    void a0(boolean z10) {
        if (this.f11944v == null) {
            this.f11944v = new u();
        }
        e0(this.f11944v, Boolean.valueOf(z10));
    }

    void b0(CharSequence charSequence) {
        this.f11933k = charSequence;
    }

    void c0(BiometricPrompt.d dVar) {
        this.f11928f = dVar;
    }

    void d0(boolean z10) {
        this.f11935m = z10;
    }

    int f() {
        BiometricPrompt.d dVar = this.f11928f;
        if (dVar != null) {
            return androidx.biometric.b.b(dVar, this.f11929g);
        }
        return 0;
    }

    androidx.biometric.a g() {
        if (this.f11930h == null) {
            this.f11930h = new androidx.biometric.a(new b(this));
        }
        return this.f11930h;
    }

    u h() {
        if (this.f11941s == null) {
            this.f11941s = new u();
        }
        return this.f11941s;
    }

    LiveData i() {
        if (this.f11942t == null) {
            this.f11942t = new u();
        }
        return this.f11942t;
    }

    LiveData j() {
        if (this.f11940r == null) {
            this.f11940r = new u();
        }
        return this.f11940r;
    }

    int k() {
        return this.f11934l;
    }

    g l() {
        if (this.f11931i == null) {
            this.f11931i = new g();
        }
        return this.f11931i;
    }

    BiometricPrompt.a m() {
        if (this.f11927e == null) {
            this.f11927e = new a();
        }
        return this.f11927e;
    }

    Executor n() {
        Executor executor = this.f11926d;
        return executor != null ? executor : new c();
    }

    BiometricPrompt.c o() {
        return this.f11929g;
    }

    CharSequence p() {
        BiometricPrompt.d dVar = this.f11928f;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    LiveData q() {
        if (this.f11925A == null) {
            this.f11925A = new u();
        }
        return this.f11925A;
    }

    int r() {
        return this.f11947y;
    }

    LiveData s() {
        if (this.f11948z == null) {
            this.f11948z = new u();
        }
        return this.f11948z;
    }

    int t() {
        int iF = f();
        return (!androidx.biometric.b.d(iF) || androidx.biometric.b.c(iF)) ? -1 : 2;
    }

    DialogInterface.OnClickListener u() {
        if (this.f11932j == null) {
            this.f11932j = new d(this);
        }
        return this.f11932j;
    }

    CharSequence v() {
        CharSequence charSequence = this.f11933k;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f11928f;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    CharSequence w() {
        BiometricPrompt.d dVar = this.f11928f;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    CharSequence x() {
        BiometricPrompt.d dVar = this.f11928f;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    LiveData y() {
        if (this.f11943u == null) {
            this.f11943u = new u();
        }
        return this.f11943u;
    }

    boolean z() {
        return this.f11936n;
    }
}
