package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v extends x implements Pb.h {
    public v(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC2183e
    protected Pb.b computeReflected() {
        return K.e(this);
    }

    @Override // Pb.k
    public Pb.k.a getGetter() {
        ((Pb.h) getReflected()).getGetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }
}
