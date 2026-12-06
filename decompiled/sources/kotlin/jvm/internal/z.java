package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z extends F implements Pb.j {
    public z(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC2183e
    protected Pb.b computeReflected() {
        return K.f(this);
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }
}
