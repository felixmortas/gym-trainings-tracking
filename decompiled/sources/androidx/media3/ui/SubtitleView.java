package androidx.media3.ui;

import C1.C0705a;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f15242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0705a f15243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f15245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f15246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f15248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f15250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f15251j;

    interface a {
        void a(List list, C0705a c0705a, float f10, int i10, float f11);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15242a = Collections.EMPTY_LIST;
        this.f15243b = C0705a.f1192g;
        this.f15244c = 0;
        this.f15245d = 0.0533f;
        this.f15246e = 0.08f;
        this.f15247f = true;
        this.f15248g = true;
        C1239a c1239a = new C1239a(context);
        this.f15250i = c1239a;
        this.f15251j = c1239a;
        addView(c1239a);
        this.f15249h = 1;
    }

    private p178n0.a a(p178n0.a aVar) {
        n0.a.b bVarA = aVar.a();
        if (!this.f15247f) {
            F.c(bVarA);
        } else if (!this.f15248g) {
            F.d(bVarA);
        }
        return bVarA.a();
    }

    private void d(int i10, float f10) {
        this.f15244c = i10;
        this.f15245d = f10;
        g();
    }

    private void g() {
        this.f15250i.a(getCuesWithStylingPreferencesApplied(), this.f15243b, this.f15245d, this.f15244c, this.f15246e);
    }

    private List<p178n0.a> getCuesWithStylingPreferencesApplied() {
        if (this.f15247f && this.f15248g) {
            return this.f15242a;
        }
        ArrayList arrayList = new ArrayList(this.f15242a.size());
        for (int i10 = 0; i10 < this.f15242a.size(); i10++) {
            arrayList.add(a((p178n0.a) this.f15242a.get(i10)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C0705a getUserCaptionStyle() {
        if (isInEditMode()) {
            return C0705a.f1192g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? C0705a.f1192g : C0705a.a(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T t10) {
        removeView(this.f15251j);
        View view = this.f15251j;
        if (view instanceof H) {
            ((H) view).g();
        }
        this.f15251j = t10;
        this.f15250i = t10;
        addView(t10);
    }

    public void b(int i10, float f10) {
        Context context = getContext();
        d(2, TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public void c(float f10, boolean z10) {
        d(z10 ? 1 : 0, f10);
    }

    public void e() {
        setStyle(getUserCaptionStyle());
    }

    public void f() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f15248g = z10;
        g();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f15247f = z10;
        g();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f15246e = f10;
        g();
    }

    public void setCues(List<p178n0.a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f15242a = list;
        g();
    }

    public void setFractionalTextSize(float f10) {
        c(f10, false);
    }

    public void setStyle(C0705a c0705a) {
        this.f15243b = c0705a;
        g();
    }

    public void setViewType(int i10) {
        if (this.f15249h == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new C1239a(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new H(getContext()));
        }
        this.f15249h = i10;
    }
}
