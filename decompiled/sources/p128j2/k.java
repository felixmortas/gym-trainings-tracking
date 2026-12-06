package p128j2;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f30417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f30418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f30419c;

    public enum a {
        GWP_ASAN(0),
        SCUDO(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30423a;

        a(int i10) {
            this.f30423a = i10;
        }

        public static a b(int i10) {
            for (a aVar : values()) {
                if (aVar.f30423a == i10) {
                    return aVar;
                }
            }
            return GWP_ASAN;
        }
    }

    public enum b {
        UNKNOWN(0),
        USE_AFTER_FREE(1),
        DOUBLE_FREE(2),
        INVALID_FREE(3),
        BUFFER_OVERFLOW(4),
        BUFFER_UNDERFLOW(5);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30431a;

        b(int i10) {
            this.f30431a = i10;
        }

        public static b b(int i10) {
            for (b bVar : values()) {
                if (bVar.f30431a == i10) {
                    return bVar;
                }
            }
            return UNKNOWN;
        }
    }

    public k(a aVar, b bVar, g gVar) {
        this.f30417a = aVar;
        this.f30418b = bVar;
        this.f30419c = gVar;
    }
}
