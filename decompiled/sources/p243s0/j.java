package p243s0;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import p191o0.AbstractC2240a;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet f35503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f35504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f35505e;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f35506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f35507b;

        public a(long j10, long j11) {
            this.f35506a = j10;
            this.f35507b = j11;
        }

        public boolean a(long j10, long j11) {
            long j12 = this.f35507b;
            if (j12 == -1) {
                return j10 >= this.f35506a;
            }
            if (j11 == -1) {
                return false;
            }
            long j13 = this.f35506a;
            return j13 <= j10 && j10 + j11 <= j13 + j12;
        }

        public boolean b(long j10, long j11) {
            long j12 = this.f35506a;
            if (j12 > j10) {
                return j11 == -1 || j10 + j11 > j12;
            }
            long j13 = this.f35507b;
            return j13 == -1 || j12 + j13 > j10;
        }
    }

    public j(int i10, String str) {
        this(i10, str, n.f35528c);
    }

    public void a(s sVar) {
        this.f35503c.add(sVar);
    }

    public boolean b(m mVar) {
        n nVar = this.f35505e;
        n nVarG = nVar.g(mVar);
        this.f35505e = nVarG;
        return !nVarG.equals(nVar);
    }

    public n c() {
        return this.f35505e;
    }

    public s d(long j10, long j11) {
        s sVarI = s.i(this.f35502b, j10);
        s sVar = (s) this.f35503c.floor(sVarI);
        if (sVar != null && sVar.f35496b + sVar.f35497c > j10) {
            return sVar;
        }
        s sVar2 = (s) this.f35503c.ceiling(sVarI);
        if (sVar2 != null) {
            long j12 = sVar2.f35496b - j10;
            j11 = j11 == -1 ? j12 : Math.min(j12, j11);
        }
        return s.h(this.f35502b, j10, j11);
    }

    public TreeSet e() {
        return this.f35503c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f35501a == jVar.f35501a && this.f35502b.equals(jVar.f35502b) && this.f35503c.equals(jVar.f35503c) && this.f35505e.equals(jVar.f35505e)) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f35503c.isEmpty();
    }

    public boolean g(long j10, long j11) {
        for (int i10 = 0; i10 < this.f35504d.size(); i10++) {
            if (((a) this.f35504d.get(i10)).a(j10, j11)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.f35504d.isEmpty();
    }

    public int hashCode() {
        return (((this.f35501a * 31) + this.f35502b.hashCode()) * 31) + this.f35505e.hashCode();
    }

    public boolean i(long j10, long j11) {
        for (int i10 = 0; i10 < this.f35504d.size(); i10++) {
            if (((a) this.f35504d.get(i10)).b(j10, j11)) {
                return false;
            }
        }
        this.f35504d.add(new a(j10, j11));
        return true;
    }

    public boolean j(i iVar) {
        if (!this.f35503c.remove(iVar)) {
            return false;
        }
        File file = iVar.f35499e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public s k(s sVar, long j10, boolean z10) {
        long j11;
        AbstractC2240a.g(this.f35503c.remove(sVar));
        File file = (File) AbstractC2240a.e(sVar.f35499e);
        if (z10) {
            j11 = j10;
            File fileK = s.k((File) AbstractC2240a.e(file.getParentFile()), this.f35501a, sVar.f35496b, j11);
            if (file.renameTo(fileK)) {
                file = fileK;
            } else {
                q.h("CachedContent", "Failed to rename " + file + " to " + fileK);
            }
        } else {
            j11 = j10;
        }
        s sVarE = sVar.e(file, j11);
        this.f35503c.add(sVarE);
        return sVarE;
    }

    public void l(long j10) {
        for (int i10 = 0; i10 < this.f35504d.size(); i10++) {
            if (((a) this.f35504d.get(i10)).f35506a == j10) {
                this.f35504d.remove(i10);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public j(int i10, String str, n nVar) {
        this.f35501a = i10;
        this.f35502b = str;
        this.f35505e = nVar;
        this.f35503c = new TreeSet();
        this.f35504d = new ArrayList();
    }
}
