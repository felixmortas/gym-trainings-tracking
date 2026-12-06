package p286v4;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.util.Log;
import com.facebook.C1512z;
import com.facebook.InterfaceC1508v;
import com.facebook.M;
import com.facebook.r;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p070f.e;
import p070f.f;

/* JADX INFO: renamed from: v4.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2308k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f36614f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f36615g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f36616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f36617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f36618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f36620e;

    /* JADX INFO: renamed from: v4.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: v4.k$b */
    public abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f36621a = AbstractC2308k.f36615g;

        public b() {
        }

        public abstract boolean a(Object obj, boolean z10);

        public abstract C2298a b(Object obj);

        public Object c() {
            return this.f36621a;
        }
    }

    protected AbstractC2308k(Activity activity, int i10) {
        q.g(activity, "activity");
        this.f36616a = activity;
        this.f36617b = null;
        this.f36619d = i10;
        this.f36620e = null;
    }

    private final List a() {
        if (this.f36618c == null) {
            this.f36618c = g();
        }
        List list = this.f36618c;
        q.e(list, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.internal.FacebookDialogBase.ModeHandler<CONTENT of com.facebook.internal.FacebookDialogBase, RESULT of com.facebook.internal.FacebookDialogBase>>");
        return list;
    }

    private final C2298a d(Object obj, Object obj2) {
        C2298a c2298aB;
        boolean z10 = obj2 == f36615g;
        Iterator it = a().iterator();
        while (true) {
            if (!it.hasNext()) {
                c2298aB = null;
                break;
            }
            b bVar = (b) it.next();
            if (z10 || Y.e(bVar.c(), obj2)) {
                if (bVar.a(obj, true)) {
                    try {
                        c2298aB = bVar.b(obj);
                        break;
                    } catch (C1512z e10) {
                        C2298a c2298aE = e();
                        C2307j.l(c2298aE, e10);
                        c2298aB = c2298aE;
                    }
                }
            }
        }
        if (c2298aB != null) {
            return c2298aB;
        }
        C2298a c2298aE2 = e();
        C2307j.h(c2298aE2);
        return c2298aE2;
    }

    private final void i(r rVar) {
        r rVar2 = this.f36620e;
        if (rVar2 == null) {
            this.f36620e = rVar;
        } else if (rVar2 != rVar) {
            Log.w("FacebookDialog", "You're registering a callback on a Facebook dialog with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        }
    }

    public boolean b(Object obj) {
        return c(obj, f36615g);
    }

    protected boolean c(Object obj, Object mode) {
        q.g(mode, "mode");
        boolean z10 = mode == f36615g;
        for (b bVar : a()) {
            if (z10 || Y.e(bVar.c(), mode)) {
                if (bVar.a(obj, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    protected abstract C2298a e();

    /* JADX INFO: Access modifiers changed from: protected */
    public final Activity f() {
        Activity activity = this.f36616a;
        if (activity != null) {
            return activity;
        }
        B b10 = this.f36617b;
        if (b10 != null) {
            return b10.a();
        }
        return null;
    }

    protected abstract List g();

    public final int h() {
        return this.f36619d;
    }

    public void j(r callbackManager, InterfaceC1508v callback) {
        q.g(callbackManager, "callbackManager");
        q.g(callback, "callback");
        if (!(callbackManager instanceof C2302e)) {
            throw new C1512z("Unexpected CallbackManager, please use the provided Factory.");
        }
        i(callbackManager);
        k((C2302e) callbackManager, callback);
    }

    protected abstract void k(C2302e c2302e, InterfaceC1508v interfaceC1508v);

    public final void l(r rVar) {
        this.f36620e = rVar;
    }

    public void m(Object obj) {
        n(obj, f36615g);
    }

    protected void n(Object obj, Object mode) {
        q.g(mode, "mode");
        C2298a c2298aD = d(obj, mode);
        if (c2298aD == null) {
            Log.e("FacebookDialog", "No code path should ever result in a null appCall");
            if (M.G()) {
                throw new IllegalStateException("No code path should ever result in a null appCall");
            }
            return;
        }
        if (f() instanceof f) {
            ComponentCallbacks2 componentCallbacks2F = f();
            q.e(componentCallbacks2F, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
            e activityResultRegistry = ((f) componentCallbacks2F).getActivityResultRegistry();
            q.f(activityResultRegistry, "registryOwner.activityResultRegistry");
            C2307j.f(c2298aD, activityResultRegistry, this.f36620e);
            c2298aD.f();
            return;
        }
        B b10 = this.f36617b;
        if (b10 != null) {
            C2307j.g(c2298aD, b10);
            return;
        }
        Activity activity = this.f36616a;
        if (activity != null) {
            C2307j.e(c2298aD, activity);
        }
    }

    protected AbstractC2308k(B fragmentWrapper, int i10) {
        q.g(fragmentWrapper, "fragmentWrapper");
        this.f36617b = fragmentWrapper;
        this.f36616a = null;
        this.f36619d = i10;
        if (fragmentWrapper.a() == null) {
            throw new IllegalArgumentException("Cannot use a fragment that is not attached to an activity");
        }
    }
}
