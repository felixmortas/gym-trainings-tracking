package com.yalantis.ucrop;

import Q9.i;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.J;
import androidx.activity.r;
import androidx.appcompat.app.AbstractC1068a;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.I;
import androidx.core.view.L0;
import androidx.transition.AbstractC1263k;
import androidx.transition.C1253a;
import androidx.transition.t;
import com.revenuecat.purchases.strings.OfferingStrings;
import com.yalantis.ucrop.UCropActivity;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class UCropActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Bitmap.CompressFormat f27150D = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f27162i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private UCropView f27164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private GestureCropImageView f27165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private OverlayView f27166m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ViewGroup f27167n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ViewGroup f27168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ViewGroup f27169p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ViewGroup f27170q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ViewGroup f27171r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ViewGroup f27172s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f27174u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f27175v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f27176w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AbstractC1263k f27177x;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f27163j = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f27173t = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Bitmap.CompressFormat f27178y = f27150D;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f27179z = 90;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int[] f27151A = {1, 2, 3};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private com.yalantis.ucrop.view.b.InterfaceC0516b f27152B = new a();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final View.OnClickListener f27153C = new g();

    class a implements com.yalantis.ucrop.view.b.InterfaceC0516b {
        a() {
        }

        @Override // com.yalantis.ucrop.view.b.InterfaceC0516b
        public void a() {
            UCropActivity.this.f27164k.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.f27176w.setClickable(false);
            UCropActivity.this.f27163j = false;
            UCropActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // com.yalantis.ucrop.view.b.InterfaceC0516b
        public void b(Exception exc) {
            UCropActivity.this.X(exc);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.view.b.InterfaceC0516b
        public void c(float f10) {
            UCropActivity.this.Z(f10);
        }

        @Override // com.yalantis.ucrop.view.b.InterfaceC0516b
        public void d(float f10) {
            UCropActivity.this.T(f10);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.f27165l.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).g(view.isSelected()));
            UCropActivity.this.f27165l.z();
            if (view.isSelected()) {
                return;
            }
            for (ViewGroup viewGroup : UCropActivity.this.f27173t) {
                viewGroup.setSelected(viewGroup == view);
            }
        }
    }

    class c implements HorizontalProgressWheelView.a {
        c() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a() {
            UCropActivity.this.f27165l.z();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void b() {
            UCropActivity.this.f27165l.t();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void c(float f10, float f11) {
            UCropActivity.this.f27165l.x(f10 / 42.0f);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.Q();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.R(90);
        }
    }

    class f implements HorizontalProgressWheelView.a {
        f() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a() {
            UCropActivity.this.f27165l.z();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void b() {
            UCropActivity.this.f27165l.t();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void c(float f10, float f11) {
            if (f10 > 0.0f) {
                UCropActivity.this.f27165l.C(UCropActivity.this.f27165l.getCurrentScale() + (f10 * ((UCropActivity.this.f27165l.getMaxScale() - UCropActivity.this.f27165l.getMinScale()) / 15000.0f)));
            } else {
                UCropActivity.this.f27165l.E(UCropActivity.this.f27165l.getCurrentScale() + (f10 * ((UCropActivity.this.f27165l.getMaxScale() - UCropActivity.this.f27165l.getMinScale()) / 15000.0f)));
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.isSelected()) {
                return;
            }
            UCropActivity.this.b0(view.getId());
        }
    }

    class h implements N9.a {
        h() {
        }

        @Override // N9.a
        public void a(Uri uri, int i10, int i11, int i12, int i13) {
            UCropActivity uCropActivity = UCropActivity.this;
            uCropActivity.Y(uri, uCropActivity.f27165l.getTargetAspectRatio(), i10, i11, i12, i13);
            UCropActivity.this.finish();
        }

        @Override // N9.a
        public void b(Throwable th) {
            UCropActivity.this.X(th);
            UCropActivity.this.finish();
        }
    }

    static {
        androidx.appcompat.app.g.J(true);
    }

    public static /* synthetic */ L0 A(int i10, View view, L0 l10) {
        C.d dVarF = l10.f(L0.n.g());
        view.setPaddingRelative(dVarF.f900a, 0, dVarF.f902c, dVarF.f903d);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i11 = i10 + dVarF.f903d;
        if (layoutParams.height != i11) {
            layoutParams.height = i11;
            view.setLayoutParams(layoutParams);
        }
        return l10;
    }

    private void L() {
        if (this.f27176w == null) {
            this.f27176w = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, M9.d.f4834t);
            this.f27176w.setLayoutParams(layoutParams);
            this.f27176w.setClickable(true);
        }
        ((RelativeLayout) findViewById(M9.d.f4838x)).addView(this.f27176w);
    }

    private void M(int i10) {
        t.a((ViewGroup) findViewById(M9.d.f4838x), this.f27177x);
        this.f27169p.findViewById(M9.d.f4833s).setVisibility(i10 == M9.d.f4830p ? 0 : 8);
        this.f27167n.findViewById(M9.d.f4831q).setVisibility(i10 == M9.d.f4828n ? 0 : 8);
        this.f27168o.findViewById(M9.d.f4832r).setVisibility(i10 == M9.d.f4829o ? 0 : 8);
    }

    private void O() {
        UCropView uCropView = (UCropView) findViewById(M9.d.f4836v);
        this.f27164k = uCropView;
        this.f27165l = uCropView.getCropImageView();
        this.f27166m = this.f27164k.getOverlayView();
        this.f27165l.setTransformImageListener(this.f27152B);
        ((ImageView) findViewById(M9.d.f4817c)).setColorFilter(this.f27161h, PorterDuff.Mode.SRC_ATOP);
        findViewById(M9.d.f4837w).setBackgroundColor(this.f27158e);
        if (this.f27162i) {
            return;
        }
        ((RelativeLayout.LayoutParams) findViewById(M9.d.f4837w).getLayoutParams()).bottomMargin = 0;
        findViewById(M9.d.f4837w).requestLayout();
    }

    private void P(Intent intent) {
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat compressFormatValueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (compressFormatValueOf == null) {
            compressFormatValueOf = f27150D;
        }
        this.f27178y = compressFormatValueOf;
        this.f27179z = intent.getIntExtra("com.yalantis.ucrop.CompressionQuality", 90);
        int[] intArrayExtra = intent.getIntArrayExtra("com.yalantis.ucrop.AllowedGestures");
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.f27151A = intArrayExtra;
        }
        this.f27165l.setMaxBitmapSize(intent.getIntExtra("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f27165l.setMaxScaleMultiplier(intent.getFloatExtra("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f27165l.setImageToWrapCropBoundsAnimDuration(intent.getIntExtra("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f27166m.setFreestyleCropEnabled(intent.getBooleanExtra("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f27166m.setDimmedColor(intent.getIntExtra("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(M9.a.f4792e)));
        this.f27166m.setCircleDimmedLayer(intent.getBooleanExtra("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f27166m.setShowCropFrame(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropFrame", true));
        this.f27166m.setCropFrameColor(intent.getIntExtra("com.yalantis.ucrop.CropFrameColor", getResources().getColor(M9.a.f4790c)));
        this.f27166m.setCropFrameStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(M9.b.f4800a)));
        this.f27166m.setShowCropGrid(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropGrid", true));
        this.f27166m.setCropGridRowCount(intent.getIntExtra("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f27166m.setCropGridColumnCount(intent.getIntExtra("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f27166m.setCropGridColor(intent.getIntExtra("com.yalantis.ucrop.CropGridColor", getResources().getColor(M9.a.f4791d)));
        this.f27166m.setCropGridCornerColor(intent.getIntExtra("com.yalantis.ucrop.CropGridCornerColor", getResources().getColor(M9.a.f4791d)));
        this.f27166m.setCropGridStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(M9.b.f4801b)));
        float floatExtra = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioX", -1.0f);
        float floatExtra2 = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioY", -1.0f);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (floatExtra >= 0.0f && floatExtra2 >= 0.0f) {
            ViewGroup viewGroup = this.f27167n;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            float f10 = floatExtra / floatExtra2;
            this.f27165l.setTargetAspectRatio(Float.isNaN(f10) ? 0.0f : f10);
        } else if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
            this.f27165l.setTargetAspectRatio(0.0f);
        } else {
            float fJ = ((O9.a) parcelableArrayListExtra.get(intExtra)).j() / ((O9.a) parcelableArrayListExtra.get(intExtra)).o();
            this.f27165l.setTargetAspectRatio(Float.isNaN(fJ) ? 0.0f : fJ);
        }
        int intExtra2 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
        int intExtra3 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
        if (intExtra2 <= 0 || intExtra3 <= 0) {
            return;
        }
        this.f27165l.setMaxResultImageSizeX(intExtra2);
        this.f27165l.setMaxResultImageSizeY(intExtra3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        GestureCropImageView gestureCropImageView = this.f27165l;
        gestureCropImageView.x(-gestureCropImageView.getCurrentAngle());
        this.f27165l.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(int i10) {
        this.f27165l.x(i10);
        this.f27165l.z();
    }

    private void S(int i10) {
        GestureCropImageView gestureCropImageView = this.f27165l;
        int i11 = this.f27151A[i10];
        gestureCropImageView.setScaleEnabled(i11 == 3 || i11 == 1);
        GestureCropImageView gestureCropImageView2 = this.f27165l;
        int i12 = this.f27151A[i10];
        gestureCropImageView2.setRotateEnabled(i12 == 3 || i12 == 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(float f10) {
        TextView textView = this.f27174u;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f10)));
        }
    }

    private void U(int i10) {
        TextView textView = this.f27174u;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    private void V(Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
        P(intent);
        if (uri == null || uri2 == null) {
            X(new NullPointerException(getString(M9.g.f4846a)));
            finish();
            return;
        }
        try {
            this.f27165l.n(uri, uri2);
        } catch (Exception e10) {
            X(e10);
            finish();
        }
    }

    private void W() {
        if (!this.f27162i) {
            S(0);
        } else if (this.f27167n.getVisibility() == 0) {
            b0(M9.d.f4828n);
        } else {
            b0(M9.d.f4830p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(float f10) {
        TextView textView = this.f27175v;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f10 * 100.0f))));
        }
    }

    private void a0(int i10) {
        TextView textView = this.f27175v;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(int i10) {
        if (this.f27162i) {
            this.f27167n.setSelected(i10 == M9.d.f4828n);
            this.f27168o.setSelected(i10 == M9.d.f4829o);
            this.f27169p.setSelected(i10 == M9.d.f4830p);
            this.f27170q.setVisibility(i10 == M9.d.f4828n ? 0 : 8);
            this.f27171r.setVisibility(i10 == M9.d.f4829o ? 0 : 8);
            this.f27172s.setVisibility(i10 == M9.d.f4830p ? 0 : 8);
            M(i10);
            if (i10 == M9.d.f4830p) {
                S(0);
            } else if (i10 == M9.d.f4829o) {
                S(1);
            } else {
                S(2);
            }
        }
    }

    private void c0() {
        Toolbar toolbar = (Toolbar) findViewById(M9.d.f4834t);
        AbstractC1099b0.B0(toolbar, new I() { // from class: M9.j
            @Override // androidx.core.view.I
            public final L0 b(View view, L0 l10) {
                return UCropActivity.z(view, l10);
            }
        });
        toolbar.setBackgroundColor(this.f27155b);
        toolbar.setTitleTextColor(this.f27157d);
        TextView textView = (TextView) toolbar.findViewById(M9.d.f4835u);
        textView.setTextColor(this.f27157d);
        textView.setText(this.f27154a);
        Drawable drawableMutate = androidx.core.content.c.e(this, this.f27159f).mutate();
        drawableMutate.setColorFilter(this.f27157d, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(drawableMutate);
        setSupportActionBar(toolbar);
        AbstractC1068a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.t(false);
        }
    }

    private void d0(Intent intent) {
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList<O9.a> parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new O9.a(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new O9.a(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new O9.a(getString(M9.g.f4848c).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayListExtra.add(new O9.a(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new O9.a(null, 16.0f, 9.0f));
            intExtra = 2;
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(M9.d.f4821g);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        for (O9.a aVar : parcelableArrayListExtra) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(M9.e.f4842b, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f27156c);
            aspectRatioTextView.setAspectRatio(aVar);
            linearLayout.addView(frameLayout);
            this.f27173t.add(frameLayout);
        }
        ((ViewGroup) this.f27173t.get(intExtra)).setSelected(true);
        Iterator it = this.f27173t.iterator();
        while (it.hasNext()) {
            ((ViewGroup) it.next()).setOnClickListener(new b());
        }
    }

    private void e0() {
        this.f27174u = (TextView) findViewById(M9.d.f4832r);
        ((HorizontalProgressWheelView) findViewById(M9.d.f4826l)).setScrollingListener(new c());
        ((HorizontalProgressWheelView) findViewById(M9.d.f4826l)).setMiddleLineColor(this.f27156c);
        findViewById(M9.d.f4840z).setOnClickListener(new d());
        findViewById(M9.d.f4813A).setOnClickListener(new e());
        U(this.f27156c);
    }

    private void f0() {
        this.f27175v = (TextView) findViewById(M9.d.f4833s);
        ((HorizontalProgressWheelView) findViewById(M9.d.f4827m)).setScrollingListener(new f());
        ((HorizontalProgressWheelView) findViewById(M9.d.f4827m)).setMiddleLineColor(this.f27156c);
        a0(this.f27156c);
    }

    private void g0() {
        ImageView imageView = (ImageView) findViewById(M9.d.f4820f);
        ImageView imageView2 = (ImageView) findViewById(M9.d.f4819e);
        ImageView imageView3 = (ImageView) findViewById(M9.d.f4818d);
        imageView.setImageDrawable(new i(imageView.getDrawable(), this.f27156c));
        imageView2.setImageDrawable(new i(imageView2.getDrawable(), this.f27156c));
        imageView3.setImageDrawable(new i(imageView3.getDrawable(), this.f27156c));
    }

    private void h0(Intent intent) {
        r.a(this, intent.getBooleanExtra("com.yalantis.ucrop.StatusBarLight", true) ? J.g(0, 0) : J.a(0), intent.getBooleanExtra("com.yalantis.ucrop.NavigationBarLight", false) ? J.g(0, 0) : J.a(0));
    }

    private void i0(Intent intent) {
        this.f27155b = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", androidx.core.content.c.c(this, M9.a.f4795h));
        this.f27156c = intent.getIntExtra("com.yalantis.ucrop.UcropColorControlsWidgetActive", androidx.core.content.c.c(this, M9.a.f4788a));
        this.f27157d = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", androidx.core.content.c.c(this, M9.a.f4796i));
        this.f27159f = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", M9.c.f4811a);
        this.f27160g = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", M9.c.f4812b);
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.f27154a = stringExtra;
        if (stringExtra == null) {
            stringExtra = getResources().getString(M9.g.f4847b);
        }
        this.f27154a = stringExtra;
        this.f27161h = intent.getIntExtra("com.yalantis.ucrop.UcropLogoColor", androidx.core.content.c.c(this, M9.a.f4793f));
        this.f27162i = !intent.getBooleanExtra("com.yalantis.ucrop.HideBottomControls", false);
        this.f27158e = intent.getIntExtra("com.yalantis.ucrop.UcropRootViewBackgroundColor", androidx.core.content.c.c(this, M9.a.f4789b));
        c0();
        O();
        if (this.f27162i) {
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) findViewById(M9.d.f4838x)).findViewById(M9.d.f4815a);
            viewGroup.setVisibility(0);
            LayoutInflater.from(this).inflate(M9.e.f4843c, viewGroup, true);
            C1253a c1253a = new C1253a();
            this.f27177x = c1253a;
            c1253a.k0(50L);
            ViewGroup viewGroup2 = (ViewGroup) findViewById(M9.d.f4828n);
            this.f27167n = viewGroup2;
            viewGroup2.setOnClickListener(this.f27153C);
            ViewGroup viewGroup3 = (ViewGroup) findViewById(M9.d.f4829o);
            this.f27168o = viewGroup3;
            viewGroup3.setOnClickListener(this.f27153C);
            ViewGroup viewGroup4 = (ViewGroup) findViewById(M9.d.f4830p);
            this.f27169p = viewGroup4;
            viewGroup4.setOnClickListener(this.f27153C);
            this.f27170q = (ViewGroup) findViewById(M9.d.f4821g);
            this.f27171r = (ViewGroup) findViewById(M9.d.f4822h);
            this.f27172s = (ViewGroup) findViewById(M9.d.f4823i);
            View viewFindViewById = findViewById(M9.d.f4815a);
            final int dimensionPixelSize = getResources().getDimensionPixelSize(M9.b.f4806g);
            AbstractC1099b0.B0(viewFindViewById.findViewById(M9.d.f4814B), new I() { // from class: M9.i
                @Override // androidx.core.view.I
                public final L0 b(View view, L0 l10) {
                    return UCropActivity.A(dimensionPixelSize, view, l10);
                }
            });
            d0(intent);
            e0();
            f0();
            g0();
        }
    }

    public static /* synthetic */ L0 z(View view, L0 l10) {
        C.d dVarF = l10.f(L0.n.g());
        view.setPaddingRelative(dVarF.f900a, dVarF.f901b, dVarF.f902c, 0);
        return l10;
    }

    protected void N() {
        this.f27176w.setClickable(true);
        this.f27163j = true;
        supportInvalidateOptionsMenu();
        this.f27165l.u(this.f27178y, this.f27179z, new h());
    }

    protected void X(Throwable th) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    protected void Y(Uri uri, float f10, int i10, int i11, int i12, int i13) {
        setResult(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f10).putExtra("com.yalantis.ucrop.ImageWidth", i12).putExtra("com.yalantis.ucrop.ImageHeight", i13).putExtra("com.yalantis.ucrop.OffsetX", i10).putExtra("com.yalantis.ucrop.OffsetY", i11));
    }

    @Override // androidx.fragment.app.AbstractActivityC1191u, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        h0(intent);
        setContentView(M9.e.f4841a);
        i0(intent);
        V(intent);
        W();
        L();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(M9.f.f4845a, menu);
        MenuItem menuItemFindItem = menu.findItem(M9.d.f4825k);
        Drawable icon = menuItemFindItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.f27157d, PorterDuff.Mode.SRC_ATOP);
                menuItemFindItem.setIcon(icon);
            } catch (IllegalStateException e10) {
                Log.i("UCropActivity", String.format(OfferingStrings.LIST_PRODUCTS, e10.getMessage(), getString(M9.g.f4849d)));
            }
            ((Animatable) menuItemFindItem.getIcon()).start();
        }
        MenuItem menuItemFindItem2 = menu.findItem(M9.d.f4824j);
        Drawable drawableE = androidx.core.content.c.e(this, this.f27160g);
        if (drawableE == null) {
            return true;
        }
        drawableE.mutate();
        drawableE.setColorFilter(this.f27157d, PorterDuff.Mode.SRC_ATOP);
        menuItemFindItem2.setIcon(drawableE);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == M9.d.f4824j) {
            N();
            return true;
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(M9.d.f4824j).setVisible(!this.f27163j);
        menu.findItem(M9.d.f4825k).setVisible(this.f27163j);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.AbstractActivityC1191u, android.app.Activity
    protected void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.f27165l;
        if (gestureCropImageView != null) {
            gestureCropImageView.t();
        }
    }
}
