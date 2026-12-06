package O0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator f5363h = new Comparator() { // from class: O0.o
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return q.b((q.b) obj, (q.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator f5364i = new Comparator() { // from class: O0.p
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((q.b) obj).f5374c, ((q.b) obj2).f5374c);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5365a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5371g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f5367c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f5366b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5368d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5374c;

        private b() {
        }
    }

    public q(int i10) {
        this.f5365a = i10;
    }

    public static /* synthetic */ int b(b bVar, b bVar2) {
        return bVar.f5372a - bVar2.f5372a;
    }

    private void d() {
        if (this.f5368d != 1) {
            Collections.sort(this.f5366b, f5363h);
            this.f5368d = 1;
        }
    }

    private void e() {
        if (this.f5368d != 0) {
            Collections.sort(this.f5366b, f5364i);
            this.f5368d = 0;
        }
    }

    public void c(int i10, float f10) {
        b bVar;
        d();
        int i11 = this.f5371g;
        if (i11 > 0) {
            b[] bVarArr = this.f5367c;
            int i12 = i11 - 1;
            this.f5371g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f5369e;
        this.f5369e = i13 + 1;
        bVar.f5372a = i13;
        bVar.f5373b = i10;
        bVar.f5374c = f10;
        this.f5366b.add(bVar);
        this.f5370f += i10;
        while (true) {
            int i14 = this.f5370f;
            int i15 = this.f5365a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = (b) this.f5366b.get(0);
            int i17 = bVar2.f5373b;
            if (i17 <= i16) {
                this.f5370f -= i17;
                this.f5366b.remove(0);
                int i18 = this.f5371g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f5367c;
                    this.f5371g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f5373b = i17 - i16;
                this.f5370f -= i16;
            }
        }
    }

    public float f(float f10) {
        e();
        float f11 = f10 * this.f5370f;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f5366b.size(); i11++) {
            b bVar = (b) this.f5366b.get(i11);
            i10 += bVar.f5373b;
            if (i10 >= f11) {
                return bVar.f5374c;
            }
        }
        if (this.f5366b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.f5366b;
        return ((b) arrayList.get(arrayList.size() - 1)).f5374c;
    }

    public void g() {
        this.f5366b.clear();
        this.f5368d = -1;
        this.f5369e = 0;
        this.f5370f = 0;
    }
}
