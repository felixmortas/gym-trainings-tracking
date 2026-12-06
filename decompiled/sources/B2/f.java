package B2;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a {
    @Override // B2.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int d(byte[] bArr) {
        return bArr.length;
    }

    @Override // B2.a
    public String b() {
        return "ByteArrayPool";
    }

    @Override // B2.a
    public int c() {
        return 1;
    }

    @Override // B2.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i10) {
        return new byte[i10];
    }
}
