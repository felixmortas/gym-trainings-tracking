package G2;

import A2.v;

/* JADX INFO: loaded from: classes.dex */
public class m implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f3024a;

    public m(Object obj) {
        this.f3024a = S2.k.d(obj);
    }

    @Override // A2.v
    public final int a() {
        return 1;
    }

    @Override // A2.v
    public Class c() {
        return this.f3024a.getClass();
    }

    @Override // A2.v
    public final Object get() {
        return this.f3024a;
    }

    @Override // A2.v
    public void recycle() {
    }
}
