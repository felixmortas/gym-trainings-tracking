package com.google.android.material.timepicker;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1096a;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ClockFaceView f22942A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final MaterialButtonToggleGroup f22943B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final View.OnClickListener f22944C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private e f22945D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private f f22946E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private d f22947F;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Chip f22948x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Chip f22949y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ClockHandView f22950z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.f22946E != null) {
                TimePickerView.this.f22946E.c(((Integer) view.getTag(p210p6.e.f33996P)).intValue());
            }
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            d dVar = TimePickerView.this.f22947F;
            if (dVar == null) {
                return false;
            }
            dVar.e();
            return true;
        }
    }

    class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GestureDetector f22953a;

        c(GestureDetector gestureDetector) {
            this.f22953a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f22953a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface d {
        void e();
    }

    interface e {
        void b(int i10);
    }

    interface f {
        void c(int i10);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void I() {
        this.f22948x.setTag(p210p6.e.f33996P, 12);
        this.f22949y.setTag(p210p6.e.f33996P, 10);
        this.f22948x.setOnClickListener(this.f22944C);
        this.f22949y.setOnClickListener(this.f22944C);
        this.f22948x.setAccessibilityClassName("android.view.View");
        this.f22949y.setAccessibilityClassName("android.view.View");
    }

    private void K() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.f22948x.setOnTouchListener(cVar);
        this.f22949y.setOnTouchListener(cVar);
    }

    private void M(Chip chip, boolean z10) {
        chip.setChecked(z10);
        AbstractC1099b0.p0(chip, z10 ? 2 : 0);
    }

    public static /* synthetic */ void t(TimePickerView timePickerView, MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        if (!z10) {
            timePickerView.getClass();
            return;
        }
        e eVar = timePickerView.f22945D;
        if (eVar != null) {
            eVar.b(i10 == p210p6.e.f34021n ? 1 : 0);
        }
    }

    void A(int i10) {
        this.f22942A.K(i10);
    }

    public void B(float f10, boolean z10) {
        this.f22950z.q(f10, z10);
    }

    public void C(C1096a c1096a) {
        AbstractC1099b0.n0(this.f22948x, c1096a);
    }

    public void D(C1096a c1096a) {
        AbstractC1099b0.n0(this.f22949y, c1096a);
    }

    public void E(ClockHandView.b bVar) {
        this.f22950z.t(bVar);
    }

    void F(d dVar) {
        this.f22947F = dVar;
    }

    void G(e eVar) {
        this.f22945D = eVar;
    }

    void H(f fVar) {
        this.f22946E = fVar;
    }

    public void J(String[] strArr, int i10) {
        this.f22942A.L(strArr, i10);
    }

    public void L() {
        this.f22943B.setVisibility(0);
    }

    public void N(int i10, int i11, int i12) {
        this.f22943B.e(i10 == 1 ? p210p6.e.f34021n : p210p6.e.f34020m);
        Locale locale = getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(i12));
        String str2 = String.format(locale, "%02d", Integer.valueOf(i11));
        if (!TextUtils.equals(this.f22948x.getText(), str)) {
            this.f22948x.setText(str);
        }
        if (TextUtils.equals(this.f22949y.getText(), str2)) {
            return;
        }
        this.f22949y.setText(str2);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.f22949y.sendAccessibilityEvent(8);
        }
    }

    public void w(ClockHandView.c cVar) {
        this.f22950z.b(cVar);
    }

    int x() {
        return this.f22942A.G();
    }

    public void y(int i10) {
        M(this.f22948x, i10 == 12);
        M(this.f22949y, i10 == 10);
    }

    public void z(boolean z10) {
        this.f22950z.m(z10);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22944C = new a();
        LayoutInflater.from(context).inflate(p210p6.g.f34044i, this);
        this.f22942A = (ClockFaceView) findViewById(p210p6.e.f34017j);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(p210p6.e.f34022o);
        this.f22943B = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new MaterialButtonToggleGroup.d() { // from class: com.google.android.material.timepicker.n
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                TimePickerView.t(this.f23036a, materialButtonToggleGroup2, i11, z10);
            }
        });
        this.f22948x = (Chip) findViewById(p210p6.e.f34027t);
        this.f22949y = (Chip) findViewById(p210p6.e.f34024q);
        this.f22950z = (ClockHandView) findViewById(p210p6.e.f34018k);
        K();
        I();
    }
}
