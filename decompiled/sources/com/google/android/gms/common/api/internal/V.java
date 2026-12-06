package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
abstract class V extends R5.A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final p197o6.j f20955b;

    public V(int i10, p197o6.j jVar) {
        super(i10);
        this.f20955b = jVar;
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void a(Status status) {
        this.f20955b.d(new Q5.b(status));
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void b(Exception exc) {
        this.f20955b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void c(M m10) throws DeadObjectException {
        try {
            h(m10);
        } catch (DeadObjectException e10) {
            a(b0.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(b0.e(e11));
        } catch (RuntimeException e12) {
            this.f20955b.d(e12);
        }
    }

    protected abstract void h(M m10);
}
