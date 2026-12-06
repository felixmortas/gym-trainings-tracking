package Cc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2386c;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class K extends AbstractC2386c implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f1375d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0717h[] f1376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f1377c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(long j10, C0714e c0714e, int i10, List list, int i11, int i12, List list2) {
            int i13;
            int i14;
            int i15;
            long j11;
            int i16 = i10;
            if (i11 >= i12) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i17 = i11; i17 < i12; i17++) {
                if (((C0717h) list.get(i17)).H() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C0717h c0717h = (C0717h) list.get(i11);
            C0717h c0717h2 = (C0717h) list.get(i12 - 1);
            if (i16 == c0717h.H()) {
                int iIntValue = ((Number) list2.get(i11)).intValue();
                int i18 = i11 + 1;
                C0717h c0717h3 = (C0717h) list.get(i18);
                i13 = i18;
                i14 = iIntValue;
                c0717h = c0717h3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (c0717h.i(i16) == c0717h2.i(i16)) {
                int iMin = Math.min(c0717h.H(), c0717h2.H());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && c0717h.i(i20) == c0717h2.i(i20); i20++) {
                    i19++;
                }
                long jC = j10 + c(c0714e) + ((long) 2) + ((long) i19) + 1;
                c0714e.z(-i19);
                c0714e.z(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    c0714e.z(c0717h.i(i16) & 255);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 != ((C0717h) list.get(i13)).H()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c0714e.z(((Number) list2.get(i13)).intValue());
                    return;
                } else {
                    C0714e c0714e2 = new C0714e();
                    c0714e.z(((int) (c(c0714e2) + jC)) * (-1));
                    a(jC, c0714e2, i21, list, i13, i12, list2);
                    c0714e.z0(c0714e2);
                    return;
                }
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (((C0717h) list.get(i23 - 1)).i(i16) != ((C0717h) list.get(i23)).i(i16)) {
                    i22++;
                }
            }
            long jC2 = j10 + c(c0714e) + ((long) 2) + ((long) (i22 * 2));
            c0714e.z(i22);
            c0714e.z(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                byte bI = ((C0717h) list.get(i24)).i(i16);
                if (i24 == i13 || bI != ((C0717h) list.get(i24 - 1)).i(i16)) {
                    c0714e.z(bI & 255);
                }
            }
            C0714e c0714e3 = new C0714e();
            while (i13 < i12) {
                byte bI2 = ((C0717h) list.get(i13)).i(i16);
                int i25 = i13 + 1;
                int i26 = i25;
                while (true) {
                    if (i26 >= i12) {
                        i15 = i12;
                        break;
                    } else {
                        if (bI2 != ((C0717h) list.get(i26)).i(i16)) {
                            i15 = i26;
                            break;
                        }
                        i26++;
                    }
                }
                if (i25 == i15 && i16 + 1 == ((C0717h) list.get(i13)).H()) {
                    c0714e.z(((Number) list2.get(i13)).intValue());
                    j11 = jC2;
                } else {
                    c0714e.z(((int) (c(c0714e3) + jC2)) * (-1));
                    j11 = jC2;
                    a(j11, c0714e3, i16 + 1, list, i13, i15, list2);
                }
                jC2 = j11;
                i13 = i15;
            }
            c0714e.z0(c0714e3);
        }

        static /* synthetic */ void b(a aVar, long j10, C0714e c0714e, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            aVar.a(j10, c0714e, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        private final long c(C0714e c0714e) {
            return c0714e.W0() / ((long) 4);
        }

        public final K d(C0717h... byteStrings) {
            kotlin.jvm.internal.q.g(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (byteStrings.length == 0) {
                return new K(new C0717h[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listG0 = AbstractC2392i.g0(byteStrings);
            AbstractC2399p.w(listG0);
            int size = listG0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(-1);
            }
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                arrayList.set(AbstractC2399p.j(listG0, byteStrings[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((C0717h) listG0.get(0)).H() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < listG0.size()) {
                C0717h c0717h = (C0717h) listG0.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listG0.size()) {
                    C0717h c0717h2 = (C0717h) listG0.get(i15);
                    if (!c0717h2.I(c0717h)) {
                        break;
                    }
                    if (c0717h2.H() == c0717h.H()) {
                        throw new IllegalArgumentException(("duplicate option: " + c0717h2).toString());
                    }
                    if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                        listG0.remove(i15);
                        arrayList.remove(i15);
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            C0714e c0714e = new C0714e();
            b(this, 0L, c0714e, 0, listG0, 0, 0, arrayList, 53, null);
            int iC = (int) c(c0714e);
            int[] iArr = new int[iC];
            for (int i16 = 0; i16 < iC; i16++) {
                iArr[i16] = c0714e.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            kotlin.jvm.internal.q.f(objArrCopyOf, "copyOf(...)");
            return new K((C0717h[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ K(C0717h[] c0717hArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0717hArr, iArr);
    }

    public static final K l(C0717h... c0717hArr) {
        return f1375d.d(c0717hArr);
    }

    @Override // p306wb.AbstractC2384a
    public int b() {
        return this.f1376b.length;
    }

    public /* bridge */ boolean c(C0717h c0717h) {
        return super.contains(c0717h);
    }

    @Override // p306wb.AbstractC2384a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C0717h) {
            return c((C0717h) obj);
        }
        return false;
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0717h get(int i10) {
        return this.f1376b[i10];
    }

    public final C0717h[] f() {
        return this.f1376b;
    }

    public final int[] g() {
        return this.f1377c;
    }

    public /* bridge */ int h(C0717h c0717h) {
        return super.indexOf(c0717h);
    }

    public /* bridge */ int i(C0717h c0717h) {
        return super.lastIndexOf(c0717h);
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C0717h) {
            return h((C0717h) obj);
        }
        return -1;
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C0717h) {
            return i((C0717h) obj);
        }
        return -1;
    }

    private K(C0717h[] c0717hArr, int[] iArr) {
        this.f1376b = c0717hArr;
        this.f1377c = iArr;
    }
}
