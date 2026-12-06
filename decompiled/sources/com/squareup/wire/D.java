package com.squareup.wire;

import java.util.List;
import kotlin.jvm.internal.K;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final m f26538a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(m originalAdapter) {
        super(originalAdapter.n(), K.b(List.class), null, originalAdapter.p(), AbstractC2399p.k(), null, 32, null);
        kotlin.jvm.internal.q.g(originalAdapter, "originalAdapter");
        this.f26538a0 = originalAdapter;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public List b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        return AbstractC2399p.e(this.f26538a0.b(reader));
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public List c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        return AbstractC2399p.e(this.f26538a0.c(reader));
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void f(C writer, List value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(G writer, List value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void j(C writer, int i10, List list) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f26538a0.j(writer, i10, list.get(i11));
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void k(G writer, int i10, List list) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                this.f26538a0.k(writer, i10, list.get(size));
            }
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int l(List value) {
        kotlin.jvm.internal.q.g(value, "value");
        throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public int m(int i10, List list) {
        if (list == null) {
            return 0;
        }
        int size = list.size();
        int iM = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM += this.f26538a0.m(i10, list.get(i11));
        }
        return iM;
    }
}
