package androidx.lifecycle;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class K implements Lazy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pb.c f14044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f14045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function0 f14046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function0 f14047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private I f14048e;

    public K(Pb.c viewModelClass, Function0 storeProducer, Function0 factoryProducer, Function0 extrasProducer) {
        kotlin.jvm.internal.q.g(viewModelClass, "viewModelClass");
        kotlin.jvm.internal.q.g(storeProducer, "storeProducer");
        kotlin.jvm.internal.q.g(factoryProducer, "factoryProducer");
        kotlin.jvm.internal.q.g(extrasProducer, "extrasProducer");
        this.f14044a = viewModelClass;
        this.f14045b = storeProducer;
        this.f14046c = factoryProducer;
        this.f14047d = extrasProducer;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public I getValue() {
        I i10 = this.f14048e;
        if (i10 != null) {
            return i10;
        }
        I iA = new L((N) this.f14045b.invoke(), (L.b) this.f14046c.invoke(), (p113i0.a) this.f14047d.invoke()).a(Ib.a.a(this.f14044a));
        this.f14048e = iA;
        return iA;
    }

    @Override // kotlin.Lazy
    public boolean i() {
        return this.f14048e != null;
    }
}
