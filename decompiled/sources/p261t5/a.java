package p261t5;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f35938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f35939b;

    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable f35940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f35941b;

        b() {
        }

        @Override // t5.f.a
        public f a() {
            String str = "";
            if (this.f35940a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f35940a, this.f35941b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // t5.f.a
        public f.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f35940a = iterable;
            return this;
        }

        @Override // t5.f.a
        public f.a c(byte[] bArr) {
            this.f35941b = bArr;
            return this;
        }
    }

    @Override // p261t5.f
    public Iterable b() {
        return this.f35938a;
    }

    @Override // p261t5.f
    public byte[] c() {
        return this.f35939b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f35938a.equals(fVar.b())) {
                if (Arrays.equals(this.f35939b, fVar instanceof a ? ((a) fVar).f35939b : fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f35938a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f35939b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f35938a + ", extras=" + Arrays.toString(this.f35939b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f35938a = iterable;
        this.f35939b = bArr;
    }
}
