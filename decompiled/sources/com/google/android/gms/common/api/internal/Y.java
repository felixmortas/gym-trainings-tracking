package com.google.android.gms.common.api.internal;

import S5.AbstractC0905q;
import android.os.DeadObjectException;
import android.util.Log;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class Y extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AbstractC1514b f20960b;

    public Y(int i10, AbstractC1514b abstractC1514b) {
        super(i10);
        this.f20960b = (AbstractC1514b) AbstractC0905q.m(abstractC1514b, "Null methods are not runnable.");
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void a(Status status) {
        try {
            this.f20960b.v(status);
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void b(Exception exc) {
        try {
            this.f20960b.v(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void c(M m10) throws DeadObjectException {
        try {
            this.f20960b.t(m10.v());
        } catch (RuntimeException e10) {
            b(e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void d(C1522j c1522j, boolean z10) {
        c1522j.c(this.f20960b, z10);
    }
}
