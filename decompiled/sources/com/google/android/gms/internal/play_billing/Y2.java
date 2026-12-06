package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public enum Y2 implements L1 {
    BROADCAST_ACTION_UNSPECIFIED(0),
    PURCHASES_UPDATED_ACTION(1),
    LOCAL_PURCHASES_UPDATED_ACTION(2),
    ALTERNATIVE_BILLING_ACTION(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21671a;

    Y2(int i10) {
        this.f21671a = i10;
    }

    public final int a() {
        return this.f21671a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f21671a);
    }
}
