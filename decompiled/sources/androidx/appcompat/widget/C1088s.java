package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: androidx.appcompat.widget.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1088s extends PopupWindow {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f11824b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11825a;

    public C1088s(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    private void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        g0 g0VarV = g0.v(context, attributeSet, p098h.j.f29142Y1, i10, i11);
        if (g0VarV.s(p098h.j.f29151a2)) {
            b(g0VarV.a(p098h.j.f29151a2, false));
        }
        setBackgroundDrawable(g0VarV.g(p098h.j.f29146Z1));
        g0VarV.w();
    }

    private void b(boolean z10) {
        if (f11824b) {
            this.f11825a = z10;
        } else {
            androidx.core.widget.h.a(this, z10);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (f11824b && this.f11825a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f11824b && this.f11825a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f11824b && this.f11825a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
