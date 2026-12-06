package androidx.media3.ui;

import C1.C0705a;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class H extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1239a f15195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f15196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f15197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0705a f15198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f15199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f15201g;

    class a extends WebView {
        a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15203a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f15203a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15203a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15203a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public H(Context context) {
        this(context, null);
    }

    private static int b(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i10 = b.f15203a[alignment.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "center" : ViewProps.END;
        }
        return ViewProps.START;
    }

    private static String d(C0705a c0705a) {
        int i10 = c0705a.f1196d;
        if (i10 == 1) {
            return N.H("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", AbstractC1240b.b(c0705a.f1197e));
        }
        if (i10 == 2) {
            return N.H("0.1em 0.12em 0.15em %s", AbstractC1240b.b(c0705a.f1197e));
        }
        if (i10 != 3) {
            return i10 != 4 ? "unset" : N.H("-0.05em -0.05em 0.15em %s", AbstractC1240b.b(c0705a.f1197e));
        }
        return N.H("0.06em 0.08em 0.15em %s", AbstractC1240b.b(c0705a.f1197e));
    }

    private String e(int i10, float f10) {
        float f11 = F.f(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return f11 == -3.4028235E38f ? "unset" : N.H("%.2fpx", Float.valueOf(f11 / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    private static String h(p178n0.a aVar) {
        float f10 = aVar.f32357q;
        if (f10 == 0.0f) {
            return "";
        }
        int i10 = aVar.f32356p;
        return N.H("%s(%.2fdeg)", (i10 == 2 || i10 == 1) ? "skewY" : "skewX", Float.valueOf(f10));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:28:0x0109  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124  */
    /* JADX WARN: Code duplicated, block: B:32:0x0127  */
    /* JADX WARN: Code duplicated, block: B:35:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x013e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0148  */
    /* JADX WARN: Code duplicated, block: B:43:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x015c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0186  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fa  */
    private void i() {
        float f10;
        String strH;
        int iB;
        boolean z10;
        String str;
        float f11;
        String strH2;
        int i10;
        int i11;
        String str2;
        String str3;
        Object obj;
        String str4;
        z.b bVarA;
        Layout.Alignment alignment;
        String str5;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        float f12 = 1.2f;
        sb2.append(N.H("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", AbstractC1240b.b(this.f15198d.f1193a), e(this.f15200f, this.f15199e), Float.valueOf(1.2f), d(this.f15198d)));
        HashMap map = new HashMap();
        map.put(AbstractC1240b.a("default_bg"), N.H("background-color:%s;", AbstractC1240b.b(this.f15198d.f1194b)));
        int i12 = 0;
        while (i12 < this.f15197c.size()) {
            p178n0.a aVar = (p178n0.a) this.f15197c.get(i12);
            float f13 = aVar.f32348h;
            float f14 = f13 != -3.4028235E38f ? f13 * 100.0f : 50.0f;
            int iB2 = b(aVar.f32349i);
            float f15 = aVar.f32345e;
            float f16 = f12;
            if (f15 != -3.4028235E38f) {
                if (aVar.f32346f != 1) {
                    String strH3 = N.H("%.2f%%", Float.valueOf(f15 * 100.0f));
                    iB = aVar.f32356p == 1 ? -b(aVar.f32347g) : b(aVar.f32347g);
                    f10 = -3.4028235E38f;
                    str = strH3;
                    z10 = false;
                } else {
                    f10 = -3.4028235E38f;
                    if (f15 >= 0.0f) {
                        strH = N.H("%.2fem", Float.valueOf(f15 * f16));
                        z10 = false;
                        iB = 0;
                    } else {
                        strH = N.H("%.2fem", Float.valueOf(((-f15) - 1.0f) * f16));
                        iB = 0;
                        z10 = true;
                    }
                }
                f11 = aVar.f32350j;
                if (f11 != f10) {
                    strH2 = N.H("%.2f%%", Float.valueOf(f11 * 100.0f));
                } else {
                    strH2 = "fit-content";
                }
                String str6 = strH2;
                String strC = c(aVar.f32342b);
                String strF = f(aVar.f32356p);
                String strE = e(aVar.f32354n, aVar.f32355o);
                if (aVar.f32352l) {
                    i10 = aVar.f32353m;
                } else {
                    i10 = this.f15198d.f1195c;
                }
                String strB = AbstractC1240b.b(i10);
                i11 = aVar.f32356p;
                str2 = ViewProps.RIGHT;
                if (i11 != 1) {
                    if (z10) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                } else if (i11 != 2) {
                    str3 = z10 ? ViewProps.BOTTOM : "top";
                    obj = "left";
                } else {
                    if (!z10) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                }
                if (i11 != 2 || i11 == 1) {
                    str4 = "height";
                    int i13 = iB;
                    iB = iB2;
                    iB2 = i13;
                } else {
                    str4 = "width";
                }
                String str7 = str4;
                bVarA = z.a(aVar.f32341a, getContext().getResources().getDisplayMetrics().density);
                for (String str8 : map.keySet()) {
                    str5 = (String) map.put(str8, (String) map.get(str8));
                    if (str5 != null || str5.equals(map.get(str8))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    AbstractC2240a.g(z11);
                }
                sb2.append(N.H("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str3, str, str7, str6, strC, strF, strE, strB, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
                sb2.append(N.H("<span class='%s'>", "default_bg"));
                alignment = aVar.f32343c;
                if (alignment != null) {
                    sb2.append(N.H("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                    sb2.append(bVarA.f15439a);
                    sb2.append("</span>");
                } else {
                    sb2.append(bVarA.f15439a);
                }
                sb2.append("</span>");
                sb2.append("</div>");
                i12++;
                f12 = f16;
            } else {
                f10 = -3.4028235E38f;
                strH = N.H("%.2f%%", Float.valueOf((1.0f - this.f15201g) * 100.0f));
                iB = -100;
                z10 = false;
            }
            str = strH;
            f11 = aVar.f32350j;
            if (f11 != f10) {
                strH2 = N.H("%.2f%%", Float.valueOf(f11 * 100.0f));
            } else {
                strH2 = "fit-content";
            }
            String str9 = strH2;
            String strC2 = c(aVar.f32342b);
            String strF2 = f(aVar.f32356p);
            String strE2 = e(aVar.f32354n, aVar.f32355o);
            if (aVar.f32352l) {
                i10 = aVar.f32353m;
            } else {
                i10 = this.f15198d.f1195c;
            }
            String strB2 = AbstractC1240b.b(i10);
            i11 = aVar.f32356p;
            str2 = ViewProps.RIGHT;
            if (i11 != 1) {
                if (z10) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            } else if (i11 != 2) {
                str3 = z10 ? ViewProps.BOTTOM : "top";
                obj = "left";
            } else {
                if (!z10) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            }
            if (i11 != 2) {
                str4 = "height";
                int i14 = iB;
                iB = iB2;
                iB2 = i14;
            } else {
                str4 = "height";
                int i15 = iB;
                iB = iB2;
                iB2 = i15;
            }
            String str10 = str4;
            bVarA = z.a(aVar.f32341a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str5 = (String) map.put(str8, (String) map.get(str8));
                if (str5 != null) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                AbstractC2240a.g(z11);
            }
            sb2.append(N.H("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str3, str, str10, str9, strC2, strF2, strE2, strB2, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
            sb2.append(N.H("<span class='%s'>", "default_bg"));
            alignment = aVar.f32343c;
            if (alignment != null) {
                sb2.append(N.H("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                sb2.append(bVarA.f15439a);
                sb2.append("</span>");
            } else {
                sb2.append(bVarA.f15439a);
            }
            sb2.append("</span>");
            sb2.append("</div>");
            i12++;
            f12 = f16;
        }
        sb2.append("</div></body></html>");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("<html><head><style>");
        for (String str11 : map.keySet()) {
            sb3.append(str11);
            sb3.append("{");
            sb3.append((String) map.get(str11));
            sb3.append("}");
        }
        sb3.append("</style></head>");
        sb2.insert(0, sb3.toString());
        this.f15196b.loadData(Base64.encodeToString(sb2.toString().getBytes(K6.d.f4284c), 1), "text/html", "base64");
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List list, C0705a c0705a, float f10, int i10, float f11) {
        this.f15198d = c0705a;
        this.f15199e = f10;
        this.f15200f = i10;
        this.f15201g = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            p178n0.a aVar = (p178n0.a) list.get(i11);
            if (aVar.f32344d != null) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        if (!this.f15197c.isEmpty() || !arrayList2.isEmpty()) {
            this.f15197c = arrayList2;
            i();
        }
        this.f15195a.a(arrayList, c0705a, f10, i10, f11);
        invalidate();
    }

    public void g() {
        this.f15196b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f15197c.isEmpty()) {
            return;
        }
        i();
    }

    public H(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15197c = Collections.EMPTY_LIST;
        this.f15198d = C0705a.f1192g;
        this.f15199e = 0.0533f;
        this.f15200f = 0;
        this.f15201g = 0.08f;
        C1239a c1239a = new C1239a(context, attributeSet);
        this.f15195a = c1239a;
        a aVar = new a(context, attributeSet);
        this.f15196b = aVar;
        aVar.setBackgroundColor(0);
        addView(c1239a);
        addView(aVar);
    }
}
