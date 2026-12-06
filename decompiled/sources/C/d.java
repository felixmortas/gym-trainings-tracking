package C;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f899e = new d(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f903d;

    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private d(int i10, int i11, int i12, int i13) {
        this.f900a = i10;
        this.f901b = i11;
        this.f902c = i12;
        this.f903d = i13;
    }

    public static d a(d dVar, d dVar2) {
        return b(Math.max(dVar.f900a, dVar2.f900a), Math.max(dVar.f901b, dVar2.f901b), Math.max(dVar.f902c, dVar2.f902c), Math.max(dVar.f903d, dVar2.f903d));
    }

    public static d b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f899e : new d(i10, i11, i12, i13);
    }

    public static d c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static d d(d dVar, d dVar2) {
        return b(dVar.f900a - dVar2.f900a, dVar.f901b - dVar2.f901b, dVar.f902c - dVar2.f902c, dVar.f903d - dVar2.f903d);
    }

    public static d e(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f903d == dVar.f903d && this.f900a == dVar.f900a && this.f902c == dVar.f902c && this.f901b == dVar.f901b;
    }

    public Insets f() {
        return a.a(this.f900a, this.f901b, this.f902c, this.f903d);
    }

    public int hashCode() {
        return (((((this.f900a * 31) + this.f901b) * 31) + this.f902c) * 31) + this.f903d;
    }

    public String toString() {
        return "Insets{left=" + this.f900a + ", top=" + this.f901b + ", right=" + this.f902c + ", bottom=" + this.f903d + '}';
    }
}
