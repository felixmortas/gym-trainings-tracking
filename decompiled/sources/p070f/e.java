package p070f;

import Qb.j;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1207k;
import androidx.lifecycle.InterfaceC1211o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f27760h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27761a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f27762b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f27763c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f27764d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Map f27765e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f27766f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f27767g = new Bundle();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p070f.b f27768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p084g.a f27769b;

        public a(p070f.b callback, p084g.a contract) {
            q.g(callback, "callback");
            q.g(contract, "contract");
            this.f27768a = callback;
            this.f27769b = contract;
        }

        public final p070f.b a() {
            return this.f27768a;
        }

        public final p084g.a b() {
            return this.f27769b;
        }
    }

    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1203g f27770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f27771b;

        public c(AbstractC1203g lifecycle) {
            q.g(lifecycle, "lifecycle");
            this.f27770a = lifecycle;
            this.f27771b = new ArrayList();
        }

        public final void a(InterfaceC1207k observer) {
            q.g(observer, "observer");
            this.f27770a.a(observer);
            this.f27771b.add(observer);
        }

        public final void b() {
            Iterator it = this.f27771b.iterator();
            while (it.hasNext()) {
                this.f27770a.d((InterfaceC1207k) it.next());
            }
            this.f27771b.clear();
        }
    }

    static final class d extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f27772a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(Mb.c.f4941a.e(2147418112) + 65536);
        }
    }

    /* JADX INFO: renamed from: f.e$e, reason: collision with other inner class name */
    public static final class C0532e extends p070f.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f27774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p084g.a f27775c;

        C0532e(String str, p084g.a aVar) {
            this.f27774b = str;
            this.f27775c = aVar;
        }

        @Override // p070f.c
        public p084g.a a() {
            return this.f27775c;
        }

        @Override // p070f.c
        public void c(Object obj, androidx.core.app.c cVar) throws Exception {
            Object obj2 = e.this.f27762b.get(this.f27774b);
            p084g.a aVar = this.f27775c;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                e.this.f27764d.add(this.f27774b);
                try {
                    e.this.i(iIntValue, this.f27775c, obj, cVar);
                    return;
                } catch (Exception e10) {
                    e.this.f27764d.remove(this.f27774b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // p070f.c
        public void d() {
            e.this.p(this.f27774b);
        }
    }

    public static final class f extends p070f.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f27777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p084g.a f27778c;

        f(String str, p084g.a aVar) {
            this.f27777b = str;
            this.f27778c = aVar;
        }

        @Override // p070f.c
        public p084g.a a() {
            return this.f27778c;
        }

        @Override // p070f.c
        public void c(Object obj, androidx.core.app.c cVar) throws Exception {
            Object obj2 = e.this.f27762b.get(this.f27777b);
            p084g.a aVar = this.f27778c;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                e.this.f27764d.add(this.f27777b);
                try {
                    e.this.i(iIntValue, this.f27778c, obj, cVar);
                    return;
                } catch (Exception e10) {
                    e.this.f27764d.remove(this.f27777b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // p070f.c
        public void d() {
            e.this.p(this.f27777b);
        }
    }

    private final void d(int i10, String str) {
        this.f27761a.put(Integer.valueOf(i10), str);
        this.f27762b.put(str, Integer.valueOf(i10));
    }

    private final void g(String str, int i10, Intent intent, a aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f27764d.contains(str)) {
            this.f27766f.remove(str);
            this.f27767g.putParcelable(str, new p070f.a(i10, intent));
        } else {
            aVar.a().a(aVar.b().c(i10, intent));
            this.f27764d.remove(str);
        }
    }

    private final int h() {
        for (Number number : j.f(d.f27772a)) {
            if (!this.f27761a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(e eVar, String str, p070f.b bVar, p084g.a aVar, InterfaceC1211o interfaceC1211o, AbstractC1203g.a event) {
        q.g(interfaceC1211o, "<anonymous parameter 0>");
        q.g(event, "event");
        if (AbstractC1203g.a.ON_START != event) {
            if (AbstractC1203g.a.ON_STOP == event) {
                eVar.f27765e.remove(str);
                return;
            } else {
                if (AbstractC1203g.a.ON_DESTROY == event) {
                    eVar.p(str);
                    return;
                }
                return;
            }
        }
        eVar.f27765e.put(str, new a(bVar, aVar));
        if (eVar.f27766f.containsKey(str)) {
            Object obj = eVar.f27766f.get(str);
            eVar.f27766f.remove(str);
            bVar.a(obj);
        }
        p070f.a aVar2 = (p070f.a) I.c.a(eVar.f27767g, str, p070f.a.class);
        if (aVar2 != null) {
            eVar.f27767g.remove(str);
            bVar.a(aVar.c(aVar2.j(), aVar2.d()));
        }
    }

    private final void o(String str) {
        if (((Integer) this.f27762b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i10, int i11, Intent intent) {
        String str = (String) this.f27761a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        g(str, i11, intent, (a) this.f27765e.get(str));
        return true;
    }

    public final boolean f(int i10, Object obj) {
        String str = (String) this.f27761a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f27765e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f27767g.remove(str);
            this.f27766f.put(str, obj);
            return true;
        }
        p070f.b bVarA = aVar.a();
        q.e(bVarA, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f27764d.remove(str)) {
            return true;
        }
        bVarA.a(obj);
        return true;
    }

    public abstract void i(int i10, p084g.a aVar, Object obj, androidx.core.app.c cVar);

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f27764d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f27767g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f27762b.containsKey(str)) {
                Integer num = (Integer) this.f27762b.remove(str);
                if (!this.f27767g.containsKey(str)) {
                    O.d(this.f27761a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i10);
            q.f(num2, "rcs[i]");
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i10);
            q.f(str2, "keys[i]");
            d(iIntValue, str2);
        }
    }

    public final void k(Bundle outState) {
        q.g(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f27762b.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f27762b.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f27764d));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f27767g));
    }

    public final p070f.c l(final String key, InterfaceC1211o lifecycleOwner, final p084g.a contract, final p070f.b callback) {
        q.g(key, "key");
        q.g(lifecycleOwner, "lifecycleOwner");
        q.g(contract, "contract");
        q.g(callback, "callback");
        AbstractC1203g lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.b().b(AbstractC1203g.b.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        o(key);
        c cVar = (c) this.f27763c.get(key);
        if (cVar == null) {
            cVar = new c(lifecycle);
        }
        cVar.a(new InterfaceC1207k() { // from class: f.d
            @Override // androidx.lifecycle.InterfaceC1207k
            public final void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar) {
                e.n(this.f27756a, key, callback, contract, interfaceC1211o, aVar);
            }
        });
        this.f27763c.put(key, cVar);
        return new C0532e(key, contract);
    }

    public final p070f.c m(String key, p084g.a contract, p070f.b callback) {
        q.g(key, "key");
        q.g(contract, "contract");
        q.g(callback, "callback");
        o(key);
        this.f27765e.put(key, new a(callback, contract));
        if (this.f27766f.containsKey(key)) {
            Object obj = this.f27766f.get(key);
            this.f27766f.remove(key);
            callback.a(obj);
        }
        p070f.a aVar = (p070f.a) I.c.a(this.f27767g, key, p070f.a.class);
        if (aVar != null) {
            this.f27767g.remove(key);
            callback.a(contract.c(aVar.j(), aVar.d()));
        }
        return new f(key, contract);
    }

    public final void p(String key) {
        Integer num;
        q.g(key, "key");
        if (!this.f27764d.contains(key) && (num = (Integer) this.f27762b.remove(key)) != null) {
            this.f27761a.remove(num);
        }
        this.f27765e.remove(key);
        if (this.f27766f.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + this.f27766f.get(key));
            this.f27766f.remove(key);
        }
        if (this.f27767g.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((p070f.a) I.c.a(this.f27767g, key, p070f.a.class)));
            this.f27767g.remove(key);
        }
        c cVar = (c) this.f27763c.get(key);
        if (cVar != null) {
            cVar.b();
            this.f27763c.remove(key);
        }
    }
}
