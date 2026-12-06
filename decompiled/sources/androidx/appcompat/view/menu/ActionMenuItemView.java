package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C;
import androidx.appcompat.widget.Q;
import androidx.appcompat.widget.l0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C implements n.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f11009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f11010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f11011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g.b f11012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Q f11013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b f11014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11019k;

    private class a extends Q {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.Q
        public p b() {
            b bVar = ActionMenuItemView.this.f11014f;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.Q
        protected boolean c() {
            p pVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            g.b bVar = actionMenuItemView.f11012d;
            return bVar != null && bVar.d(actionMenuItemView.f11009a) && (pVarB = b()) != null && pVarB.isShowing();
        }
    }

    public static abstract class b {
        public abstract p a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    private void h() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f11010b);
        if (this.f11011c != null && (!this.f11009a.B() || (!this.f11015g && !this.f11016h))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f11010b : null);
        CharSequence contentDescription = this.f11009a.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z12 ? null : this.f11009a.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f11009a.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            l0.a(this, z12 ? null : this.f11009a.getTitle());
        } else {
            l0.a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return f();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return f() && this.f11009a.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(i iVar, int i10) {
        this.f11009a = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.i(this));
        setId(iVar.getItemId());
        setVisibility(iVar.isVisible() ? 0 : 8);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f11013e == null) {
            this.f11013e = new a();
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean e() {
        return true;
    }

    public boolean f() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f11009a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g.b bVar = this.f11012d;
        if (bVar != null) {
            bVar.d(this.f11009a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f11015g = g();
        h();
    }

    @Override // androidx.appcompat.widget.C, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        boolean zF = f();
        if (zF && (i12 = this.f11018j) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f11017i) : this.f11017i;
        if (mode != 1073741824 && this.f11017i > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i11);
        }
        if (zF || this.f11011c == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f11011c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Q q10;
        if (this.f11009a.hasSubMenu() && (q10 = this.f11013e) != null && q10.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f11016h != z10) {
            this.f11016h = z10;
            i iVar = this.f11009a;
            if (iVar != null) {
                iVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f11011c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f11019k;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(g.b bVar) {
        this.f11012d = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f11018j = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f11014f = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f11010b = charSequence;
        h();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f11015g = g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p098h.j.f29253v, i10, 0);
        this.f11017i = typedArrayObtainStyledAttributes.getDimensionPixelSize(p098h.j.f29258w, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f11019k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f11018j = -1;
        setSaveEnabled(false);
    }
}
