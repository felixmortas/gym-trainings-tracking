package ic;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Q extends AbstractC2035a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p069ec.b f29679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p069ec.b f29680b;

    public /* synthetic */ Q(p069ec.b bVar, p069ec.b bVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, bVar2);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public abstract p097gc.e getDescriptor();

    public final p069ec.b m() {
        return this.f29679a;
    }

    public final p069ec.b n() {
        return this.f29680b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void g(p111hc.c decoder, Map builder, int i10, int i11) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        kotlin.jvm.internal.q.g(builder, "builder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        Ob.e eVarO = Ob.k.o(Ob.k.q(0, i11 * 2), 2);
        int iE = eVarO.e();
        int iF = eVarO.f();
        int iG = eVarO.g();
        if ((iG <= 0 || iE > iF) && (iG >= 0 || iF > iE)) {
            return;
        }
        while (true) {
            h(decoder, i10 + iE, builder, false);
            if (iE == iF) {
                return;
            } else {
                iE += iG;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void h(p111hc.c decoder, int i10, Map builder, boolean z10) {
        int iQ;
        kotlin.jvm.internal.q.g(decoder, "decoder");
        kotlin.jvm.internal.q.g(builder, "builder");
        Object objC = hc.c.a.c(decoder, getDescriptor(), i10, this.f29679a, null, 8, null);
        if (z10) {
            iQ = decoder.q(getDescriptor());
            if (iQ != i10 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i10 + ", returned index for value: " + iQ).toString());
            }
        } else {
            iQ = i10 + 1;
        }
        int i11 = iQ;
        builder.put(objC, (!builder.containsKey(objC) || (this.f29680b.getDescriptor().d() instanceof p097gc.d)) ? hc.c.a.c(decoder, getDescriptor(), i11, this.f29680b, null, 8, null) : decoder.C(getDescriptor(), i11, this.f29680b, p306wb.L.i(builder, objC)));
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, Object obj) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        int iE = e(obj);
        p097gc.e descriptor = getDescriptor();
        p111hc.d dVarM = encoder.m(descriptor, iE);
        Iterator itD = d(obj);
        int i10 = 0;
        while (itD.hasNext()) {
            Map.Entry entry = (Map.Entry) itD.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            dVarM.e(getDescriptor(), i10, m(), key);
            i10 += 2;
            dVarM.e(getDescriptor(), i11, n(), value);
        }
        dVarM.c(descriptor);
    }

    private Q(p069ec.b bVar, p069ec.b bVar2) {
        super(null);
        this.f29679a = bVar;
        this.f29680b = bVar2;
    }
}
