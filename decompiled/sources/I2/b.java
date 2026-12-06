package I2;

import A2.v;
import S2.k;

/* JADX INFO: loaded from: classes.dex */
public class b implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f3589a;

    public b(byte[] bArr) {
        this.f3589a = (byte[]) k.d(bArr);
    }

    @Override // A2.v
    public int a() {
        return this.f3589a.length;
    }

    @Override // A2.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f3589a;
    }

    @Override // A2.v
    public Class c() {
        return byte[].class;
    }

    @Override // A2.v
    public void recycle() {
    }
}
