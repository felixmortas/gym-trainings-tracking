package Oa;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends Ma.o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p136ja.b f5572d = new ja.b.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5574c;

    private static final class a extends Ma.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f5575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f5576c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final A[] f5577d;

        a(byte[] bArr, byte[] bArr2, A[] aArr) {
            super(e(bArr, bArr2, aArr));
            this.f5575b = bArr;
            this.f5576c = bArr2;
            this.f5577d = aArr;
        }

        private static int e(byte[] bArr, byte[] bArr2, A[] aArr) {
            return Ma.n.f(Ua.c.f8521a, bArr) + Ma.n.f(Ua.c.f8522b, bArr2) + Ma.n.m(Ua.c.f8523c, aArr);
        }

        @Override // Ma.AbstractC0818f
        protected void d(Ma.w wVar) {
            wVar.i0(Ua.c.f8521a, this.f5575b);
            wVar.i0(Ua.c.f8522b, this.f5576c);
            wVar.X(Ua.c.f8523c, this.f5577d);
        }
    }

    private v(byte[] bArr, String str) {
        super(bArr.length);
        this.f5573b = bArr;
        this.f5574c = str;
    }

    public static v e(Ya.f fVar) {
        p136ja.b bVar = f5572d;
        v vVar = (v) bVar.e(fVar);
        if (vVar != null) {
            return vVar;
        }
        a aVar = new a(Ma.n.q(fVar.e()), Ma.n.q(fVar.g()), A.h(fVar.d()));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(aVar.a());
        try {
            aVar.b(byteArrayOutputStream);
            v vVar2 = new v(byteArrayOutputStream.toByteArray(), Ma.n.d(aVar));
            bVar.g(fVar, vVar2);
            return vVar2;
        } catch (IOException e10) {
            throw new UncheckedIOException("Serialization error, this is likely a bug in OpenTelemetry.", e10);
        }
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.t1(this.f5573b, this.f5574c);
    }
}
