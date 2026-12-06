package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Z implements X0 {
    @Override // com.google.android.gms.internal.auth.X0
    public final /* bridge */ /* synthetic */ X0 a0(Y0 y10) {
        if (a().getClass().isInstance(y10)) {
            return b((AbstractC1539a0) y10);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    protected abstract Z b(AbstractC1539a0 abstractC1539a0);
}
