package com.google.android.material.timepicker;

import M.A;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes2.dex */
class i implements ClockHandView.c, TimePickerView.f, TimePickerView.e, ClockHandView.b, j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f23004f = {"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f23005g = {"00", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f23006h = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimePickerView f23007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f23008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f23009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f23010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23011e = false;

    class a extends com.google.android.material.timepicker.a {
        a(Context context, int i10) {
            super(context, i10);
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.v0(view.getResources().getString(i.this.f23008b.o(), String.valueOf(i.this.f23008b.v())));
        }
    }

    class b extends com.google.android.material.timepicker.a {
        b(Context context, int i10) {
            super(context, i10);
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.v0(view.getResources().getString(p210p6.h.f34085l, String.valueOf(i.this.f23008b.f23001e)));
        }
    }

    public i(TimePickerView timePickerView, h hVar) {
        this.f23007a = timePickerView;
        this.f23008b = hVar;
        h();
    }

    private String[] f() {
        return this.f23008b.f22999c == 1 ? f23005g : f23004f;
    }

    private int g() {
        return (this.f23008b.v() * 30) % 360;
    }

    private void i(int i10, int i11) {
        h hVar = this.f23008b;
        if (hVar.f23001e == i11 && hVar.f23000d == i10) {
            return;
        }
        this.f23007a.performHapticFeedback(4);
    }

    private void k() {
        h hVar = this.f23008b;
        int i10 = 1;
        if (hVar.f23002f == 10 && hVar.f22999c == 1 && hVar.f23000d >= 12) {
            i10 = 2;
        }
        this.f23007a.A(i10);
    }

    private void l() {
        TimePickerView timePickerView = this.f23007a;
        h hVar = this.f23008b;
        timePickerView.N(hVar.f23003g, hVar.v(), this.f23008b.f23001e);
    }

    private void m() {
        n(f23004f, "%d");
        n(f23006h, "%02d");
    }

    private void n(String[] strArr, String str) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            strArr[i10] = h.j(this.f23007a.getResources(), strArr[i10], str);
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void a(float f10, boolean z10) {
        this.f23011e = true;
        h hVar = this.f23008b;
        int i10 = hVar.f23001e;
        int i11 = hVar.f23000d;
        if (hVar.f23002f == 10) {
            this.f23007a.B(this.f23010d, false);
            AccessibilityManager accessibilityManager = (AccessibilityManager) androidx.core.content.c.i(this.f23007a.getContext(), AccessibilityManager.class);
            if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                j(12, true);
            }
        } else {
            int iRound = Math.round(f10);
            if (!z10) {
                this.f23008b.B(((iRound + 15) / 30) * 5);
                this.f23009c = this.f23008b.f23001e * 6;
            }
            this.f23007a.B(this.f23009c, z10);
        }
        this.f23011e = false;
        l();
        i(i11, i10);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.e
    public void b(int i10) {
        this.f23008b.C(i10);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void c(int i10) {
        j(i10, true);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void d(float f10, boolean z10) {
        if (this.f23011e) {
            return;
        }
        h hVar = this.f23008b;
        int i10 = hVar.f23000d;
        int i11 = hVar.f23001e;
        int iRound = Math.round(f10);
        h hVar2 = this.f23008b;
        if (hVar2.f23002f == 12) {
            hVar2.B((iRound + 3) / 6);
            this.f23009c = (float) Math.floor(this.f23008b.f23001e * 6);
        } else {
            int i12 = (iRound + 15) / 30;
            if (hVar2.f22999c == 1) {
                i12 %= 12;
                if (this.f23007a.x() == 2) {
                    i12 += 12;
                }
            }
            this.f23008b.z(i12);
            this.f23010d = g();
        }
        if (z10) {
            return;
        }
        l();
        i(i10, i11);
    }

    public void h() {
        if (this.f23008b.f22999c == 0) {
            this.f23007a.L();
        }
        this.f23007a.w(this);
        this.f23007a.H(this);
        this.f23007a.G(this);
        this.f23007a.E(this);
        m();
        invalidate();
    }

    @Override // com.google.android.material.timepicker.j
    public void hide() {
        this.f23007a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.j
    public void invalidate() {
        this.f23010d = g();
        h hVar = this.f23008b;
        this.f23009c = hVar.f23001e * 6;
        j(hVar.f23002f, false);
        l();
    }

    void j(int i10, boolean z10) {
        boolean z11 = i10 == 12;
        this.f23007a.z(z11);
        this.f23008b.f23002f = i10;
        this.f23007a.J(z11 ? f23006h : f(), z11 ? p210p6.h.f34085l : this.f23008b.o());
        k();
        this.f23007a.B(z11 ? this.f23009c : this.f23010d, z10);
        this.f23007a.y(i10);
        this.f23007a.D(new a(this.f23007a.getContext(), p210p6.h.f34082i));
        this.f23007a.C(new b(this.f23007a.getContext(), p210p6.h.f34084k));
    }

    @Override // com.google.android.material.timepicker.j
    public void show() {
        this.f23007a.setVisibility(0);
    }
}
