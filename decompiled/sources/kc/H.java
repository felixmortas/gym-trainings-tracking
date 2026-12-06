package kc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f30878a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f30879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30880c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30881a = new a();

        private a() {
        }
    }

    public H() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f30879b = iArr;
        this.f30880c = -1;
    }

    private final void e() {
        int i10 = this.f30880c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f30878a, i10);
        kotlin.jvm.internal.q.f(objArrCopyOf, "copyOf(...)");
        this.f30878a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f30879b, i10);
        kotlin.jvm.internal.q.f(iArrCopyOf, "copyOf(...)");
        this.f30879b = iArrCopyOf;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$");
        int i10 = this.f30880c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f30878a[i11];
            if (obj instanceof p097gc.e) {
                p097gc.e eVar = (p097gc.e) obj;
                if (!kotlin.jvm.internal.q.b(eVar.d(), gc.j.b.f28837a)) {
                    int i12 = this.f30879b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(eVar.f(i12));
                    }
                } else if (this.f30879b[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.f30879b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.f30881a) {
                sb2.append("[");
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append("]");
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    public final void b() {
        int i10 = this.f30880c;
        int[] iArr = this.f30879b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f30880c = i10 - 1;
        }
        int i11 = this.f30880c;
        if (i11 != -1) {
            this.f30880c = i11 - 1;
        }
    }

    public final void c(p097gc.e sd) {
        kotlin.jvm.internal.q.g(sd, "sd");
        int i10 = this.f30880c + 1;
        this.f30880c = i10;
        if (i10 == this.f30878a.length) {
            e();
        }
        this.f30878a[i10] = sd;
    }

    public final void d() {
        int[] iArr = this.f30879b;
        int i10 = this.f30880c;
        if (iArr[i10] == -2) {
            this.f30878a[i10] = a.f30881a;
        }
    }

    public final void f(Object obj) {
        int[] iArr = this.f30879b;
        int i10 = this.f30880c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f30880c = i11;
            if (i11 == this.f30878a.length) {
                e();
            }
        }
        Object[] objArr = this.f30878a;
        int i12 = this.f30880c;
        objArr[i12] = obj;
        this.f30879b[i12] = -2;
    }

    public final void g(int i10) {
        this.f30879b[this.f30880c] = i10;
    }

    public String toString() {
        return a();
    }
}
