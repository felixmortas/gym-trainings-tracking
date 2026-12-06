package com.squareup.wire;

import kotlin.jvm.internal.K;

/* JADX INFO: renamed from: com.squareup.wire.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1952h extends m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final m f26576a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1952h(m originalAdapter) {
        super(EnumC1949e.LENGTH_DELIMITED, K.b(int[].class), null, originalAdapter.p(), new int[0], null, 32, null);
        kotlin.jvm.internal.q.g(originalAdapter, "originalAdapter");
        this.f26576a0 = originalAdapter;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public int[] b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        return new int[]{((Number) this.f26576a0.b(reader)).intValue()};
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int[] c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        return new int[]{((Number) this.f26576a0.c(reader)).intValue()};
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void f(C writer, int[] value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        for (int i10 : value) {
            this.f26576a0.f(writer, Integer.valueOf(i10));
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(G writer, int[] value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        int length = value.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            } else {
                this.f26576a0.g(writer, Integer.valueOf(value[length]));
            }
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void j(C writer, int i10, int[] iArr) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (iArr != null) {
            if (iArr.length == 0) {
                return;
            }
            super.j(writer, i10, iArr);
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void k(G writer, int i10, int[] iArr) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (iArr != null) {
            if (iArr.length == 0) {
                return;
            }
            super.k(writer, i10, iArr);
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int l(int[] value) {
        kotlin.jvm.internal.q.g(value, "value");
        int iL = 0;
        for (int i10 : value) {
            iL += this.f26576a0.l(Integer.valueOf(i10));
        }
        return iL;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public int m(int i10, int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return 0;
        }
        return super.m(i10, iArr);
    }
}
