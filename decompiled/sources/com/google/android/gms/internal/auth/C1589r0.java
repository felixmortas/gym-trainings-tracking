package com.google.android.gms.internal.auth;

import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1589r0 extends AbstractC1595t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f21338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21341e;

    /* synthetic */ C1589r0(byte[] bArr, int i10, int i11, boolean z10, AbstractC1587q0 abstractC1587q0) {
        super(null);
        this.f21341e = ViewDefaults.NUMBER_OF_LINES;
        this.f21338b = bArr;
        this.f21339c = 0;
    }

    public final int c(int i10) {
        int i11 = this.f21341e;
        this.f21341e = 0;
        int i12 = this.f21339c + this.f21340d;
        this.f21339c = i12;
        if (i12 <= 0) {
            this.f21340d = 0;
            return i11;
        }
        this.f21340d = i12;
        this.f21339c = 0;
        return i11;
    }
}
