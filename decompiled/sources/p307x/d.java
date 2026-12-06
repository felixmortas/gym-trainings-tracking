package p307x;

import com.facebook.react.uimanager.Spacing;
import com.revenuecat.purchases.common.Constants;
import java.util.HashSet;
import java.util.Iterator;
import p294w.c;
import p294w.i;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f37545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f37546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f37547d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    i f37550g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet f37544a = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37548e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f37549f = -1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37551a;

        static {
            int[] iArr = new int[b.values().length];
            f37551a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37551a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37551a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37551a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37551a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37551a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37551a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37551a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37551a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f37545b = eVar;
        this.f37546c = bVar;
    }

    public boolean a(d dVar, int i10) {
        return b(dVar, i10, -1, false);
    }

    public boolean b(d dVar, int i10, int i11, boolean z10) {
        if (dVar == null) {
            l();
            return true;
        }
        if (!z10 && !k(dVar)) {
            return false;
        }
        this.f37547d = dVar;
        if (dVar.f37544a == null) {
            dVar.f37544a = new HashSet();
        }
        this.f37547d.f37544a.add(this);
        if (i10 > 0) {
            this.f37548e = i10;
        } else {
            this.f37548e = 0;
        }
        this.f37549f = i11;
        return true;
    }

    public int c() {
        d dVar;
        if (this.f37545b.O() == 8) {
            return 0;
        }
        return (this.f37549f <= -1 || (dVar = this.f37547d) == null || dVar.f37545b.O() != 8) ? this.f37548e : this.f37549f;
    }

    public final d d() {
        switch (a.f37551a[this.f37546c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
                return null;
            case 2:
                return this.f37545b.f37566D;
            case 3:
                return this.f37545b.f37564B;
            case 4:
                return this.f37545b.f37567E;
            case 5:
                return this.f37545b.f37565C;
            default:
                throw new AssertionError(this.f37546c.name());
        }
    }

    public e e() {
        return this.f37545b;
    }

    public i f() {
        return this.f37550g;
    }

    public d g() {
        return this.f37547d;
    }

    public b h() {
        return this.f37546c;
    }

    public boolean i() {
        HashSet hashSet = this.f37544a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).d().j()) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.f37547d != null;
    }

    public boolean k(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarH = dVar.h();
        b bVar = this.f37546c;
        if (bVarH == bVar) {
            return bVar != b.BASELINE || (dVar.e().S() && e().S());
        }
        switch (a.f37551a[bVar.ordinal()]) {
            case 1:
                return (bVarH == b.BASELINE || bVarH == b.CENTER_X || bVarH == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = bVarH == b.LEFT || bVarH == b.RIGHT;
                if (dVar.e() instanceof h) {
                    return z10 || bVarH == b.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = bVarH == b.TOP || bVarH == b.BOTTOM;
                if (dVar.e() instanceof h) {
                    return z11 || bVarH == b.CENTER_Y;
                }
                return z11;
            case 6:
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
                return false;
            default:
                throw new AssertionError(this.f37546c.name());
        }
    }

    public void l() {
        HashSet hashSet;
        d dVar = this.f37547d;
        if (dVar != null && (hashSet = dVar.f37544a) != null) {
            hashSet.remove(this);
        }
        this.f37547d = null;
        this.f37548e = 0;
        this.f37549f = -1;
    }

    public void m(c cVar) {
        i iVar = this.f37550g;
        if (iVar == null) {
            this.f37550g = new i(i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public void n(int i10) {
        if (j()) {
            this.f37549f = i10;
        }
    }

    public String toString() {
        return this.f37545b.r() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + this.f37546c.toString();
    }
}
