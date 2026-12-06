package com.google.firebase.installations;

import S5.AbstractC0905q;
import U6.w;
import android.text.TextUtils;
import com.google.firebase.installations.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p197o6.AbstractC2263i;
import p197o6.j;
import p197o6.l;

/* JADX INFO: loaded from: classes2.dex */
public class c implements p092g7.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f23368m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f23369n = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R6.e f23370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p120i7.c f23371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p106h7.c f23372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f23373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f23374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p092g7.g f23375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f23376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f23377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f23378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f23379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set f23380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f23381l;

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f23382a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f23382a.getAndIncrement())));
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23384b;

        static {
            int[] iArr = new int[i7.f.b.values().length];
            f23384b = iArr;
            try {
                iArr[i7.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23384b[i7.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23384b[i7.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[i7.d.b.values().length];
            f23383a = iArr2;
            try {
                iArr2[i7.d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23383a[i7.d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    c(final R6.e eVar, p078f7.b bVar, ExecutorService executorService, Executor executor) {
        this(executorService, executor, eVar, new p120i7.c(eVar.j(), bVar), new p106h7.c(eVar), i.c(), new w(new p078f7.b() { // from class: g7.a
            @Override // p078f7.b
            public final Object get() {
                return c.e(eVar);
            }
        }), new p092g7.g());
    }

    private synchronized void A(p106h7.d dVar, p106h7.d dVar2) {
        if (this.f23380k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator it = this.f23380k.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                dVar2.d();
                throw null;
            }
        }
    }

    public static /* synthetic */ p106h7.b e(R6.e eVar) {
        return new p106h7.b(eVar);
    }

    private AbstractC2263i f() {
        j jVar = new j();
        h(new e(this.f23373d, jVar));
        return jVar.a();
    }

    private AbstractC2263i g() {
        j jVar = new j();
        h(new f(jVar));
        return jVar.a();
    }

    private void h(h hVar) {
        synchronized (this.f23376g) {
            this.f23381l.add(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(boolean z10) {
        p106h7.d dVarW;
        p106h7.d dVarQ = q();
        try {
            if (dVarQ.i() || dVarQ.l()) {
                dVarW = w(dVarQ);
            } else {
                if (!z10 && !this.f23373d.f(dVarQ)) {
                    return;
                }
                dVarW = k(dVarQ);
            }
            t(dVarW);
            A(dVarQ, dVarW);
            if (dVarW.k()) {
                z(dVarW.d());
            }
            if (dVarW.i()) {
                x(new d(d.a.BAD_CONFIG));
            } else if (dVarW.j()) {
                x(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                y(dVarW);
            }
        } catch (d e10) {
            x(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(final boolean z10) {
        p106h7.d dVarR = r();
        if (z10) {
            dVarR = dVarR.p();
        }
        y(dVarR);
        this.f23378i.execute(new Runnable() { // from class: g7.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f28678a.i(z10);
            }
        });
    }

    private p106h7.d k(p106h7.d dVar) throws d {
        p120i7.f fVarE = this.f23371b.e(l(), dVar.d(), s(), dVar.f());
        int i10 = b.f23384b[fVarE.b().ordinal()];
        if (i10 == 1) {
            return dVar.o(fVarE.c(), fVarE.d(), this.f23373d.b());
        }
        if (i10 == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i10 != 3) {
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        z(null);
        return dVar.r();
    }

    private synchronized String n() {
        return this.f23379j;
    }

    private p106h7.b o() {
        return (p106h7.b) this.f23374e.get();
    }

    public static c p(R6.e eVar) {
        AbstractC0905q.b(eVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) eVar.i(p092g7.e.class);
    }

    private p106h7.d q() {
        p106h7.d dVarD;
        synchronized (f23368m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f23370a.j(), "generatefid.lock");
                try {
                    dVarD = this.f23372c.d();
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private p106h7.d r() {
        p106h7.d dVarD;
        synchronized (f23368m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f23370a.j(), "generatefid.lock");
                try {
                    dVarD = this.f23372c.d();
                    if (dVarD.j()) {
                        dVarD = this.f23372c.b(dVarD.t(v(dVarD)));
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private void t(p106h7.d dVar) {
        synchronized (f23368m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f23370a.j(), "generatefid.lock");
                try {
                    this.f23372c.b(dVar);
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void u() {
        AbstractC0905q.g(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0905q.g(s(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0905q.g(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0905q.b(i.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0905q.b(i.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String v(p106h7.d dVar) {
        if ((!this.f23370a.l().equals("CHIME_ANDROID_SDK") && !this.f23370a.t()) || !dVar.m()) {
            return this.f23375f.a();
        }
        String strF = o().f();
        return TextUtils.isEmpty(strF) ? this.f23375f.a() : strF;
    }

    private p106h7.d w(p106h7.d dVar) throws d {
        p120i7.d dVarD = this.f23371b.d(l(), dVar.d(), s(), m(), (dVar.d() == null || dVar.d().length() != 11) ? null : o().i());
        int i10 = b.f23383a[dVarD.e().ordinal()];
        if (i10 == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.f23373d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i10 == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
    }

    private void x(Exception exc) {
        synchronized (this.f23376g) {
            try {
                Iterator it = this.f23381l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void y(p106h7.d dVar) {
        synchronized (this.f23376g) {
            try {
                Iterator it = this.f23381l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).b(dVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void z(String str) {
        this.f23379j = str;
    }

    @Override // p092g7.e
    public AbstractC2263i a(final boolean z10) {
        u();
        AbstractC2263i abstractC2263iF = f();
        this.f23377h.execute(new Runnable() { // from class: g7.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f28676a.j(z10);
            }
        });
        return abstractC2263iF;
    }

    @Override // p092g7.e
    public AbstractC2263i getId() {
        u();
        String strN = n();
        if (strN != null) {
            return l.e(strN);
        }
        AbstractC2263i abstractC2263iG = g();
        this.f23377h.execute(new Runnable() { // from class: g7.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f28675a.j(false);
            }
        });
        return abstractC2263iG;
    }

    String l() {
        return this.f23370a.m().b();
    }

    String m() {
        return this.f23370a.m().c();
    }

    String s() {
        return this.f23370a.m().e();
    }

    c(ExecutorService executorService, Executor executor, R6.e eVar, p120i7.c cVar, p106h7.c cVar2, i iVar, w wVar, p092g7.g gVar) {
        this.f23376g = new Object();
        this.f23380k = new HashSet();
        this.f23381l = new ArrayList();
        this.f23370a = eVar;
        this.f23371b = cVar;
        this.f23372c = cVar2;
        this.f23373d = iVar;
        this.f23374e = wVar;
        this.f23375f = gVar;
        this.f23377h = executorService;
        this.f23378i = executor;
    }
}
