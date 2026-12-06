package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class X2 implements M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final M1 f21660a = new X2();

    private X2() {
    }

    @Override // com.google.android.gms.internal.play_billing.M1
    public final boolean d(int i10) {
        Y2 y10;
        if (i10 == 0) {
            y10 = Y2.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i10 == 1) {
            y10 = Y2.PURCHASES_UPDATED_ACTION;
        } else if (i10 != 2) {
            y10 = i10 != 3 ? null : Y2.ALTERNATIVE_BILLING_ACTION;
        } else {
            y10 = Y2.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        return y10 != null;
    }
}
