package com.bumptech.glide.manager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile q f19113d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f19114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f19115b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19116c;

    class a implements S2.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19117a;

        a(Context context) {
            this.f19117a = context;
        }

        @Override // S2.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f19117a.getSystemService("connectivity");
        }
    }

    class b implements com.bumptech.glide.manager.b.a {
        b() {
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z10) {
            ArrayList arrayList;
            S2.l.b();
            synchronized (q.this) {
                arrayList = new ArrayList(q.this.f19115b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.manager.b.a) it.next()).a(z10);
            }
        }
    }

    private interface c {
        void a();

        boolean b();
    }

    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f19120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.manager.b.a f19121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final S2.f.b f19122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f19123d = new a();

        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: com.bumptech.glide.manager.q$d$a$a, reason: collision with other inner class name */
            class RunnableC0346a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f19125a;

                RunnableC0346a(boolean z10) {
                    this.f19125a = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f19125a);
                }
            }

            a() {
            }

            private void b(boolean z10) {
                S2.l.v(new RunnableC0346a(z10));
            }

            void a(boolean z10) {
                S2.l.b();
                d dVar = d.this;
                boolean z11 = dVar.f19120a;
                dVar.f19120a = z10;
                if (z11 != z10) {
                    dVar.f19121b.a(z10);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                b(false);
            }
        }

        d(S2.f.b bVar, com.bumptech.glide.manager.b.a aVar) {
            this.f19122c = bVar;
            this.f19121b = aVar;
        }

        @Override // com.bumptech.glide.manager.q.c
        public void a() {
            ((ConnectivityManager) this.f19122c.get()).unregisterNetworkCallback(this.f19123d);
        }

        @Override // com.bumptech.glide.manager.q.c
        public boolean b() {
            this.f19120a = ((ConnectivityManager) this.f19122c.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f19122c.get()).registerDefaultNetworkCallback(this.f19123d);
                return true;
            } catch (RuntimeException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e10);
                }
                return false;
            }
        }
    }

    private q(Context context) {
        this.f19114a = new d(S2.f.a(new a(context)), new b());
    }

    static q a(Context context) {
        if (f19113d == null) {
            synchronized (q.class) {
                try {
                    if (f19113d == null) {
                        f19113d = new q(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f19113d;
    }

    private void b() {
        if (this.f19116c || this.f19115b.isEmpty()) {
            return;
        }
        this.f19116c = this.f19114a.b();
    }

    private void c() {
        if (this.f19116c && this.f19115b.isEmpty()) {
            this.f19114a.a();
            this.f19116c = false;
        }
    }

    synchronized void d(com.bumptech.glide.manager.b.a aVar) {
        this.f19115b.add(aVar);
        b();
    }

    synchronized void e(com.bumptech.glide.manager.b.a aVar) {
        this.f19115b.remove(aVar);
        c();
    }
}
