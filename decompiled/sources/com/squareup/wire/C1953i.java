package com.squareup.wire;

import kotlin.jvm.internal.K;

/* JADX INFO: renamed from: com.squareup.wire.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1953i extends m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final m f26577a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1953i(m originalAdapter) {
        super(EnumC1949e.LENGTH_DELIMITED, K.b(long[].class), null, originalAdapter.p(), new long[0], null, 32, null);
        kotlin.jvm.internal.q.g(originalAdapter, "originalAdapter");
        this.f26577a0 = originalAdapter;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public long[] b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        return new long[]{((Number) this.f26577a0.b(reader)).longValue()};
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public long[] c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        return new long[]{((Number) this.f26577a0.c(reader)).longValue()};
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void f(C writer, long[] value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        for (long j10 : value) {
            this.f26577a0.f(writer, Long.valueOf(j10));
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(G writer, long[] value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        int length = value.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            } else {
                this.f26577a0.g(writer, Long.valueOf(value[length]));
            }
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void j(C writer, int i10, long[] jArr) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (jArr != null) {
            if (jArr.length == 0) {
                return;
            }
            super.j(writer, i10, jArr);
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void k(G writer, int i10, long[] jArr) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (jArr != null) {
            if (jArr.length == 0) {
                return;
            }
            super.k(writer, i10, jArr);
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int l(long[] value) {
        kotlin.jvm.internal.q.g(value, "value");
        int iL = 0;
        for (long j10 : value) {
            iL += this.f26577a0.l(Long.valueOf(j10));
        }
        return iL;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public int m(int i10, long[] jArr) {
        if (jArr == null || jArr.length == 0) {
            return 0;
        }
        return super.m(i10, jArr);
    }
}
