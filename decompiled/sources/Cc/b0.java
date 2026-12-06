package Cc;

import Rb.C0867d;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 {
    public static final byte[] a(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        byte[] bytes = str.getBytes(C0867d.f6524b);
        kotlin.jvm.internal.q.f(bytes, "getBytes(...)");
        return bytes;
    }

    public static final ReentrantLock b() {
        return new ReentrantLock();
    }

    public static final String c(byte[] bArr) {
        kotlin.jvm.internal.q.g(bArr, "<this>");
        return new String(bArr, C0867d.f6524b);
    }
}
