package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.InterfaceC0854g;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AbstractC1208l;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f21032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AtomicReference f21033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f21034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final P5.h f21035e;

    h0(InterfaceC0854g interfaceC0854g, P5.h hVar) {
        super(interfaceC0854g);
        this.f21033c = new AtomicReference(null);
        this.f21034d = new p063e6.l(Looper.getMainLooper());
        this.f21035e = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(C0838b c0838b, int i10) {
        this.f21033c.set(null);
        m(c0838b, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f21033c.set(null);
        n();
    }

    private static final int p(e0 e0Var) {
        if (e0Var == null) {
            return -1;
        }
        return e0Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i10, int i11, Intent intent) {
        e0 e0Var = (e0) this.f21033c.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iH = this.f21035e.h(b());
                if (iH == 0) {
                    o();
                    return;
                } else {
                    if (e0Var == null) {
                        return;
                    }
                    if (e0Var.b().d() == 18 && iH == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            o();
            return;
        } else if (i11 == 0) {
            if (e0Var != null) {
                l(new C0838b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, e0Var.b().toString()), p(e0Var));
                return;
            }
            return;
        }
        if (e0Var != null) {
            l(e0Var.b(), e0Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f21033c.set(bundle.getBoolean("resolving_error", false) ? new e0(new C0838b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        e0 e0Var = (e0) this.f21033c.get();
        if (e0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", e0Var.a());
        bundle.putInt("failed_status", e0Var.b().d());
        bundle.putParcelable("failed_resolution", e0Var.b().o());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f21032b = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.f21032b = false;
    }

    protected abstract void m(C0838b c0838b, int i10);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new C0838b(13, null), p((e0) this.f21033c.get()));
    }

    public final void s(C0838b c0838b, int i10) {
        AtomicReference atomicReference;
        e0 e0Var = new e0(c0838b, i10);
        do {
            atomicReference = this.f21033c;
            if (AbstractC1208l.a(atomicReference, null, e0Var)) {
                this.f21034d.post(new g0(this, e0Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
