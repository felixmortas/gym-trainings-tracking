package ic;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g0 extends AbstractC2054p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p097gc.e f29719b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(p069ec.b primitiveSerializer) {
        super(primitiveSerializer, null);
        kotlin.jvm.internal.q.g(primitiveSerializer, "primitiveSerializer");
        this.f29719b = new f0(primitiveSerializer.getDescriptor());
    }

    @Override // ic.AbstractC2035a
    protected final Iterator d(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // ic.AbstractC2035a, p069ec.a
    public final Object deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return f(decoder, null);
    }

    @Override // ic.AbstractC2054p, p069ec.b, p069ec.h, p069ec.a
    public final p097gc.e getDescriptor() {
        return this.f29719b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final e0 a() {
        return (e0) k(r());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final int b(e0 e0Var) {
        kotlin.jvm.internal.q.g(e0Var, "<this>");
        return e0Var.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void c(e0 e0Var, int i10) {
        kotlin.jvm.internal.q.g(e0Var, "<this>");
        e0Var.b(i10);
    }

    protected abstract Object r();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2054p
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void n(e0 e0Var, int i10, Object obj) {
        kotlin.jvm.internal.q.g(e0Var, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // ic.AbstractC2054p, p069ec.h
    public final void serialize(p111hc.f encoder, Object obj) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        int iE = e(obj);
        p097gc.e eVar = this.f29719b;
        p111hc.d dVarM = encoder.m(eVar, iE);
        u(dVarM, obj, iE);
        dVarM.c(eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final Object l(e0 e0Var) {
        kotlin.jvm.internal.q.g(e0Var, "<this>");
        return e0Var.a();
    }

    protected abstract void u(p111hc.d dVar, Object obj, int i10);
}
