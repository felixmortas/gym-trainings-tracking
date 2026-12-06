package p022b7;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f16917b = d.a.DEFAULT;

    /* JADX INFO: renamed from: b7.a$a, reason: collision with other inner class name */
    private static final class C0301a implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d.a f16919c;

        C0301a(int i10, d.a aVar) {
            this.f16918b = i10;
            this.f16919c = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f16918b == dVar.tag() && this.f16919c.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f16918b) + (this.f16919c.hashCode() ^ 2041407134);
        }

        @Override // p022b7.d
        public d.a intEncoding() {
            return this.f16919c;
        }

        @Override // p022b7.d
        public int tag() {
            return this.f16918b;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f16918b + "intEncoding=" + this.f16919c + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0301a(this.f16916a, this.f16917b);
    }

    public a c(int i10) {
        this.f16916a = i10;
        return this;
    }
}
