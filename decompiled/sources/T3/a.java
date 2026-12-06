package T3;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    InterfaceC0164a f7636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f7637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f7638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f7639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f7640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f7641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f7642g;

    /* JADX INFO: renamed from: T3.a$a, reason: collision with other inner class name */
    public interface InterfaceC0164a {
        boolean a();
    }

    public a(Context context) {
        this.f7637b = ViewConfiguration.get(context).getScaledTouchSlop();
        a();
    }

    public static a c(Context context) {
        return new a(context);
    }

    public void a() {
        this.f7636a = null;
        e();
    }

    public boolean b() {
        return this.f7638c;
    }

    public boolean d(MotionEvent motionEvent) {
        InterfaceC0164a interfaceC0164a;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f7638c = true;
            this.f7639d = true;
            this.f7640e = motionEvent.getEventTime();
            this.f7641f = motionEvent.getX();
            this.f7642g = motionEvent.getY();
        } else if (action == 1) {
            this.f7638c = false;
            if (Math.abs(motionEvent.getX() - this.f7641f) > this.f7637b || Math.abs(motionEvent.getY() - this.f7642g) > this.f7637b) {
                this.f7639d = false;
            }
            if (this.f7639d && motionEvent.getEventTime() - this.f7640e <= ViewConfiguration.getLongPressTimeout() && (interfaceC0164a = this.f7636a) != null) {
                interfaceC0164a.a();
            }
            this.f7639d = false;
        } else if (action != 2) {
            if (action == 3) {
                this.f7638c = false;
                this.f7639d = false;
            }
        } else if (Math.abs(motionEvent.getX() - this.f7641f) > this.f7637b || Math.abs(motionEvent.getY() - this.f7642g) > this.f7637b) {
            this.f7639d = false;
        }
        return true;
    }

    public void e() {
        this.f7638c = false;
        this.f7639d = false;
    }

    public void f(InterfaceC0164a interfaceC0164a) {
        this.f7636a = interfaceC0164a;
    }
}
