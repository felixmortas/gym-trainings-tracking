package com.squareup.wire;

import java.io.EOFException;
import kotlin.jvm.internal.C2188j;
import kotlin.jvm.internal.K;

/* JADX INFO: renamed from: com.squareup.wire.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1946b extends m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final m f26565a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1946b(m originalAdapter) {
        super(EnumC1949e.LENGTH_DELIMITED, K.b(double[].class), null, originalAdapter.p(), new double[0], null, 32, null);
        kotlin.jvm.internal.q.g(originalAdapter, "originalAdapter");
        this.f26565a0 = originalAdapter;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public double[] b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        C2188j c2188j = C2188j.f31013a;
        return new double[]{Double.longBitsToDouble(reader.a())};
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public double[] c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        C2188j c2188j = C2188j.f31013a;
        return new double[]{Double.longBitsToDouble(reader.f())};
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void f(C writer, double[] value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        for (double d10 : value) {
            this.f26565a0.f(writer, Double.valueOf(d10));
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(G writer, double[] value) throws EOFException {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        int length = value.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            } else {
                writer.k(Double.doubleToLongBits(value[length]));
            }
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void j(C writer, int i10, double[] dArr) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (dArr != null) {
            if (dArr.length == 0) {
                return;
            }
            super.j(writer, i10, dArr);
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void k(G writer, int i10, double[] dArr) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (dArr != null) {
            if (dArr.length == 0) {
                return;
            }
            super.k(writer, i10, dArr);
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int l(double[] value) {
        kotlin.jvm.internal.q.g(value, "value");
        int iL = 0;
        for (double d10 : value) {
            iL += this.f26565a0.l(Double.valueOf(d10));
        }
        return iL;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public int m(int i10, double[] dArr) {
        if (dArr == null || dArr.length == 0) {
            return 0;
        }
        return super.m(i10, dArr);
    }
}
