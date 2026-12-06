package p334z0;

import K6.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f38968d;

    public b(String str, String str2, int i10, int i11) {
        this.f38965a = str;
        this.f38966b = str2;
        this.f38967c = i10;
        this.f38968d = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f38967c == bVar.f38967c && this.f38968d == bVar.f38968d && j.a(this.f38965a, bVar.f38965a) && j.a(this.f38966b, bVar.f38966b);
    }

    public int hashCode() {
        return j.b(this.f38965a, this.f38966b, Integer.valueOf(this.f38967c), Integer.valueOf(this.f38968d));
    }
}
