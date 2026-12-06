package p248s5;

import java.util.Arrays;
import p222q5.e;

/* JADX INFO: loaded from: classes2.dex */
final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f35620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f35621c;

    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f35622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f35623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f35624c;

        b() {
        }

        @Override // s5.o.a
        public o a() {
            String str = "";
            if (this.f35622a == null) {
                str = " backendName";
            }
            if (this.f35624c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f35622a, this.f35623b, this.f35624c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // s5.o.a
        public o.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f35622a = str;
            return this;
        }

        @Override // s5.o.a
        public o.a c(byte[] bArr) {
            this.f35623b = bArr;
            return this;
        }

        @Override // s5.o.a
        public o.a d(e eVar) {
            if (eVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f35624c = eVar;
            return this;
        }
    }

    @Override // p248s5.o
    public String b() {
        return this.f35619a;
    }

    @Override // p248s5.o
    public byte[] c() {
        return this.f35620b;
    }

    @Override // p248s5.o
    public e d() {
        return this.f35621c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f35619a.equals(oVar.b())) {
                if (Arrays.equals(this.f35620b, oVar instanceof d ? ((d) oVar).f35620b : oVar.c()) && this.f35621c.equals(oVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f35619a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f35620b)) * 1000003) ^ this.f35621c.hashCode();
    }

    private d(String str, byte[] bArr, e eVar) {
        this.f35619a = str;
        this.f35620b = bArr;
        this.f35621c = eVar;
    }
}
