package A5;

/* JADX INFO: renamed from: A5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0685b extends AbstractC0694k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p248s5.o f536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p248s5.i f537c;

    C0685b(long j10, p248s5.o oVar, p248s5.i iVar) {
        this.f535a = j10;
        if (oVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f536b = oVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f537c = iVar;
    }

    @Override // A5.AbstractC0694k
    public p248s5.i b() {
        return this.f537c;
    }

    @Override // A5.AbstractC0694k
    public long c() {
        return this.f535a;
    }

    @Override // A5.AbstractC0694k
    public p248s5.o d() {
        return this.f536b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0694k) {
            AbstractC0694k abstractC0694k = (AbstractC0694k) obj;
            if (this.f535a == abstractC0694k.c() && this.f536b.equals(abstractC0694k.d()) && this.f537c.equals(abstractC0694k.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f535a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f536b.hashCode()) * 1000003) ^ this.f537c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f535a + ", transportContext=" + this.f536b + ", event=" + this.f537c + "}";
    }
}
