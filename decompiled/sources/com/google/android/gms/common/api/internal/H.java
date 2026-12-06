package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class H implements ComponentCallbacks2C1513a.InterfaceC0367a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1515c f20913a;

    H(C1515c c1515c) {
        this.f20913a = c1515c;
    }

    @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C1513a.InterfaceC0367a
    public final void a(boolean z10) {
        C1515c c1515c = this.f20913a;
        c1515c.f20990n.sendMessage(c1515c.f20990n.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
