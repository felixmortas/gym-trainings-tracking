package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class R3 extends N3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ S3 f21635h;

    R3(S3 s10) {
        Objects.requireNonNull(s10);
        this.f21635h = s10;
    }

    @Override // com.google.android.gms.internal.play_billing.N3
    protected final String a() {
        O3 o10 = (O3) this.f21635h.f21649a.get();
        if (o10 == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + String.valueOf(o10.f21482a) + "]";
    }
}
