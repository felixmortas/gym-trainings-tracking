package com.amazon.a.a.n.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class f extends com.amazon.a.a.i.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f17741b = new com.amazon.a.a.o.c("DecisionDialog");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f17743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BlockingQueue<a> f17744e = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread f17742c = Thread.currentThread();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.amazon.d.a.a f17747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f17748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Intent f17749c;

        public a(com.amazon.d.a.a aVar) {
            this.f17747a = aVar;
            this.f17748b = aVar.a();
            this.f17749c = aVar.b();
        }

        public com.amazon.d.a.a a() {
            return this.f17747a;
        }

        public String b() {
            return this.f17748b;
        }

        public Intent c() {
            return this.f17749c;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f17750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f17751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f17752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final a f17753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f17754e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a f17755f;

        public b(com.amazon.d.a.f fVar) {
            this.f17750a = fVar.b();
            this.f17751b = fVar.c();
            this.f17752c = fVar.d();
            this.f17753d = a(fVar.e());
            this.f17754e = a(fVar.f());
            this.f17755f = a(fVar.g());
        }

        private a a(com.amazon.d.a.a aVar) {
            if (aVar == null) {
                return null;
            }
            return new a(aVar);
        }

        public String b() {
            return this.f17751b;
        }

        public long c() {
            return this.f17752c;
        }

        public a d() {
            return this.f17755f;
        }

        public a e() {
            return this.f17754e;
        }

        public a f() {
            return this.f17753d;
        }

        public String a() {
            return this.f17750a;
        }
    }

    public f(com.amazon.d.a.f fVar) {
        this.f17743d = new b(fVar);
    }

    private ActivityInfo e(Activity activity) {
        try {
            return activity.getPackageManager().getActivityInfo(activity.getComponentName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        } catch (PackageManager.NameNotFoundException unused) {
            if (!com.amazon.a.a.o.c.f17910b) {
                return null;
            }
            f17741b.b("Unable to get info for activity: " + activity);
            return null;
        }
    }

    private Dialog f(Activity activity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(this.f17743d.a()).setMessage(this.f17743d.b()).setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        a(activity, alertDialogCreate, this.f17743d.f(), -1);
        a(activity, alertDialogCreate, this.f17743d.e(), -3);
        a(activity, alertDialogCreate, this.f17743d.d(), -2);
        return alertDialogCreate;
    }

    private com.amazon.d.a.a n() throws com.amazon.a.a.n.a.a.e {
        try {
            if (com.amazon.a.a.o.c.f17909a) {
                f17741b.a("Blocking while awaiting customer decision: " + Thread.currentThread());
            }
            return this.f17744e.take().a();
        } catch (InterruptedException unused) {
            if (com.amazon.a.a.o.c.f17909a) {
                f17741b.a("Interrupted while awaiting decision, throwing decision expired!");
            }
            throw new com.amazon.a.a.n.a.a.e(o());
        }
    }

    private e o() {
        return l() == com.amazon.a.a.i.d.NOT_COMPATIBLE ? e.APP_NOT_COMPATIBLE : e.EXPIRATION_DURATION_ELAPSED;
    }

    private boolean p() {
        return a(this.f17743d.f()) || a(this.f17743d.e()) || a(this.f17743d.d());
    }

    @Override // com.amazon.a.a.i.b
    public Dialog d(Activity activity) {
        return f(activity);
    }

    @Override // com.amazon.a.a.e.c
    protected long h() {
        return this.f17743d.c();
    }

    public com.amazon.d.a.a i() {
        if (com.amazon.a.a.o.c.f17909a) {
            f17741b.a("GetCustomerDecision: " + this.f17742c);
        }
        return n();
    }

    public String toString() {
        return "DecisionDialog: " + this.f17743d.a();
    }

    private boolean a(a aVar) {
        return (aVar == null || aVar.c() == null) ? false : true;
    }

    @Override // com.amazon.a.a.i.b
    public boolean b(Activity activity) {
        if (!p()) {
            return true;
        }
        ActivityInfo activityInfoE = e(activity);
        if (activityInfoE == null) {
            return false;
        }
        boolean z10 = activityInfoE.launchMode == 3;
        com.amazon.a.a.o.c cVar = f17741b;
        cVar.a("Single instance: " + z10);
        boolean z11 = (activityInfoE.flags & 2) != 0;
        cVar.a("Finish on task launch:" + z11);
        boolean z12 = (activityInfoE.flags & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
        cVar.a("No History: " + z12);
        return (z10 || z11 || z12) ? false : true;
    }

    @Override // com.amazon.a.a.i.b
    protected void a(com.amazon.a.a.i.d dVar) {
        if (com.amazon.a.a.o.c.f17909a) {
            f17741b.a("Expiring Decision Dialog: Thread: " + Thread.currentThread());
        }
        this.f17742c.interrupt();
    }

    private void a(Activity activity, AlertDialog alertDialog, final a aVar, int i10) {
        if (aVar == null) {
            return;
        }
        alertDialog.setButton(i10, aVar.b(), new DialogInterface.OnClickListener() { // from class: com.amazon.a.a.n.a.f.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                if (com.amazon.a.a.o.c.f17909a) {
                    f.f17741b.a("Choice selected!");
                }
                if (f.this.k()) {
                    f.this.f17744e.add(aVar);
                }
            }
        });
    }
}
