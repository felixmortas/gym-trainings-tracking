package com.facebook.drawee.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.facebook.drawee.drawable.E;
import com.facebook.drawee.drawable.F;
import p285v3.i;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class b implements F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private U3.b f19542d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19539a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19540b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19541c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private U3.a f19543e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O3.c f19544f = O3.c.a();

    public b(U3.b bVar) {
        if (bVar != null) {
            q(bVar);
        }
    }

    private void a() {
        if (this.f19539a) {
            return;
        }
        this.f19544f.b(O3.c.a.ON_ATTACH_CONTROLLER);
        this.f19539a = true;
        U3.a aVar = this.f19543e;
        if (aVar == null || aVar.e() == null) {
            return;
        }
        this.f19543e.c();
    }

    private void b() {
        if (this.f19540b && this.f19541c) {
            a();
        } else {
            d();
        }
    }

    public static b c(U3.b bVar, Context context) {
        b bVar2 = new b(bVar);
        bVar2.n(context);
        return bVar2;
    }

    private void d() {
        if (this.f19539a) {
            this.f19544f.b(O3.c.a.ON_DETACH_CONTROLLER);
            this.f19539a = false;
            if (i()) {
                this.f19543e.d();
            }
        }
    }

    private void r(F f10) {
        Object objG = g();
        if (objG instanceof E) {
            ((E) objG).g(f10);
        }
    }

    public U3.a e() {
        return this.f19543e;
    }

    public U3.b f() {
        return (U3.b) k.g(this.f19542d);
    }

    public Drawable g() {
        U3.b bVar = this.f19542d;
        if (bVar == null) {
            return null;
        }
        return bVar.e();
    }

    public boolean h() {
        return this.f19542d != null;
    }

    public boolean i() {
        U3.a aVar = this.f19543e;
        return aVar != null && aVar.e() == this.f19542d;
    }

    @Override // com.facebook.drawee.drawable.F
    public void j(boolean z10) {
        if (this.f19541c == z10) {
            return;
        }
        this.f19544f.b(z10 ? O3.c.a.ON_DRAWABLE_SHOW : O3.c.a.ON_DRAWABLE_HIDE);
        this.f19541c = z10;
        b();
    }

    public void k() {
        this.f19544f.b(O3.c.a.ON_HOLDER_ATTACH);
        this.f19540b = true;
        b();
    }

    public void l() {
        this.f19544f.b(O3.c.a.ON_HOLDER_DETACH);
        this.f19540b = false;
        b();
    }

    public boolean m(MotionEvent motionEvent) {
        if (i()) {
            return this.f19543e.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void n(Context context) {
    }

    public void o() {
        p(null);
    }

    @Override // com.facebook.drawee.drawable.F
    public void onDraw() {
        if (this.f19539a) {
            return;
        }
        p298w3.a.G(O3.c.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f19543e)), toString());
        this.f19540b = true;
        this.f19541c = true;
        b();
    }

    public void p(U3.a aVar) {
        boolean z10 = this.f19539a;
        if (z10) {
            d();
        }
        if (i()) {
            this.f19544f.b(O3.c.a.ON_CLEAR_OLD_CONTROLLER);
            this.f19543e.b(null);
        }
        this.f19543e = aVar;
        if (aVar != null) {
            this.f19544f.b(O3.c.a.ON_SET_CONTROLLER);
            this.f19543e.b(this.f19542d);
        } else {
            this.f19544f.b(O3.c.a.ON_CLEAR_CONTROLLER);
        }
        if (z10) {
            a();
        }
    }

    public void q(U3.b bVar) {
        this.f19544f.b(O3.c.a.ON_SET_HIERARCHY);
        boolean zI = i();
        r(null);
        U3.b bVar2 = (U3.b) k.g(bVar);
        this.f19542d = bVar2;
        Drawable drawableE = bVar2.e();
        j(drawableE == null || drawableE.isVisible());
        r(this);
        if (zI) {
            this.f19543e.b(bVar);
        }
    }

    public String toString() {
        return i.b(this).c("controllerAttached", this.f19539a).c("holderAttached", this.f19540b).c("drawableVisible", this.f19541c).b("events", this.f19544f.toString()).toString();
    }
}
