package Y1;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f9705u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f9706v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final p190o.a f9707w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T1.u f9709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.b f9712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.b f9713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public T1.b f9717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public T1.a f9719l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f9720m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f9721n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9722o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9723p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9724q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public T1.o f9725r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9726s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f9727t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f9728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public T1.u f9729b;

        public b(String id, T1.u state) {
            kotlin.jvm.internal.q.g(id, "id");
            kotlin.jvm.internal.q.g(state, "state");
            this.f9728a = id;
            this.f9729b = state;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.q.b(this.f9728a, bVar.f9728a) && this.f9729b == bVar.f9729b;
        }

        public int hashCode() {
            return (this.f9728a.hashCode() * 31) + this.f9729b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.f9728a + ", state=" + this.f9729b + ')';
        }
    }

    static {
        String strI = T1.k.i("WorkSpec");
        kotlin.jvm.internal.q.f(strI, "tagWithPrefix(\"WorkSpec\")");
        f9706v = strI;
        f9707w = new p190o.a() { // from class: Y1.t
            @Override // p190o.a
            public final Object apply(Object obj) {
                return u.b((List) obj);
            }
        };
    }

    public u(String id, T1.u state, String workerClassName, String str, androidx.work.b input, androidx.work.b output, long j10, long j11, long j12, T1.b constraints, int i10, T1.a backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, T1.o outOfQuotaPolicy, int i11, int i12) {
        kotlin.jvm.internal.q.g(id, "id");
        kotlin.jvm.internal.q.g(state, "state");
        kotlin.jvm.internal.q.g(workerClassName, "workerClassName");
        kotlin.jvm.internal.q.g(input, "input");
        kotlin.jvm.internal.q.g(output, "output");
        kotlin.jvm.internal.q.g(constraints, "constraints");
        kotlin.jvm.internal.q.g(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.q.g(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f9708a = id;
        this.f9709b = state;
        this.f9710c = workerClassName;
        this.f9711d = str;
        this.f9712e = input;
        this.f9713f = output;
        this.f9714g = j10;
        this.f9715h = j11;
        this.f9716i = j12;
        this.f9717j = constraints;
        this.f9718k = i10;
        this.f9719l = backoffPolicy;
        this.f9720m = j13;
        this.f9721n = j14;
        this.f9722o = j15;
        this.f9723p = j16;
        this.f9724q = z10;
        this.f9725r = outOfQuotaPolicy;
        this.f9726s = i11;
        this.f9727t = i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(list, 10));
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    public static /* synthetic */ u e(u uVar, String str, T1.u uVar2, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j10, long j11, long j12, T1.b bVar3, int i10, T1.a aVar, long j13, long j14, long j15, long j16, boolean z10, T1.o oVar, int i11, int i12, int i13, Object obj) {
        int i14;
        T1.o oVar2;
        String str4 = (i13 & 1) != 0 ? uVar.f9708a : str;
        T1.u uVar3 = (i13 & 2) != 0 ? uVar.f9709b : uVar2;
        String str5 = (i13 & 4) != 0 ? uVar.f9710c : str2;
        String str6 = (i13 & 8) != 0 ? uVar.f9711d : str3;
        androidx.work.b bVar4 = (i13 & 16) != 0 ? uVar.f9712e : bVar;
        androidx.work.b bVar5 = (i13 & 32) != 0 ? uVar.f9713f : bVar2;
        long j17 = (i13 & 64) != 0 ? uVar.f9714g : j10;
        long j18 = (i13 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? uVar.f9715h : j11;
        long j19 = (i13 & 256) != 0 ? uVar.f9716i : j12;
        T1.b bVar6 = (i13 & 512) != 0 ? uVar.f9717j : bVar3;
        int i15 = (i13 & 1024) != 0 ? uVar.f9718k : i10;
        String str7 = str4;
        T1.a aVar2 = (i13 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? uVar.f9719l : aVar;
        T1.u uVar4 = uVar3;
        long j20 = (i13 & 4096) != 0 ? uVar.f9720m : j13;
        long j21 = (i13 & 8192) != 0 ? uVar.f9721n : j14;
        long j22 = (i13 & 16384) != 0 ? uVar.f9722o : j15;
        long j23 = (i13 & 32768) != 0 ? uVar.f9723p : j16;
        boolean z11 = (i13 & 65536) != 0 ? uVar.f9724q : z10;
        long j24 = j23;
        T1.o oVar3 = (i13 & 131072) != 0 ? uVar.f9725r : oVar;
        int i16 = (i13 & 262144) != 0 ? uVar.f9726s : i11;
        if ((i13 & 524288) != 0) {
            oVar2 = oVar3;
            i14 = uVar.f9727t;
        } else {
            i14 = i12;
            oVar2 = oVar3;
        }
        return uVar.d(str7, uVar4, str5, str6, bVar4, bVar5, j17, j18, j19, bVar6, i15, aVar2, j20, j21, j22, j24, z11, oVar2, i16, i14);
    }

    public final long c() {
        if (i()) {
            return this.f9721n + Ob.k.h(this.f9719l == T1.a.LINEAR ? this.f9720m * ((long) this.f9718k) : (long) Math.scalb(this.f9720m, this.f9718k - 1), 18000000L);
        }
        if (!j()) {
            long jCurrentTimeMillis = this.f9721n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f9714g;
        }
        int i10 = this.f9726s;
        long j10 = this.f9721n;
        if (i10 == 0) {
            j10 += this.f9714g;
        }
        long j11 = this.f9716i;
        long j12 = this.f9715h;
        if (j11 != j12) {
            return j10 + j12 + (i10 == 0 ? ((long) (-1)) * j11 : 0L);
        }
        return j10 + (i10 != 0 ? j12 : 0L);
    }

    public final u d(String id, T1.u state, String workerClassName, String str, androidx.work.b input, androidx.work.b output, long j10, long j11, long j12, T1.b constraints, int i10, T1.a backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, T1.o outOfQuotaPolicy, int i11, int i12) {
        kotlin.jvm.internal.q.g(id, "id");
        kotlin.jvm.internal.q.g(state, "state");
        kotlin.jvm.internal.q.g(workerClassName, "workerClassName");
        kotlin.jvm.internal.q.g(input, "input");
        kotlin.jvm.internal.q.g(output, "output");
        kotlin.jvm.internal.q.g(constraints, "constraints");
        kotlin.jvm.internal.q.g(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.q.g(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new u(id, state, workerClassName, str, input, output, j10, j11, j12, constraints, i10, backoffPolicy, j13, j14, j15, j16, z10, outOfQuotaPolicy, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.q.b(this.f9708a, uVar.f9708a) && this.f9709b == uVar.f9709b && kotlin.jvm.internal.q.b(this.f9710c, uVar.f9710c) && kotlin.jvm.internal.q.b(this.f9711d, uVar.f9711d) && kotlin.jvm.internal.q.b(this.f9712e, uVar.f9712e) && kotlin.jvm.internal.q.b(this.f9713f, uVar.f9713f) && this.f9714g == uVar.f9714g && this.f9715h == uVar.f9715h && this.f9716i == uVar.f9716i && kotlin.jvm.internal.q.b(this.f9717j, uVar.f9717j) && this.f9718k == uVar.f9718k && this.f9719l == uVar.f9719l && this.f9720m == uVar.f9720m && this.f9721n == uVar.f9721n && this.f9722o == uVar.f9722o && this.f9723p == uVar.f9723p && this.f9724q == uVar.f9724q && this.f9725r == uVar.f9725r && this.f9726s == uVar.f9726s && this.f9727t == uVar.f9727t;
    }

    public final int f() {
        return this.f9727t;
    }

    public final int g() {
        return this.f9726s;
    }

    public final boolean h() {
        return !kotlin.jvm.internal.q.b(T1.b.f7553j, this.f9717j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [int] */
    /* JADX WARN: Type inference failed for: r1v32, types: [int] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v41 */
    public int hashCode() {
        int iHashCode = ((((this.f9708a.hashCode() * 31) + this.f9709b.hashCode()) * 31) + this.f9710c.hashCode()) * 31;
        String str = this.f9711d;
        int iHashCode2 = (((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f9712e.hashCode()) * 31) + this.f9713f.hashCode()) * 31) + Long.hashCode(this.f9714g)) * 31) + Long.hashCode(this.f9715h)) * 31) + Long.hashCode(this.f9716i)) * 31) + this.f9717j.hashCode()) * 31) + Integer.hashCode(this.f9718k)) * 31) + this.f9719l.hashCode()) * 31) + Long.hashCode(this.f9720m)) * 31) + Long.hashCode(this.f9721n)) * 31) + Long.hashCode(this.f9722o)) * 31) + Long.hashCode(this.f9723p)) * 31;
        boolean z10 = this.f9724q;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return ((((((iHashCode2 + r10) * 31) + this.f9725r.hashCode()) * 31) + Integer.hashCode(this.f9726s)) * 31) + Integer.hashCode(this.f9727t);
    }

    public final boolean i() {
        return this.f9709b == T1.u.ENQUEUED && this.f9718k > 0;
    }

    public final boolean j() {
        return this.f9715h != 0;
    }

    public final void k(long j10) {
        if (j10 > 18000000) {
            T1.k.e().k(f9706v, "Backoff delay duration exceeds maximum value");
        }
        if (j10 < 10000) {
            T1.k.e().k(f9706v, "Backoff delay duration less than minimum value");
        }
        this.f9720m = Ob.k.k(j10, 10000L, 18000000L);
    }

    public final void l(long j10) {
        if (j10 < 900000) {
            T1.k.e().k(f9706v, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        m(Ob.k.e(j10, 900000L), Ob.k.e(j10, 900000L));
    }

    public final void m(long j10, long j11) {
        if (j10 < 900000) {
            T1.k.e().k(f9706v, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.f9715h = Ob.k.e(j10, 900000L);
        if (j11 < 300000) {
            T1.k.e().k(f9706v, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j11 > this.f9715h) {
            T1.k.e().k(f9706v, "Flex duration greater than interval duration; Changed to " + j10);
        }
        this.f9716i = Ob.k.k(j11, 300000L, this.f9715h);
    }

    public String toString() {
        return "{WorkSpec: " + this.f9708a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ u(String str, T1.u uVar, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j10, long j11, long j12, T1.b bVar3, int i10, T1.a aVar, long j13, long j14, long j15, long j16, boolean z10, T1.o oVar, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        androidx.work.b bVar4;
        androidx.work.b bVar5;
        T1.u uVar2 = (i13 & 2) != 0 ? T1.u.ENQUEUED : uVar;
        String str4 = (i13 & 8) != 0 ? null : str3;
        if ((i13 & 16) != 0) {
            androidx.work.b EMPTY = androidx.work.b.f16489c;
            kotlin.jvm.internal.q.f(EMPTY, "EMPTY");
            bVar4 = EMPTY;
        } else {
            bVar4 = bVar;
        }
        if ((i13 & 32) != 0) {
            androidx.work.b EMPTY2 = androidx.work.b.f16489c;
            kotlin.jvm.internal.q.f(EMPTY2, "EMPTY");
            bVar5 = EMPTY2;
        } else {
            bVar5 = bVar2;
        }
        this(str, uVar2, str2, str4, bVar4, bVar5, (i13 & 64) != 0 ? 0L : j10, (i13 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? 0L : j11, (i13 & 256) != 0 ? 0L : j12, (i13 & 512) != 0 ? T1.b.f7553j : bVar3, (i13 & 1024) != 0 ? 0 : i10, (i13 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? T1.a.EXPONENTIAL : aVar, (i13 & 4096) != 0 ? 30000L : j13, (i13 & 8192) != 0 ? 0L : j14, (i13 & 16384) != 0 ? 0L : j15, (32768 & i13) != 0 ? -1L : j16, (65536 & i13) != 0 ? false : z10, (131072 & i13) != 0 ? T1.o.RUN_AS_NON_EXPEDITED_WORK_REQUEST : oVar, (262144 & i13) != 0 ? 0 : i11, (i13 & 524288) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(String id, String workerClassName_) {
        this(id, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 1048570, null);
        kotlin.jvm.internal.q.g(id, "id");
        kotlin.jvm.internal.q.g(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(String newId, u other) {
        this(newId, other.f9709b, other.f9710c, other.f9711d, new androidx.work.b(other.f9712e), new androidx.work.b(other.f9713f), other.f9714g, other.f9715h, other.f9716i, new T1.b(other.f9717j), other.f9718k, other.f9719l, other.f9720m, other.f9721n, other.f9722o, other.f9723p, other.f9724q, other.f9725r, other.f9726s, 0, 524288, null);
        kotlin.jvm.internal.q.g(newId, "newId");
        kotlin.jvm.internal.q.g(other, "other");
    }
}
