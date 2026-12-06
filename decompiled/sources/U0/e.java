package U0;

import S0.InterfaceC0885q;
import S0.J;
import S0.K;
import S0.O;
import java.util.Arrays;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f7813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f7816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f7823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f7824l;

    public e(int i10, int i11, long j10, int i12, O o10) {
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        AbstractC2240a.a(z10);
        this.f7816d = j10;
        this.f7817e = i12;
        this.f7813a = o10;
        this.f7814b = d(i10, i11 == 2 ? 1667497984 : 1651965952);
        this.f7815c = i11 == 2 ? d(i10, 1650720768) : -1;
        this.f7823k = new long[512];
        this.f7824l = new int[512];
    }

    private static int d(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    private long e(int i10) {
        return (this.f7816d * ((long) i10)) / ((long) this.f7817e);
    }

    private K h(int i10) {
        return new K(((long) this.f7824l[i10]) * g(), this.f7823k[i10]);
    }

    public void a() {
        this.f7820h++;
    }

    public void b(long j10) {
        if (this.f7822j == this.f7824l.length) {
            long[] jArr = this.f7823k;
            this.f7823k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f7824l;
            this.f7824l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f7823k;
        int i10 = this.f7822j;
        jArr2[i10] = j10;
        this.f7824l[i10] = this.f7821i;
        this.f7822j = i10 + 1;
    }

    public void c() {
        this.f7823k = Arrays.copyOf(this.f7823k, this.f7822j);
        this.f7824l = Arrays.copyOf(this.f7824l, this.f7822j);
    }

    public long f() {
        return e(this.f7820h);
    }

    public long g() {
        return e(1);
    }

    public J.a i(long j10) {
        int iG = (int) (j10 / g());
        int iG2 = N.g(this.f7824l, iG, true, true);
        if (this.f7824l[iG2] == iG) {
            return new J.a(h(iG2));
        }
        K kH = h(iG2);
        int i10 = iG2 + 1;
        return i10 < this.f7823k.length ? new J.a(kH, h(i10)) : new J.a(kH);
    }

    public boolean j(int i10) {
        return this.f7814b == i10 || this.f7815c == i10;
    }

    public void k() {
        this.f7821i++;
    }

    public boolean l() {
        return Arrays.binarySearch(this.f7824l, this.f7820h) >= 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean m(InterfaceC0885q interfaceC0885q) {
        int i10 = this.f7819g;
        int iF = i10 - this.f7813a.f(interfaceC0885q, i10, false);
        this.f7819g = iF;
        boolean z10 = iF == 0;
        if (z10) {
            if (this.f7818f > 0) {
                this.f7813a.a(f(), l() ? 1 : 0, this.f7818f, 0, null);
            }
            a();
        }
        return z10;
    }

    public void n(int i10) {
        this.f7818f = i10;
        this.f7819g = i10;
    }

    public void o(long j10) {
        if (this.f7822j == 0) {
            this.f7820h = 0;
        } else {
            this.f7820h = this.f7824l[N.h(this.f7823k, j10, true, true)];
        }
    }
}
