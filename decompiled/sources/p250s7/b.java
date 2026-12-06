package p250s7;

import p263t7.a;

/* JADX INFO: loaded from: classes2.dex */
final class b extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f35668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f35669d;

    b(g gVar, int i10, int i11) {
        super(gVar);
        this.f35668c = (short) i10;
        this.f35669d = (short) i11;
    }

    @Override // p250s7.g
    public void c(a aVar, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s10 = this.f35669d;
            if (i10 >= s10) {
                return;
            }
            if (i10 == 0 || (i10 == 31 && s10 <= 62)) {
                aVar.c(31, 5);
                short s11 = this.f35669d;
                if (s11 > 62) {
                    aVar.c(s11 - 31, 16);
                } else if (i10 == 0) {
                    aVar.c(Math.min((int) s11, 31), 5);
                } else {
                    aVar.c(s11 - 31, 5);
                }
            }
            aVar.c(bArr[this.f35668c + i10], 8);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.f35668c);
        sb2.append("::");
        sb2.append((this.f35668c + this.f35669d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
