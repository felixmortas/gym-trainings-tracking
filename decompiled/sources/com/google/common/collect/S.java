package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class S extends AbstractC1770z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final AbstractC1770z f23096h = new S(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Object f23097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient Object[] f23098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f23099g;

    static class a extends B {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient AbstractC1770z f23100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient Object[] f23101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient int f23102e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final transient int f23103f;

        /* JADX INFO: renamed from: com.google.common.collect.S$a$a, reason: collision with other inner class name */
        class C0377a extends AbstractC1768x {
            C0377a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i10) {
                K6.m.h(i10, a.this.f23103f);
                int i11 = i10 * 2;
                Object obj = a.this.f23101d[a.this.f23102e + i11];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f23101d[i11 + (a.this.f23102e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // com.google.common.collect.AbstractC1766v
            public boolean h() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f23103f;
            }

            @Override // com.google.common.collect.AbstractC1768x, com.google.common.collect.AbstractC1766v
            Object writeReplace() {
                return super.writeReplace();
            }
        }

        a(AbstractC1770z abstractC1770z, Object[] objArr, int i10, int i11) {
            this.f23100c = abstractC1770z;
            this.f23101d = objArr;
            this.f23102e = i10;
            this.f23103f = i11;
        }

        @Override // com.google.common.collect.AbstractC1766v
        int c(Object[] objArr, int i10) {
            return b().c(objArr, i10);
        }

        @Override // com.google.common.collect.AbstractC1766v, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f23100c.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.AbstractC1766v
        boolean h() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: i */
        public c0 iterator() {
            return b().iterator();
        }

        @Override // com.google.common.collect.B
        AbstractC1768x s() {
            return new C0377a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f23103f;
        }

        @Override // com.google.common.collect.B, com.google.common.collect.AbstractC1766v
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    static final class b extends B {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient AbstractC1770z f23105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient AbstractC1768x f23106d;

        b(AbstractC1770z abstractC1770z, AbstractC1768x abstractC1768x) {
            this.f23105c = abstractC1770z;
            this.f23106d = abstractC1768x;
        }

        @Override // com.google.common.collect.B, com.google.common.collect.AbstractC1766v
        public AbstractC1768x b() {
            return this.f23106d;
        }

        @Override // com.google.common.collect.AbstractC1766v
        int c(Object[] objArr, int i10) {
            return b().c(objArr, i10);
        }

        @Override // com.google.common.collect.AbstractC1766v, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f23105c.get(obj) != null;
        }

        @Override // com.google.common.collect.AbstractC1766v
        boolean h() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: i */
        public c0 iterator() {
            return b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f23105c.size();
        }

        @Override // com.google.common.collect.B, com.google.common.collect.AbstractC1766v
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    static final class c extends AbstractC1768x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient Object[] f23107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient int f23108d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient int f23109e;

        c(Object[] objArr, int i10, int i11) {
            this.f23107c = objArr;
            this.f23108d = i10;
            this.f23109e = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            K6.m.h(i10, this.f23109e);
            Object obj = this.f23107c[(i10 * 2) + this.f23108d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.AbstractC1766v
        boolean h() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f23109e;
        }

        @Override // com.google.common.collect.AbstractC1768x, com.google.common.collect.AbstractC1766v
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private S(Object obj, Object[] objArr, int i10) {
        this.f23097e = obj;
        this.f23098f = objArr;
        this.f23099g = i10;
    }

    static S l(int i10, Object[] objArr, AbstractC1770z.a aVar) {
        if (i10 == 0) {
            return (S) f23096h;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            AbstractC1756k.a(obj, obj2);
            return new S(null, objArr, 1);
        }
        K6.m.m(i10, objArr.length >> 1);
        Object objM = m(objArr, i10, B.n(i10), 0);
        if (objM instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM;
            AbstractC1770z.a.C0380a c0380a = (AbstractC1770z.a.C0380a) objArr2[2];
            if (aVar == null) {
                throw c0380a.a();
            }
            aVar.f23231e = c0380a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM = obj3;
            i10 = iIntValue;
        }
        return new S(objM, objArr, i10);
    }

    private static Object m(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        AbstractC1770z.a.C0380a c0380a = null;
        int i14 = 1;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            AbstractC1756k.a(obj, obj2);
            return null;
        }
        int i15 = i11 - 1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = (i17 * 2) + i12;
                int i19 = (i16 * 2) + i12;
                Object obj3 = objArr[i18];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj4);
                AbstractC1756k.a(obj3, obj4);
                int iB = AbstractC1765u.b(obj3.hashCode());
                while (true) {
                    int i20 = iB & i15;
                    int i21 = bArr[i20] & 255;
                    if (i21 == 255) {
                        bArr[i20] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj5 = objArr[i22];
                        Objects.requireNonNull(obj5);
                        c0380a = new AbstractC1770z.a.C0380a(obj3, obj4, obj5);
                        objArr[i22] = obj4;
                        break;
                    }
                    iB = i20 + 1;
                }
            }
            return i16 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i16), c0380a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i23 = 0;
            for (int i24 = 0; i24 < i10; i24++) {
                int i25 = (i24 * 2) + i12;
                int i26 = (i23 * 2) + i12;
                Object obj6 = objArr[i25];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i25 ^ 1];
                Objects.requireNonNull(obj7);
                AbstractC1756k.a(obj6, obj7);
                int iB2 = AbstractC1765u.b(obj6.hashCode());
                while (true) {
                    int i27 = iB2 & i15;
                    int i28 = sArr[i27] & 65535;
                    if (i28 == 65535) {
                        sArr[i27] = (short) i26;
                        if (i23 < i24) {
                            objArr[i26] = obj6;
                            objArr[i26 ^ 1] = obj7;
                        }
                        i23++;
                        break;
                    }
                    if (obj6.equals(objArr[i28])) {
                        int i29 = i28 ^ 1;
                        Object obj8 = objArr[i29];
                        Objects.requireNonNull(obj8);
                        c0380a = new AbstractC1770z.a.C0380a(obj6, obj7, obj8);
                        objArr[i29] = obj7;
                        break;
                    }
                    iB2 = i27 + 1;
                }
            }
            return i23 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i23), c0380a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i30 = 0;
        int i31 = 0;
        while (i30 < i10) {
            int i32 = (i30 * 2) + i12;
            int i33 = (i31 * 2) + i12;
            Object obj9 = objArr[i32];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i32 ^ i14];
            Objects.requireNonNull(obj10);
            AbstractC1756k.a(obj9, obj10);
            int iB3 = AbstractC1765u.b(obj9.hashCode());
            while (true) {
                int i34 = iB3 & i15;
                int i35 = iArr[i34];
                if (i35 == -1) {
                    iArr[i34] = i33;
                    if (i31 < i30) {
                        objArr[i33] = obj9;
                        objArr[i33 ^ 1] = obj10;
                    }
                    i31++;
                    i13 = i14;
                    break;
                }
                i13 = i14;
                if (obj9.equals(objArr[i35])) {
                    int i36 = i35 ^ 1;
                    Object obj11 = objArr[i36];
                    Objects.requireNonNull(obj11);
                    c0380a = new AbstractC1770z.a.C0380a(obj9, obj10, obj11);
                    objArr[i36] = obj10;
                    break;
                }
                iB3 = i34 + 1;
                i14 = i13;
            }
            i30++;
            i14 = i13;
        }
        int i37 = i14;
        if (i31 == i10) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i37] = Integer.valueOf(i31);
        objArr2[2] = c0380a;
        return objArr2;
    }

    static Object n(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iB = AbstractC1765u.b(obj2.hashCode());
            while (true) {
                int i12 = iB & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iB = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iB2 = AbstractC1765u.b(obj2.hashCode());
            while (true) {
                int i14 = iB2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iB2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iB3 = AbstractC1765u.b(obj2.hashCode());
            while (true) {
                int i16 = iB3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iB3 = i16 + 1;
            }
        }
    }

    @Override // com.google.common.collect.AbstractC1770z
    B d() {
        return new a(this, this.f23098f, 0, this.f23099g);
    }

    @Override // com.google.common.collect.AbstractC1770z
    B e() {
        return new b(this, new c(this.f23098f, 0, this.f23099g));
    }

    @Override // com.google.common.collect.AbstractC1770z
    AbstractC1766v f() {
        return new c(this.f23098f, 1, this.f23099g);
    }

    @Override // com.google.common.collect.AbstractC1770z, java.util.Map
    public Object get(Object obj) {
        Object objN = n(this.f23097e, this.f23098f, this.f23099g, 0, obj);
        if (objN == null) {
            return null;
        }
        return objN;
    }

    @Override // com.google.common.collect.AbstractC1770z
    boolean h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f23099g;
    }

    @Override // com.google.common.collect.AbstractC1770z
    Object writeReplace() {
        return super.writeReplace();
    }
}
