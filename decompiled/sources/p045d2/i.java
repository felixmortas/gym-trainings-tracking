package p045d2;

import android.content.Context;
import app.notifee.core.database.NotifeeCoreDatabase;
import com.google.common.util.concurrent.p;
import java.util.List;
import java.util.concurrent.Callable;
import mc.t;
import mc.v;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i f27444b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f27445a;

    public i(Context context) {
        this.f27445a = NotifeeCoreDatabase.D(context).E();
    }

    public static i j(Context context) {
        i iVar;
        synchronized (i.class) {
            try {
                if (f27444b == null) {
                    f27444b = new i(context);
                }
                iVar = f27444b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List q(Boolean bool) {
        return this.f27445a.d(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(List list) {
        this.f27445a.a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(v vVar) {
        this.f27445a.b(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.f27445a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(String str) {
        this.f27445a.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(v vVar) {
        this.f27445a.a(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List w() {
        return this.f27445a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ v x(String str) {
        return this.f27445a.c(str);
    }

    public p i(final Boolean bool) {
        return NotifeeCoreDatabase.f16791q.submit(new Callable() { // from class: d2.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27431a.q(bool);
            }
        });
    }

    public void k() {
        NotifeeCoreDatabase.f16791q.execute(new Runnable() { // from class: d2.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f27439a.t();
            }
        });
    }

    public void l(final String str) {
        NotifeeCoreDatabase.f16791q.execute(new Runnable() { // from class: d2.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f27442a.u(str);
            }
        });
    }

    public void m(final List list) {
        NotifeeCoreDatabase.f16791q.execute(new Runnable() { // from class: d2.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f27433a.r(list);
            }
        });
    }

    public void n(final v vVar) {
        NotifeeCoreDatabase.f16791q.execute(new Runnable() { // from class: d2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f27435a.s(vVar);
            }
        });
    }

    public p o() {
        return NotifeeCoreDatabase.f16791q.submit(new Callable() { // from class: d2.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27430a.w();
            }
        });
    }

    public p p(final String str) {
        return NotifeeCoreDatabase.f16791q.submit(new Callable() { // from class: d2.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27437a.x(str);
            }
        });
    }

    public void y(final v vVar) {
        NotifeeCoreDatabase.f16791q.execute(new Runnable() { // from class: d2.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f27440a.v(vVar);
            }
        });
    }
}
