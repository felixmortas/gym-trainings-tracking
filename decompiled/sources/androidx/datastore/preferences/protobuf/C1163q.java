package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1163q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C1163q f13401d = new C1163q(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f13402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13404c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f13406b;

        static {
            int[] iArr = new int[l0.b.values().length];
            f13406b = iArr;
            try {
                iArr[l0.b.f13358c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13406b[l0.b.f13359d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13406b[l0.b.f13360e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13406b[l0.b.f13361f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13406b[l0.b.f13362g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13406b[l0.b.f13363h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13406b[l0.b.f13364i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13406b[l0.b.f13365j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13406b[l0.b.f13367l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13406b[l0.b.f13368m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13406b[l0.b.f13366k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13406b[l0.b.f13369n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13406b[l0.b.f13370o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13406b[l0.b.f13372q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13406b[l0.b.f13373r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13406b[l0.b.f13374s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13406b[l0.b.f13375t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f13406b[l0.b.f13371p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[l0.c.values().length];
            f13405a = iArr2;
            try {
                iArr2[l0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f13405a[l0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f13405a[l0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f13405a[l0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f13405a[l0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f13405a[l0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f13405a[l0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f13405a[l0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f13405a[l0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$b */
    public interface b extends Comparable {
        int d();

        boolean j();

        l0.b o();

        boolean v();
    }

    private C1163q() {
        this.f13402a = b0.q(16);
    }

    static int b(l0.b bVar, int i10, Object obj) {
        int iO = AbstractC1155i.O(i10);
        if (bVar == l0.b.f13367l) {
            iO *= 2;
        }
        return iO + c(bVar, obj);
    }

    static int c(l0.b bVar, Object obj) {
        switch (a.f13406b[bVar.ordinal()]) {
            case 1:
                return AbstractC1155i.i(((Double) obj).doubleValue());
            case 2:
                return AbstractC1155i.q(((Float) obj).floatValue());
            case 3:
                return AbstractC1155i.x(((Long) obj).longValue());
            case 4:
                return AbstractC1155i.S(((Long) obj).longValue());
            case 5:
                return AbstractC1155i.v(((Integer) obj).intValue());
            case 6:
                return AbstractC1155i.o(((Long) obj).longValue());
            case 7:
                return AbstractC1155i.m(((Integer) obj).intValue());
            case 8:
                return AbstractC1155i.d(((Boolean) obj).booleanValue());
            case Spacing.BLOCK /* 9 */:
                return AbstractC1155i.s((J) obj);
            case Spacing.BLOCK_END /* 10 */:
                return AbstractC1155i.A((J) obj);
            case Spacing.BLOCK_START /* 11 */:
                return obj instanceof AbstractC1152f ? AbstractC1155i.g((AbstractC1152f) obj) : AbstractC1155i.N((String) obj);
            case 12:
                return obj instanceof AbstractC1152f ? AbstractC1155i.g((AbstractC1152f) obj) : AbstractC1155i.e((byte[]) obj);
            case 13:
                return AbstractC1155i.Q(((Integer) obj).intValue());
            case 14:
                return AbstractC1155i.F(((Integer) obj).intValue());
            case SentryLockReason.ANY /* 15 */:
                return AbstractC1155i.H(((Long) obj).longValue());
            case 16:
                return AbstractC1155i.J(((Integer) obj).intValue());
            case 17:
                return AbstractC1155i.L(((Long) obj).longValue());
            case 18:
                return AbstractC1155i.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b bVar, Object obj) {
        l0.b bVarO = bVar.o();
        int iD = bVar.d();
        if (!bVar.j()) {
            return b(bVarO, iD, obj);
        }
        List list = (List) obj;
        int iB = 0;
        if (!bVar.v()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iB += b(bVarO, iD, it.next());
            }
            return iB;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iB += c(bVarO, it2.next());
        }
        return AbstractC1155i.O(iD) + iB + AbstractC1155i.Q(iB);
    }

    private int g(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    static int i(l0.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.b();
    }

    private static boolean l(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        throw null;
    }

    private static boolean m(l0.b bVar, Object obj) {
        AbstractC1166u.a(obj);
        switch (a.f13405a[bVar.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof AbstractC1152f) || (obj instanceof byte[]);
            case 8:
                return obj instanceof Integer;
            case Spacing.BLOCK /* 9 */:
                return obj instanceof J;
            default:
                return false;
        }
    }

    private void q(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public static C1163q r() {
        return new C1163q();
    }

    private void t(b bVar, Object obj) {
        if (!m(bVar.o(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.d()), bVar.o().a(), obj.getClass().getName()));
        }
    }

    static void u(AbstractC1155i abstractC1155i, l0.b bVar, int i10, Object obj) {
        if (bVar == l0.b.f13367l) {
            abstractC1155i.q0(i10, (J) obj);
        } else {
            abstractC1155i.M0(i10, i(bVar, false));
            v(abstractC1155i, bVar, obj);
        }
    }

    static void v(AbstractC1155i abstractC1155i, l0.b bVar, Object obj) {
        switch (a.f13406b[bVar.ordinal()]) {
            case 1:
                abstractC1155i.h0(((Double) obj).doubleValue());
                break;
            case 2:
                abstractC1155i.p0(((Float) obj).floatValue());
                break;
            case 3:
                abstractC1155i.x0(((Long) obj).longValue());
                break;
            case 4:
                abstractC1155i.Q0(((Long) obj).longValue());
                break;
            case 5:
                abstractC1155i.v0(((Integer) obj).intValue());
                break;
            case 6:
                abstractC1155i.n0(((Long) obj).longValue());
                break;
            case 7:
                abstractC1155i.l0(((Integer) obj).intValue());
                break;
            case 8:
                abstractC1155i.b0(((Boolean) obj).booleanValue());
                break;
            case Spacing.BLOCK /* 9 */:
                abstractC1155i.s0((J) obj);
                break;
            case Spacing.BLOCK_END /* 10 */:
                abstractC1155i.z0((J) obj);
                break;
            case Spacing.BLOCK_START /* 11 */:
                if (!(obj instanceof AbstractC1152f)) {
                    abstractC1155i.L0((String) obj);
                } else {
                    abstractC1155i.f0((AbstractC1152f) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC1152f)) {
                    abstractC1155i.c0((byte[]) obj);
                } else {
                    abstractC1155i.f0((AbstractC1152f) obj);
                }
                break;
            case 13:
                abstractC1155i.O0(((Integer) obj).intValue());
                break;
            case 14:
                abstractC1155i.D0(((Integer) obj).intValue());
                break;
            case SentryLockReason.ANY /* 15 */:
                abstractC1155i.F0(((Long) obj).longValue());
                break;
            case 16:
                abstractC1155i.H0(((Integer) obj).intValue());
                break;
            case 17:
                abstractC1155i.J0(((Long) obj).longValue());
                break;
            case 18:
                abstractC1155i.j0(((Integer) obj).intValue());
                break;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1163q clone() {
        C1163q c1163qR = r();
        for (int i10 = 0; i10 < this.f13402a.k(); i10++) {
            Map.Entry entryJ = this.f13402a.j(i10);
            android.support.v4.media.session.b.a(entryJ.getKey());
            c1163qR.s(null, entryJ.getValue());
        }
        for (Map.Entry entry : this.f13402a.m()) {
            android.support.v4.media.session.b.a(entry.getKey());
            c1163qR.s(null, entry.getValue());
        }
        c1163qR.f13404c = this.f13404c;
        return c1163qR;
    }

    Iterator e() {
        return this.f13404c ? new C1169x(this.f13402a.h().iterator()) : this.f13402a.h().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1163q) {
            return this.f13402a.equals(((C1163q) obj).f13402a);
        }
        return false;
    }

    public int f() {
        int iG = 0;
        for (int i10 = 0; i10 < this.f13402a.k(); i10++) {
            iG += g(this.f13402a.j(i10));
        }
        Iterator it = this.f13402a.m().iterator();
        while (it.hasNext()) {
            iG += g((Map.Entry) it.next());
        }
        return iG;
    }

    public int h() {
        int iD = 0;
        for (int i10 = 0; i10 < this.f13402a.k(); i10++) {
            Map.Entry entryJ = this.f13402a.j(i10);
            android.support.v4.media.session.b.a(entryJ.getKey());
            iD += d(null, entryJ.getValue());
        }
        for (Map.Entry entry : this.f13402a.m()) {
            android.support.v4.media.session.b.a(entry.getKey());
            iD += d(null, entry.getValue());
        }
        return iD;
    }

    public int hashCode() {
        return this.f13402a.hashCode();
    }

    boolean j() {
        return this.f13402a.isEmpty();
    }

    public boolean k() {
        for (int i10 = 0; i10 < this.f13402a.k(); i10++) {
            if (!l(this.f13402a.j(i10))) {
                return false;
            }
        }
        Iterator it = this.f13402a.m().iterator();
        while (it.hasNext()) {
            if (!l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator n() {
        return this.f13404c ? new C1169x(this.f13402a.entrySet().iterator()) : this.f13402a.entrySet().iterator();
    }

    public void o() {
        if (this.f13403b) {
            return;
        }
        for (int i10 = 0; i10 < this.f13402a.k(); i10++) {
            Map.Entry entryJ = this.f13402a.j(i10);
            if (entryJ.getValue() instanceof AbstractC1165t) {
                ((AbstractC1165t) entryJ.getValue()).C();
            }
        }
        this.f13402a.p();
        this.f13403b = true;
    }

    public void p(C1163q c1163q) {
        for (int i10 = 0; i10 < c1163q.f13402a.k(); i10++) {
            q(c1163q.f13402a.j(i10));
        }
        Iterator it = c1163q.f13402a.m().iterator();
        while (it.hasNext()) {
            q((Map.Entry) it.next());
        }
    }

    public void s(b bVar, Object obj) {
        if (!bVar.j()) {
            t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                t(bVar, it.next());
            }
            obj = arrayList;
        }
        this.f13402a.put(bVar, obj);
    }

    private C1163q(boolean z10) {
        this(b0.q(0));
        o();
    }

    private C1163q(b0 b0Var) {
        this.f13402a = b0Var;
        o();
    }
}
