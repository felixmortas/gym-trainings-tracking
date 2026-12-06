package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.drawable.InsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.revenuecat.purchases.utils.EventsFileHelper;
import com.revenuecat.purchases.utils.PurchaseParamsValidator;
import com.swmansion.reanimated.BuildConfig;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f12194d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static SparseIntArray f12195e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f12196a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12197b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f12198c = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f12200b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f12201c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f12202d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0230e f12203e = new C0230e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap f12204f = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        public void d(int i10, ConstraintLayout.b bVar) {
            this.f12199a = i10;
            b bVar2 = this.f12202d;
            bVar2.f12246h = bVar.f12108d;
            bVar2.f12248i = bVar.f12110e;
            bVar2.f12250j = bVar.f12112f;
            bVar2.f12252k = bVar.f12114g;
            bVar2.f12253l = bVar.f12116h;
            bVar2.f12254m = bVar.f12118i;
            bVar2.f12255n = bVar.f12120j;
            bVar2.f12256o = bVar.f12122k;
            bVar2.f12257p = bVar.f12124l;
            bVar2.f12258q = bVar.f12132p;
            bVar2.f12259r = bVar.f12133q;
            bVar2.f12260s = bVar.f12134r;
            bVar2.f12261t = bVar.f12135s;
            bVar2.f12262u = bVar.f12142z;
            bVar2.f12263v = bVar.f12076A;
            bVar2.f12264w = bVar.f12077B;
            bVar2.f12265x = bVar.f12126m;
            bVar2.f12266y = bVar.f12128n;
            bVar2.f12267z = bVar.f12130o;
            bVar2.f12206A = bVar.f12092Q;
            bVar2.f12207B = bVar.f12093R;
            bVar2.f12208C = bVar.f12094S;
            bVar2.f12244g = bVar.f12106c;
            bVar2.f12240e = bVar.f12102a;
            bVar2.f12242f = bVar.f12104b;
            bVar2.f12236c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f12238d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f12209D = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f12210E = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f12211F = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f12212G = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f12221P = bVar.f12081F;
            bVar2.f12222Q = bVar.f12080E;
            bVar2.f12224S = bVar.f12083H;
            bVar2.f12223R = bVar.f12082G;
            bVar2.f12247h0 = bVar.f12095T;
            bVar2.f12249i0 = bVar.f12096U;
            bVar2.f12225T = bVar.f12084I;
            bVar2.f12226U = bVar.f12085J;
            bVar2.f12227V = bVar.f12088M;
            bVar2.f12228W = bVar.f12089N;
            bVar2.f12229X = bVar.f12086K;
            bVar2.f12230Y = bVar.f12087L;
            bVar2.f12231Z = bVar.f12090O;
            bVar2.f12233a0 = bVar.f12091P;
            bVar2.f12245g0 = bVar.f12097V;
            bVar2.f12216K = bVar.f12137u;
            bVar2.f12218M = bVar.f12139w;
            bVar2.f12215J = bVar.f12136t;
            bVar2.f12217L = bVar.f12138v;
            bVar2.f12220O = bVar.f12140x;
            bVar2.f12219N = bVar.f12141y;
            bVar2.f12213H = bVar.getMarginEnd();
            this.f12202d.f12214I = bVar.getMarginStart();
        }

        public void b(ConstraintLayout.b bVar) {
            b bVar2 = this.f12202d;
            bVar.f12108d = bVar2.f12246h;
            bVar.f12110e = bVar2.f12248i;
            bVar.f12112f = bVar2.f12250j;
            bVar.f12114g = bVar2.f12252k;
            bVar.f12116h = bVar2.f12253l;
            bVar.f12118i = bVar2.f12254m;
            bVar.f12120j = bVar2.f12255n;
            bVar.f12122k = bVar2.f12256o;
            bVar.f12124l = bVar2.f12257p;
            bVar.f12132p = bVar2.f12258q;
            bVar.f12133q = bVar2.f12259r;
            bVar.f12134r = bVar2.f12260s;
            bVar.f12135s = bVar2.f12261t;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f12209D;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f12210E;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f12211F;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f12212G;
            bVar.f12140x = bVar2.f12220O;
            bVar.f12141y = bVar2.f12219N;
            bVar.f12137u = bVar2.f12216K;
            bVar.f12139w = bVar2.f12218M;
            bVar.f12142z = bVar2.f12262u;
            bVar.f12076A = bVar2.f12263v;
            bVar.f12126m = bVar2.f12265x;
            bVar.f12128n = bVar2.f12266y;
            bVar.f12130o = bVar2.f12267z;
            bVar.f12077B = bVar2.f12264w;
            bVar.f12092Q = bVar2.f12206A;
            bVar.f12093R = bVar2.f12207B;
            bVar.f12081F = bVar2.f12221P;
            bVar.f12080E = bVar2.f12222Q;
            bVar.f12083H = bVar2.f12224S;
            bVar.f12082G = bVar2.f12223R;
            bVar.f12095T = bVar2.f12247h0;
            bVar.f12096U = bVar2.f12249i0;
            bVar.f12084I = bVar2.f12225T;
            bVar.f12085J = bVar2.f12226U;
            bVar.f12088M = bVar2.f12227V;
            bVar.f12089N = bVar2.f12228W;
            bVar.f12086K = bVar2.f12229X;
            bVar.f12087L = bVar2.f12230Y;
            bVar.f12090O = bVar2.f12231Z;
            bVar.f12091P = bVar2.f12233a0;
            bVar.f12094S = bVar2.f12208C;
            bVar.f12106c = bVar2.f12244g;
            bVar.f12102a = bVar2.f12240e;
            bVar.f12104b = bVar2.f12242f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f12236c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f12238d;
            String str = bVar2.f12245g0;
            if (str != null) {
                bVar.f12097V = str;
            }
            bVar.setMarginStart(bVar2.f12214I);
            bVar.setMarginEnd(this.f12202d.f12213H);
            bVar.a();
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f12202d.a(this.f12202d);
            aVar.f12201c.a(this.f12201c);
            aVar.f12200b.a(this.f12200b);
            aVar.f12203e.a(this.f12203e);
            aVar.f12199a = this.f12199a;
            return aVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private static SparseIntArray f12205k0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12238d;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int[] f12241e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f12243f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public String f12245g0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12232a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12234b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12240e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12242f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f12244g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12246h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12248i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f12250j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f12252k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f12253l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f12254m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12255n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f12256o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f12257p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f12258q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f12259r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f12260s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f12261t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f12262u = 0.5f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f12263v = 0.5f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f12264w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f12265x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f12266y = 0;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f12267z = 0.0f;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f12206A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f12207B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f12208C = -1;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f12209D = -1;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f12210E = -1;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f12211F = -1;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f12212G = -1;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f12213H = -1;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f12214I = -1;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f12215J = -1;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f12216K = -1;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f12217L = -1;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f12218M = -1;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f12219N = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f12220O = -1;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public float f12221P = -1.0f;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public float f12222Q = -1.0f;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f12223R = 0;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f12224S = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f12225T = 0;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f12226U = 0;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public int f12227V = -1;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public int f12228W = -1;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f12229X = -1;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public int f12230Y = -1;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public float f12231Z = 1.0f;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public float f12233a0 = 1.0f;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f12235b0 = -1;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f12237c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f12239d0 = -1;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f12247h0 = false;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f12249i0 = false;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f12251j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f12205k0 = sparseIntArray;
            sparseIntArray.append(i.f12401R3, 24);
            f12205k0.append(i.f12407S3, 25);
            f12205k0.append(i.f12419U3, 28);
            f12205k0.append(i.f12425V3, 29);
            f12205k0.append(i.f12456a4, 35);
            f12205k0.append(i.f12449Z3, 34);
            f12205k0.append(i.f12311C3, 4);
            f12205k0.append(i.f12305B3, 3);
            f12205k0.append(i.f12627z3, 1);
            f12205k0.append(i.f12491f4, 6);
            f12205k0.append(i.f12498g4, 7);
            f12205k0.append(i.f12353J3, 17);
            f12205k0.append(i.f12359K3, 18);
            f12205k0.append(i.f12365L3, 19);
            f12205k0.append(i.f12525k3, 26);
            f12205k0.append(i.f12431W3, 31);
            f12205k0.append(i.f12437X3, 32);
            f12205k0.append(i.f12347I3, 10);
            f12205k0.append(i.f12341H3, 9);
            f12205k0.append(i.f12519j4, 13);
            f12205k0.append(i.f12540m4, 16);
            f12205k0.append(i.f12526k4, 14);
            f12205k0.append(i.f12505h4, 11);
            f12205k0.append(i.f12533l4, 15);
            f12205k0.append(i.f12512i4, 12);
            f12205k0.append(i.f12477d4, 38);
            f12205k0.append(i.f12389P3, 37);
            f12205k0.append(i.f12383O3, 39);
            f12205k0.append(i.f12470c4, 40);
            f12205k0.append(i.f12377N3, 20);
            f12205k0.append(i.f12463b4, 36);
            f12205k0.append(i.f12335G3, 5);
            f12205k0.append(i.f12395Q3, 76);
            f12205k0.append(i.f12443Y3, 76);
            f12205k0.append(i.f12413T3, 76);
            f12205k0.append(i.f12299A3, 76);
            f12205k0.append(i.f12621y3, 76);
            f12205k0.append(i.f12546n3, 23);
            f12205k0.append(i.f12560p3, 27);
            f12205k0.append(i.f12574r3, 30);
            f12205k0.append(i.f12581s3, 8);
            f12205k0.append(i.f12553o3, 33);
            f12205k0.append(i.f12567q3, 2);
            f12205k0.append(i.f12532l3, 22);
            f12205k0.append(i.f12539m3, 21);
            f12205k0.append(i.f12317D3, 61);
            f12205k0.append(i.f12329F3, 62);
            f12205k0.append(i.f12323E3, 63);
            f12205k0.append(i.f12484e4, 69);
            f12205k0.append(i.f12371M3, 70);
            f12205k0.append(i.f12609w3, 71);
            f12205k0.append(i.f12595u3, 72);
            f12205k0.append(i.f12602v3, 73);
            f12205k0.append(i.f12615x3, 74);
            f12205k0.append(i.f12588t3, 75);
        }

        public void a(b bVar) {
            this.f12232a = bVar.f12232a;
            this.f12236c = bVar.f12236c;
            this.f12234b = bVar.f12234b;
            this.f12238d = bVar.f12238d;
            this.f12240e = bVar.f12240e;
            this.f12242f = bVar.f12242f;
            this.f12244g = bVar.f12244g;
            this.f12246h = bVar.f12246h;
            this.f12248i = bVar.f12248i;
            this.f12250j = bVar.f12250j;
            this.f12252k = bVar.f12252k;
            this.f12253l = bVar.f12253l;
            this.f12254m = bVar.f12254m;
            this.f12255n = bVar.f12255n;
            this.f12256o = bVar.f12256o;
            this.f12257p = bVar.f12257p;
            this.f12258q = bVar.f12258q;
            this.f12259r = bVar.f12259r;
            this.f12260s = bVar.f12260s;
            this.f12261t = bVar.f12261t;
            this.f12262u = bVar.f12262u;
            this.f12263v = bVar.f12263v;
            this.f12264w = bVar.f12264w;
            this.f12265x = bVar.f12265x;
            this.f12266y = bVar.f12266y;
            this.f12267z = bVar.f12267z;
            this.f12206A = bVar.f12206A;
            this.f12207B = bVar.f12207B;
            this.f12208C = bVar.f12208C;
            this.f12209D = bVar.f12209D;
            this.f12210E = bVar.f12210E;
            this.f12211F = bVar.f12211F;
            this.f12212G = bVar.f12212G;
            this.f12213H = bVar.f12213H;
            this.f12214I = bVar.f12214I;
            this.f12215J = bVar.f12215J;
            this.f12216K = bVar.f12216K;
            this.f12217L = bVar.f12217L;
            this.f12218M = bVar.f12218M;
            this.f12219N = bVar.f12219N;
            this.f12220O = bVar.f12220O;
            this.f12221P = bVar.f12221P;
            this.f12222Q = bVar.f12222Q;
            this.f12223R = bVar.f12223R;
            this.f12224S = bVar.f12224S;
            this.f12225T = bVar.f12225T;
            this.f12226U = bVar.f12226U;
            this.f12227V = bVar.f12227V;
            this.f12228W = bVar.f12228W;
            this.f12229X = bVar.f12229X;
            this.f12230Y = bVar.f12230Y;
            this.f12231Z = bVar.f12231Z;
            this.f12233a0 = bVar.f12233a0;
            this.f12235b0 = bVar.f12235b0;
            this.f12237c0 = bVar.f12237c0;
            this.f12239d0 = bVar.f12239d0;
            this.f12245g0 = bVar.f12245g0;
            int[] iArr = bVar.f12241e0;
            if (iArr != null) {
                this.f12241e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f12241e0 = null;
            }
            this.f12243f0 = bVar.f12243f0;
            this.f12247h0 = bVar.f12247h0;
            this.f12249i0 = bVar.f12249i0;
            this.f12251j0 = bVar.f12251j0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f12518j3);
            this.f12234b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f12205k0.get(index);
                if (i11 == 80) {
                    this.f12247h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f12247h0);
                } else if (i11 != 81) {
                    switch (i11) {
                        case 1:
                            this.f12257p = e.m(typedArrayObtainStyledAttributes, index, this.f12257p);
                            break;
                        case 2:
                            this.f12212G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12212G);
                            break;
                        case 3:
                            this.f12256o = e.m(typedArrayObtainStyledAttributes, index, this.f12256o);
                            break;
                        case 4:
                            this.f12255n = e.m(typedArrayObtainStyledAttributes, index, this.f12255n);
                            break;
                        case 5:
                            this.f12264w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f12206A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12206A);
                            break;
                        case 7:
                            this.f12207B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12207B);
                            break;
                        case 8:
                            this.f12213H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12213H);
                            break;
                        case Spacing.BLOCK /* 9 */:
                            this.f12261t = e.m(typedArrayObtainStyledAttributes, index, this.f12261t);
                            break;
                        case Spacing.BLOCK_END /* 10 */:
                            this.f12260s = e.m(typedArrayObtainStyledAttributes, index, this.f12260s);
                            break;
                        case Spacing.BLOCK_START /* 11 */:
                            this.f12218M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12218M);
                            break;
                        case 12:
                            this.f12219N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12219N);
                            break;
                        case 13:
                            this.f12215J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12215J);
                            break;
                        case 14:
                            this.f12217L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12217L);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            this.f12220O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12220O);
                            break;
                        case 16:
                            this.f12216K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12216K);
                            break;
                        case 17:
                            this.f12240e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12240e);
                            break;
                        case 18:
                            this.f12242f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12242f);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            this.f12244g = typedArrayObtainStyledAttributes.getFloat(index, this.f12244g);
                            break;
                        case 20:
                            this.f12262u = typedArrayObtainStyledAttributes.getFloat(index, this.f12262u);
                            break;
                        case 21:
                            this.f12238d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f12238d);
                            break;
                        case 22:
                            this.f12236c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f12236c);
                            break;
                        case 23:
                            this.f12209D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12209D);
                            break;
                        case 24:
                            this.f12246h = e.m(typedArrayObtainStyledAttributes, index, this.f12246h);
                            break;
                        case 25:
                            this.f12248i = e.m(typedArrayObtainStyledAttributes, index, this.f12248i);
                            break;
                        case 26:
                            this.f12208C = typedArrayObtainStyledAttributes.getInt(index, this.f12208C);
                            break;
                        case 27:
                            this.f12210E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12210E);
                            break;
                        case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                            this.f12250j = e.m(typedArrayObtainStyledAttributes, index, this.f12250j);
                            break;
                        case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                            this.f12252k = e.m(typedArrayObtainStyledAttributes, index, this.f12252k);
                            break;
                        case 30:
                            this.f12214I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12214I);
                            break;
                        case 31:
                            this.f12258q = e.m(typedArrayObtainStyledAttributes, index, this.f12258q);
                            break;
                        case com.amazon.c.a.a.c.f18035h /* 32 */:
                            this.f12259r = e.m(typedArrayObtainStyledAttributes, index, this.f12259r);
                            break;
                        case 33:
                            this.f12211F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12211F);
                            break;
                        case 34:
                            this.f12254m = e.m(typedArrayObtainStyledAttributes, index, this.f12254m);
                            break;
                        case 35:
                            this.f12253l = e.m(typedArrayObtainStyledAttributes, index, this.f12253l);
                            break;
                        case 36:
                            this.f12263v = typedArrayObtainStyledAttributes.getFloat(index, this.f12263v);
                            break;
                        case 37:
                            this.f12222Q = typedArrayObtainStyledAttributes.getFloat(index, this.f12222Q);
                            break;
                        case 38:
                            this.f12221P = typedArrayObtainStyledAttributes.getFloat(index, this.f12221P);
                            break;
                        case 39:
                            this.f12223R = typedArrayObtainStyledAttributes.getInt(index, this.f12223R);
                            break;
                        case 40:
                            this.f12224S = typedArrayObtainStyledAttributes.getInt(index, this.f12224S);
                            break;
                        default:
                            switch (i11) {
                                case 54:
                                    this.f12225T = typedArrayObtainStyledAttributes.getInt(index, this.f12225T);
                                    break;
                                case 55:
                                    this.f12226U = typedArrayObtainStyledAttributes.getInt(index, this.f12226U);
                                    break;
                                case 56:
                                    this.f12227V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12227V);
                                    break;
                                case 57:
                                    this.f12228W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12228W);
                                    break;
                                case 58:
                                    this.f12229X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12229X);
                                    break;
                                case 59:
                                    this.f12230Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12230Y);
                                    break;
                                default:
                                    switch (i11) {
                                        case 61:
                                            this.f12265x = e.m(typedArrayObtainStyledAttributes, index, this.f12265x);
                                            break;
                                        case 62:
                                            this.f12266y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12266y);
                                            break;
                                        case 63:
                                            this.f12267z = typedArrayObtainStyledAttributes.getFloat(index, this.f12267z);
                                            break;
                                        default:
                                            switch (i11) {
                                                case 69:
                                                    this.f12231Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f12233a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f12235b0 = typedArrayObtainStyledAttributes.getInt(index, this.f12235b0);
                                                    break;
                                                case 73:
                                                    this.f12237c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f12237c0);
                                                    break;
                                                case 74:
                                                    this.f12243f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f12251j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f12251j0);
                                                    break;
                                                case 76:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f12205k0.get(index));
                                                    break;
                                                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                                                    this.f12245g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f12205k0.get(index));
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f12249i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f12249i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static SparseIntArray f12268h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12269a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12270b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f12271c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12272d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12273e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f12274f = Float.NaN;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f12275g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f12268h = sparseIntArray;
            sparseIntArray.append(i.f12616x4, 1);
            f12268h.append(i.f12628z4, 2);
            f12268h.append(i.f12300A4, 3);
            f12268h.append(i.f12610w4, 4);
            f12268h.append(i.f12603v4, 5);
            f12268h.append(i.f12622y4, 6);
        }

        public void a(c cVar) {
            this.f12269a = cVar.f12269a;
            this.f12270b = cVar.f12270b;
            this.f12271c = cVar.f12271c;
            this.f12272d = cVar.f12272d;
            this.f12273e = cVar.f12273e;
            this.f12275g = cVar.f12275g;
            this.f12274f = cVar.f12274f;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f12596u4);
            this.f12269a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f12268h.get(index)) {
                    case 1:
                        this.f12275g = typedArrayObtainStyledAttributes.getFloat(index, this.f12275g);
                        break;
                    case 2:
                        this.f12272d = typedArrayObtainStyledAttributes.getInt(index, this.f12272d);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f12271c = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f12271c = p268u.a.f36072c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f12273e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f12270b = e.m(typedArrayObtainStyledAttributes, index, this.f12270b);
                        break;
                    case 6:
                        this.f12274f = typedArrayObtainStyledAttributes.getFloat(index, this.f12274f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12276a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12277b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12278c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f12279d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f12280e = Float.NaN;

        public void a(d dVar) {
            this.f12276a = dVar.f12276a;
            this.f12277b = dVar.f12277b;
            this.f12279d = dVar.f12279d;
            this.f12280e = dVar.f12280e;
            this.f12278c = dVar.f12278c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f12354J4);
            this.f12276a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f12366L4) {
                    this.f12279d = typedArrayObtainStyledAttributes.getFloat(index, this.f12279d);
                } else if (index == i.f12360K4) {
                    this.f12277b = typedArrayObtainStyledAttributes.getInt(index, this.f12277b);
                    this.f12277b = e.f12194d[this.f12277b];
                } else if (index == i.f12378N4) {
                    this.f12278c = typedArrayObtainStyledAttributes.getInt(index, this.f12278c);
                } else if (index == i.f12372M4) {
                    this.f12280e = typedArrayObtainStyledAttributes.getFloat(index, this.f12280e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$e, reason: collision with other inner class name */
    public static class C0230e {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static SparseIntArray f12281n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12282a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f12283b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f12284c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f12285d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f12286e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f12287f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f12288g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f12289h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f12290i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f12291j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f12292k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f12293l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f12294m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f12281n = sparseIntArray;
            sparseIntArray.append(i.f12506h5, 1);
            f12281n.append(i.f12513i5, 2);
            f12281n.append(i.f12520j5, 3);
            f12281n.append(i.f12492f5, 4);
            f12281n.append(i.f12499g5, 5);
            f12281n.append(i.f12464b5, 6);
            f12281n.append(i.f12471c5, 7);
            f12281n.append(i.f12478d5, 8);
            f12281n.append(i.f12485e5, 9);
            f12281n.append(i.f12527k5, 10);
            f12281n.append(i.f12534l5, 11);
        }

        public void a(C0230e c0230e) {
            this.f12282a = c0230e.f12282a;
            this.f12283b = c0230e.f12283b;
            this.f12284c = c0230e.f12284c;
            this.f12285d = c0230e.f12285d;
            this.f12286e = c0230e.f12286e;
            this.f12287f = c0230e.f12287f;
            this.f12288g = c0230e.f12288g;
            this.f12289h = c0230e.f12289h;
            this.f12290i = c0230e.f12290i;
            this.f12291j = c0230e.f12291j;
            this.f12292k = c0230e.f12292k;
            this.f12293l = c0230e.f12293l;
            this.f12294m = c0230e.f12294m;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f12457a5);
            this.f12282a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f12281n.get(index)) {
                    case 1:
                        this.f12283b = typedArrayObtainStyledAttributes.getFloat(index, this.f12283b);
                        break;
                    case 2:
                        this.f12284c = typedArrayObtainStyledAttributes.getFloat(index, this.f12284c);
                        break;
                    case 3:
                        this.f12285d = typedArrayObtainStyledAttributes.getFloat(index, this.f12285d);
                        break;
                    case 4:
                        this.f12286e = typedArrayObtainStyledAttributes.getFloat(index, this.f12286e);
                        break;
                    case 5:
                        this.f12287f = typedArrayObtainStyledAttributes.getFloat(index, this.f12287f);
                        break;
                    case 6:
                        this.f12288g = typedArrayObtainStyledAttributes.getDimension(index, this.f12288g);
                        break;
                    case 7:
                        this.f12289h = typedArrayObtainStyledAttributes.getDimension(index, this.f12289h);
                        break;
                    case 8:
                        this.f12290i = typedArrayObtainStyledAttributes.getDimension(index, this.f12290i);
                        break;
                    case Spacing.BLOCK /* 9 */:
                        this.f12291j = typedArrayObtainStyledAttributes.getDimension(index, this.f12291j);
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        this.f12292k = typedArrayObtainStyledAttributes.getDimension(index, this.f12292k);
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        this.f12293l = true;
                        this.f12294m = typedArrayObtainStyledAttributes.getDimension(index, this.f12294m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f12195e = sparseIntArray;
        sparseIntArray.append(i.f12592u0, 25);
        f12195e.append(i.f12599v0, 26);
        f12195e.append(i.f12612x0, 29);
        f12195e.append(i.f12618y0, 30);
        f12195e.append(i.f12320E0, 36);
        f12195e.append(i.f12314D0, 35);
        f12195e.append(i.f12466c0, 4);
        f12195e.append(i.f12459b0, 3);
        f12195e.append(i.f12445Z, 1);
        f12195e.append(i.f12368M0, 6);
        f12195e.append(i.f12374N0, 7);
        f12195e.append(i.f12515j0, 17);
        f12195e.append(i.f12522k0, 18);
        f12195e.append(i.f12529l0, 19);
        f12195e.append(i.f12577s, 27);
        f12195e.append(i.f12624z0, 32);
        f12195e.append(i.f12296A0, 33);
        f12195e.append(i.f12508i0, 10);
        f12195e.append(i.f12501h0, 9);
        f12195e.append(i.f12392Q0, 13);
        f12195e.append(i.f12410T0, 16);
        f12195e.append(i.f12398R0, 14);
        f12195e.append(i.f12380O0, 11);
        f12195e.append(i.f12404S0, 15);
        f12195e.append(i.f12386P0, 12);
        f12195e.append(i.f12338H0, 40);
        f12195e.append(i.f12578s0, 39);
        f12195e.append(i.f12571r0, 41);
        f12195e.append(i.f12332G0, 42);
        f12195e.append(i.f12564q0, 20);
        f12195e.append(i.f12326F0, 37);
        f12195e.append(i.f12494g0, 5);
        f12195e.append(i.f12585t0, 82);
        f12195e.append(i.f12308C0, 82);
        f12195e.append(i.f12606w0, 82);
        f12195e.append(i.f12452a0, 82);
        f12195e.append(i.f12439Y, 82);
        f12195e.append(i.f12611x, 24);
        f12195e.append(i.f12623z, 28);
        f12195e.append(i.f12361L, 31);
        f12195e.append(i.f12367M, 8);
        f12195e.append(i.f12617y, 34);
        f12195e.append(i.f12295A, 2);
        f12195e.append(i.f12598v, 23);
        f12195e.append(i.f12605w, 21);
        f12195e.append(i.f12591u, 22);
        f12195e.append(i.f12301B, 43);
        f12195e.append(i.f12379O, 44);
        f12195e.append(i.f12349J, 45);
        f12195e.append(i.f12355K, 46);
        f12195e.append(i.f12343I, 60);
        f12195e.append(i.f12331G, 47);
        f12195e.append(i.f12337H, 48);
        f12195e.append(i.f12307C, 49);
        f12195e.append(i.f12313D, 50);
        f12195e.append(i.f12319E, 51);
        f12195e.append(i.f12325F, 52);
        f12195e.append(i.f12373N, 53);
        f12195e.append(i.f12344I0, 54);
        f12195e.append(i.f12536m0, 55);
        f12195e.append(i.f12350J0, 56);
        f12195e.append(i.f12543n0, 57);
        f12195e.append(i.f12356K0, 58);
        f12195e.append(i.f12550o0, 59);
        f12195e.append(i.f12473d0, 61);
        f12195e.append(i.f12487f0, 62);
        f12195e.append(i.f12480e0, 63);
        f12195e.append(i.f12385P, 64);
        f12195e.append(i.f12434X0, 65);
        f12195e.append(i.f12421V, 66);
        f12195e.append(i.f12440Y0, 67);
        f12195e.append(i.f12422V0, 79);
        f12195e.append(i.f12584t, 38);
        f12195e.append(i.f12416U0, 68);
        f12195e.append(i.f12362L0, 69);
        f12195e.append(i.f12557p0, 70);
        f12195e.append(i.f12409T, 71);
        f12195e.append(i.f12397R, 72);
        f12195e.append(i.f12403S, 73);
        f12195e.append(i.f12415U, 74);
        f12195e.append(i.f12391Q, 75);
        f12195e.append(i.f12428W0, 76);
        f12195e.append(i.f12302B0, 77);
        f12195e.append(i.f12446Z0, 78);
        f12195e.append(i.f12433X, 80);
        f12195e.append(i.f12427W, 81);
    }

    private int[] h(View view, String str) {
        int iIntValue;
        Object objF;
        String[] strArrSplit = str.split(com.amazon.a.a.o.b.f.f17904a);
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = h.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objF = ((ConstraintLayout) view.getParent()).f(0, strTrim)) != null && (objF instanceof Integer)) {
                iIntValue = ((Integer) objF).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    private a i(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f12570r);
        n(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a j(int i10) {
        if (!this.f12198c.containsKey(Integer.valueOf(i10))) {
            this.f12198c.put(Integer.valueOf(i10), new a());
        }
        return (a) this.f12198c.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    private void n(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != i.f12584t && i.f12361L != index && i.f12367M != index) {
                aVar.f12201c.f12269a = true;
                aVar.f12202d.f12234b = true;
                aVar.f12200b.f12276a = true;
                aVar.f12203e.f12282a = true;
            }
            switch (f12195e.get(index)) {
                case 1:
                    b bVar = aVar.f12202d;
                    bVar.f12257p = m(typedArray, index, bVar.f12257p);
                    break;
                case 2:
                    b bVar2 = aVar.f12202d;
                    bVar2.f12212G = typedArray.getDimensionPixelSize(index, bVar2.f12212G);
                    break;
                case 3:
                    b bVar3 = aVar.f12202d;
                    bVar3.f12256o = m(typedArray, index, bVar3.f12256o);
                    break;
                case 4:
                    b bVar4 = aVar.f12202d;
                    bVar4.f12255n = m(typedArray, index, bVar4.f12255n);
                    break;
                case 5:
                    aVar.f12202d.f12264w = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f12202d;
                    bVar5.f12206A = typedArray.getDimensionPixelOffset(index, bVar5.f12206A);
                    break;
                case 7:
                    b bVar6 = aVar.f12202d;
                    bVar6.f12207B = typedArray.getDimensionPixelOffset(index, bVar6.f12207B);
                    break;
                case 8:
                    b bVar7 = aVar.f12202d;
                    bVar7.f12213H = typedArray.getDimensionPixelSize(index, bVar7.f12213H);
                    break;
                case Spacing.BLOCK /* 9 */:
                    b bVar8 = aVar.f12202d;
                    bVar8.f12261t = m(typedArray, index, bVar8.f12261t);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    b bVar9 = aVar.f12202d;
                    bVar9.f12260s = m(typedArray, index, bVar9.f12260s);
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    b bVar10 = aVar.f12202d;
                    bVar10.f12218M = typedArray.getDimensionPixelSize(index, bVar10.f12218M);
                    break;
                case 12:
                    b bVar11 = aVar.f12202d;
                    bVar11.f12219N = typedArray.getDimensionPixelSize(index, bVar11.f12219N);
                    break;
                case 13:
                    b bVar12 = aVar.f12202d;
                    bVar12.f12215J = typedArray.getDimensionPixelSize(index, bVar12.f12215J);
                    break;
                case 14:
                    b bVar13 = aVar.f12202d;
                    bVar13.f12217L = typedArray.getDimensionPixelSize(index, bVar13.f12217L);
                    break;
                case SentryLockReason.ANY /* 15 */:
                    b bVar14 = aVar.f12202d;
                    bVar14.f12220O = typedArray.getDimensionPixelSize(index, bVar14.f12220O);
                    break;
                case 16:
                    b bVar15 = aVar.f12202d;
                    bVar15.f12216K = typedArray.getDimensionPixelSize(index, bVar15.f12216K);
                    break;
                case 17:
                    b bVar16 = aVar.f12202d;
                    bVar16.f12240e = typedArray.getDimensionPixelOffset(index, bVar16.f12240e);
                    break;
                case 18:
                    b bVar17 = aVar.f12202d;
                    bVar17.f12242f = typedArray.getDimensionPixelOffset(index, bVar17.f12242f);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    b bVar18 = aVar.f12202d;
                    bVar18.f12244g = typedArray.getFloat(index, bVar18.f12244g);
                    break;
                case 20:
                    b bVar19 = aVar.f12202d;
                    bVar19.f12262u = typedArray.getFloat(index, bVar19.f12262u);
                    break;
                case 21:
                    b bVar20 = aVar.f12202d;
                    bVar20.f12238d = typedArray.getLayoutDimension(index, bVar20.f12238d);
                    break;
                case 22:
                    d dVar = aVar.f12200b;
                    dVar.f12277b = typedArray.getInt(index, dVar.f12277b);
                    d dVar2 = aVar.f12200b;
                    dVar2.f12277b = f12194d[dVar2.f12277b];
                    break;
                case 23:
                    b bVar21 = aVar.f12202d;
                    bVar21.f12236c = typedArray.getLayoutDimension(index, bVar21.f12236c);
                    break;
                case 24:
                    b bVar22 = aVar.f12202d;
                    bVar22.f12209D = typedArray.getDimensionPixelSize(index, bVar22.f12209D);
                    break;
                case 25:
                    b bVar23 = aVar.f12202d;
                    bVar23.f12246h = m(typedArray, index, bVar23.f12246h);
                    break;
                case 26:
                    b bVar24 = aVar.f12202d;
                    bVar24.f12248i = m(typedArray, index, bVar24.f12248i);
                    break;
                case 27:
                    b bVar25 = aVar.f12202d;
                    bVar25.f12208C = typedArray.getInt(index, bVar25.f12208C);
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    b bVar26 = aVar.f12202d;
                    bVar26.f12210E = typedArray.getDimensionPixelSize(index, bVar26.f12210E);
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    b bVar27 = aVar.f12202d;
                    bVar27.f12250j = m(typedArray, index, bVar27.f12250j);
                    break;
                case 30:
                    b bVar28 = aVar.f12202d;
                    bVar28.f12252k = m(typedArray, index, bVar28.f12252k);
                    break;
                case 31:
                    b bVar29 = aVar.f12202d;
                    bVar29.f12214I = typedArray.getDimensionPixelSize(index, bVar29.f12214I);
                    break;
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                    b bVar30 = aVar.f12202d;
                    bVar30.f12258q = m(typedArray, index, bVar30.f12258q);
                    break;
                case 33:
                    b bVar31 = aVar.f12202d;
                    bVar31.f12259r = m(typedArray, index, bVar31.f12259r);
                    break;
                case 34:
                    b bVar32 = aVar.f12202d;
                    bVar32.f12211F = typedArray.getDimensionPixelSize(index, bVar32.f12211F);
                    break;
                case 35:
                    b bVar33 = aVar.f12202d;
                    bVar33.f12254m = m(typedArray, index, bVar33.f12254m);
                    break;
                case 36:
                    b bVar34 = aVar.f12202d;
                    bVar34.f12253l = m(typedArray, index, bVar34.f12253l);
                    break;
                case 37:
                    b bVar35 = aVar.f12202d;
                    bVar35.f12263v = typedArray.getFloat(index, bVar35.f12263v);
                    break;
                case 38:
                    aVar.f12199a = typedArray.getResourceId(index, aVar.f12199a);
                    break;
                case 39:
                    b bVar36 = aVar.f12202d;
                    bVar36.f12222Q = typedArray.getFloat(index, bVar36.f12222Q);
                    break;
                case 40:
                    b bVar37 = aVar.f12202d;
                    bVar37.f12221P = typedArray.getFloat(index, bVar37.f12221P);
                    break;
                case 41:
                    b bVar38 = aVar.f12202d;
                    bVar38.f12223R = typedArray.getInt(index, bVar38.f12223R);
                    break;
                case 42:
                    b bVar39 = aVar.f12202d;
                    bVar39.f12224S = typedArray.getInt(index, bVar39.f12224S);
                    break;
                case 43:
                    d dVar3 = aVar.f12200b;
                    dVar3.f12279d = typedArray.getFloat(index, dVar3.f12279d);
                    break;
                case 44:
                    C0230e c0230e = aVar.f12203e;
                    c0230e.f12293l = true;
                    c0230e.f12294m = typedArray.getDimension(index, c0230e.f12294m);
                    break;
                case 45:
                    C0230e c0230e2 = aVar.f12203e;
                    c0230e2.f12284c = typedArray.getFloat(index, c0230e2.f12284c);
                    break;
                case 46:
                    C0230e c0230e3 = aVar.f12203e;
                    c0230e3.f12285d = typedArray.getFloat(index, c0230e3.f12285d);
                    break;
                case 47:
                    C0230e c0230e4 = aVar.f12203e;
                    c0230e4.f12286e = typedArray.getFloat(index, c0230e4.f12286e);
                    break;
                case 48:
                    C0230e c0230e5 = aVar.f12203e;
                    c0230e5.f12287f = typedArray.getFloat(index, c0230e5.f12287f);
                    break;
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    C0230e c0230e6 = aVar.f12203e;
                    c0230e6.f12288g = typedArray.getDimension(index, c0230e6.f12288g);
                    break;
                case 50:
                    C0230e c0230e7 = aVar.f12203e;
                    c0230e7.f12289h = typedArray.getDimension(index, c0230e7.f12289h);
                    break;
                case 51:
                    C0230e c0230e8 = aVar.f12203e;
                    c0230e8.f12290i = typedArray.getDimension(index, c0230e8.f12290i);
                    break;
                case 52:
                    C0230e c0230e9 = aVar.f12203e;
                    c0230e9.f12291j = typedArray.getDimension(index, c0230e9.f12291j);
                    break;
                case 53:
                    C0230e c0230e10 = aVar.f12203e;
                    c0230e10.f12292k = typedArray.getDimension(index, c0230e10.f12292k);
                    break;
                case 54:
                    b bVar40 = aVar.f12202d;
                    bVar40.f12225T = typedArray.getInt(index, bVar40.f12225T);
                    break;
                case 55:
                    b bVar41 = aVar.f12202d;
                    bVar41.f12226U = typedArray.getInt(index, bVar41.f12226U);
                    break;
                case 56:
                    b bVar42 = aVar.f12202d;
                    bVar42.f12227V = typedArray.getDimensionPixelSize(index, bVar42.f12227V);
                    break;
                case 57:
                    b bVar43 = aVar.f12202d;
                    bVar43.f12228W = typedArray.getDimensionPixelSize(index, bVar43.f12228W);
                    break;
                case 58:
                    b bVar44 = aVar.f12202d;
                    bVar44.f12229X = typedArray.getDimensionPixelSize(index, bVar44.f12229X);
                    break;
                case 59:
                    b bVar45 = aVar.f12202d;
                    bVar45.f12230Y = typedArray.getDimensionPixelSize(index, bVar45.f12230Y);
                    break;
                case 60:
                    C0230e c0230e11 = aVar.f12203e;
                    c0230e11.f12283b = typedArray.getFloat(index, c0230e11.f12283b);
                    break;
                case 61:
                    b bVar46 = aVar.f12202d;
                    bVar46.f12265x = m(typedArray, index, bVar46.f12265x);
                    break;
                case 62:
                    b bVar47 = aVar.f12202d;
                    bVar47.f12266y = typedArray.getDimensionPixelSize(index, bVar47.f12266y);
                    break;
                case 63:
                    b bVar48 = aVar.f12202d;
                    bVar48.f12267z = typedArray.getFloat(index, bVar48.f12267z);
                    break;
                case 64:
                    c cVar = aVar.f12201c;
                    cVar.f12270b = m(typedArray, index, cVar.f12270b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f12201c.f12271c = typedArray.getString(index);
                    } else {
                        aVar.f12201c.f12271c = p268u.a.f36072c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f12201c.f12273e = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f12201c;
                    cVar2.f12275g = typedArray.getFloat(index, cVar2.f12275g);
                    break;
                case 68:
                    d dVar4 = aVar.f12200b;
                    dVar4.f12280e = typedArray.getFloat(index, dVar4.f12280e);
                    break;
                case 69:
                    aVar.f12202d.f12231Z = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f12202d.f12233a0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f12202d;
                    bVar49.f12235b0 = typedArray.getInt(index, bVar49.f12235b0);
                    break;
                case 73:
                    b bVar50 = aVar.f12202d;
                    bVar50.f12237c0 = typedArray.getDimensionPixelSize(index, bVar50.f12237c0);
                    break;
                case 74:
                    aVar.f12202d.f12243f0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f12202d;
                    bVar51.f12251j0 = typedArray.getBoolean(index, bVar51.f12251j0);
                    break;
                case 76:
                    c cVar3 = aVar.f12201c;
                    cVar3.f12272d = typedArray.getInt(index, cVar3.f12272d);
                    break;
                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                    aVar.f12202d.f12245g0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f12200b;
                    dVar5.f12278c = typedArray.getInt(index, dVar5.f12278c);
                    break;
                case 79:
                    c cVar4 = aVar.f12201c;
                    cVar4.f12274f = typedArray.getFloat(index, cVar4.f12274f);
                    break;
                case EventsFileHelper.MAX_EVENT_PROPERTY_SIZE /* 80 */:
                    b bVar52 = aVar.f12202d;
                    bVar52.f12247h0 = typedArray.getBoolean(index, bVar52.f12247h0);
                    break;
                case 81:
                    b bVar53 = aVar.f12202d;
                    bVar53.f12249i0 = typedArray.getBoolean(index, bVar53.f12249i0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f12195e.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f12195e.get(index));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f12198c.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f12198c.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + p281v.a.a(childAt));
            } else {
                if (this.f12197b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f12198c.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = (a) this.f12198c.get(Integer.valueOf(id));
                        if (childAt instanceof androidx.constraintlayout.widget.a) {
                            aVar.f12202d.f12239d0 = 1;
                        }
                        int i11 = aVar.f12202d.f12239d0;
                        if (i11 != -1 && i11 == 1) {
                            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                            aVar2.setId(id);
                            aVar2.setType(aVar.f12202d.f12235b0);
                            aVar2.setMargin(aVar.f12202d.f12237c0);
                            aVar2.setAllowsGoneWidget(aVar.f12202d.f12251j0);
                            b bVar = aVar.f12202d;
                            int[] iArr = bVar.f12241e0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f12243f0;
                                if (str != null) {
                                    bVar.f12241e0 = h(aVar2, str);
                                    aVar2.setReferencedIds(aVar.f12202d.f12241e0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.b(bVar2);
                        if (z10) {
                            androidx.constraintlayout.widget.b.c(childAt, aVar.f12204f);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f12200b;
                        if (dVar.f12278c == 0) {
                            childAt.setVisibility(dVar.f12277b);
                        }
                        childAt.setAlpha(aVar.f12200b.f12279d);
                        childAt.setRotation(aVar.f12203e.f12283b);
                        childAt.setRotationX(aVar.f12203e.f12284c);
                        childAt.setRotationY(aVar.f12203e.f12285d);
                        childAt.setScaleX(aVar.f12203e.f12286e);
                        childAt.setScaleY(aVar.f12203e.f12287f);
                        if (!Float.isNaN(aVar.f12203e.f12288g)) {
                            childAt.setPivotX(aVar.f12203e.f12288g);
                        }
                        if (!Float.isNaN(aVar.f12203e.f12289h)) {
                            childAt.setPivotY(aVar.f12203e.f12289h);
                        }
                        childAt.setTranslationX(aVar.f12203e.f12290i);
                        childAt.setTranslationY(aVar.f12203e.f12291j);
                        childAt.setTranslationZ(aVar.f12203e.f12292k);
                        C0230e c0230e = aVar.f12203e;
                        if (c0230e.f12293l) {
                            childAt.setElevation(c0230e.f12294m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar3 = (a) this.f12198c.get(num);
            int i12 = aVar3.f12202d.f12239d0;
            if (i12 != -1 && i12 == 1) {
                androidx.constraintlayout.widget.a aVar4 = new androidx.constraintlayout.widget.a(constraintLayout.getContext());
                aVar4.setId(num.intValue());
                b bVar3 = aVar3.f12202d;
                int[] iArr2 = bVar3.f12241e0;
                if (iArr2 != null) {
                    aVar4.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar3.f12243f0;
                    if (str2 != null) {
                        bVar3.f12241e0 = h(aVar4, str2);
                        aVar4.setReferencedIds(aVar3.f12202d.f12241e0);
                    }
                }
                aVar4.setType(aVar3.f12202d.f12235b0);
                aVar4.setMargin(aVar3.f12202d.f12237c0);
                ConstraintLayout.b bVarC = constraintLayout.generateDefaultLayoutParams();
                aVar4.m();
                aVar3.b(bVarC);
                constraintLayout.addView(aVar4, bVarC);
            }
            if (aVar3.f12202d.f12232a) {
                View gVar = new g(constraintLayout.getContext());
                gVar.setId(num.intValue());
                ConstraintLayout.b bVarC2 = constraintLayout.generateDefaultLayoutParams();
                aVar3.b(bVarC2);
                constraintLayout.addView(gVar, bVarC2);
            }
        }
    }

    public void e(Context context, int i10) {
        f((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f12198c.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f12197b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f12198c.containsKey(Integer.valueOf(id))) {
                this.f12198c.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f12198c.get(Integer.valueOf(id));
            aVar.f12204f = androidx.constraintlayout.widget.b.a(this.f12196a, childAt);
            aVar.d(id, bVar);
            aVar.f12200b.f12277b = childAt.getVisibility();
            aVar.f12200b.f12279d = childAt.getAlpha();
            aVar.f12203e.f12283b = childAt.getRotation();
            aVar.f12203e.f12284c = childAt.getRotationX();
            aVar.f12203e.f12285d = childAt.getRotationY();
            aVar.f12203e.f12286e = childAt.getScaleX();
            aVar.f12203e.f12287f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                C0230e c0230e = aVar.f12203e;
                c0230e.f12288g = pivotX;
                c0230e.f12289h = pivotY;
            }
            aVar.f12203e.f12290i = childAt.getTranslationX();
            aVar.f12203e.f12291j = childAt.getTranslationY();
            aVar.f12203e.f12292k = childAt.getTranslationZ();
            C0230e c0230e2 = aVar.f12203e;
            if (c0230e2.f12293l) {
                c0230e2.f12294m = childAt.getElevation();
            }
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                aVar.f12202d.f12251j0 = aVar2.n();
                aVar.f12202d.f12241e0 = aVar2.getReferencedIds();
                aVar.f12202d.f12235b0 = aVar2.getType();
                aVar.f12202d.f12237c0 = aVar2.getMargin();
            }
        }
    }

    public void g(int i10, int i11, int i12, float f10) {
        b bVar = j(i10).f12202d;
        bVar.f12265x = i11;
        bVar.f12266y = i12;
        bVar.f12267z = f10;
    }

    public void k(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarI = i(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarI.f12202d.f12232a = true;
                    }
                    this.f12198c.put(Integer.valueOf(aVarI.f12199a), aVarI);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    public void l(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarI = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        switch (xmlPullParser.getName()) {
                            case "Constraint":
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case "Guideline":
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser));
                                b bVar = aVarI.f12202d;
                                bVar.f12232a = true;
                                bVar.f12234b = true;
                                break;
                            case "Barrier":
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser));
                                aVarI.f12202d.f12239d0 = 1;
                                break;
                            case "PropertySet":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f12200b.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Transform":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f12203e.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Layout":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f12202d.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Motion":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f12201c.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "CustomAttribute":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                androidx.constraintlayout.widget.b.b(context, xmlPullParser, aVarI.f12204f);
                                break;
                                break;
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name = xmlPullParser.getName();
                        if ("ConstraintSet".equals(name)) {
                            return;
                        }
                        if (name.equalsIgnoreCase("Constraint")) {
                            this.f12198c.put(Integer.valueOf(aVarI.f12199a), aVarI);
                            aVarI = null;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
