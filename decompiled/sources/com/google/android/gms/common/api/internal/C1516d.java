package com.google.android.gms.common.api.internal;

import S5.AbstractC0905q;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1516d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f20996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f20997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile a f20998c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f20999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f21000b;

        a(Object obj, String str) {
            this.f20999a = obj;
            this.f21000b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20999a == aVar.f20999a && this.f21000b.equals(aVar.f21000b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.f20999a) * 31) + this.f21000b.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.d$b */
    public interface b {
        void a(Object obj);

        void b();
    }

    C1516d(Looper looper, Object obj, String str) {
        this.f20996a = new Y5.a(looper);
        this.f20997b = AbstractC0905q.m(obj, "Listener must not be null");
        this.f20998c = new a(obj, AbstractC0905q.f(str));
    }

    public void a() {
        this.f20997b = null;
        this.f20998c = null;
    }

    public a b() {
        return this.f20998c;
    }

    public void c(final b bVar) {
        AbstractC0905q.m(bVar, "Notifier must not be null");
        this.f20996a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.Q
            @Override // java.lang.Runnable
            public final void run() {
                this.f20943a.d(bVar);
            }
        });
    }

    final void d(b bVar) {
        Object obj = this.f20997b;
        if (obj == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(obj);
        } catch (RuntimeException e10) {
            bVar.b();
            throw e10;
        }
    }
}
