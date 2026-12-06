package com.google.android.gms.common.api.internal;

import P5.C0840d;
import R5.InterfaceC0860m;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class Z extends R5.A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1518f f20961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p197o6.j f20962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0860m f20963d;

    public Z(int i10, AbstractC1518f abstractC1518f, p197o6.j jVar, InterfaceC0860m interfaceC0860m) {
        super(i10);
        this.f20962c = jVar;
        this.f20961b = abstractC1518f;
        this.f20963d = interfaceC0860m;
        if (i10 == 2 && abstractC1518f.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void a(Status status) {
        this.f20962c.d(this.f20963d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void b(Exception exc) {
        this.f20962c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void c(M m10) throws DeadObjectException {
        try {
            this.f20961b.b(m10.v(), this.f20962c);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(b0.e(e11));
        } catch (RuntimeException e12) {
            this.f20962c.d(e12);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void d(C1522j c1522j, boolean z10) {
        c1522j.d(this.f20962c, z10);
    }

    @Override // R5.A
    public final boolean f(M m10) {
        return this.f20961b.c();
    }

    @Override // R5.A
    public final C0840d[] g(M m10) {
        return this.f20961b.e();
    }
}
