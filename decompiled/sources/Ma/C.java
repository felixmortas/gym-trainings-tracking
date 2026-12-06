package Ma;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k.b f4870a = k.n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k.b f4871b = k.n();

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements Consumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map f4872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Function f4873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Function f4874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private k f4875d;

        private b() {
        }

        void a(Map map, Function function, Function function2, k kVar) {
            this.f4872a = map;
            this.f4873b = function;
            this.f4874c = function2;
            this.f4875d = kVar;
        }

        @Override // java.util.function.Consumer
        public void accept(Object obj) {
            p228qb.c cVar = (p228qb.c) this.f4873b.apply(obj);
            Map mapF = (Map) this.f4872a.get(cVar);
            if (mapF == null) {
                mapF = this.f4875d.f();
                this.f4872a.put(cVar, mapF);
            }
            Ya.f fVar = (Ya.f) this.f4874c.apply(obj);
            List listH = (List) mapF.get(fVar);
            if (listH == null) {
                listH = this.f4875d.h();
                mapF.put(fVar, listH);
            }
            listH.add(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements BiConsumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private x f4878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private k f4879d;

        private c() {
        }

        @Override // java.util.function.BiConsumer
        public void accept(Object obj, Object obj2) {
            int iC = this.f4879d.c();
            int iB = this.f4878c.b(obj, obj2, this.f4879d);
            this.f4879d.s(iC, iB);
            this.f4876a += this.f4877b + AbstractC0816d.l(iB) + iB;
        }

        void b(q qVar, x xVar, k kVar) {
            this.f4876a = 0;
            this.f4877b = qVar.e();
            this.f4878c = xVar;
            this.f4879d = kVar;
        }
    }

    public static /* synthetic */ c a() {
        return new c();
    }

    public static /* synthetic */ c b() {
        return new c();
    }

    public static /* synthetic */ b c() {
        return new b();
    }

    private static int d(byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 1; i12 <= (bArr.length / 2040) + 1; i12++) {
            int iMin = Math.min(i12 * 2040, bArr.length & (-8));
            long jB = 0;
            while (i10 < iMin) {
                jB += (E.b(bArr, i10) & (-9187201950435737472L)) >>> 7;
                i10 += 8;
            }
            if (jB != 0) {
                for (int i13 = 0; i13 < 8; i13++) {
                    i11 += (int) (255 & jB);
                    jB >>>= 8;
                }
            }
        }
        while (i10 < bArr.length) {
            i11 += bArr[i10] >>> 31;
            i10++;
        }
        return i11;
    }

    private static void e(AbstractC0816d abstractC0816d, String str) {
        char cCharAt;
        int length = str.length();
        int i10 = 0;
        while (i10 < length && (cCharAt = str.charAt(i10)) < 128) {
            abstractC0816d.p((byte) cCharAt);
            i10++;
        }
        if (i10 == length) {
            return;
        }
        while (i10 < length) {
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 < 128) {
                abstractC0816d.p((byte) cCharAt2);
            } else if (cCharAt2 < 2048) {
                abstractC0816d.p((byte) ((cCharAt2 >>> 6) | 960));
                abstractC0816d.p((byte) ((cCharAt2 & '?') | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH));
            } else if (Character.isSurrogate(cCharAt2)) {
                int iCodePointAt = Character.codePointAt(str, i10);
                if (iCodePointAt != cCharAt2) {
                    abstractC0816d.p((byte) ((iCodePointAt >>> 18) | 240));
                    abstractC0816d.p((byte) (((iCodePointAt >>> 12) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH));
                    abstractC0816d.p((byte) (((iCodePointAt >>> 6) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH));
                    abstractC0816d.p((byte) ((iCodePointAt & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH));
                    i10++;
                } else {
                    abstractC0816d.p((byte) 63);
                }
            } else {
                abstractC0816d.p((byte) ((cCharAt2 >>> '\f') | 480));
                abstractC0816d.p((byte) (((cCharAt2 >>> 6) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH));
                abstractC0816d.p((byte) ((cCharAt2 & '?') | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH));
            }
            i10++;
        }
    }

    private static int f(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length && str.charAt(i10) < 128) {
            i10++;
        }
        int iG = length;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 2048) {
                iG += g(str, i10);
                break;
            }
            iG += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (iG >= length) {
            return iG;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iG) + 4294967296L));
    }

    private static int g(String str, int i10) {
        int length = str.length();
        int i11 = 0;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 2048) {
                i11 += (127 - cCharAt) >>> 31;
            } else {
                int i12 = i11 + 2;
                if (!Character.isSurrogate(cCharAt)) {
                    i11 = i12;
                } else if (Character.codePointAt(str, i10) != cCharAt) {
                    i10++;
                    i11 = i12;
                }
            }
            i10++;
        }
        return i11;
    }

    private static int h(String str, k kVar) {
        return i(str, kVar.p());
    }

    static int i(String str, boolean z10) {
        if (!z10 || !E.d() || !E.e(str)) {
            return f(str);
        }
        return str.length() + d(E.a(str));
    }

    public static Map j(Collection collection, Function function, Function function2, k kVar) {
        Map mapF = kVar.f();
        b bVar = (b) kVar.g(f4870a, new Supplier() { // from class: Ma.B
            @Override // java.util.function.Supplier
            public final Object get() {
                return C.c();
            }
        });
        bVar.a(mapF, function, function2, kVar);
        collection.forEach(bVar);
        return mapF;
    }

    private static int k(q qVar, int i10) {
        if (i10 == 0) {
            return 0;
        }
        return qVar.e() + AbstractC0816d.j(i10);
    }

    public static int l(q qVar, Object obj, y yVar, k kVar) {
        int iC = kVar.c();
        int iB = yVar.b(obj, kVar);
        int iE = qVar.e() + AbstractC0816d.l(iB) + iB;
        kVar.s(iC, iB);
        return iE;
    }

    public static int m(q qVar, Object obj, Object obj2, x xVar, k kVar) {
        int iC = kVar.c();
        int iB = xVar.b(obj, obj2, kVar);
        int iE = qVar.e() + AbstractC0816d.l(iB) + iB;
        kVar.s(iC, iB);
        return iE;
    }

    public static int n(q qVar, X9.g gVar, x xVar, k kVar) {
        if (gVar.isEmpty()) {
            return 0;
        }
        c cVar = (c) kVar.g(f4871b, new Supplier() { // from class: Ma.A
            @Override // java.util.function.Supplier
            public final Object get() {
                return C.b();
            }
        });
        cVar.b(qVar, xVar, kVar);
        gVar.forEach(cVar);
        return cVar.f4876a;
    }

    public static int o(q qVar, List list, y yVar, k kVar) {
        if (list.isEmpty()) {
            return 0;
        }
        int iE = qVar.e();
        int iL = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            Object obj = list.get(i10);
            int iC = kVar.c();
            int iB = yVar.b(obj, kVar);
            kVar.s(iC, iB);
            iL += AbstractC0816d.l(iB) + iE + iB;
        }
        return iL;
    }

    public static int p(q qVar, Map map, x xVar, k kVar, k.b bVar) {
        if (map.isEmpty()) {
            return 0;
        }
        c cVar = (c) kVar.g(bVar, new Supplier() { // from class: Ma.z
            @Override // java.util.function.Supplier
            public final Object get() {
                return C.a();
            }
        });
        cVar.b(qVar, xVar, kVar);
        map.forEach(cVar);
        return cVar.f4876a;
    }

    public static int q(q qVar, String str, k kVar) {
        if (str == null || str.isEmpty()) {
            return k(qVar, 0);
        }
        if (kVar.o()) {
            int iH = h(str, kVar);
            kVar.d(iH);
            return k(qVar, iH);
        }
        byte[] bArrQ = n.q(str);
        kVar.b(bArrQ);
        return k(qVar, bArrQ.length);
    }

    static void r(AbstractC0816d abstractC0816d, String str, int i10, k kVar) {
        s(abstractC0816d, str, i10, kVar.p());
    }

    static void s(AbstractC0816d abstractC0816d, String str, int i10, boolean z10) {
        if (!z10 || !E.d() || str.length() != i10 || !E.e(str)) {
            e(abstractC0816d, str);
        } else {
            byte[] bArrA = E.a(str);
            abstractC0816d.q(bArrA, 0, bArrA.length);
        }
    }
}
