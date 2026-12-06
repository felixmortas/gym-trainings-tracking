package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.g0;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f11024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f11025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButton f11026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f11027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CheckBox f11028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f11029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f11030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f11031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f11032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f11033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f11035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11036m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f11037n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11038o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayoutInflater f11039p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11040q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28840A);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f11032i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void d() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(p098h.g.f28995h, (ViewGroup) this, false);
        this.f11028e = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(p098h.g.f28996i, (ViewGroup) this, false);
        this.f11025b = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(p098h.g.f28998k, (ViewGroup) this, false);
        this.f11026c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f11039p == null) {
            this.f11039p = LayoutInflater.from(getContext());
        }
        return this.f11039p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f11030g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f11031h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f11031h.getLayoutParams();
        rect.top += this.f11031h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(i iVar, int i10) {
        this.f11024a = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.i(this));
        setCheckable(iVar.isCheckable());
        h(iVar.A(), iVar.g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f11024a;
    }

    public void h(boolean z10, char c10) {
        int i10 = (z10 && this.f11024a.A()) ? 0 : 8;
        if (i10 == 0) {
            this.f11029f.setText(this.f11024a.h());
        }
        if (this.f11029f.getVisibility() != i10) {
            this.f11029f.setVisibility(i10);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        AbstractC1099b0.r0(this, this.f11033j);
        TextView textView = (TextView) findViewById(p098h.f.f28958N);
        this.f11027d = textView;
        int i10 = this.f11034k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f11035l, i10);
        }
        this.f11029f = (TextView) findViewById(p098h.f.f28951G);
        ImageView imageView = (ImageView) findViewById(p098h.f.f28954J);
        this.f11030g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f11037n);
        }
        this.f11031h = (ImageView) findViewById(p098h.f.f28980s);
        this.f11032i = (LinearLayout) findViewById(p098h.f.f28974m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f11025b != null && this.f11036m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f11025b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f11026c == null && this.f11028e == null) {
            return;
        }
        if (this.f11024a.m()) {
            if (this.f11026c == null) {
                g();
            }
            compoundButton = this.f11026c;
            view = this.f11028e;
        } else {
            if (this.f11028e == null) {
                d();
            }
            compoundButton = this.f11028e;
            view = this.f11026c;
        }
        if (z10) {
            compoundButton.setChecked(this.f11024a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f11028e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f11026c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f11024a.m()) {
            if (this.f11026c == null) {
                g();
            }
            compoundButton = this.f11026c;
        } else {
            if (this.f11028e == null) {
                d();
            }
            compoundButton = this.f11028e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f11040q = z10;
        this.f11036m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f11031h;
        if (imageView != null) {
            imageView.setVisibility((this.f11038o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f11024a.z() || this.f11040q;
        if (z10 || this.f11036m) {
            ImageView imageView = this.f11025b;
            if (imageView == null && drawable == null && !this.f11036m) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f11036m) {
                this.f11025b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f11025b;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f11025b.getVisibility() != 0) {
                this.f11025b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f11027d.getVisibility() != 8) {
                this.f11027d.setVisibility(8);
            }
        } else {
            this.f11027d.setText(charSequence);
            if (this.f11027d.getVisibility() != 0) {
                this.f11027d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        g0 g0VarV = g0.v(getContext(), attributeSet, p098h.j.f29122T1, i10, 0);
        this.f11033j = g0VarV.g(p098h.j.f29130V1);
        this.f11034k = g0VarV.n(p098h.j.f29126U1, -1);
        this.f11036m = g0VarV.a(p098h.j.f29134W1, false);
        this.f11035l = context;
        this.f11037n = g0VarV.g(p098h.j.f29138X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, p098h.a.f28875x, 0);
        this.f11038o = typedArrayObtainStyledAttributes.hasValue(0);
        g0VarV.w();
        typedArrayObtainStyledAttributes.recycle();
    }
}
