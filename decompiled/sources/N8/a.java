package N8;

import Ab.d;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: N8.a$a, reason: collision with other inner class name */
    public static final class C0105a {
        public static /* synthetic */ Object a(a aVar, E8.b.C0043b c0043b, int i10, d dVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processNotification");
            }
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            return aVar.b(c0043b, i10, dVar);
        }
    }

    Object a(d dVar);

    Object b(E8.b.C0043b c0043b, int i10, d dVar);
}
