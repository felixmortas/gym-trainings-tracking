package com.bumptech.glide.manager;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b.a f19091b;

    d(Context context, b.a aVar) {
        this.f19090a = context.getApplicationContext();
        this.f19091b = aVar;
    }

    private void b() {
        q.a(this.f19090a).d(this.f19091b);
    }

    private void i() {
        q.a(this.f19090a).e(this.f19091b);
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
        b();
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
        i();
    }
}
