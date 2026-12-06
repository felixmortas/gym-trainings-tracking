package com.google.android.gms.internal.play_billing;

import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1686p1 extends AbstractC1695r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21774d;

    /* synthetic */ C1686p1(byte[] bArr, int i10, int i11, boolean z10, AbstractC1691q1 abstractC1691q1) {
        super(null);
        this.f21774d = ViewDefaults.NUMBER_OF_LINES;
        this.f21772b = 0;
    }

    public final int c(int i10) {
        int i11 = this.f21774d;
        this.f21774d = 0;
        int i12 = this.f21772b + this.f21773c;
        this.f21772b = i12;
        if (i12 <= 0) {
            this.f21773c = 0;
            return i11;
        }
        this.f21773c = i12;
        this.f21772b = 0;
        return i11;
    }
}
