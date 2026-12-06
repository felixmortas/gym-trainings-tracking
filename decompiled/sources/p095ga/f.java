package p095ga;

import p053da.m;

/* JADX INFO: loaded from: classes2.dex */
final class f implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f[] f28686c = e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final f f28687d = f((byte) 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f28688e = f((byte) 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f28690b;

    private f(byte b10) {
        char[] cArr = new char[2];
        m.e(b10, cArr, 0);
        this.f28689a = new String(cArr);
        this.f28690b = b10;
    }

    private static f[] e() {
        f[] fVarArr = new f[256];
        for (int i10 = 0; i10 < 256; i10++) {
            fVarArr[i10] = new f((byte) i10);
        }
        return fVarArr;
    }

    static f f(byte b10) {
        return f28686c[b10 & 255];
    }

    @Override // p095ga.l
    public byte b() {
        return this.f28690b;
    }

    public String d() {
        return this.f28689a;
    }

    public String toString() {
        return d();
    }
}
