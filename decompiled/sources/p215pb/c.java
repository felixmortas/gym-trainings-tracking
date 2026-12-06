package p215pb;

import p096gb.M;
import p096gb.q;

/* JADX INFO: loaded from: classes2.dex */
final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f34557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M f34558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f34559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f34560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p150kb.c f34561e;

    c(q qVar, M m10, b bVar, int i10, p150kb.c cVar) {
        if (qVar == null) {
            throw new NullPointerException("Null instrumentSelector");
        }
        this.f34557a = qVar;
        if (m10 == null) {
            throw new NullPointerException("Null view");
        }
        this.f34558b = m10;
        if (bVar == null) {
            throw new NullPointerException("Null viewAttributesProcessor");
        }
        this.f34559c = bVar;
        this.f34560d = i10;
        if (cVar == null) {
            throw new NullPointerException("Null viewSourceInfo");
        }
        this.f34561e = cVar;
    }

    @Override // p215pb.j
    public int b() {
        return this.f34560d;
    }

    @Override // p215pb.j
    public q c() {
        return this.f34557a;
    }

    @Override // p215pb.j
    public M d() {
        return this.f34558b;
    }

    @Override // p215pb.j
    public b e() {
        return this.f34559c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f34557a.equals(jVar.c()) && this.f34558b.equals(jVar.d()) && this.f34559c.equals(jVar.e()) && this.f34560d == jVar.b() && this.f34561e.equals(jVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // p215pb.j
    public p150kb.c f() {
        return this.f34561e;
    }

    public int hashCode() {
        return ((((((((this.f34557a.hashCode() ^ 1000003) * 1000003) ^ this.f34558b.hashCode()) * 1000003) ^ this.f34559c.hashCode()) * 1000003) ^ this.f34560d) * 1000003) ^ this.f34561e.hashCode();
    }
}
