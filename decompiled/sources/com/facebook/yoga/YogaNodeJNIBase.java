package com.facebook.yoga;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@X4.a
public abstract class YogaNodeJNIBase extends r implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private YogaNodeJNIBase f20607a;

    @X4.a
    private float[] arr;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f20608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f20609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f20610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f20611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected long f20612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f20613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20614h;

    @X4.a
    private int mLayoutDirection;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20615a;

        static {
            int[] iArr = new int[j.values().length];
            f20615a = iArr;
            try {
                iArr[j.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20615a[j.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20615a[j.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20615a[j.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20615a[j.START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20615a[j.END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private YogaNodeJNIBase(long j10) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.f20614h = true;
        if (j10 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f20612f = j10;
    }

    private void r0(r rVar) {
        s0();
    }

    @X4.a
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i10) {
        List list = this.f20609c;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i10);
        this.f20609c.add(i10, yogaNodeJNIBase);
        yogaNodeJNIBase.f20607a = this;
        return yogaNodeJNIBase.f20612f;
    }

    private static YogaValue u0(long j10) {
        return new YogaValue(Float.intBitsToFloat((int) j10), (int) (j10 >> 32));
    }

    @Override // com.facebook.yoga.r
    public void A(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetBorderJNI(this.f20612f, jVar.c(), f10);
    }

    @Override // com.facebook.yoga.r
    public void B(Object obj) {
        this.f20613g = obj;
    }

    @Override // com.facebook.yoga.r
    public void C(h hVar) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.f20612f, hVar.c());
    }

    @Override // com.facebook.yoga.r
    public void D(i iVar) {
        YogaNative.jni_YGNodeStyleSetDisplayJNI(this.f20612f, iVar.b());
    }

    @Override // com.facebook.yoga.r
    public void E(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void F(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void G() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.f20612f);
    }

    @Override // com.facebook.yoga.r
    public void H(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void I(l lVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.f20612f, lVar.b());
    }

    @Override // com.facebook.yoga.r
    public void J(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void K(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void L(m mVar, float f10) {
        YogaNative.jni_YGNodeStyleSetGapJNI(this.f20612f, mVar.b(), f10);
    }

    @Override // com.facebook.yoga.r
    public void M(m mVar, float f10) {
        YogaNative.jni_YGNodeStyleSetGapPercentJNI(this.f20612f, mVar.b(), f10);
    }

    @Override // com.facebook.yoga.r
    public void N(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void O() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.f20612f);
    }

    @Override // com.facebook.yoga.r
    public void P(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void Q(n nVar) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.f20612f, nVar.b());
    }

    @Override // com.facebook.yoga.r
    public void R(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.f20612f, jVar.c(), f10);
    }

    @Override // com.facebook.yoga.r
    public void S(j jVar) {
        YogaNative.jni_YGNodeStyleSetMarginAutoJNI(this.f20612f, jVar.c());
    }

    @Override // com.facebook.yoga.r
    public void T(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginPercentJNI(this.f20612f, jVar.c(), f10);
    }

    @Override // com.facebook.yoga.r
    public void U(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void W(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void X(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void Z(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void a(r rVar, int i10) {
        if (rVar instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) rVar;
            if (yogaNodeJNIBase.f20607a != null) {
                throw new IllegalStateException("Child already has a parent, it must be removed first.");
            }
            if (this.f20609c == null) {
                this.f20609c = new ArrayList(4);
            }
            this.f20609c.add(i10, yogaNodeJNIBase);
            yogaNodeJNIBase.f20607a = this;
            YogaNative.jni_YGNodeInsertChildJNI(this.f20612f, yogaNodeJNIBase.f20612f, i10);
        }
    }

    @Override // com.facebook.yoga.r
    public void b(float f10, float f11) {
        r0(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i10);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.f20609c;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.r0(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i11 = 0; i11 < yogaNodeJNIBaseArr.length; i11++) {
            jArr[i11] = yogaNodeJNIBaseArr[i11].f20612f;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.f20612f, f10, f11, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.facebook.yoga.r
    public void b0(o oVar) {
        this.f20610d = oVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.f20612f, oVar != null);
    }

    @X4.a
    public final float baseline(float f10, float f11) {
        return this.f20611e.baseline(this, f10, f11);
    }

    @Override // com.facebook.yoga.r
    public void c() {
        YogaNative.jni_YGNodeMarkDirtyJNI(this.f20612f);
    }

    @Override // com.facebook.yoga.r
    public void c0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void d0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public float e() {
        return YogaNative.jni_YGNodeStyleGetFlexJNI(this.f20612f);
    }

    @Override // com.facebook.yoga.r
    public void e0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public YogaValue f() {
        return u0(YogaNative.jni_YGNodeStyleGetHeightJNI(this.f20612f));
    }

    @Override // com.facebook.yoga.r
    public h g() {
        float[] fArr = this.arr;
        return h.b(fArr != null ? (int) fArr[5] : this.mLayoutDirection);
    }

    @Override // com.facebook.yoga.r
    public void g0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public float h() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void h0(u uVar) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(this.f20612f, uVar.b());
    }

    @Override // com.facebook.yoga.r
    public void i0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.f20612f, jVar.c(), f10);
    }

    @Override // com.facebook.yoga.r
    public float j(j jVar) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return 0.0f;
        }
        float f10 = fArr[0];
        if ((((int) f10) & 2) != 2) {
            return 0.0f;
        }
        int i10 = (((int) f10) & 1) != 1 ? 4 : 0;
        int i11 = 10 - i10;
        switch (a.f20615a[jVar.ordinal()]) {
            case 1:
                return this.arr[i11];
            case 2:
                return this.arr[11 - i10];
            case 3:
                return this.arr[12 - i10];
            case 4:
                return this.arr[13 - i10];
            case 5:
                return g() == h.RTL ? this.arr[12 - i10] : this.arr[i11];
            case 6:
                return g() == h.RTL ? this.arr[i11] : this.arr[12 - i10];
            default:
                throw new IllegalArgumentException("Cannot get layout paddings of multi-edge shorthands");
        }
    }

    @Override // com.facebook.yoga.r
    public void j0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(this.f20612f, jVar.c(), f10);
    }

    @Override // com.facebook.yoga.r
    public float k() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void k0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.f20612f, jVar.c(), f10);
    }

    @Override // com.facebook.yoga.r
    public float l() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void l0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionPercentJNI(this.f20612f, jVar.c(), f10);
    }

    @Override // com.facebook.yoga.r
    public float m() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void m0(v vVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.f20612f, vVar.b());
    }

    @X4.a
    public final long measure(float f10, int i10, float f11, int i11) {
        if (r()) {
            return this.f20610d.measure(this, f10, p.b(i10), f11, p.b(i11));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.facebook.yoga.r
    public YogaValue n(j jVar) {
        return u0(YogaNative.jni_YGNodeStyleGetPaddingJNI(this.f20612f, jVar.c()));
    }

    @Override // com.facebook.yoga.r
    public void n0(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public YogaValue o() {
        return u0(YogaNative.jni_YGNodeStyleGetWidthJNI(this.f20612f));
    }

    @Override // com.facebook.yoga.r
    public void o0() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.f20612f);
    }

    @Override // com.facebook.yoga.r
    public boolean p() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return (((int) fArr[0]) & 16) == 16;
        }
        return this.f20614h;
    }

    @Override // com.facebook.yoga.r
    public void p0(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public boolean q() {
        return YogaNative.jni_YGNodeIsDirtyJNI(this.f20612f);
    }

    @Override // com.facebook.yoga.r
    public void q0(x xVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.f20612f, xVar.b());
    }

    @Override // com.facebook.yoga.r
    public boolean r() {
        return this.f20610d != null;
    }

    @Override // com.facebook.yoga.r
    public void s() {
        float[] fArr = this.arr;
        if (fArr != null) {
            fArr[0] = ((int) fArr[0]) & (-17);
        }
        this.f20614h = false;
    }

    public Object s0() {
        return this.f20613g;
    }

    @Override // com.facebook.yoga.r
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase t(int i10) {
        List list = this.f20609c;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) list.remove(i10);
        yogaNodeJNIBase.f20607a = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f20612f, yogaNodeJNIBase.f20612f);
        return yogaNodeJNIBase;
    }

    @Override // com.facebook.yoga.r
    public void u() {
        this.f20610d = null;
        this.f20611e = null;
        this.f20613g = null;
        this.arr = null;
        this.f20614h = true;
        this.mLayoutDirection = 0;
        YogaNative.jni_YGNodeResetJNI(this.f20612f);
    }

    @Override // com.facebook.yoga.r
    public void v(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.f20612f, aVar.b());
    }

    @Override // com.facebook.yoga.r
    public void w(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.f20612f, aVar.b());
    }

    @Override // com.facebook.yoga.r
    public void x(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.f20612f, aVar.b());
    }

    @Override // com.facebook.yoga.r
    public void y(float f10) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.f20612f, f10);
    }

    @Override // com.facebook.yoga.r
    public void z(b bVar) {
        this.f20611e = bVar;
        YogaNative.jni_YGNodeSetHasBaselineFuncJNI(this.f20612f, bVar != null);
    }

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    YogaNodeJNIBase(c cVar) {
        this(YogaNative.jni_YGNodeNewWithConfigJNI(((e) cVar).f20633a));
        this.f20608b = cVar;
    }
}
