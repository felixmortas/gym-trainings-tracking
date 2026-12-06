package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1583p extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1586q f21318a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1583p(C1586q c1586q, Handler handler) {
        super(null);
        this.f21318a = c1586q;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f21318a.e();
    }
}
