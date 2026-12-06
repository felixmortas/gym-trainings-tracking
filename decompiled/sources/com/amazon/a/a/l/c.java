package com.amazon.a.a.l;

import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.AbstractC1208l;
import com.amazon.a.a.c.f;
import com.amazon.a.a.k.d;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class c implements d, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f17657a = new com.amazon.a.a.o.c("ActivityResultManagerImpl");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Random f17658b = new Random();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f17659c = 65535;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @com.amazon.a.a.k.a
    private com.amazon.a.a.n.b f17660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @com.amazon.a.a.k.a
    private com.amazon.a.a.a.a f17661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.amazon.a.a.k.a
    private f f17662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicReference<a> f17663g = new AtomicReference<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BlockingQueue<com.amazon.a.a.l.a> f17664h = new LinkedBlockingQueue();

    @Override // com.amazon.a.a.k.d
    public void e() {
        this.f17662f.a(new com.amazon.a.a.c.c<com.amazon.a.a.a.a.a>() { // from class: com.amazon.a.a.l.c.1
            @Override // com.amazon.a.a.c.c
            public com.amazon.a.a.c.d b() {
                return com.amazon.a.a.c.d.MIDDLE;
            }

            @Override // com.amazon.a.a.c.c
            public com.amazon.a.a.c.b a() {
                return com.amazon.a.a.a.a.b.RESUME;
            }

            @Override // com.amazon.a.a.c.c
            public void a(com.amazon.a.a.a.a.a aVar) {
                a aVar2 = (a) c.this.f17663g.get();
                if (aVar2 != null) {
                    aVar2.b(aVar.b());
                }
            }
        });
    }

    private int b() {
        return f17658b.nextInt(f17659c) + 1;
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f17668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Activity f17670c;

        public a(Intent intent, int i10) {
            this.f17668a = intent;
            this.f17669b = i10;
        }

        public void a(Activity activity) {
            c.f17657a.a("Calling startActivityForResult from: " + activity);
            activity.startActivityForResult(this.f17668a, this.f17669b);
            this.f17670c = activity;
        }

        public void b(Activity activity) {
            c.f17657a.b("Context changed while awaiting result!");
            if (this.f17670c != null) {
                c.f17657a.b("Finishing activity from old context: " + this.f17670c);
                this.f17670c.finishActivity(this.f17669b);
            }
            a(activity);
        }

        public int a() {
            return this.f17669b;
        }
    }

    @Override // com.amazon.a.a.l.b
    public com.amazon.a.a.l.a a(Intent intent) {
        final a aVar = new a(intent, b());
        if (!AbstractC1208l.a(this.f17663g, null, aVar)) {
            f17657a.b("StartActivityForResult called while ActivityResultManager is already awaiting a result");
            return null;
        }
        com.amazon.a.a.o.c cVar = f17657a;
        cVar.a("Starting activity for result: " + intent + ", " + intent.getFlags() + ", requestId: " + aVar.a());
        this.f17660d.b(com.amazon.a.a.n.b.d.FOREGROUND, new com.amazon.a.a.n.a() { // from class: com.amazon.a.a.l.c.2
            @Override // com.amazon.a.a.n.a
            public void a() {
                Activity activityB = c.this.f17661e.b();
                if (activityB == null) {
                    c.f17657a.a("No activity to call startActivityForResult on. startActivityForResult when an activity becomes visible");
                } else {
                    aVar.a(activityB);
                }
            }
        });
        try {
            cVar.a("Blocking for request: " + aVar.a());
            return this.f17664h.take();
        } catch (InterruptedException unused) {
            f17657a.a("Interrupted while awaiting for request, returning null");
            return null;
        } finally {
            f17657a.a("Received Response: " + aVar.a());
            this.f17663g.set(null);
        }
    }

    @Override // com.amazon.a.a.l.b
    public boolean a(com.amazon.a.a.l.a aVar) {
        if (com.amazon.a.a.o.c.f17909a) {
            f17657a.a("Recieved ActivityResult: " + aVar);
        }
        a aVar2 = this.f17663g.get();
        if (aVar2 == null) {
            if (com.amazon.a.a.o.c.f17909a) {
                f17657a.a("We don't have a current open request, returning");
            }
            return false;
        }
        if (aVar2.a() != aVar.b()) {
            if (com.amazon.a.a.o.c.f17909a) {
                f17657a.a("We don't have a request with code: " + aVar.b() + ", returning");
            }
            return false;
        }
        if (com.amazon.a.a.o.c.f17909a) {
            f17657a.a("Signaling thread waiting for request: " + aVar.b());
        }
        this.f17664h.add(aVar);
        return true;
    }
}
