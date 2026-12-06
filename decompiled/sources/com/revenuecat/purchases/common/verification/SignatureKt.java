package com.revenuecat.purchases.common.verification;

import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public final class SignatureKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] copyOf(byte[] bArr, Signature.Component component) {
        return AbstractC2392i.l(bArr, component.getStartByte(), component.getEndByte());
    }
}
