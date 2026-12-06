package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC1099b0;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f11245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f11246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f11247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f11248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f11249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f11250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f11251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f11252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11253j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC1099b0.r0(this, new C1072b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p098h.j.f29148a);
        this.f11248e = typedArrayObtainStyledAttributes.getDrawable(p098h.j.f29153b);
        this.f11249f = typedArrayObtainStyledAttributes.getDrawable(p098h.j.f29163d);
        this.f11253j = typedArrayObtainStyledAttributes.getDimensionPixelSize(p098h.j.f29193j, -1);
        boolean z10 = true;
        if (getId() == p098h.f.f28953I) {
            this.f11251h = true;
            this.f11250g = typedArrayObtainStyledAttributes.getDrawable(p098h.j.f29158c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f11251h ? this.f11248e != null || this.f11249f != null : this.f11250g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f11248e;
        if (drawable != null && drawable.isStateful()) {
            this.f11248e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f11249f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f11249f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f11250g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f11250g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f11245b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f11248e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f11249f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f11250g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f11246c = findViewById(p098h.f.f28962a);
        this.f11247d = findViewById(p098h.f.f28968g);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f11244a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[PHI: r1
      0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f11245b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f11251h) {
            Drawable drawable2 = this.f11250g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f11248e != null) {
                if (this.f11246c.getVisibility() == 0) {
                    this.f11248e.setBounds(this.f11246c.getLeft(), this.f11246c.getTop(), this.f11246c.getRight(), this.f11246c.getBottom());
                } else {
                    View view2 = this.f11247d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f11248e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f11248e.setBounds(this.f11247d.getLeft(), this.f11247d.getTop(), this.f11247d.getRight(), this.f11247d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f11252i = z13;
            if (!z13 || (drawable = this.f11249f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iA;
        int i12;
        if (this.f11246c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f11253j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), androidx.customview.widget.a.INVALID_ID);
        }
        super.onMeasure(i10, i11);
        if (this.f11246c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f11245b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f11246c)) {
            iA = !b(this.f11247d) ? a(this.f11247d) : 0;
        } else {
            iA = a(this.f11246c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f11245b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : ViewDefaults.NUMBER_OF_LINES));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f11248e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f11248e);
        }
        this.f11248e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f11246c;
            if (view != null) {
                this.f11248e.setBounds(view.getLeft(), this.f11246c.getTop(), this.f11246c.getRight(), this.f11246c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f11251h ? !(this.f11248e != null || this.f11249f != null) : this.f11250g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f11250g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f11250g);
        }
        this.f11250g = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f11251h && (drawable2 = this.f11250g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f11251h ? !(this.f11248e != null || this.f11249f != null) : this.f11250g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f11249f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f11249f);
        }
        this.f11249f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f11252i && (drawable2 = this.f11249f) != null) {
                drawable2.setBounds(this.f11245b.getLeft(), this.f11245b.getTop(), this.f11245b.getRight(), this.f11245b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f11251h ? !(this.f11248e != null || this.f11249f != null) : this.f11250g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(Z z10) {
        View view = this.f11245b;
        if (view != null) {
            removeView(view);
        }
        this.f11245b = z10;
    }

    public void setTransitioning(boolean z10) {
        this.f11244a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f11248e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f11249f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f11250g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f11248e && !this.f11251h) {
            return true;
        }
        if (drawable == this.f11249f && this.f11252i) {
            return true;
        }
        return (drawable == this.f11250g && this.f11251h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
