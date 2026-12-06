package com.squareup.wire;

import java.util.List;
import kotlin.jvm.internal.K;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final m f26588a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m originalAdapter) {
        super(EnumC1949e.LENGTH_DELIMITED, K.b(List.class), null, originalAdapter.p(), AbstractC2399p.k(), null, 32, null);
        kotlin.jvm.internal.q.g(originalAdapter, "originalAdapter");
        this.f26588a0 = originalAdapter;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public List b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        return AbstractC2399p.e(this.f26588a0.b(reader));
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public List c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        return AbstractC2399p.e(this.f26588a0.c(reader));
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void f(C writer, List value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        int size = value.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f26588a0.f(writer, value.get(i10));
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(G writer, List value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        int size = value.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                this.f26588a0.g(writer, value.get(size));
            }
        }
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void j(C writer, int i10, List list) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (list == null || list.isEmpty()) {
            return;
        }
        super.j(writer, i10, list);
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void k(G writer, int i10, List list) {
        kotlin.jvm.internal.q.g(writer, "writer");
        if (list == null || list.isEmpty()) {
            return;
        }
        super.k(writer, i10, list);
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int l(List value) {
        kotlin.jvm.internal.q.g(value, "value");
        int size = value.size();
        int iL = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iL += this.f26588a0.l(value.get(i10));
        }
        return iL;
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public int m(int i10, List list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return super.m(i10, list);
    }
}
