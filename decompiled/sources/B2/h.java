package B2;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a {
    @Override // B2.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int d(int[] iArr) {
        return iArr.length;
    }

    @Override // B2.a
    public String b() {
        return "IntegerArrayPool";
    }

    @Override // B2.a
    public int c() {
        return 4;
    }

    @Override // B2.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i10) {
        return new int[i10];
    }
}
