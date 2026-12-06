package com.squareup.wire;

import java.io.EOFException;
import kotlin.jvm.internal.C2189k;
import kotlin.jvm.internal.K;

/* JADX INFO: renamed from: com.squareup.wire.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1950f extends m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final m f26575a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1950f(m originalAdapter) {
        super(EnumC1949e.LENGTH_DELIMITED, K.b(float[].class), null, originalAdapter.p(), new float[0], null, 32, null);
        kotlin.jvm.internal.q.g(originalAdapter, "originalAdapter");
        this.f26575a0 = originalAdapter;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public float[] b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        C2189k c2189k = C2189k.f31014a;
        return new float[]{Float.intBitsToFloat(reader.d())};
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public float[] c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        C2189k c2189k = C2189k.f31014a;
        return new float[]{Float.intBitsToFloat(reader.e())};
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void f(C writer, float[] value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        for (float f10 : value) {
            this.f26575a0.f(writer, Float.valueOf(f10));
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(G writer, float[] value) throws EOFException {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        int length = value.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            } else {
                writer.j(Float.floatToIntBits(value[length]));
            }
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void j(C writer, int i10, float[] fArr) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (fArr != null) {
            if (fArr.length == 0) {
                return;
            }
            super.j(writer, i10, fArr);
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void k(G writer, int i10, float[] fArr) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (fArr != null) {
            if (fArr.length == 0) {
                return;
            }
            super.k(writer, i10, fArr);
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int l(float[] value) {
        kotlin.jvm.internal.q.g(value, "value");
        int iL = 0;
        for (float f10 : value) {
            iL += this.f26575a0.l(Float.valueOf(f10));
        }
        return iL;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public int m(int i10, float[] fArr) {
        if (fArr == null || fArr.length == 0) {
            return 0;
        }
        return super.m(i10, fArr);
    }
}
