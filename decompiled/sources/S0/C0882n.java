package S0;

/* JADX INFO: renamed from: S0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0882n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6754c;

    private C0882n(int i10, int i11, String str) {
        this.f6752a = i10;
        this.f6753b = i11;
        this.f6754c = str;
    }

    public static C0882n a(p191o0.B b10) {
        String str;
        b10.V(2);
        int iH = b10.H();
        int i10 = iH >> 1;
        int iH2 = ((b10.H() >> 3) & 31) | ((iH & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7) {
            str = "dvhe";
        } else if (i10 == 8) {
            str = "hev1";
        } else {
            if (i10 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i10);
        sb2.append(iH2 >= 10 ? "." : ".0");
        sb2.append(iH2);
        return new C0882n(i10, iH2, sb2.toString());
    }
}
