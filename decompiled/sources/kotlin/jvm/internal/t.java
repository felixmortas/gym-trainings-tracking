package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t extends x implements Pb.g {
    public t(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.AbstractC2183e
    protected Pb.b computeReflected() {
        return K.d(this);
    }

    @Override // Pb.j
    public Object getDelegate() {
        return ((Pb.g) getReflected()).getDelegate();
    }

    public /* bridge */ /* synthetic */ Pb.i.a getGetter() {
        mo328getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ Pb.f getSetter() {
        mo329getSetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    @Override // Pb.j
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public Pb.j.a mo328getGetter() {
        ((Pb.g) getReflected()).mo328getGetter();
        return null;
    }

    @Override // Pb.g
    /* JADX INFO: renamed from: getSetter, reason: collision with other method in class */
    public Pb.g.a mo329getSetter() {
        ((Pb.g) getReflected()).mo329getSetter();
        return null;
    }
}
