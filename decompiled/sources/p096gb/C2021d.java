package p096gb;

import p215pb.b;

/* JADX INFO: renamed from: gb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2021d extends M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2019b f28756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f28757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28758e;

    C2021d(String str, String str2, InterfaceC2019b interfaceC2019b, b bVar, int i10) {
        this.f28754a = str;
        this.f28755b = str2;
        if (interfaceC2019b == null) {
            throw new NullPointerException("Null aggregation");
        }
        this.f28756c = interfaceC2019b;
        if (bVar == null) {
            throw new NullPointerException("Null attributesProcessor");
        }
        this.f28757d = bVar;
        this.f28758e = i10;
    }

    @Override // p096gb.M
    public InterfaceC2019b c() {
        return this.f28756c;
    }

    @Override // p096gb.M
    b d() {
        return this.f28757d;
    }

    @Override // p096gb.M
    public int e() {
        return this.f28758e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof M) {
            M m10 = (M) obj;
            String str = this.f28754a;
            if (str != null ? str.equals(m10.g()) : m10.g() == null) {
                String str2 = this.f28755b;
                if (str2 != null ? str2.equals(m10.f()) : m10.f() == null) {
                    if (this.f28756c.equals(m10.c()) && this.f28757d.equals(m10.d()) && this.f28758e == m10.e()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p096gb.M
    public String f() {
        return this.f28755b;
    }

    @Override // p096gb.M
    public String g() {
        return this.f28754a;
    }

    public int hashCode() {
        String str = this.f28754a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f28755b;
        return ((((((iHashCode ^ (str2 != null ? str2.hashCode() : 0)) * 1000003) ^ this.f28756c.hashCode()) * 1000003) ^ this.f28757d.hashCode()) * 1000003) ^ this.f28758e;
    }
}
