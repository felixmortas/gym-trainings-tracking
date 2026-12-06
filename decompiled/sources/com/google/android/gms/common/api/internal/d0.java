package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.C0853f;
import R5.InterfaceC0854g;
import S5.AbstractC0905q;
import android.util.Log;
import android.util.SparseArray;
import com.revenuecat.purchases.common.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends h0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray f21001f;

    private d0(InterfaceC0854g interfaceC0854g) {
        super(interfaceC0854g, P5.h.p());
        this.f21001f = new SparseArray();
        this.f20919a.a("AutoManageHelper", this);
    }

    public static d0 t(C0853f c0853f) {
        InterfaceC0854g interfaceC0854gC = LifecycleCallback.c(c0853f);
        d0 d0Var = (d0) interfaceC0854gC.d("AutoManageHelper", d0.class);
        return d0Var != null ? d0Var : new d0(interfaceC0854gC);
    }

    private final c0 w(int i10) {
        if (this.f21001f.size() <= i10) {
            return null;
        }
        SparseArray sparseArray = this.f21001f;
        return (c0) sparseArray.get(sparseArray.keyAt(i10));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i10 = 0; i10 < this.f21001f.size(); i10++) {
            c0 c0VarW = w(i10);
            if (c0VarW != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(c0VarW.f20992a);
                printWriter.println(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
                c0VarW.f20993b.d(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.h0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        SparseArray sparseArray = this.f21001f;
        Log.d("AutoManageHelper", "onStart " + this.f21032b + " " + String.valueOf(sparseArray));
        if (this.f21033c.get() == null) {
            for (int i10 = 0; i10 < this.f21001f.size(); i10++) {
                c0 c0VarW = w(i10);
                if (c0VarW != null) {
                    c0VarW.f20993b.connect();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.h0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        for (int i10 = 0; i10 < this.f21001f.size(); i10++) {
            c0 c0VarW = w(i10);
            if (c0VarW != null) {
                c0VarW.f20993b.disconnect();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.h0
    protected final void m(C0838b c0838b, int i10) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i10 < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        c0 c0Var = (c0) this.f21001f.get(i10);
        if (c0Var != null) {
            v(i10);
            Q5.f.c cVar = c0Var.f20994c;
            if (cVar != null) {
                cVar.a(c0838b);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.h0
    protected final void n() {
        for (int i10 = 0; i10 < this.f21001f.size(); i10++) {
            c0 c0VarW = w(i10);
            if (c0VarW != null) {
                c0VarW.f20993b.connect();
            }
        }
    }

    public final void u(int i10, Q5.f fVar, Q5.f.c cVar) {
        AbstractC0905q.m(fVar, "GoogleApiClient instance cannot be null");
        AbstractC0905q.o(this.f21001f.indexOfKey(i10) < 0, "Already managing a GoogleApiClient with id " + i10);
        e0 e0Var = (e0) this.f21033c.get();
        Log.d("AutoManageHelper", "starting AutoManage for client " + i10 + " " + this.f21032b + " " + String.valueOf(e0Var));
        c0 c0Var = new c0(this, i10, fVar, cVar);
        fVar.n(c0Var);
        this.f21001f.put(i10, c0Var);
        if (this.f21032b && e0Var == null) {
            Log.d("AutoManageHelper", "connecting ".concat(fVar.toString()));
            fVar.connect();
        }
    }

    public final void v(int i10) {
        c0 c0Var = (c0) this.f21001f.get(i10);
        this.f21001f.remove(i10);
        if (c0Var != null) {
            c0Var.f20993b.o(c0Var);
            c0Var.f20993b.disconnect();
        }
    }
}
