package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class W implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J f13231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f13233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13234d;

    W(J j10, String str, Object[] objArr) {
        this.f13231a = j10;
        this.f13232b = str;
        this.f13233c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f13234d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f13234d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public boolean a() {
        return (this.f13234d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public J b() {
        return this.f13231a;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public T c() {
        return (this.f13234d & 1) == 1 ? T.PROTO2 : T.PROTO3;
    }

    Object[] d() {
        return this.f13233c;
    }

    String e() {
        return this.f13232b;
    }
}
