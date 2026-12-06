package com.squareup.wire;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B {
    public static final z a(byte[] source, int i10, int i11) {
        kotlin.jvm.internal.q.g(source, "source");
        return new C1945a(source, i10, i11);
    }

    public static /* synthetic */ z b(byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return a(bArr, i10, i11);
    }
}
