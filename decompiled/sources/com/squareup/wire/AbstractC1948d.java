package com.squareup.wire;

/* JADX INFO: renamed from: com.squareup.wire.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1948d extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1948d(Pb.c type, H syntax, I i10) {
        super(EnumC1949e.VARINT, type, null, syntax, i10);
        kotlin.jvm.internal.q.g(type, "type");
        kotlin.jvm.internal.q.g(syntax, "syntax");
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public I b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        int iH = reader.h();
        I iW = w(iH);
        if (iW != null) {
            return iW;
        }
        throw new m.b(iH, q());
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public I c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        int i10 = reader.i();
        I iW = w(i10);
        if (iW != null) {
            return iW;
        }
        throw new m.b(i10, q());
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void f(C writer, I value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        writer.g(value.getValue());
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(G writer, I value) {
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(value, "value");
        writer.p(value.getValue());
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public int l(I value) {
        kotlin.jvm.internal.q.g(value, "value");
        return C.f26536b.h(value.getValue());
    }

    protected abstract I w(int i10);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC1948d(Class type, H syntax, I i10) {
        this(Ib.a.c(type), syntax, i10);
        kotlin.jvm.internal.q.g(type, "type");
        kotlin.jvm.internal.q.g(syntax, "syntax");
    }
}
