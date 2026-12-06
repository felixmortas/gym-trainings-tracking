package Gb;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class e extends ByteArrayOutputStream {
    public e(int i10) {
        super(i10);
    }

    public final byte[] a() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        kotlin.jvm.internal.q.f(buf, "buf");
        return buf;
    }
}
