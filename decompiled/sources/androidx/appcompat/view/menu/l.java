package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1131s;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f11204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f11207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f11208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m.a f11211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k f11212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f11213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f11214l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.e();
        }
    }

    static class b {
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public l(Context context, g gVar, View view, boolean z10, int i10) {
        this(context, gVar, view, z10, i10, 0);
    }

    private k a() {
        Display defaultDisplay = ((WindowManager) this.f11203a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        k dVar = Math.min(point.x, point.y) >= this.f11203a.getResources().getDimensionPixelSize(p098h.d.f28887a) ? new d(this.f11203a, this.f11208f, this.f11206d, this.f11207e, this.f11205c) : new q(this.f11203a, this.f11204b, this.f11208f, this.f11206d, this.f11207e, this.f11205c);
        dVar.i(this.f11204b);
        dVar.s(this.f11214l);
        dVar.n(this.f11208f);
        dVar.c(this.f11211i);
        dVar.p(this.f11210h);
        dVar.q(this.f11209g);
        return dVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        k kVarC = c();
        kVarC.t(z11);
        if (z10) {
            if ((AbstractC1131s.b(this.f11209g, AbstractC1099b0.z(this.f11208f)) & 7) == 5) {
                i10 -= this.f11208f.getWidth();
            }
            kVarC.r(i10);
            kVarC.u(i11);
            int i12 = (int) ((this.f11203a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            kVarC.o(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        kVarC.show();
    }

    public void b() {
        if (d()) {
            this.f11212j.dismiss();
        }
    }

    public k c() {
        if (this.f11212j == null) {
            this.f11212j = a();
        }
        return this.f11212j;
    }

    public boolean d() {
        k kVar = this.f11212j;
        return kVar != null && kVar.isShowing();
    }

    protected void e() {
        this.f11212j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f11213k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f11208f = view;
    }

    public void g(boolean z10) {
        this.f11210h = z10;
        k kVar = this.f11212j;
        if (kVar != null) {
            kVar.p(z10);
        }
    }

    public void h(int i10) {
        this.f11209g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f11213k = onDismissListener;
    }

    public void j(m.a aVar) {
        this.f11211i = aVar;
        k kVar = this.f11212j;
        if (kVar != null) {
            kVar.c(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f11208f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f11208f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public l(Context context, g gVar, View view, boolean z10, int i10, int i11) {
        this.f11209g = 8388611;
        this.f11214l = new a();
        this.f11203a = context;
        this.f11204b = gVar;
        this.f11208f = view;
        this.f11205c = z10;
        this.f11206d = i10;
        this.f11207e = i11;
    }
}
