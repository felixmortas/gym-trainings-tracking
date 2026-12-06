package com.google.android.gms.auth.api.signin.internal;

import L5.g;
import L5.z;
import Q5.f;
import android.os.Bundle;
import p126j0.c;

/* JADX INFO: loaded from: classes2.dex */
final class a implements androidx.loader.app.a.InterfaceC0265a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SignInHubActivity f20839a;

    /* synthetic */ a(SignInHubActivity signInHubActivity, z zVar) {
        this.f20839a = signInHubActivity;
    }

    @Override // androidx.loader.app.a.InterfaceC0265a
    public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) {
        SignInHubActivity signInHubActivity = this.f20839a;
        signInHubActivity.setResult(signInHubActivity.f20837d, signInHubActivity.f20838e);
        this.f20839a.finish();
    }

    @Override // androidx.loader.app.a.InterfaceC0265a
    public final c b(int i10, Bundle bundle) {
        return new g(this.f20839a, f.g());
    }

    @Override // androidx.loader.app.a.InterfaceC0265a
    public final void c(c cVar) {
    }
}
