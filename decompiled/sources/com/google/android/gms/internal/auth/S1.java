package com.google.android.gms.internal.auth;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class S1 extends M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p197o6.j f21169a;

    S1(C1541b c1541b, p197o6.j jVar) {
        this.f21169a = jVar;
    }

    @Override // com.google.android.gms.internal.auth.N1
    public final void G(Status status, Bundle bundle) {
        C1541b.y(status, bundle, this.f21169a);
    }
}
