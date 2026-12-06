package ic;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ic.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2054p extends AbstractC2035a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p069ec.b f29745a;

    public /* synthetic */ AbstractC2054p(p069ec.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @Override // ic.AbstractC2035a
    protected final void g(p111hc.c decoder, Object obj, int i10, int i11) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            h(decoder, i10 + i12, obj, false);
        }
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public abstract p097gc.e getDescriptor();

    @Override // ic.AbstractC2035a
    protected void h(p111hc.c decoder, int i10, Object obj, boolean z10) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        n(obj, i10, hc.c.a.c(decoder, getDescriptor(), i10, this.f29745a, null, 8, null));
    }

    protected abstract void n(Object obj, int i10, Object obj2);

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, Object obj) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        int iE = e(obj);
        p097gc.e descriptor = getDescriptor();
        p111hc.d dVarM = encoder.m(descriptor, iE);
        Iterator itD = d(obj);
        for (int i10 = 0; i10 < iE; i10++) {
            dVarM.e(getDescriptor(), i10, this.f29745a, itD.next());
        }
        dVarM.c(descriptor);
    }

    private AbstractC2054p(p069ec.b bVar) {
        super(null);
        this.f29745a = bVar;
    }
}
