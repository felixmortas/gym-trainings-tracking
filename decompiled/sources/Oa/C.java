package Oa;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends Ma.o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p136ja.b f5531d = new ja.b.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5533c;

    private static final class b extends Ma.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final A[] f5534b;

        private static int e(A[] aArr) {
            return Ma.n.m(Wa.a.f9081a, aArr);
        }

        @Override // Ma.AbstractC0818f
        protected void d(Ma.w wVar) {
            wVar.X(Wa.a.f9081a, this.f5534b);
        }

        private b(A[] aArr) {
            super(e(aArr));
            this.f5534b = aArr;
        }
    }

    private C(byte[] bArr, String str) {
        super(bArr.length);
        this.f5532b = bArr;
        this.f5533c = str;
    }

    public static C e(p228qb.c cVar) {
        p136ja.b bVar = f5531d;
        C c10 = (C) bVar.e(cVar);
        if (c10 != null) {
            return c10;
        }
        b bVar2 = new b(A.h(cVar.f()));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bVar2.a());
        try {
            bVar2.b(byteArrayOutputStream);
            C c11 = new C(byteArrayOutputStream.toByteArray(), Ma.n.d(bVar2));
            bVar.g(cVar, c11);
            return c11;
        } catch (IOException e10) {
            throw new UncheckedIOException("Serialization error, this is likely a bug in OpenTelemetry.", e10);
        }
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.t1(this.f5532b, this.f5533c);
    }
}
