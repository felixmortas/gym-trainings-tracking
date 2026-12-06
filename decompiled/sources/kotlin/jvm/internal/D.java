package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class D extends F implements Pb.l {
    public D(Class cls, String str, String str2, int i10) {
        super(AbstractC2183e.NO_RECEIVER, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC2183e
    protected Pb.b computeReflected() {
        return K.h(this);
    }

    @Override // Pb.l
    public Pb.l.a getGetter() {
        ((Pb.l) getReflected()).getGetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return n(obj, obj2);
    }
}
