package S0;

import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public interface J {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f6602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f6603b;

        public a(K k10) {
            this(k10, k10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f6602a.equals(aVar.f6602a) && this.f6603b.equals(aVar.f6603b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f6602a.hashCode() * 31) + this.f6603b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[");
            sb2.append(this.f6602a);
            if (this.f6602a.equals(this.f6603b)) {
                str = "";
            } else {
                str = ", " + this.f6603b;
            }
            sb2.append(str);
            sb2.append("]");
            return sb2.toString();
        }

        public a(K k10, K k11) {
            this.f6602a = (K) AbstractC2240a.e(k10);
            this.f6603b = (K) AbstractC2240a.e(k11);
        }
    }

    public static class b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f6604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f6605b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // S0.J
        public a e(long j10) {
            return this.f6605b;
        }

        @Override // S0.J
        public boolean h() {
            return false;
        }

        @Override // S0.J
        public long l() {
            return this.f6604a;
        }

        public b(long j10, long j11) {
            this.f6604a = j10;
            this.f6605b = new a(j11 == 0 ? K.f6606c : new K(0L, j11));
        }
    }

    a e(long j10);

    boolean h();

    long l();
}
