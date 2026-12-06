package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.drawable.InsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.revenuecat.purchases.utils.PurchaseParamsValidator;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import p307x.l;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SparseArray f12052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f12053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected p307x.f f12054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f12059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f12061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected d f12062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap f12064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f12065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f12067p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f12068q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f12069r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f12070s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SparseArray f12071t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c f12072u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12073v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12074w;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12075a;

        static {
            int[] iArr = new int[x.e.b.values().length];
            f12075a = iArr;
            try {
                iArr[x.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12075a[x.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12075a[x.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12075a[x.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements p320y.b.InterfaceC0663b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f12144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f12149f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f12150g;

        public c(ConstraintLayout constraintLayout) {
            this.f12144a = constraintLayout;
        }

        @Override // p320y.b.InterfaceC0663b
        public final void a() {
            int childCount = this.f12144a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f12144a.getChildAt(i10);
            }
            int size = this.f12144a.f12053b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((androidx.constraintlayout.widget.c) this.f12144a.f12053b.get(i11)).j(this.f12144a);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0182 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:110:0x0196  */
        /* JADX WARN: Code duplicated, block: B:112:0x019a  */
        /* JADX WARN: Code duplicated, block: B:115:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:118:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:119:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:121:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:122:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:125:0x01d9  */
        /* JADX WARN: Code duplicated, block: B:126:0x01de  */
        /* JADX WARN: Code duplicated, block: B:129:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:132:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:133:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:136:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:139:0x01fd A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:141:0x0206 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:142:0x0208 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:145:0x0212 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:146:0x0214  */
        /* JADX WARN: Code duplicated, block: B:148:0x0218  */
        /* JADX WARN: Code duplicated, block: B:150:0x021e  */
        /* JADX WARN: Code duplicated, block: B:153:0x0235  */
        /* JADX WARN: Code duplicated, block: B:154:0x0238  */
        /* JADX WARN: Code duplicated, block: B:157:0x023e  */
        /* JADX WARN: Code duplicated, block: B:161:0x0246  */
        /* JADX WARN: Code duplicated, block: B:164:0x024e  */
        /* JADX WARN: Code duplicated, block: B:166:0x0252  */
        /* JADX WARN: Code duplicated, block: B:41:0x00bd A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x00bf A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:52:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:61:0x00f5 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:65:0x0106  */
        /* JADX WARN: Code duplicated, block: B:66:0x0117  */
        /* JADX WARN: Code duplicated, block: B:67:0x0123  */
        /* JADX WARN: Code duplicated, block: B:70:0x0133  */
        /* JADX WARN: Code duplicated, block: B:71:0x0135  */
        /* JADX WARN: Code duplicated, block: B:73:0x0139  */
        /* JADX WARN: Code duplicated, block: B:74:0x013b  */
        /* JADX WARN: Code duplicated, block: B:77:0x0143  */
        /* JADX WARN: Code duplicated, block: B:81:0x014b  */
        /* JADX WARN: Code duplicated, block: B:83:0x014e  */
        /* JADX WARN: Code duplicated, block: B:87:0x0156  */
        /* JADX WARN: Code duplicated, block: B:90:0x015a  */
        /* JADX WARN: Code duplicated, block: B:93:0x0162  */
        /* JADX WARN: Code duplicated, block: B:95:0x0166  */
        /* JADX WARN: Code duplicated, block: B:98:0x0170  */
        @Override // p320y.b.InterfaceC0663b
        public final void b(p307x.e eVar, y.b.a aVar) {
            int iMakeMeasureSpec;
            boolean z10;
            int i10;
            int iMakeMeasureSpec2;
            boolean z11;
            x.e.b bVar;
            boolean z12;
            boolean z13;
            x.e.b bVar2;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            b bVar3;
            int measuredWidth;
            int measuredHeight;
            int baseline;
            int i11;
            int measuredWidth2;
            int i12;
            int i13;
            int measuredHeight2;
            int i14;
            boolean z18;
            boolean z19;
            boolean z20;
            boolean z21;
            if (eVar == null) {
                return;
            }
            if (eVar.O() == 8 && !eVar.W()) {
                aVar.f38356e = 0;
                aVar.f38357f = 0;
                aVar.f38358g = 0;
                return;
            }
            x.e.b bVar4 = aVar.f38352a;
            x.e.b bVar5 = aVar.f38353b;
            int i15 = aVar.f38354c;
            int i16 = aVar.f38355d;
            int i17 = this.f12145b + this.f12146c;
            int i18 = this.f12147d;
            View view = (View) eVar.q();
            int[] iArr = a.f12075a;
            int i19 = iArr[bVar4.ordinal()];
            if (i19 != 1) {
                if (i19 == 2) {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f12149f, i18, -2);
                    eVar.f37603h[2] = -2;
                } else {
                    if (i19 != 3) {
                        if (i19 != 4) {
                            iMakeMeasureSpec = 0;
                            z10 = false;
                        } else {
                            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f12149f, i18, -2);
                            boolean z22 = eVar.f37611l == 1;
                            int[] iArr2 = eVar.f37603h;
                            iArr2[2] = 0;
                            if (aVar.f38361j) {
                                boolean z23 = (!z22 || iArr2[3] == 0 || iArr2[0] == eVar.P()) ? false : true;
                                if (!z22 || z23) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.P(), 1073741824);
                                }
                            }
                        }
                        i10 = iArr[bVar5.ordinal()];
                        if (i10 != 1) {
                            if (i10 == 2) {
                                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17, -2);
                                eVar.f37603h[3] = -2;
                            } else {
                                if (i10 != 3) {
                                    if (i10 != 4) {
                                        iMakeMeasureSpec2 = 0;
                                        z11 = false;
                                    } else {
                                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17, -2);
                                        if (eVar.f37613m == 1) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                        int[] iArr3 = eVar.f37603h;
                                        iArr3[3] = 0;
                                        if (aVar.f38361j) {
                                            if (z20 || iArr3[2] == 0 || iArr3[1] == eVar.v()) {
                                                z21 = false;
                                            } else {
                                                z21 = true;
                                            }
                                            if (z20 || z21) {
                                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                                            }
                                        }
                                    }
                                    bVar = x.e.b.MATCH_CONSTRAINT;
                                    if (bVar4 == bVar) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (bVar5 == bVar) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    bVar2 = x.e.b.MATCH_PARENT;
                                    if (bVar5 != bVar2 || bVar5 == x.e.b.FIXED) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (bVar4 != bVar2 || bVar4 == x.e.b.FIXED) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z12 || eVar.f37579Q <= 0.0f) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (z13 || eVar.f37579Q <= 0.0f) {
                                        z17 = false;
                                    } else {
                                        z17 = true;
                                    }
                                    bVar3 = (b) view.getLayoutParams();
                                    if (aVar.f38361j && z12 && eVar.f37611l == 0 && z13 && eVar.f37613m == 0) {
                                        measuredWidth2 = 0;
                                        measuredHeight2 = 0;
                                        baseline = 0;
                                    } else {
                                        if ((view instanceof j) || !(eVar instanceof l)) {
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        } else {
                                            ((j) view).n((l) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                                        }
                                        measuredWidth = view.getMeasuredWidth();
                                        measuredHeight = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                        if (z10) {
                                            int[] iArr4 = eVar.f37603h;
                                            iArr4[0] = measuredWidth;
                                            iArr4[2] = measuredHeight;
                                        } else {
                                            int[] iArr5 = eVar.f37603h;
                                            iArr5[0] = 0;
                                            iArr5[2] = 0;
                                        }
                                        if (z11) {
                                            int[] iArr6 = eVar.f37603h;
                                            iArr6[1] = measuredHeight;
                                            iArr6[3] = measuredWidth;
                                        } else {
                                            int[] iArr7 = eVar.f37603h;
                                            iArr7[1] = 0;
                                            iArr7[3] = 0;
                                        }
                                        i11 = eVar.f37617o;
                                        if (i11 > 0) {
                                            measuredWidth2 = Math.max(i11, measuredWidth);
                                        } else {
                                            measuredWidth2 = measuredWidth;
                                        }
                                        i12 = eVar.f37619p;
                                        if (i12 > 0) {
                                            measuredWidth2 = Math.min(i12, measuredWidth2);
                                        }
                                        i13 = eVar.f37623r;
                                        if (i13 > 0) {
                                            measuredHeight2 = Math.max(i13, measuredHeight);
                                        } else {
                                            measuredHeight2 = measuredHeight;
                                        }
                                        i14 = eVar.f37625s;
                                        if (i14 > 0) {
                                            measuredHeight2 = Math.min(i14, measuredHeight2);
                                        }
                                        if (!z16 && z14) {
                                            measuredWidth2 = (int) ((measuredHeight2 * eVar.f37579Q) + 0.5f);
                                        } else if (z17 && z15) {
                                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                        }
                                        if (measuredWidth == measuredWidth2 || measuredHeight != measuredHeight2) {
                                            if (measuredWidth != measuredWidth2) {
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                            }
                                            if (measuredHeight != measuredHeight2) {
                                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                            }
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                            measuredWidth2 = view.getMeasuredWidth();
                                            measuredHeight2 = view.getMeasuredHeight();
                                            baseline = view.getBaseline();
                                        }
                                    }
                                    if (baseline != -1) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (measuredWidth2 == aVar.f38354c || measuredHeight2 != aVar.f38355d) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    aVar.f38360i = z19;
                                    if (bVar3.f12100Y) {
                                        z18 = true;
                                    }
                                    if (z18 && baseline != -1 && eVar.n() != baseline) {
                                        aVar.f38360i = true;
                                    }
                                    aVar.f38356e = measuredWidth2;
                                    aVar.f38357f = measuredHeight2;
                                    aVar.f38359h = z18;
                                    aVar.f38358g = baseline;
                                }
                                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17 + eVar.N(), -1);
                                eVar.f37603h[3] = -1;
                            }
                            z11 = true;
                            bVar = x.e.b.MATCH_CONSTRAINT;
                            if (bVar4 == bVar) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (bVar5 == bVar) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            bVar2 = x.e.b.MATCH_PARENT;
                            if (bVar5 != bVar2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (bVar4 != bVar2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            bVar3 = (b) view.getLayoutParams();
                            if (aVar.f38361j) {
                                if (view instanceof j) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (z10) {
                                    int[] iArr8 = eVar.f37603h;
                                    iArr8[0] = measuredWidth;
                                    iArr8[2] = measuredHeight;
                                } else {
                                    int[] iArr9 = eVar.f37603h;
                                    iArr9[0] = 0;
                                    iArr9[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr10 = eVar.f37603h;
                                    iArr10[1] = measuredHeight;
                                    iArr10[3] = measuredWidth;
                                } else {
                                    int[] iArr11 = eVar.f37603h;
                                    iArr11[1] = 0;
                                    iArr11[3] = 0;
                                }
                                i11 = eVar.f37617o;
                                if (i11 > 0) {
                                    measuredWidth2 = Math.max(i11, measuredWidth);
                                } else {
                                    measuredWidth2 = measuredWidth;
                                }
                                i12 = eVar.f37619p;
                                if (i12 > 0) {
                                    measuredWidth2 = Math.min(i12, measuredWidth2);
                                }
                                i13 = eVar.f37623r;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = eVar.f37625s;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                }
                                if (measuredWidth == measuredWidth2) {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                            } else {
                                if (view instanceof j) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (z10) {
                                    int[] iArr12 = eVar.f37603h;
                                    iArr12[0] = measuredWidth;
                                    iArr12[2] = measuredHeight;
                                } else {
                                    int[] iArr13 = eVar.f37603h;
                                    iArr13[0] = 0;
                                    iArr13[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr14 = eVar.f37603h;
                                    iArr14[1] = measuredHeight;
                                    iArr14[3] = measuredWidth;
                                } else {
                                    int[] iArr15 = eVar.f37603h;
                                    iArr15[1] = 0;
                                    iArr15[3] = 0;
                                }
                                i11 = eVar.f37617o;
                                if (i11 > 0) {
                                    measuredWidth2 = Math.max(i11, measuredWidth);
                                } else {
                                    measuredWidth2 = measuredWidth;
                                }
                                i12 = eVar.f37619p;
                                if (i12 > 0) {
                                    measuredWidth2 = Math.min(i12, measuredWidth2);
                                }
                                i13 = eVar.f37623r;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = eVar.f37625s;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                }
                                if (measuredWidth == measuredWidth2) {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                            }
                            if (baseline != -1) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (measuredWidth2 == aVar.f38354c) {
                                z19 = true;
                            } else {
                                z19 = true;
                            }
                            aVar.f38360i = z19;
                            if (bVar3.f12100Y) {
                                z18 = true;
                            }
                            if (z18) {
                                aVar.f38360i = true;
                            }
                            aVar.f38356e = measuredWidth2;
                            aVar.f38357f = measuredHeight2;
                            aVar.f38359h = z18;
                            aVar.f38358g = baseline;
                        }
                        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        eVar.f37603h[3] = i16;
                        iMakeMeasureSpec2 = iMakeMeasureSpec3;
                        z11 = false;
                        bVar = x.e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (bVar5 == bVar) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        bVar2 = x.e.b.MATCH_PARENT;
                        if (bVar5 != bVar2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (bVar4 != bVar2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        bVar3 = (b) view.getLayoutParams();
                        if (aVar.f38361j) {
                            if (view instanceof j) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z10) {
                                int[] iArr16 = eVar.f37603h;
                                iArr16[0] = measuredWidth;
                                iArr16[2] = measuredHeight;
                            } else {
                                int[] iArr17 = eVar.f37603h;
                                iArr17[0] = 0;
                                iArr17[2] = 0;
                            }
                            if (z11) {
                                int[] iArr18 = eVar.f37603h;
                                iArr18[1] = measuredHeight;
                                iArr18[3] = measuredWidth;
                            } else {
                                int[] iArr19 = eVar.f37603h;
                                iArr19[1] = 0;
                                iArr19[3] = 0;
                            }
                            i11 = eVar.f37617o;
                            if (i11 > 0) {
                                measuredWidth2 = Math.max(i11, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i12 = eVar.f37619p;
                            if (i12 > 0) {
                                measuredWidth2 = Math.min(i12, measuredWidth2);
                            }
                            i13 = eVar.f37623r;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = eVar.f37625s;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (!z16) {
                                if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                }
                            } else if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        } else {
                            if (view instanceof j) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z10) {
                                int[] iArr110 = eVar.f37603h;
                                iArr110[0] = measuredWidth;
                                iArr110[2] = measuredHeight;
                            } else {
                                int[] iArr111 = eVar.f37603h;
                                iArr111[0] = 0;
                                iArr111[2] = 0;
                            }
                            if (z11) {
                                int[] iArr112 = eVar.f37603h;
                                iArr112[1] = measuredHeight;
                                iArr112[3] = measuredWidth;
                            } else {
                                int[] iArr113 = eVar.f37603h;
                                iArr113[1] = 0;
                                iArr113[3] = 0;
                            }
                            i11 = eVar.f37617o;
                            if (i11 > 0) {
                                measuredWidth2 = Math.max(i11, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i12 = eVar.f37619p;
                            if (i12 > 0) {
                                measuredWidth2 = Math.min(i12, measuredWidth2);
                            }
                            i13 = eVar.f37623r;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = eVar.f37625s;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (!z16) {
                                if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                }
                            } else if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        }
                        if (baseline != -1) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (measuredWidth2 == aVar.f38354c) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        aVar.f38360i = z19;
                        if (bVar3.f12100Y) {
                            z18 = true;
                        }
                        if (z18) {
                            aVar.f38360i = true;
                        }
                        aVar.f38356e = measuredWidth2;
                        aVar.f38357f = measuredHeight2;
                        aVar.f38359h = z18;
                        aVar.f38358g = baseline;
                    }
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f12149f, i18 + eVar.z(), -1);
                    eVar.f37603h[2] = -1;
                }
                z10 = true;
                i10 = iArr[bVar5.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17, -2);
                        eVar.f37603h[3] = -2;
                    } else {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                iMakeMeasureSpec2 = 0;
                                z11 = false;
                            } else {
                                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17, -2);
                                if (eVar.f37613m == 1) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                int[] iArr20 = eVar.f37603h;
                                iArr20[3] = 0;
                                if (aVar.f38361j) {
                                    if (z20) {
                                        z21 = false;
                                    } else {
                                        z21 = false;
                                    }
                                    if (z20) {
                                    }
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                                }
                            }
                            bVar = x.e.b.MATCH_CONSTRAINT;
                            if (bVar4 == bVar) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (bVar5 == bVar) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            bVar2 = x.e.b.MATCH_PARENT;
                            if (bVar5 != bVar2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (bVar4 != bVar2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            bVar3 = (b) view.getLayoutParams();
                            if (aVar.f38361j) {
                                if (view instanceof j) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (z10) {
                                    int[] iArr114 = eVar.f37603h;
                                    iArr114[0] = measuredWidth;
                                    iArr114[2] = measuredHeight;
                                } else {
                                    int[] iArr115 = eVar.f37603h;
                                    iArr115[0] = 0;
                                    iArr115[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr116 = eVar.f37603h;
                                    iArr116[1] = measuredHeight;
                                    iArr116[3] = measuredWidth;
                                } else {
                                    int[] iArr117 = eVar.f37603h;
                                    iArr117[1] = 0;
                                    iArr117[3] = 0;
                                }
                                i11 = eVar.f37617o;
                                if (i11 > 0) {
                                    measuredWidth2 = Math.max(i11, measuredWidth);
                                } else {
                                    measuredWidth2 = measuredWidth;
                                }
                                i12 = eVar.f37619p;
                                if (i12 > 0) {
                                    measuredWidth2 = Math.min(i12, measuredWidth2);
                                }
                                i13 = eVar.f37623r;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = eVar.f37625s;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                }
                                if (measuredWidth == measuredWidth2) {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                            } else {
                                if (view instanceof j) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (z10) {
                                    int[] iArr118 = eVar.f37603h;
                                    iArr118[0] = measuredWidth;
                                    iArr118[2] = measuredHeight;
                                } else {
                                    int[] iArr119 = eVar.f37603h;
                                    iArr119[0] = 0;
                                    iArr119[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr1110 = eVar.f37603h;
                                    iArr1110[1] = measuredHeight;
                                    iArr1110[3] = measuredWidth;
                                } else {
                                    int[] iArr1111 = eVar.f37603h;
                                    iArr1111[1] = 0;
                                    iArr1111[3] = 0;
                                }
                                i11 = eVar.f37617o;
                                if (i11 > 0) {
                                    measuredWidth2 = Math.max(i11, measuredWidth);
                                } else {
                                    measuredWidth2 = measuredWidth;
                                }
                                i12 = eVar.f37619p;
                                if (i12 > 0) {
                                    measuredWidth2 = Math.min(i12, measuredWidth2);
                                }
                                i13 = eVar.f37623r;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = eVar.f37625s;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                }
                                if (measuredWidth == measuredWidth2) {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                            }
                            if (baseline != -1) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (measuredWidth2 == aVar.f38354c) {
                                z19 = true;
                            } else {
                                z19 = true;
                            }
                            aVar.f38360i = z19;
                            if (bVar3.f12100Y) {
                                z18 = true;
                            }
                            if (z18) {
                                aVar.f38360i = true;
                            }
                            aVar.f38356e = measuredWidth2;
                            aVar.f38357f = measuredHeight2;
                            aVar.f38359h = z18;
                            aVar.f38358g = baseline;
                        }
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17 + eVar.N(), -1);
                        eVar.f37603h[3] = -1;
                    }
                    z11 = true;
                    bVar = x.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (bVar5 == bVar) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    bVar2 = x.e.b.MATCH_PARENT;
                    if (bVar5 != bVar2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (bVar4 != bVar2) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (z12) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z13) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    bVar3 = (b) view.getLayoutParams();
                    if (aVar.f38361j) {
                        if (view instanceof j) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z10) {
                            int[] iArr1112 = eVar.f37603h;
                            iArr1112[0] = measuredWidth;
                            iArr1112[2] = measuredHeight;
                        } else {
                            int[] iArr1113 = eVar.f37603h;
                            iArr1113[0] = 0;
                            iArr1113[2] = 0;
                        }
                        if (z11) {
                            int[] iArr1114 = eVar.f37603h;
                            iArr1114[1] = measuredHeight;
                            iArr1114[3] = measuredWidth;
                        } else {
                            int[] iArr1115 = eVar.f37603h;
                            iArr1115[1] = 0;
                            iArr1115[3] = 0;
                        }
                        i11 = eVar.f37617o;
                        if (i11 > 0) {
                            measuredWidth2 = Math.max(i11, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i12 = eVar.f37619p;
                        if (i12 > 0) {
                            measuredWidth2 = Math.min(i12, measuredWidth2);
                        }
                        i13 = eVar.f37623r;
                        if (i13 > 0) {
                            measuredHeight2 = Math.max(i13, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i14 = eVar.f37625s;
                        if (i14 > 0) {
                            measuredHeight2 = Math.min(i14, measuredHeight2);
                        }
                        if (!z16) {
                            if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                            }
                        } else if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    } else {
                        if (view instanceof j) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z10) {
                            int[] iArr1116 = eVar.f37603h;
                            iArr1116[0] = measuredWidth;
                            iArr1116[2] = measuredHeight;
                        } else {
                            int[] iArr1117 = eVar.f37603h;
                            iArr1117[0] = 0;
                            iArr1117[2] = 0;
                        }
                        if (z11) {
                            int[] iArr1118 = eVar.f37603h;
                            iArr1118[1] = measuredHeight;
                            iArr1118[3] = measuredWidth;
                        } else {
                            int[] iArr1119 = eVar.f37603h;
                            iArr1119[1] = 0;
                            iArr1119[3] = 0;
                        }
                        i11 = eVar.f37617o;
                        if (i11 > 0) {
                            measuredWidth2 = Math.max(i11, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i12 = eVar.f37619p;
                        if (i12 > 0) {
                            measuredWidth2 = Math.min(i12, measuredWidth2);
                        }
                        i13 = eVar.f37623r;
                        if (i13 > 0) {
                            measuredHeight2 = Math.max(i13, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i14 = eVar.f37625s;
                        if (i14 > 0) {
                            measuredHeight2 = Math.min(i14, measuredHeight2);
                        }
                        if (!z16) {
                            if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                            }
                        } else if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    }
                    if (baseline != -1) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (measuredWidth2 == aVar.f38354c) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    aVar.f38360i = z19;
                    if (bVar3.f12100Y) {
                        z18 = true;
                    }
                    if (z18) {
                        aVar.f38360i = true;
                    }
                    aVar.f38356e = measuredWidth2;
                    aVar.f38357f = measuredHeight2;
                    aVar.f38359h = z18;
                    aVar.f38358g = baseline;
                }
                int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                eVar.f37603h[3] = i16;
                iMakeMeasureSpec2 = iMakeMeasureSpec4;
                z11 = false;
                bVar = x.e.b.MATCH_CONSTRAINT;
                if (bVar4 == bVar) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (bVar5 == bVar) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                bVar2 = x.e.b.MATCH_PARENT;
                if (bVar5 != bVar2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (bVar4 != bVar2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar3 = (b) view.getLayoutParams();
                if (aVar.f38361j) {
                    if (view instanceof j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z10) {
                        int[] iArr11110 = eVar.f37603h;
                        iArr11110[0] = measuredWidth;
                        iArr11110[2] = measuredHeight;
                    } else {
                        int[] iArr11111 = eVar.f37603h;
                        iArr11111[0] = 0;
                        iArr11111[2] = 0;
                    }
                    if (z11) {
                        int[] iArr11112 = eVar.f37603h;
                        iArr11112[1] = measuredHeight;
                        iArr11112[3] = measuredWidth;
                    } else {
                        int[] iArr11113 = eVar.f37603h;
                        iArr11113[1] = 0;
                        iArr11113[3] = 0;
                    }
                    i11 = eVar.f37617o;
                    if (i11 > 0) {
                        measuredWidth2 = Math.max(i11, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i12 = eVar.f37619p;
                    if (i12 > 0) {
                        measuredWidth2 = Math.min(i12, measuredWidth2);
                    }
                    i13 = eVar.f37623r;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = eVar.f37625s;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (!z16) {
                        if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                        }
                    } else if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                } else {
                    if (view instanceof j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z10) {
                        int[] iArr11114 = eVar.f37603h;
                        iArr11114[0] = measuredWidth;
                        iArr11114[2] = measuredHeight;
                    } else {
                        int[] iArr11115 = eVar.f37603h;
                        iArr11115[0] = 0;
                        iArr11115[2] = 0;
                    }
                    if (z11) {
                        int[] iArr11116 = eVar.f37603h;
                        iArr11116[1] = measuredHeight;
                        iArr11116[3] = measuredWidth;
                    } else {
                        int[] iArr11117 = eVar.f37603h;
                        iArr11117[1] = 0;
                        iArr11117[3] = 0;
                    }
                    i11 = eVar.f37617o;
                    if (i11 > 0) {
                        measuredWidth2 = Math.max(i11, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i12 = eVar.f37619p;
                    if (i12 > 0) {
                        measuredWidth2 = Math.min(i12, measuredWidth2);
                    }
                    i13 = eVar.f37623r;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = eVar.f37625s;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (!z16) {
                        if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                        }
                    } else if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                }
                if (baseline != -1) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (measuredWidth2 == aVar.f38354c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                aVar.f38360i = z19;
                if (bVar3.f12100Y) {
                    z18 = true;
                }
                if (z18) {
                    aVar.f38360i = true;
                }
                aVar.f38356e = measuredWidth2;
                aVar.f38357f = measuredHeight2;
                aVar.f38359h = z18;
                aVar.f38358g = baseline;
            }
            int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
            eVar.f37603h[2] = i15;
            iMakeMeasureSpec = iMakeMeasureSpec5;
            z10 = false;
            i10 = iArr[bVar5.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17, -2);
                    eVar.f37603h[3] = -2;
                } else {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            iMakeMeasureSpec2 = 0;
                            z11 = false;
                        } else {
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17, -2);
                            if (eVar.f37613m == 1) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            int[] iArr21 = eVar.f37603h;
                            iArr21[3] = 0;
                            if (aVar.f38361j) {
                                if (z20) {
                                    z21 = false;
                                } else {
                                    z21 = false;
                                }
                                if (z20) {
                                }
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                            }
                        }
                        bVar = x.e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (bVar5 == bVar) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        bVar2 = x.e.b.MATCH_PARENT;
                        if (bVar5 != bVar2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (bVar4 != bVar2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        bVar3 = (b) view.getLayoutParams();
                        if (aVar.f38361j) {
                            if (view instanceof j) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z10) {
                                int[] iArr11118 = eVar.f37603h;
                                iArr11118[0] = measuredWidth;
                                iArr11118[2] = measuredHeight;
                            } else {
                                int[] iArr11119 = eVar.f37603h;
                                iArr11119[0] = 0;
                                iArr11119[2] = 0;
                            }
                            if (z11) {
                                int[] iArr111110 = eVar.f37603h;
                                iArr111110[1] = measuredHeight;
                                iArr111110[3] = measuredWidth;
                            } else {
                                int[] iArr111111 = eVar.f37603h;
                                iArr111111[1] = 0;
                                iArr111111[3] = 0;
                            }
                            i11 = eVar.f37617o;
                            if (i11 > 0) {
                                measuredWidth2 = Math.max(i11, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i12 = eVar.f37619p;
                            if (i12 > 0) {
                                measuredWidth2 = Math.min(i12, measuredWidth2);
                            }
                            i13 = eVar.f37623r;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = eVar.f37625s;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (!z16) {
                                if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                }
                            } else if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        } else {
                            if (view instanceof j) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z10) {
                                int[] iArr111112 = eVar.f37603h;
                                iArr111112[0] = measuredWidth;
                                iArr111112[2] = measuredHeight;
                            } else {
                                int[] iArr111113 = eVar.f37603h;
                                iArr111113[0] = 0;
                                iArr111113[2] = 0;
                            }
                            if (z11) {
                                int[] iArr111114 = eVar.f37603h;
                                iArr111114[1] = measuredHeight;
                                iArr111114[3] = measuredWidth;
                            } else {
                                int[] iArr111115 = eVar.f37603h;
                                iArr111115[1] = 0;
                                iArr111115[3] = 0;
                            }
                            i11 = eVar.f37617o;
                            if (i11 > 0) {
                                measuredWidth2 = Math.max(i11, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i12 = eVar.f37619p;
                            if (i12 > 0) {
                                measuredWidth2 = Math.min(i12, measuredWidth2);
                            }
                            i13 = eVar.f37623r;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = eVar.f37625s;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (!z16) {
                                if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                                }
                            } else if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        }
                        if (baseline != -1) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (measuredWidth2 == aVar.f38354c) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        aVar.f38360i = z19;
                        if (bVar3.f12100Y) {
                            z18 = true;
                        }
                        if (z18) {
                            aVar.f38360i = true;
                        }
                        aVar.f38356e = measuredWidth2;
                        aVar.f38357f = measuredHeight2;
                        aVar.f38359h = z18;
                        aVar.f38358g = baseline;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f12150g, i17 + eVar.N(), -1);
                    eVar.f37603h[3] = -1;
                }
                z11 = true;
                bVar = x.e.b.MATCH_CONSTRAINT;
                if (bVar4 == bVar) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (bVar5 == bVar) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                bVar2 = x.e.b.MATCH_PARENT;
                if (bVar5 != bVar2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (bVar4 != bVar2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar3 = (b) view.getLayoutParams();
                if (aVar.f38361j) {
                    if (view instanceof j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z10) {
                        int[] iArr111116 = eVar.f37603h;
                        iArr111116[0] = measuredWidth;
                        iArr111116[2] = measuredHeight;
                    } else {
                        int[] iArr111117 = eVar.f37603h;
                        iArr111117[0] = 0;
                        iArr111117[2] = 0;
                    }
                    if (z11) {
                        int[] iArr111118 = eVar.f37603h;
                        iArr111118[1] = measuredHeight;
                        iArr111118[3] = measuredWidth;
                    } else {
                        int[] iArr111119 = eVar.f37603h;
                        iArr111119[1] = 0;
                        iArr111119[3] = 0;
                    }
                    i11 = eVar.f37617o;
                    if (i11 > 0) {
                        measuredWidth2 = Math.max(i11, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i12 = eVar.f37619p;
                    if (i12 > 0) {
                        measuredWidth2 = Math.min(i12, measuredWidth2);
                    }
                    i13 = eVar.f37623r;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = eVar.f37625s;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (!z16) {
                        if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                        }
                    } else if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                } else {
                    if (view instanceof j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z10) {
                        int[] iArr1111110 = eVar.f37603h;
                        iArr1111110[0] = measuredWidth;
                        iArr1111110[2] = measuredHeight;
                    } else {
                        int[] iArr1111111 = eVar.f37603h;
                        iArr1111111[0] = 0;
                        iArr1111111[2] = 0;
                    }
                    if (z11) {
                        int[] iArr1111112 = eVar.f37603h;
                        iArr1111112[1] = measuredHeight;
                        iArr1111112[3] = measuredWidth;
                    } else {
                        int[] iArr1111113 = eVar.f37603h;
                        iArr1111113[1] = 0;
                        iArr1111113[3] = 0;
                    }
                    i11 = eVar.f37617o;
                    if (i11 > 0) {
                        measuredWidth2 = Math.max(i11, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i12 = eVar.f37619p;
                    if (i12 > 0) {
                        measuredWidth2 = Math.min(i12, measuredWidth2);
                    }
                    i13 = eVar.f37623r;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = eVar.f37625s;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (!z16) {
                        if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                        }
                    } else if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                }
                if (baseline != -1) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (measuredWidth2 == aVar.f38354c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                aVar.f38360i = z19;
                if (bVar3.f12100Y) {
                    z18 = true;
                }
                if (z18) {
                    aVar.f38360i = true;
                }
                aVar.f38356e = measuredWidth2;
                aVar.f38357f = measuredHeight2;
                aVar.f38359h = z18;
                aVar.f38358g = baseline;
            }
            int iMakeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
            eVar.f37603h[3] = i16;
            iMakeMeasureSpec2 = iMakeMeasureSpec6;
            z11 = false;
            bVar = x.e.b.MATCH_CONSTRAINT;
            if (bVar4 == bVar) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (bVar5 == bVar) {
                z13 = true;
            } else {
                z13 = false;
            }
            bVar2 = x.e.b.MATCH_PARENT;
            if (bVar5 != bVar2) {
                z14 = true;
            } else {
                z14 = true;
            }
            if (bVar4 != bVar2) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z13) {
                z17 = false;
            } else {
                z17 = false;
            }
            bVar3 = (b) view.getLayoutParams();
            if (aVar.f38361j) {
                if (view instanceof j) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z10) {
                    int[] iArr1111114 = eVar.f37603h;
                    iArr1111114[0] = measuredWidth;
                    iArr1111114[2] = measuredHeight;
                } else {
                    int[] iArr1111115 = eVar.f37603h;
                    iArr1111115[0] = 0;
                    iArr1111115[2] = 0;
                }
                if (z11) {
                    int[] iArr1111116 = eVar.f37603h;
                    iArr1111116[1] = measuredHeight;
                    iArr1111116[3] = measuredWidth;
                } else {
                    int[] iArr1111117 = eVar.f37603h;
                    iArr1111117[1] = 0;
                    iArr1111117[3] = 0;
                }
                i11 = eVar.f37617o;
                if (i11 > 0) {
                    measuredWidth2 = Math.max(i11, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i12 = eVar.f37619p;
                if (i12 > 0) {
                    measuredWidth2 = Math.min(i12, measuredWidth2);
                }
                i13 = eVar.f37623r;
                if (i13 > 0) {
                    measuredHeight2 = Math.max(i13, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i14 = eVar.f37625s;
                if (i14 > 0) {
                    measuredHeight2 = Math.min(i14, measuredHeight2);
                }
                if (!z16) {
                    if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                    }
                } else if (z17) {
                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            } else {
                if (view instanceof j) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z10) {
                    int[] iArr1111118 = eVar.f37603h;
                    iArr1111118[0] = measuredWidth;
                    iArr1111118[2] = measuredHeight;
                } else {
                    int[] iArr1111119 = eVar.f37603h;
                    iArr1111119[0] = 0;
                    iArr1111119[2] = 0;
                }
                if (z11) {
                    int[] iArr11111110 = eVar.f37603h;
                    iArr11111110[1] = measuredHeight;
                    iArr11111110[3] = measuredWidth;
                } else {
                    int[] iArr11111111 = eVar.f37603h;
                    iArr11111111[1] = 0;
                    iArr11111111[3] = 0;
                }
                i11 = eVar.f37617o;
                if (i11 > 0) {
                    measuredWidth2 = Math.max(i11, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i12 = eVar.f37619p;
                if (i12 > 0) {
                    measuredWidth2 = Math.min(i12, measuredWidth2);
                }
                i13 = eVar.f37623r;
                if (i13 > 0) {
                    measuredHeight2 = Math.max(i13, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i14 = eVar.f37625s;
                if (i14 > 0) {
                    measuredHeight2 = Math.min(i14, measuredHeight2);
                }
                if (!z16) {
                    if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                    }
                } else if (z17) {
                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f37579Q) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            }
            if (baseline != -1) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (measuredWidth2 == aVar.f38354c) {
                z19 = true;
            } else {
                z19 = true;
            }
            aVar.f38360i = z19;
            if (bVar3.f12100Y) {
                z18 = true;
            }
            if (z18) {
                aVar.f38360i = true;
            }
            aVar.f38356e = measuredWidth2;
            aVar.f38357f = measuredHeight2;
            aVar.f38359h = z18;
            aVar.f38358g = baseline;
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f12145b = i12;
            this.f12146c = i13;
            this.f12147d = i14;
            this.f12148e = i15;
            this.f12149f = i10;
            this.f12150g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12052a = new SparseArray();
        this.f12053b = new ArrayList(4);
        this.f12054c = new p307x.f();
        this.f12055d = 0;
        this.f12056e = 0;
        this.f12057f = ViewDefaults.NUMBER_OF_LINES;
        this.f12058g = ViewDefaults.NUMBER_OF_LINES;
        this.f12059h = true;
        this.f12060i = 263;
        this.f12061j = null;
        this.f12062k = null;
        this.f12063l = -1;
        this.f12064m = new HashMap();
        this.f12065n = -1;
        this.f12066o = -1;
        this.f12067p = -1;
        this.f12068q = -1;
        this.f12069r = 0;
        this.f12070s = 0;
        this.f12071t = new SparseArray();
        this.f12072u = new c(this);
        this.f12073v = 0;
        this.f12074w = 0;
        j(attributeSet, 0, 0);
    }

    private final p307x.e g(int i10) {
        if (i10 == 0) {
            return this.f12054c;
        }
        View viewFindViewById = (View) this.f12052a.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f12054c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f12129n0;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    private void j(AttributeSet attributeSet, int i10, int i11) {
        this.f12054c.c0(this);
        this.f12054c.f1(this.f12072u);
        this.f12052a.put(getId(), this);
        this.f12061j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f12453a1, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == i.f12523k1) {
                    this.f12055d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12055d);
                } else if (index == i.f12530l1) {
                    this.f12056e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12056e);
                } else if (index == i.f12509i1) {
                    this.f12057f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12057f);
                } else if (index == i.f12516j1) {
                    this.f12058g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12058g);
                } else if (index == i.f12364L2) {
                    this.f12060i = typedArrayObtainStyledAttributes.getInt(index, this.f12060i);
                } else if (index == i.f12369M1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f12062k = null;
                        }
                    }
                } else if (index == i.f12579s1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        e eVar = new e();
                        this.f12061j = eVar;
                        eVar.k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f12061j = null;
                    }
                    this.f12063l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f12054c.g1(this.f12060i);
    }

    private void l() {
        this.f12059h = true;
        this.f12065n = -1;
        this.f12066o = -1;
        this.f12067p = -1;
        this.f12068q = -1;
        this.f12069r = 0;
        this.f12070s = 0;
    }

    private void p() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            p307x.e eVarI = i(getChildAt(i10));
            if (eVarI != null) {
                eVarI.Y();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    q(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    g(childAt.getId()).d0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f12063l != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                getChildAt(i12).getId();
            }
        }
        e eVar = this.f12061j;
        if (eVar != null) {
            eVar.d(this, true);
        }
        this.f12054c.M0();
        int size = this.f12053b.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                ((androidx.constraintlayout.widget.c) this.f12053b.get(i13)).l(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14);
        }
        this.f12071t.clear();
        this.f12071t.put(0, this.f12054c);
        this.f12071t.put(getId(), this.f12054c);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            this.f12071t.put(childAt2.getId(), i(childAt2));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt3 = getChildAt(i16);
            p307x.e eVarI2 = i(childAt3);
            if (eVarI2 != null) {
                b bVar = (b) childAt3.getLayoutParams();
                this.f12054c.b(eVarI2);
                b(zIsInEditMode, childAt3, eVarI2, bVar, this.f12071t);
            }
        }
    }

    private boolean s() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            p();
        }
        return z10;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    protected void b(boolean z10, View view, p307x.e eVar, b bVar, SparseArray sparseArray) {
        p307x.e eVar2;
        p307x.e eVar3;
        p307x.e eVar4;
        p307x.e eVar5;
        p307x.e eVar6;
        int i10;
        float f10;
        View view2;
        p307x.e eVar7;
        int i11;
        bVar.a();
        bVar.f12131o0 = false;
        eVar.D0(view.getVisibility());
        if (bVar.f12105b0) {
            eVar.p0(true);
            eVar.D0(8);
        }
        eVar.c0(view);
        if (view instanceof androidx.constraintlayout.widget.c) {
            ((androidx.constraintlayout.widget.c) view).h(eVar, this.f12054c.a1());
        }
        if (bVar.f12101Z) {
            p307x.h hVar = (p307x.h) eVar;
            int i12 = bVar.f12123k0;
            int i13 = bVar.f12125l0;
            float f11 = bVar.f12127m0;
            if (f11 != -1.0f) {
                hVar.Q0(f11);
                return;
            } else if (i12 != -1) {
                hVar.O0(i12);
                return;
            } else {
                if (i13 != -1) {
                    hVar.P0(i13);
                    return;
                }
                return;
            }
        }
        int i14 = bVar.f12109d0;
        int i15 = bVar.f12111e0;
        int i16 = bVar.f12113f0;
        int i17 = bVar.f12115g0;
        int i18 = bVar.f12117h0;
        int i19 = bVar.f12119i0;
        float f12 = bVar.f12121j0;
        int i20 = bVar.f12126m;
        if (i20 != -1) {
            p307x.e eVar8 = (p307x.e) sparseArray.get(i20);
            if (eVar8 != null) {
                eVar.k(eVar8, bVar.f12130o, bVar.f12128n);
            }
            eVar6 = eVar;
        } else {
            if (i14 != -1) {
                p307x.e eVar9 = (p307x.e) sparseArray.get(i14);
                if (eVar9 != null) {
                    x.d.b bVar2 = x.d.b.LEFT;
                    eVar.T(bVar2, eVar9, bVar2, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i18);
                }
            } else if (i15 != -1 && (eVar2 = (p307x.e) sparseArray.get(i15)) != null) {
                eVar.T(x.d.b.LEFT, eVar2, x.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i18);
            }
            if (i16 != -1) {
                p307x.e eVar10 = (p307x.e) sparseArray.get(i16);
                if (eVar10 != null) {
                    eVar.T(x.d.b.RIGHT, eVar10, x.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i19);
                }
            } else if (i17 != -1 && (eVar3 = (p307x.e) sparseArray.get(i17)) != null) {
                x.d.b bVar3 = x.d.b.RIGHT;
                eVar.T(bVar3, eVar3, bVar3, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i19);
            }
            int i21 = bVar.f12116h;
            if (i21 != -1) {
                p307x.e eVar11 = (p307x.e) sparseArray.get(i21);
                if (eVar11 != null) {
                    x.d.b bVar4 = x.d.b.TOP;
                    eVar.T(bVar4, eVar11, bVar4, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f12137u);
                }
            } else {
                int i22 = bVar.f12118i;
                if (i22 != -1 && (eVar4 = (p307x.e) sparseArray.get(i22)) != null) {
                    eVar.T(x.d.b.TOP, eVar4, x.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f12137u);
                }
            }
            int i23 = bVar.f12120j;
            if (i23 != -1) {
                p307x.e eVar12 = (p307x.e) sparseArray.get(i23);
                if (eVar12 != null) {
                    eVar.T(x.d.b.BOTTOM, eVar12, x.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f12139w);
                }
            } else {
                int i24 = bVar.f12122k;
                if (i24 != -1 && (eVar5 = (p307x.e) sparseArray.get(i24)) != null) {
                    x.d.b bVar5 = x.d.b.BOTTOM;
                    eVar6 = eVar;
                    eVar6.T(bVar5, eVar5, bVar5, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f12139w);
                }
                i10 = bVar.f12124l;
                if (i10 != -1) {
                    view2 = (View) this.f12052a.get(i10);
                    eVar7 = (p307x.e) sparseArray.get(bVar.f12124l);
                    if (eVar7 != null && view2 != null && (view2.getLayoutParams() instanceof b)) {
                        b bVar6 = (b) view2.getLayoutParams();
                        bVar.f12100Y = true;
                        bVar6.f12100Y = true;
                        x.d.b bVar7 = x.d.b.BASELINE;
                        eVar6.m(bVar7).b(eVar7.m(bVar7), 0, -1, true);
                        eVar6.g0(true);
                        bVar6.f12129n0.g0(true);
                        eVar6.m(x.d.b.TOP).l();
                        eVar6.m(x.d.b.BOTTOM).l();
                    }
                }
                if (f12 >= 0.0f) {
                    eVar6.i0(f12);
                }
                f10 = bVar.f12076A;
                if (f10 >= 0.0f) {
                    eVar6.x0(f10);
                }
            }
            eVar6 = eVar;
            i10 = bVar.f12124l;
            if (i10 != -1) {
                view2 = (View) this.f12052a.get(i10);
                eVar7 = (p307x.e) sparseArray.get(bVar.f12124l);
                if (eVar7 != null) {
                    b bVar8 = (b) view2.getLayoutParams();
                    bVar.f12100Y = true;
                    bVar8.f12100Y = true;
                    x.d.b bVar9 = x.d.b.BASELINE;
                    eVar6.m(bVar9).b(eVar7.m(bVar9), 0, -1, true);
                    eVar6.g0(true);
                    bVar8.f12129n0.g0(true);
                    eVar6.m(x.d.b.TOP).l();
                    eVar6.m(x.d.b.BOTTOM).l();
                }
            }
            if (f12 >= 0.0f) {
                eVar6.i0(f12);
            }
            f10 = bVar.f12076A;
            if (f10 >= 0.0f) {
                eVar6.x0(f10);
            }
        }
        if (z10 && ((i11 = bVar.f12092Q) != -1 || bVar.f12093R != -1)) {
            eVar6.v0(i11, bVar.f12093R);
        }
        if (bVar.f12098W) {
            eVar6.l0(x.e.b.FIXED);
            eVar6.E0(((ViewGroup.MarginLayoutParams) bVar).width);
            if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                eVar6.l0(x.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
            if (bVar.f12095T) {
                eVar6.l0(x.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.l0(x.e.b.MATCH_PARENT);
            }
            eVar6.m(x.d.b.LEFT).f37548e = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            eVar6.m(x.d.b.RIGHT).f37548e = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        } else {
            eVar6.l0(x.e.b.MATCH_CONSTRAINT);
            eVar6.E0(0);
        }
        if (bVar.f12099X) {
            eVar6.A0(x.e.b.FIXED);
            eVar6.h0(((ViewGroup.MarginLayoutParams) bVar).height);
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                eVar6.A0(x.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
            if (bVar.f12096U) {
                eVar6.A0(x.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.A0(x.e.b.MATCH_PARENT);
            }
            eVar6.m(x.d.b.TOP).f37548e = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            eVar6.m(x.d.b.BOTTOM).f37548e = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        } else {
            eVar6.A0(x.e.b.MATCH_CONSTRAINT);
            eVar6.h0(0);
        }
        eVar6.e0(bVar.f12077B);
        eVar6.n0(bVar.f12080E);
        eVar6.C0(bVar.f12081F);
        eVar6.j0(bVar.f12082G);
        eVar6.y0(bVar.f12083H);
        eVar6.m0(bVar.f12084I, bVar.f12086K, bVar.f12088M, bVar.f12090O);
        eVar6.B0(bVar.f12085J, bVar.f12087L, bVar.f12089N, bVar.f12091P);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f12053b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.constraintlayout.widget.c) this.f12053b.get(i10)).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(com.amazon.a.a.o.b.f.f17904a);
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public Object f(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.f12064m;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f12064m.get(str);
    }

    @Override // android.view.View
    public void forceLayout() {
        l();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f12058g;
    }

    public int getMaxWidth() {
        return this.f12057f;
    }

    public int getMinHeight() {
        return this.f12056e;
    }

    public int getMinWidth() {
        return this.f12055d;
    }

    public int getOptimizationLevel() {
        return this.f12054c.V0();
    }

    public View h(int i10) {
        return (View) this.f12052a.get(i10);
    }

    public final p307x.e i(View view) {
        if (view == this) {
            return this.f12054c;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f12129n0;
    }

    protected boolean k() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    protected void m(int i10) {
        this.f12062k = new d(getContext(), this, i10);
    }

    protected void n(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.f12072u;
        int i14 = cVar.f12148e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f12147d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f12057f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f12058g, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f12065n = iMin;
        this.f12066o = iMin2;
    }

    protected void o(p307x.f fVar, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f12072u.c(i11, i12, iMax, iMax2, paddingWidth, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (k()) {
                i13 = iMax4;
            }
            int i15 = size - paddingWidth;
            int i16 = size2 - i14;
            r(fVar, mode, i15, mode2, i16);
            fVar.c1(i10, mode, i15, mode2, i16, this.f12065n, this.f12066o, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i17 = size - paddingWidth;
        int i18 = size2 - i14;
        r(fVar, mode, i17, mode2, i18);
        fVar.c1(i10, mode, i17, mode2, i18, this.f12065n, this.f12066o, i13, iMax);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            p307x.e eVar = bVar.f12129n0;
            if ((childAt.getVisibility() != 8 || bVar.f12101Z || bVar.f12103a0 || bVar.f12107c0 || zIsInEditMode) && !bVar.f12105b0) {
                int iQ = eVar.Q();
                int iR = eVar.R();
                childAt.layout(iQ, iR, eVar.P() + iQ, eVar.v() + iR);
            }
        }
        int size = this.f12053b.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                ((androidx.constraintlayout.widget.c) this.f12053b.get(i15)).i(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        this.f12073v = i10;
        this.f12074w = i11;
        this.f12054c.h1(k());
        if (this.f12059h) {
            this.f12059h = false;
            if (s()) {
                this.f12054c.j1();
            }
        }
        o(this.f12054c, this.f12060i, i10, i11);
        n(i10, i11, this.f12054c.P(), this.f12054c.v(), this.f12054c.b1(), this.f12054c.Z0());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        p307x.e eVarI = i(view);
        if ((view instanceof g) && !(eVarI instanceof p307x.h)) {
            b bVar = (b) view.getLayoutParams();
            p307x.h hVar = new p307x.h();
            bVar.f12129n0 = hVar;
            bVar.f12101Z = true;
            hVar.R0(bVar.f12094S);
        }
        if (view instanceof androidx.constraintlayout.widget.c) {
            androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) view;
            cVar.m();
            ((b) view.getLayoutParams()).f12103a0 = true;
            if (!this.f12053b.contains(cVar)) {
                this.f12053b.add(cVar);
            }
        }
        this.f12052a.put(view.getId(), view);
        this.f12059h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f12052a.remove(view.getId());
        this.f12054c.L0(i(view));
        this.f12053b.remove(view);
        this.f12059h = true;
    }

    public void q(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f12064m == null) {
                this.f12064m = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f12064m.put(strSubstring, num);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 x.e$b) = (r2v3 x.e$b), (r2v0 x.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void r(p307x.f fVar, int i10, int i11, int i12, int i13) {
        x.e.b bVar;
        c cVar = this.f12072u;
        int i14 = cVar.f12148e;
        int i15 = cVar.f12147d;
        x.e.b bVar2 = x.e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = x.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f12055d);
            }
        } else if (i10 == 0) {
            bVar = x.e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f12055d) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar2;
        } else {
            i11 = Math.min(this.f12057f - i15, i11);
            bVar = bVar2;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar2 = x.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f12056e);
            }
        } else if (i12 == 0) {
            bVar2 = x.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f12056e);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.f12058g - i14, i13);
        }
        if (i11 != fVar.P() || i13 != fVar.v()) {
            fVar.Y0();
        }
        fVar.F0(0);
        fVar.G0(0);
        fVar.s0(this.f12057f - i15);
        fVar.r0(this.f12058g - i14);
        fVar.u0(0);
        fVar.t0(0);
        fVar.l0(bVar);
        fVar.E0(i11);
        fVar.A0(bVar2);
        fVar.h0(i13);
        fVar.u0(this.f12055d - i15);
        fVar.t0(this.f12056e - i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        l();
        super.requestLayout();
    }

    public void setConstraintSet(e eVar) {
        this.f12061j = eVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f12052a.remove(getId());
        super.setId(i10);
        this.f12052a.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f12058g) {
            return;
        }
        this.f12058g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f12057f) {
            return;
        }
        this.f12057f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f12056e) {
            return;
        }
        this.f12056e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f12055d) {
            return;
        }
        this.f12055d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(f fVar) {
        d dVar = this.f12062k;
        if (dVar != null) {
            dVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f12060i = i10;
        this.f12054c.g1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12052a = new SparseArray();
        this.f12053b = new ArrayList(4);
        this.f12054c = new p307x.f();
        this.f12055d = 0;
        this.f12056e = 0;
        this.f12057f = ViewDefaults.NUMBER_OF_LINES;
        this.f12058g = ViewDefaults.NUMBER_OF_LINES;
        this.f12059h = true;
        this.f12060i = 263;
        this.f12061j = null;
        this.f12062k = null;
        this.f12063l = -1;
        this.f12064m = new HashMap();
        this.f12065n = -1;
        this.f12066o = -1;
        this.f12067p = -1;
        this.f12068q = -1;
        this.f12069r = 0;
        this.f12070s = 0;
        this.f12071t = new SparseArray();
        this.f12072u = new c(this);
        this.f12073v = 0;
        this.f12074w = 0;
        j(attributeSet, i10, 0);
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public float f12076A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public String f12077B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        float f12078C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        int f12079D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f12080E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f12081F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f12082G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f12083H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f12084I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f12085J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f12086K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f12087L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f12088M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f12089N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public float f12090O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public float f12091P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f12092Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f12093R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f12094S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public boolean f12095T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public boolean f12096U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public String f12097V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        boolean f12098W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        boolean f12099X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        boolean f12100Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        boolean f12101Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12102a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        boolean f12103a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12104b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        boolean f12105b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f12106c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        boolean f12107c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12108d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        int f12109d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12110e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        int f12111e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12112f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        int f12113f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12114g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f12115g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12116h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f12117h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12118i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        int f12119i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f12120j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        float f12121j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f12122k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        int f12123k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f12124l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f12125l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f12126m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        float f12127m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12128n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        p307x.e f12129n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f12130o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f12131o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f12132p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f12133q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f12134r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f12135s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f12136t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f12137u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f12138v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f12139w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f12140x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f12141y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f12142z;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f12143a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f12143a = sparseIntArray;
                sparseIntArray.append(i.f12531l2, 8);
                sparseIntArray.append(i.f12538m2, 9);
                sparseIntArray.append(i.f12552o2, 10);
                sparseIntArray.append(i.f12559p2, 11);
                sparseIntArray.append(i.f12601v2, 12);
                sparseIntArray.append(i.f12594u2, 13);
                sparseIntArray.append(i.f12411T1, 14);
                sparseIntArray.append(i.f12405S1, 15);
                sparseIntArray.append(i.f12393Q1, 16);
                sparseIntArray.append(i.f12417U1, 2);
                sparseIntArray.append(i.f12429W1, 3);
                sparseIntArray.append(i.f12423V1, 4);
                sparseIntArray.append(i.f12316D2, 49);
                sparseIntArray.append(i.f12322E2, 50);
                sparseIntArray.append(i.f12454a2, 5);
                sparseIntArray.append(i.f12461b2, 6);
                sparseIntArray.append(i.f12468c2, 7);
                sparseIntArray.append(i.f12460b1, 1);
                sparseIntArray.append(i.f12566q2, 17);
                sparseIntArray.append(i.f12573r2, 18);
                sparseIntArray.append(i.f12447Z1, 19);
                sparseIntArray.append(i.f12441Y1, 20);
                sparseIntArray.append(i.f12340H2, 21);
                sparseIntArray.append(i.f12358K2, 22);
                sparseIntArray.append(i.f12346I2, 23);
                sparseIntArray.append(i.f12328F2, 24);
                sparseIntArray.append(i.f12352J2, 25);
                sparseIntArray.append(i.f12334G2, 26);
                sparseIntArray.append(i.f12503h2, 29);
                sparseIntArray.append(i.f12608w2, 30);
                sparseIntArray.append(i.f12435X1, 44);
                sparseIntArray.append(i.f12517j2, 45);
                sparseIntArray.append(i.f12620y2, 46);
                sparseIntArray.append(i.f12510i2, 47);
                sparseIntArray.append(i.f12614x2, 48);
                sparseIntArray.append(i.f12381O1, 27);
                sparseIntArray.append(i.f12375N1, 28);
                sparseIntArray.append(i.f12626z2, 31);
                sparseIntArray.append(i.f12475d2, 32);
                sparseIntArray.append(i.f12304B2, 33);
                sparseIntArray.append(i.f12298A2, 34);
                sparseIntArray.append(i.f12310C2, 35);
                sparseIntArray.append(i.f12489f2, 36);
                sparseIntArray.append(i.f12482e2, 37);
                sparseIntArray.append(i.f12496g2, 38);
                sparseIntArray.append(i.f12524k2, 39);
                sparseIntArray.append(i.f12587t2, 40);
                sparseIntArray.append(i.f12545n2, 41);
                sparseIntArray.append(i.f12399R1, 42);
                sparseIntArray.append(i.f12387P1, 43);
                sparseIntArray.append(i.f12580s2, 51);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            int i10;
            super(context, attributeSet);
            this.f12102a = -1;
            this.f12104b = -1;
            this.f12106c = -1.0f;
            this.f12108d = -1;
            this.f12110e = -1;
            this.f12112f = -1;
            this.f12114g = -1;
            this.f12116h = -1;
            this.f12118i = -1;
            this.f12120j = -1;
            this.f12122k = -1;
            this.f12124l = -1;
            this.f12126m = -1;
            this.f12128n = 0;
            this.f12130o = 0.0f;
            this.f12132p = -1;
            this.f12133q = -1;
            this.f12134r = -1;
            this.f12135s = -1;
            this.f12136t = -1;
            this.f12137u = -1;
            this.f12138v = -1;
            this.f12139w = -1;
            this.f12140x = -1;
            this.f12141y = -1;
            this.f12142z = 0.5f;
            this.f12076A = 0.5f;
            this.f12077B = null;
            this.f12078C = 0.0f;
            this.f12079D = 1;
            this.f12080E = -1.0f;
            this.f12081F = -1.0f;
            this.f12082G = 0;
            this.f12083H = 0;
            this.f12084I = 0;
            this.f12085J = 0;
            this.f12086K = 0;
            this.f12087L = 0;
            this.f12088M = 0;
            this.f12089N = 0;
            this.f12090O = 1.0f;
            this.f12091P = 1.0f;
            this.f12092Q = -1;
            this.f12093R = -1;
            this.f12094S = -1;
            this.f12095T = false;
            this.f12096U = false;
            this.f12097V = null;
            this.f12098W = true;
            this.f12099X = true;
            this.f12100Y = false;
            this.f12101Z = false;
            this.f12103a0 = false;
            this.f12105b0 = false;
            this.f12107c0 = false;
            this.f12109d0 = -1;
            this.f12111e0 = -1;
            this.f12113f0 = -1;
            this.f12115g0 = -1;
            this.f12117h0 = -1;
            this.f12119i0 = -1;
            this.f12121j0 = 0.5f;
            this.f12129n0 = new p307x.e();
            this.f12131o0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f12453a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = a.f12143a.get(index);
                switch (i12) {
                    case 1:
                        this.f12094S = typedArrayObtainStyledAttributes.getInt(index, this.f12094S);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f12126m);
                        this.f12126m = resourceId;
                        if (resourceId == -1) {
                            this.f12126m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f12128n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12128n);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f12130o) % 360.0f;
                        this.f12130o = f10;
                        if (f10 < 0.0f) {
                            this.f12130o = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f12102a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12102a);
                        break;
                    case 6:
                        this.f12104b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12104b);
                        break;
                    case 7:
                        this.f12106c = typedArrayObtainStyledAttributes.getFloat(index, this.f12106c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12108d);
                        this.f12108d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f12108d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case Spacing.BLOCK /* 9 */:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12110e);
                        this.f12110e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f12110e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12112f);
                        this.f12112f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f12112f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12114g);
                        this.f12114g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f12114g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12116h);
                        this.f12116h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f12116h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12118i);
                        this.f12118i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f12118i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12120j);
                        this.f12120j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f12120j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12122k);
                        this.f12122k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f12122k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12124l);
                        this.f12124l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f12124l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12132p);
                        this.f12132p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f12132p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12133q);
                        this.f12133q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f12133q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12134r);
                        this.f12134r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f12134r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f12135s);
                        this.f12135s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f12135s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f12136t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12136t);
                        break;
                    case 22:
                        this.f12137u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12137u);
                        break;
                    case 23:
                        this.f12138v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12138v);
                        break;
                    case 24:
                        this.f12139w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12139w);
                        break;
                    case 25:
                        this.f12140x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12140x);
                        break;
                    case 26:
                        this.f12141y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12141y);
                        break;
                    case 27:
                        this.f12095T = typedArrayObtainStyledAttributes.getBoolean(index, this.f12095T);
                        break;
                    case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                        this.f12096U = typedArrayObtainStyledAttributes.getBoolean(index, this.f12096U);
                        break;
                    case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                        this.f12142z = typedArrayObtainStyledAttributes.getFloat(index, this.f12142z);
                        break;
                    case 30:
                        this.f12076A = typedArrayObtainStyledAttributes.getFloat(index, this.f12076A);
                        break;
                    case 31:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f12084I = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case com.amazon.c.a.a.c.f18035h /* 32 */:
                        int i14 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f12085J = i14;
                        if (i14 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f12086K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12086K);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f12086K) == -2) {
                                this.f12086K = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f12088M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12088M);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f12088M) == -2) {
                                this.f12088M = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f12090O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f12090O));
                        this.f12084I = 2;
                        break;
                    case 36:
                        try {
                            this.f12087L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12087L);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f12087L) == -2) {
                                this.f12087L = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f12089N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12089N);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f12089N) == -2) {
                                this.f12089N = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f12091P = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f12091P));
                        this.f12085J = 2;
                        break;
                    default:
                        switch (i12) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.f12077B = string;
                                this.f12078C = Float.NaN;
                                this.f12079D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.f12077B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i10 = 0;
                                    } else {
                                        String strSubstring = this.f12077B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.f12079D = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.f12079D = 1;
                                        }
                                        i10 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.f12077B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.f12077B.substring(i10);
                                        if (strSubstring2.length() > 0) {
                                            this.f12078C = Float.parseFloat(strSubstring2);
                                        }
                                    } else {
                                        String strSubstring3 = this.f12077B.substring(i10, iIndexOf2);
                                        String strSubstring4 = this.f12077B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f11 = Float.parseFloat(strSubstring3);
                                                float f12 = Float.parseFloat(strSubstring4);
                                                if (f11 > 0.0f && f12 > 0.0f) {
                                                    if (this.f12079D == 1) {
                                                        this.f12078C = Math.abs(f12 / f11);
                                                    } else {
                                                        this.f12078C = Math.abs(f11 / f12);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.f12080E = typedArrayObtainStyledAttributes.getFloat(index, this.f12080E);
                                break;
                            case 46:
                                this.f12081F = typedArrayObtainStyledAttributes.getFloat(index, this.f12081F);
                                break;
                            case 47:
                                this.f12082G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f12083H = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                                this.f12092Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12092Q);
                                break;
                            case 50:
                                this.f12093R = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12093R);
                                break;
                            case 51:
                                this.f12097V = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f12101Z = false;
            this.f12098W = true;
            this.f12099X = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f12095T) {
                this.f12098W = false;
                if (this.f12084I == 0) {
                    this.f12084I = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f12096U) {
                this.f12099X = false;
                if (this.f12085J == 0) {
                    this.f12085J = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f12098W = false;
                if (i10 == 0 && this.f12084I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f12095T = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f12099X = false;
                if (i11 == 0 && this.f12085J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f12096U = true;
                }
            }
            if (this.f12106c == -1.0f && this.f12102a == -1 && this.f12104b == -1) {
                return;
            }
            this.f12101Z = true;
            this.f12098W = true;
            this.f12099X = true;
            if (!(this.f12129n0 instanceof p307x.h)) {
                this.f12129n0 = new p307x.h();
            }
            ((p307x.h) this.f12129n0).R0(this.f12094S);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0062  */
        /* JADX WARN: Code duplicated, block: B:36:0x0074  */
        /* JADX WARN: Code duplicated, block: B:37:0x007c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x007e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0085 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0087  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f12113f0 = -1;
            this.f12115g0 = -1;
            this.f12109d0 = -1;
            this.f12111e0 = -1;
            this.f12117h0 = this.f12136t;
            this.f12119i0 = this.f12138v;
            float f10 = this.f12142z;
            this.f12121j0 = f10;
            int i17 = this.f12102a;
            this.f12123k0 = i17;
            int i18 = this.f12104b;
            this.f12125l0 = i18;
            float f11 = this.f12106c;
            this.f12127m0 = f11;
            if (z11) {
                int i19 = this.f12132p;
                if (i19 != -1) {
                    this.f12113f0 = i19;
                } else {
                    int i20 = this.f12133q;
                    if (i20 != -1) {
                        this.f12115g0 = i20;
                    } else {
                        i11 = this.f12134r;
                        if (i11 != -1) {
                            this.f12111e0 = i11;
                            z10 = true;
                        }
                        i12 = this.f12135s;
                        if (i12 != -1) {
                            this.f12109d0 = i12;
                            z10 = true;
                        }
                        i13 = this.f12140x;
                        if (i13 != -1) {
                            this.f12119i0 = i13;
                        }
                        i14 = this.f12141y;
                        if (i14 != -1) {
                            this.f12117h0 = i14;
                        }
                        if (z10) {
                            this.f12121j0 = 1.0f - f10;
                        }
                        if (this.f12101Z && this.f12094S == 1) {
                            if (f11 != -1.0f) {
                                this.f12127m0 = 1.0f - f11;
                                this.f12123k0 = -1;
                                this.f12125l0 = -1;
                            } else if (i17 != -1) {
                                this.f12125l0 = i17;
                                this.f12123k0 = -1;
                                this.f12127m0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f12123k0 = i18;
                                this.f12125l0 = -1;
                                this.f12127m0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f12134r;
                if (i11 != -1) {
                    this.f12111e0 = i11;
                    z10 = true;
                }
                i12 = this.f12135s;
                if (i12 != -1) {
                    this.f12109d0 = i12;
                    z10 = true;
                }
                i13 = this.f12140x;
                if (i13 != -1) {
                    this.f12119i0 = i13;
                }
                i14 = this.f12141y;
                if (i14 != -1) {
                    this.f12117h0 = i14;
                }
                if (z10) {
                    this.f12121j0 = 1.0f - f10;
                }
                if (this.f12101Z) {
                    if (f11 != -1.0f) {
                        this.f12127m0 = 1.0f - f11;
                        this.f12123k0 = -1;
                        this.f12125l0 = -1;
                    } else if (i17 != -1) {
                        this.f12125l0 = i17;
                        this.f12123k0 = -1;
                        this.f12127m0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f12123k0 = i18;
                        this.f12125l0 = -1;
                        this.f12127m0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f12132p;
                if (i21 != -1) {
                    this.f12111e0 = i21;
                }
                int i22 = this.f12133q;
                if (i22 != -1) {
                    this.f12109d0 = i22;
                }
                int i23 = this.f12134r;
                if (i23 != -1) {
                    this.f12113f0 = i23;
                }
                int i24 = this.f12135s;
                if (i24 != -1) {
                    this.f12115g0 = i24;
                }
                int i25 = this.f12140x;
                if (i25 != -1) {
                    this.f12117h0 = i25;
                }
                int i26 = this.f12141y;
                if (i26 != -1) {
                    this.f12119i0 = i26;
                }
            }
            if (this.f12134r == -1 && this.f12135s == -1 && this.f12133q == -1 && this.f12132p == -1) {
                int i27 = this.f12112f;
                if (i27 != -1) {
                    this.f12113f0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f12114g;
                    if (i28 != -1) {
                        this.f12115g0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f12108d;
                if (i29 != -1) {
                    this.f12109d0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f12110e;
                if (i30 != -1) {
                    this.f12111e0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f12102a = -1;
            this.f12104b = -1;
            this.f12106c = -1.0f;
            this.f12108d = -1;
            this.f12110e = -1;
            this.f12112f = -1;
            this.f12114g = -1;
            this.f12116h = -1;
            this.f12118i = -1;
            this.f12120j = -1;
            this.f12122k = -1;
            this.f12124l = -1;
            this.f12126m = -1;
            this.f12128n = 0;
            this.f12130o = 0.0f;
            this.f12132p = -1;
            this.f12133q = -1;
            this.f12134r = -1;
            this.f12135s = -1;
            this.f12136t = -1;
            this.f12137u = -1;
            this.f12138v = -1;
            this.f12139w = -1;
            this.f12140x = -1;
            this.f12141y = -1;
            this.f12142z = 0.5f;
            this.f12076A = 0.5f;
            this.f12077B = null;
            this.f12078C = 0.0f;
            this.f12079D = 1;
            this.f12080E = -1.0f;
            this.f12081F = -1.0f;
            this.f12082G = 0;
            this.f12083H = 0;
            this.f12084I = 0;
            this.f12085J = 0;
            this.f12086K = 0;
            this.f12087L = 0;
            this.f12088M = 0;
            this.f12089N = 0;
            this.f12090O = 1.0f;
            this.f12091P = 1.0f;
            this.f12092Q = -1;
            this.f12093R = -1;
            this.f12094S = -1;
            this.f12095T = false;
            this.f12096U = false;
            this.f12097V = null;
            this.f12098W = true;
            this.f12099X = true;
            this.f12100Y = false;
            this.f12101Z = false;
            this.f12103a0 = false;
            this.f12105b0 = false;
            this.f12107c0 = false;
            this.f12109d0 = -1;
            this.f12111e0 = -1;
            this.f12113f0 = -1;
            this.f12115g0 = -1;
            this.f12117h0 = -1;
            this.f12119i0 = -1;
            this.f12121j0 = 0.5f;
            this.f12129n0 = new p307x.e();
            this.f12131o0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f12102a = -1;
            this.f12104b = -1;
            this.f12106c = -1.0f;
            this.f12108d = -1;
            this.f12110e = -1;
            this.f12112f = -1;
            this.f12114g = -1;
            this.f12116h = -1;
            this.f12118i = -1;
            this.f12120j = -1;
            this.f12122k = -1;
            this.f12124l = -1;
            this.f12126m = -1;
            this.f12128n = 0;
            this.f12130o = 0.0f;
            this.f12132p = -1;
            this.f12133q = -1;
            this.f12134r = -1;
            this.f12135s = -1;
            this.f12136t = -1;
            this.f12137u = -1;
            this.f12138v = -1;
            this.f12139w = -1;
            this.f12140x = -1;
            this.f12141y = -1;
            this.f12142z = 0.5f;
            this.f12076A = 0.5f;
            this.f12077B = null;
            this.f12078C = 0.0f;
            this.f12079D = 1;
            this.f12080E = -1.0f;
            this.f12081F = -1.0f;
            this.f12082G = 0;
            this.f12083H = 0;
            this.f12084I = 0;
            this.f12085J = 0;
            this.f12086K = 0;
            this.f12087L = 0;
            this.f12088M = 0;
            this.f12089N = 0;
            this.f12090O = 1.0f;
            this.f12091P = 1.0f;
            this.f12092Q = -1;
            this.f12093R = -1;
            this.f12094S = -1;
            this.f12095T = false;
            this.f12096U = false;
            this.f12097V = null;
            this.f12098W = true;
            this.f12099X = true;
            this.f12100Y = false;
            this.f12101Z = false;
            this.f12103a0 = false;
            this.f12105b0 = false;
            this.f12107c0 = false;
            this.f12109d0 = -1;
            this.f12111e0 = -1;
            this.f12113f0 = -1;
            this.f12115g0 = -1;
            this.f12117h0 = -1;
            this.f12119i0 = -1;
            this.f12121j0 = 0.5f;
            this.f12129n0 = new p307x.e();
            this.f12131o0 = false;
        }
    }
}
