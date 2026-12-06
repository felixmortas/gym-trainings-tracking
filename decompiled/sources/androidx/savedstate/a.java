package androidx.savedstate;

import I1.d;
import android.os.Bundle;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1207k;
import androidx.lifecycle.InterfaceC1211o;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f16007g = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f16010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Recreator.b f16012e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p177n.b f16008a = new p177n.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16013f = true;

    /* JADX INFO: renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0278a {
        void a(d dVar);
    }

    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public interface c {
        Bundle a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(a this$0, InterfaceC1211o interfaceC1211o, AbstractC1203g.a event) {
        q.g(this$0, "this$0");
        q.g(interfaceC1211o, "<anonymous parameter 0>");
        q.g(event, "event");
        if (event == AbstractC1203g.a.ON_START) {
            this$0.f16013f = true;
        } else if (event == AbstractC1203g.a.ON_STOP) {
            this$0.f16013f = false;
        }
    }

    public final Bundle b(String key) {
        q.g(key, "key");
        if (!this.f16011d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f16010c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f16010c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f16010c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f16010c = null;
        return bundle2;
    }

    public final c c(String key) {
        q.g(key, "key");
        for (Map.Entry components : this.f16008a) {
            q.f(components, "components");
            String str = (String) components.getKey();
            c cVar = (c) components.getValue();
            if (q.b(str, key)) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(AbstractC1203g lifecycle) {
        q.g(lifecycle, "lifecycle");
        if (this.f16009b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new InterfaceC1207k() { // from class: I1.b
            @Override // androidx.lifecycle.InterfaceC1207k
            public final void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar) {
                androidx.savedstate.a.d(this.f3583a, interfaceC1211o, aVar);
            }
        });
        this.f16009b = true;
    }

    public final void f(Bundle bundle) {
        if (!this.f16009b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.f16011d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.f16010c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f16011d = true;
    }

    public final void g(Bundle outBundle) {
        q.g(outBundle, "outBundle");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f16010c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        n.b.d dVarE = this.f16008a.e();
        q.f(dVarE, "this.components.iteratorWithAdditions()");
        while (dVarE.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarE.next();
            bundle.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    public final void h(String key, c provider) {
        q.g(key, "key");
        q.g(provider, "provider");
        if (((c) this.f16008a.h(key, provider)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void i(Class clazz) {
        q.g(clazz, "clazz");
        if (!this.f16013f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        Recreator.b bVar = this.f16012e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.f16012e = bVar;
        try {
            clazz.getDeclaredConstructor(new Class[0]);
            Recreator.b bVar2 = this.f16012e;
            if (bVar2 != null) {
                String name = clazz.getName();
                q.f(name, "clazz.name");
                bVar2.b(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
