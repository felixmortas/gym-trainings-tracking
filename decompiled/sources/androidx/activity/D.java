package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f10538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f10539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f10540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f10544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f10545h;

    public D(Executor executor, Function0 reportFullyDrawn) {
        kotlin.jvm.internal.q.g(executor, "executor");
        kotlin.jvm.internal.q.g(reportFullyDrawn, "reportFullyDrawn");
        this.f10538a = executor;
        this.f10539b = reportFullyDrawn;
        this.f10540c = new Object();
        this.f10544g = new ArrayList();
        this.f10545h = new Runnable() { // from class: androidx.activity.C
            @Override // java.lang.Runnable
            public final void run() {
                D.d(this.f10524a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(D d10) {
        synchronized (d10.f10540c) {
            try {
                d10.f10542e = false;
                if (d10.f10541d == 0 && !d10.f10543f) {
                    d10.f10539b.invoke();
                    d10.b();
                }
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f10540c) {
            try {
                this.f10543f = true;
                Iterator it = this.f10544g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f10544g.clear();
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z10;
        synchronized (this.f10540c) {
            z10 = this.f10543f;
        }
        return z10;
    }
}
