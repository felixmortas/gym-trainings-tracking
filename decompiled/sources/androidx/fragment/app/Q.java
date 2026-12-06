package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1203g;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1195y f13793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f13794b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f13796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f13797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f13798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f13799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f13800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f13801i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f13803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f13804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f13805m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f13806n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f13807o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f13808p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f13809q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList f13811s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList f13795c = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f13802j = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f13810r = false;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f13813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f13814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f13815d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f13816e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f13817f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f13818g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        AbstractC1203g.b f13819h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        AbstractC1203g.b f13820i;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f13812a = i10;
            this.f13813b = fragment;
            this.f13814c = false;
            AbstractC1203g.b bVar = AbstractC1203g.b.RESUMED;
            this.f13819h = bVar;
            this.f13820i = bVar;
        }

        a(int i10, Fragment fragment, boolean z10) {
            this.f13812a = i10;
            this.f13813b = fragment;
            this.f13814c = z10;
            AbstractC1203g.b bVar = AbstractC1203g.b.RESUMED;
            this.f13819h = bVar;
            this.f13820i = bVar;
        }
    }

    Q(AbstractC1195y abstractC1195y, ClassLoader classLoader) {
        this.f13793a = abstractC1195y;
        this.f13794b = classLoader;
    }

    public Q b(int i10, Fragment fragment) {
        l(i10, fragment, null, 1);
        return this;
    }

    public Q c(int i10, Fragment fragment, String str) {
        l(i10, fragment, str, 1);
        return this;
    }

    public final Q d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        fragment.mInDynamicContainer = true;
        return c(viewGroup.getId(), fragment, str);
    }

    public Q e(Fragment fragment, String str) {
        l(0, fragment, str, 1);
        return this;
    }

    void f(a aVar) {
        this.f13795c.add(aVar);
        aVar.f13815d = this.f13796d;
        aVar.f13816e = this.f13797e;
        aVar.f13817f = this.f13798f;
        aVar.f13818g = this.f13799g;
    }

    public abstract int g();

    public abstract int h();

    public abstract void i();

    public abstract void j();

    public Q k() {
        if (this.f13801i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f13802j = false;
        return this;
    }

    void l(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            p071f0.c.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        f(new a(i11, fragment));
    }

    public Q m(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    public Q n(int i10, Fragment fragment) {
        return o(i10, fragment, null);
    }

    public Q o(int i10, Fragment fragment, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        l(i10, fragment, str, 2);
        return this;
    }

    public Q p(Runnable runnable) {
        return q(false, runnable);
    }

    Q q(boolean z10, Runnable runnable) {
        if (!z10) {
            k();
        }
        if (this.f13811s == null) {
            this.f13811s = new ArrayList();
        }
        this.f13811s.add(runnable);
        return this;
    }

    public Q r(int i10, int i11) {
        return s(i10, i11, 0, 0);
    }

    public Q s(int i10, int i11, int i12, int i13) {
        this.f13796d = i10;
        this.f13797e = i11;
        this.f13798f = i12;
        this.f13799g = i13;
        return this;
    }

    public Q t(boolean z10) {
        this.f13810r = z10;
        return this;
    }
}
