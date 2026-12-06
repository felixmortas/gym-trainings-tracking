package U7;

/* JADX INFO: loaded from: classes2.dex */
public interface e {

    public static final class a {
        public static /* synthetic */ void a(e eVar, f fVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enqueue");
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            eVar.e(fVar, z10);
        }

        public static /* synthetic */ Object b(e eVar, f fVar, boolean z10, Ab.d dVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enqueueAndWait");
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return eVar.b(fVar, z10, dVar);
        }
    }

    void a();

    Object b(f fVar, boolean z10, Ab.d dVar);

    boolean c(Pb.c cVar);

    Object d(Ab.d dVar);

    void e(f fVar, boolean z10);
}
