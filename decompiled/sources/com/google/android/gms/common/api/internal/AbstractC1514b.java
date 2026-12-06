package com.google.android.gms.common.api.internal;

import R5.InterfaceC0850c;
import S5.AbstractC0905q;
import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1514b extends BasePendingResult implements InterfaceC0850c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Q5.a.c f20970n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Q5.a f20971o;

    protected AbstractC1514b(Q5.a aVar, Q5.f fVar) {
        super((Q5.f) AbstractC0905q.m(fVar, "GoogleApiClient must not be null"));
        AbstractC0905q.m(aVar, "Api must not be null");
        this.f20970n = aVar.b();
        this.f20971o = aVar;
    }

    private void u(RemoteException remoteException) {
        v(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    protected abstract void p(Q5.a.b bVar);

    public final Q5.a q() {
        return this.f20971o;
    }

    public final Q5.a.c r() {
        return this.f20970n;
    }

    public final void t(Q5.a.b bVar) throws DeadObjectException {
        try {
            p(bVar);
        } catch (DeadObjectException e10) {
            u(e10);
            throw e10;
        } catch (RemoteException e11) {
            u(e11);
        }
    }

    public final void v(Status status) {
        AbstractC0905q.b(!status.x(), "Failed result must not be success");
        Q5.k kVarE = e(status);
        i(kVarE);
        s(kVarE);
    }

    protected void s(Q5.k kVar) {
    }
}
