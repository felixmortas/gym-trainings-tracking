package p294w;

/* JADX INFO: loaded from: classes.dex */
class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f37149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37150b;

    g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f37149a = new Object[i10];
    }

    @Override // p294w.f
    public void a(Object[] objArr, int i10) {
        if (i10 > objArr.length) {
            i10 = objArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            int i12 = this.f37150b;
            Object[] objArr2 = this.f37149a;
            if (i12 < objArr2.length) {
                objArr2[i12] = obj;
                this.f37150b = i12 + 1;
            }
        }
    }

    @Override // p294w.f
    public Object acquire() {
        int i10 = this.f37150b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f37149a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f37150b = i10 - 1;
        return obj;
    }

    @Override // p294w.f
    public boolean release(Object obj) {
        int i10 = this.f37150b;
        Object[] objArr = this.f37149a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f37150b = i10 + 1;
        return true;
    }
}
