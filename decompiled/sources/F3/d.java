package F3;

import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f2284a;

        a(Throwable th) {
            this.f2284a = th;
        }

        @Override // p285v3.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c get() {
            return d.b(this.f2284a);
        }
    }

    public static n a(Throwable th) {
        return new a(th);
    }

    public static c b(Throwable th) {
        i iVarV = i.v();
        iVarV.n(th);
        return iVarV;
    }
}
