package Vb;

/* JADX INFO: loaded from: classes3.dex */
public interface t {

    public static final class a {
        public static /* synthetic */ boolean a(t tVar, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return tVar.m(th);
        }
    }

    Object e(Object obj);

    Object g(Object obj, Ab.d dVar);

    boolean m(Throwable th);
}
