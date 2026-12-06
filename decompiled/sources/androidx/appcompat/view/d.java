package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f10939f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f10941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f10942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f10943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f10944e;

    static class a {
        static Context a(d dVar, Configuration configuration) {
            return dVar.createConfigurationContext(configuration);
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f10940a = i10;
    }

    private Resources b() {
        if (this.f10944e == null) {
            Configuration configuration = this.f10943d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) {
                this.f10944e = super.getResources();
            } else {
                this.f10944e = a.a(this, this.f10943d).getResources();
            }
        }
        return this.f10944e;
    }

    private void d() {
        boolean z10 = this.f10941b == null;
        if (z10) {
            this.f10941b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f10941b.setTo(theme);
            }
        }
        f(this.f10941b, this.f10940a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f10939f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f10939f = configuration2;
        }
        return configuration.equals(f10939f);
    }

    public void a(Configuration configuration) {
        if (this.f10944e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f10943d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f10943d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f10940a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f10942c == null) {
            this.f10942c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f10942c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f10941b;
        if (theme != null) {
            return theme;
        }
        if (this.f10940a == 0) {
            this.f10940a = p098h.i.f29025d;
        }
        d();
        return this.f10941b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f10940a != i10) {
            this.f10940a = i10;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f10941b = theme;
    }
}
