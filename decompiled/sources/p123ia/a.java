package p123ia;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f29615b = new a(new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f29616a;

    private a(Object[] objArr) {
        this.f29616a = objArr;
    }

    static c b() {
        return f29615b;
    }

    @Override // p123ia.c
    public Object d(d dVar) {
        int i10 = 0;
        while (true) {
            Object[] objArr = this.f29616a;
            if (i10 >= objArr.length) {
                return null;
            }
            if (objArr[i10] == dVar) {
                return objArr[i10 + 1];
            }
            i10 += 2;
        }
    }

    @Override // p123ia.c
    public c e(d dVar, Object obj) {
        int i10 = 0;
        while (true) {
            Object[] objArr = this.f29616a;
            if (i10 >= objArr.length) {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 2);
                objArrCopyOf[objArrCopyOf.length - 2] = dVar;
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                return new a(objArrCopyOf);
            }
            if (objArr[i10] == dVar) {
                int i11 = i10 + 1;
                if (objArr[i11] == obj) {
                    return this;
                }
                Object[] objArr2 = (Object[]) objArr.clone();
                objArr2[i11] = obj;
                return new a(objArr2);
            }
            i10 += 2;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        int i10 = 0;
        while (true) {
            Object[] objArr = this.f29616a;
            if (i10 >= objArr.length) {
                break;
            }
            sb2.append(objArr[i10]);
            sb2.append('=');
            sb2.append(this.f29616a[i10 + 1]);
            sb2.append(", ");
            i10 += 2;
        }
        if (sb2.length() > 1) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append('}');
        return sb2.toString();
    }
}
