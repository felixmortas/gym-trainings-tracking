package M;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f4592d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f4593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4594b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4595c = -1;

    public static class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final a f4596A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final a f4597B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final a f4598C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final a f4599D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final a f4600E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final a f4601F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final a f4602G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final a f4603H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static final a f4604I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public static final a f4605J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public static final a f4606K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final a f4607L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public static final a f4608M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public static final a f4609N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public static final a f4610O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public static final a f4611P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public static final a f4612Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public static final a f4613R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public static final a f4614S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public static final a f4615T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public static final a f4616U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public static final a f4617V;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f4618e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f4619f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f4620g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f4621h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f4622i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f4623j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f4624k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f4625l = new a(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f4626m = new a(256, (CharSequence) null, D.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f4627n = new a(512, (CharSequence) null, D.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f4628o = new a(1024, (CharSequence) null, D.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f4629p = new a(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE, (CharSequence) null, D.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f4630q = new a(4096, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f4631r = new a(8192, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f4632s = new a(16384, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f4633t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f4634u = new a(65536, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f4635v = new a(131072, (CharSequence) null, D.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f4636w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f4637x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f4638y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f4639z = new a(2097152, (CharSequence) null, D.h.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f4640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class f4642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final D f4643d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            f4596A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f4597B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, D.e.class);
            f4598C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f4599D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f4600E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f4601F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f4602G = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f4603H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f4604I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f4605J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f4606K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f4607L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, D.f.class);
            f4608M = new a(i10 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, D.d.class);
            f4609N = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f4610O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f4611P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f4612Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f4613R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f4614S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f4615T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f4616U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f4617V = new a(i10 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public a a(CharSequence charSequence, D d10) {
            return new a(null, this.f4641b, charSequence, d10, this.f4642c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f4640a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f4640a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f4643d == null) {
                return false;
            }
            Class cls = this.f4642c;
            if (cls != null) {
                try {
                    android.support.v4.media.session.b.a(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    throw null;
                } catch (Exception e10) {
                    Class cls2 = this.f4642c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e10);
                }
            }
            return this.f4643d.a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f4640a;
            if (obj2 == null) {
                return aVar.f4640a == null;
            }
            return obj2.equals(aVar.f4640a);
        }

        public int hashCode() {
            Object obj = this.f4640a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strJ = A.j(this.f4641b);
            if (strJ.equals("ACTION_UNKNOWN") && c() != null) {
                strJ = c().toString();
            }
            sb2.append(strJ);
            return sb2.toString();
        }

        public a(int i10, CharSequence charSequence, D d10) {
            this(null, i10, charSequence, d10, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, D d10, Class cls) {
            this.f4641b = i10;
            this.f4643d = d10;
            if (obj == null) {
                this.f4640a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f4640a = obj;
            }
            this.f4642c = cls;
        }
    }

    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f4644a;

        e(Object obj) {
            this.f4644a = obj;
        }

        public static e a(int i10, int i11, boolean z10) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static e b(int i10, int i11, boolean z10, int i12) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f4645a;

        f(Object obj) {
            this.f4645a = obj;
        }

        public static f a(int i10, int i11, int i12, int i13, boolean z10) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10));
        }

        public static f b(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f4646a;

        g(Object obj) {
            this.f4646a = obj;
        }

        public static g d(int i10, float f10, float f11, float f12) {
            return new g(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }

        public float a() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f4646a).getCurrent();
        }

        public float b() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f4646a).getMax();
        }

        public float c() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f4646a).getMin();
        }
    }

    private A(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f4593a = accessibilityNodeInfo;
    }

    private SparseArray C(View view) {
        return (SparseArray) view.getTag(A.c.f17I);
    }

    private boolean I() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int J(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i10)).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = f4592d;
        f4592d = i11 + 1;
        return i11;
    }

    public static A Y0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new A(accessibilityNodeInfo);
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    public static A e0() {
        return Y0(AccessibilityNodeInfo.obtain());
    }

    public static A f0(A a10) {
        return Y0(AccessibilityNodeInfo.obtain(a10.f4593a));
    }

    private void g() {
        this.f4593a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f4593a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f4593a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f4593a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    public static A g0(View view) {
        return Y0(AccessibilityNodeInfo.obtain(view));
    }

    private List h(String str) {
        ArrayList<Integer> integerArrayList = this.f4593a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f4593a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    static String j(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case com.amazon.c.a.a.c.f18035h /* 32 */:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case CipherStorageKeystoreAesGcm.IV.TAG_LENGTH /* 128 */:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE /* 2048 */:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private void k0(View view) {
        SparseArray sparseArrayC = C(view);
        if (sparseArrayC != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < sparseArrayC.size(); i10++) {
                if (((WeakReference) sparseArrayC.valueAt(i10)).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                sparseArrayC.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    private boolean l(int i10) {
        Bundle bundleW = w();
        return bundleW != null && (bundleW.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    private void m0(int i10, boolean z10) {
        Bundle bundleW = w();
        if (bundleW != null) {
            int i11 = bundleW.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleW.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    public static ClickableSpan[] r(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray z(View view) {
        SparseArray sparseArrayC = C(view);
        if (sparseArrayC != null) {
            return sparseArrayC;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(A.c.f17I, sparseArray);
        return sparseArray;
    }

    public CharSequence A() {
        return this.f4593a.getPackageName();
    }

    public void A0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4593a.setHeading(z10);
        } else {
            m0(2, z10);
        }
    }

    public g B() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.f4593a.getRangeInfo();
        if (rangeInfo != null) {
            return new g(rangeInfo);
        }
        return null;
    }

    public void B0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4593a.setHintText(charSequence);
        } else {
            this.f4593a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public void C0(View view) {
        this.f4593a.setLabelFor(view);
    }

    public CharSequence D() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f4593a) : this.f4593a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void D0(View view) {
        this.f4593a.setLabeledBy(view);
    }

    public CharSequence E() {
        if (!I()) {
            return this.f4593a.getText();
        }
        List listH = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listH2 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listH3 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listH4 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f4593a.getText(), 0, this.f4593a.getText().length()));
        for (int i10 = 0; i10 < listH.size(); i10++) {
            spannableString.setSpan(new C0809a(((Integer) listH4.get(i10)).intValue(), this, w().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listH.get(i10)).intValue(), ((Integer) listH2.get(i10)).intValue(), ((Integer) listH3.get(i10)).intValue());
        }
        return spannableString;
    }

    public void E0(int i10) {
        this.f4593a.setMaxTextLength(i10);
    }

    public CharSequence F() {
        return Build.VERSION.SDK_INT >= 28 ? this.f4593a.getTooltipText() : this.f4593a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void F0(CharSequence charSequence) {
        this.f4593a.setPackageName(charSequence);
    }

    public String G() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f4593a) : this.f4593a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void G0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4593a.setPaneTitle(charSequence);
        } else {
            this.f4593a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public String H() {
        return this.f4593a.getViewIdResourceName();
    }

    public void H0(View view) {
        this.f4594b = -1;
        this.f4593a.setParent(view);
    }

    public void I0(View view, int i10) {
        this.f4594b = i10;
        this.f4593a.setParent(view, i10);
    }

    public void J0(g gVar) {
        this.f4593a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gVar.f4646a);
    }

    public boolean K() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f4593a) : l(64);
    }

    public void K0(CharSequence charSequence) {
        this.f4593a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public boolean L() {
        return this.f4593a.isAccessibilityFocused();
    }

    public void L0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4593a.setScreenReaderFocusable(z10);
        } else {
            m0(1, z10);
        }
    }

    public boolean M() {
        return this.f4593a.isCheckable();
    }

    public void M0(boolean z10) {
        this.f4593a.setScrollable(z10);
    }

    public boolean N() {
        return this.f4593a.isChecked();
    }

    public void N0(boolean z10) {
        this.f4593a.setSelected(z10);
    }

    public boolean O() {
        return this.f4593a.isClickable();
    }

    public void O0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4593a.setShowingHintText(z10);
        } else {
            m0(4, z10);
        }
    }

    public boolean P() {
        return this.f4593a.isContextClickable();
    }

    public void P0(View view) {
        this.f4595c = -1;
        this.f4593a.setSource(view);
    }

    public boolean Q() {
        return this.f4593a.isEnabled();
    }

    public void Q0(View view, int i10) {
        this.f4595c = i10;
        this.f4593a.setSource(view, i10);
    }

    public boolean R() {
        return this.f4593a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public void R0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f4593a, charSequence);
        } else {
            this.f4593a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean S() {
        return this.f4593a.isFocusable();
    }

    public void S0(CharSequence charSequence) {
        this.f4593a.setText(charSequence);
    }

    public boolean T() {
        return this.f4593a.isFocused();
    }

    public void T0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4593a.setTooltipText(charSequence);
        } else {
            this.f4593a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", charSequence);
        }
    }

    public boolean U() {
        return l(67108864);
    }

    public void U0(View view) {
        this.f4593a.setTraversalAfter(view);
    }

    public boolean V() {
        return this.f4593a.isImportantForAccessibility();
    }

    public void V0(String str) {
        this.f4593a.setViewIdResourceName(str);
    }

    public boolean W() {
        return this.f4593a.isLongClickable();
    }

    public void W0(boolean z10) {
        this.f4593a.setVisibleToUser(z10);
    }

    public boolean X() {
        return this.f4593a.isPassword();
    }

    public AccessibilityNodeInfo X0() {
        return this.f4593a;
    }

    public boolean Y() {
        return Build.VERSION.SDK_INT >= 28 ? this.f4593a.isScreenReaderFocusable() : l(1);
    }

    public boolean Z() {
        return this.f4593a.isScrollable();
    }

    public void a(int i10) {
        this.f4593a.addAction(i10);
    }

    public boolean a0() {
        return this.f4593a.isSelected();
    }

    public void b(a aVar) {
        this.f4593a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f4640a);
    }

    public boolean b0() {
        return Build.VERSION.SDK_INT >= 26 ? this.f4593a.isShowingHintText() : l(4);
    }

    public void c(View view) {
        this.f4593a.addChild(view);
    }

    public boolean c0() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f4593a) : l(8388608);
    }

    public void d(View view, int i10) {
        this.f4593a.addChild(view, i10);
    }

    public boolean d0() {
        return this.f4593a.isVisibleToUser();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4593a;
        if (accessibilityNodeInfo == null) {
            if (a10.f4593a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(a10.f4593a)) {
            return false;
        }
        return this.f4595c == a10.f4595c && this.f4594b == a10.f4594b;
    }

    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            g();
            k0(view);
            ClickableSpan[] clickableSpanArrR = r(charSequence);
            if (clickableSpanArrR == null || clickableSpanArrR.length <= 0) {
                return;
            }
            w().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", A.c.f29a);
            SparseArray sparseArrayZ = z(view);
            for (int i10 = 0; i10 < clickableSpanArrR.length; i10++) {
                int iJ = J(clickableSpanArrR[i10], sparseArrayZ);
                sparseArrayZ.put(iJ, new WeakReference(clickableSpanArrR[i10]));
                e(clickableSpanArrR[i10], (Spanned) charSequence, iJ);
            }
        }
    }

    public boolean h0(int i10, Bundle bundle) {
        return this.f4593a.performAction(i10, bundle);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4593a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public List i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f4593a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public boolean j0(a aVar) {
        return this.f4593a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f4640a);
    }

    public int k() {
        return this.f4593a.getActions();
    }

    public void l0(boolean z10) {
        this.f4593a.setAccessibilityFocused(z10);
    }

    public void m(Rect rect) {
        this.f4593a.getBoundsInParent(rect);
    }

    public void n(Rect rect) {
        this.f4593a.getBoundsInScreen(rect);
    }

    public void n0(Rect rect) {
        this.f4593a.setBoundsInParent(rect);
    }

    public void o(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f4593a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f4593a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void o0(Rect rect) {
        this.f4593a.setBoundsInScreen(rect);
    }

    public int p() {
        return this.f4593a.getChildCount();
    }

    public void p0(boolean z10) {
        this.f4593a.setCheckable(z10);
    }

    public CharSequence q() {
        return this.f4593a.getClassName();
    }

    public void q0(boolean z10) {
        this.f4593a.setChecked(z10);
    }

    public void r0(CharSequence charSequence) {
        this.f4593a.setClassName(charSequence);
    }

    public e s() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.f4593a.getCollectionInfo();
        if (collectionInfo != null) {
            return new e(collectionInfo);
        }
        return null;
    }

    public void s0(boolean z10) {
        this.f4593a.setClickable(z10);
    }

    public CharSequence t() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f4593a) : this.f4593a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void t0(Object obj) {
        this.f4593a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f4644a);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m(rect);
        sb2.append("; boundsInParent: " + rect);
        n(rect);
        sb2.append("; boundsInScreen: " + rect);
        o(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(A());
        sb2.append("; className: ");
        sb2.append(q());
        sb2.append("; text: ");
        sb2.append(E());
        sb2.append("; error: ");
        sb2.append(v());
        sb2.append("; maxTextLength: ");
        sb2.append(y());
        sb2.append("; stateDescription: ");
        sb2.append(D());
        sb2.append("; contentDescription: ");
        sb2.append(u());
        sb2.append("; tooltipText: ");
        sb2.append(F());
        sb2.append("; viewIdResName: ");
        sb2.append(H());
        sb2.append("; uniqueId: ");
        sb2.append(G());
        sb2.append("; checkable: ");
        sb2.append(M());
        sb2.append("; checked: ");
        sb2.append(N());
        sb2.append("; fieldRequired: ");
        sb2.append(R());
        sb2.append("; focusable: ");
        sb2.append(S());
        sb2.append("; focused: ");
        sb2.append(T());
        sb2.append("; selected: ");
        sb2.append(a0());
        sb2.append("; clickable: ");
        sb2.append(O());
        sb2.append("; longClickable: ");
        sb2.append(W());
        sb2.append("; contextClickable: ");
        sb2.append(P());
        sb2.append("; enabled: ");
        sb2.append(Q());
        sb2.append("; password: ");
        sb2.append(X());
        sb2.append("; scrollable: " + Z());
        sb2.append("; containerTitle: ");
        sb2.append(t());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(U());
        sb2.append("; importantForAccessibility: ");
        sb2.append(V());
        sb2.append("; visible: ");
        sb2.append(d0());
        sb2.append("; isTextSelectable: ");
        sb2.append(c0());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(K());
        sb2.append("; [");
        List listI = i();
        for (int i10 = 0; i10 < listI.size(); i10++) {
            a aVar = (a) listI.get(i10);
            String strJ = j(aVar.b());
            if (strJ.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strJ = aVar.c().toString();
            }
            sb2.append(strJ);
            if (i10 != listI.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public CharSequence u() {
        return this.f4593a.getContentDescription();
    }

    public void u0(Object obj) {
        this.f4593a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f4645a);
    }

    public CharSequence v() {
        return this.f4593a.getError();
    }

    public void v0(CharSequence charSequence) {
        this.f4593a.setContentDescription(charSequence);
    }

    public Bundle w() {
        return this.f4593a.getExtras();
    }

    public void w0(boolean z10) {
        this.f4593a.setEnabled(z10);
    }

    public CharSequence x() {
        return Build.VERSION.SDK_INT >= 26 ? this.f4593a.getHintText() : this.f4593a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY");
    }

    public void x0(CharSequence charSequence) {
        this.f4593a.setError(charSequence);
    }

    public int y() {
        return this.f4593a.getMaxTextLength();
    }

    public void y0(boolean z10) {
        this.f4593a.setFocusable(z10);
    }

    public void z0(boolean z10) {
        this.f4593a.setFocused(z10);
    }

    public void i0() {
    }
}
