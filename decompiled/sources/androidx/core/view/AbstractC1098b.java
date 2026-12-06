package androidx.core.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: androidx.core.view.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1098b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f12953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0238b f12954c;

    /* JADX INFO: renamed from: androidx.core.view.b$a */
    public interface a {
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0238b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public AbstractC1098b(Context context) {
        this.f12952a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract View c(MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f12954c = null;
        this.f12953b = null;
    }

    public void h(a aVar) {
        this.f12953b = aVar;
    }

    public abstract void i(InterfaceC0238b interfaceC0238b);
}
