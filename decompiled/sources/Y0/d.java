package Y0;

import S0.C0881m;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f9652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f9653d;

    public d() {
        super(new C0881m());
        this.f9651b = -9223372036854775807L;
        this.f9652c = new long[0];
        this.f9653d = new long[0];
    }

    private static Boolean g(B b10) {
        return Boolean.valueOf(b10.H() == 1);
    }

    private static Object h(B b10, int i10) {
        if (i10 == 0) {
            return j(b10);
        }
        if (i10 == 1) {
            return g(b10);
        }
        if (i10 == 2) {
            return n(b10);
        }
        if (i10 == 3) {
            return l(b10);
        }
        if (i10 == 8) {
            return k(b10);
        }
        if (i10 == 10) {
            return m(b10);
        }
        if (i10 != 11) {
            return null;
        }
        return i(b10);
    }

    private static Date i(B b10) {
        Date date = new Date((long) j(b10).doubleValue());
        b10.V(2);
        return date;
    }

    private static Double j(B b10) {
        return Double.valueOf(Double.longBitsToDouble(b10.A()));
    }

    private static HashMap k(B b10) {
        int iL = b10.L();
        HashMap map = new HashMap(iL);
        for (int i10 = 0; i10 < iL; i10++) {
            String strN = n(b10);
            Object objH = h(b10, o(b10));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap l(B b10) {
        HashMap map = new HashMap();
        while (true) {
            String strN = n(b10);
            int iO = o(b10);
            if (iO == 9) {
                return map;
            }
            Object objH = h(b10, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList m(B b10) {
        int iL = b10.L();
        ArrayList arrayList = new ArrayList(iL);
        for (int i10 = 0; i10 < iL; i10++) {
            Object objH = h(b10, o(b10));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(B b10) {
        int iN = b10.N();
        int iF = b10.f();
        b10.V(iN);
        return new String(b10.e(), iF, iN);
    }

    private static int o(B b10) {
        return b10.H();
    }

    @Override // Y0.e
    protected boolean b(B b10) {
        return true;
    }

    @Override // Y0.e
    protected boolean c(B b10, long j10) {
        if (o(b10) != 2 || !"onMetaData".equals(n(b10)) || b10.a() == 0 || o(b10) != 8) {
            return false;
        }
        HashMap mapK = k(b10);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f9651b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapK.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f9652c = new long[size];
                this.f9653d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f9652c = new long[0];
                        this.f9653d = new long[0];
                        break;
                    }
                    this.f9652c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f9653d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f9651b;
    }

    public long[] e() {
        return this.f9653d;
    }

    public long[] f() {
        return this.f9652c;
    }
}
