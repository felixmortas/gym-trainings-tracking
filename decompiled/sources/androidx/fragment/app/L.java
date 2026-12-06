package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class L extends androidx.lifecycle.I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final androidx.lifecycle.L.b f13758k = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f13762g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap f13759d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f13760e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f13761f = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13763h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13764i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f13765j = false;

    class a implements androidx.lifecycle.L.b {
        a() {
        }

        @Override // androidx.lifecycle.L.b
        public androidx.lifecycle.I a(Class cls) {
            return new L(true);
        }
    }

    L(boolean z10) {
        this.f13762g = z10;
    }

    private void i(String str, boolean z10) {
        L l10 = (L) this.f13760e.get(str);
        if (l10 != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(l10.f13760e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    l10.h((String) it.next(), true);
                }
            }
            l10.d();
            this.f13760e.remove(str);
        }
        androidx.lifecycle.N n10 = (androidx.lifecycle.N) this.f13761f.get(str);
        if (n10 != null) {
            n10.a();
            this.f13761f.remove(str);
        }
    }

    static L l(androidx.lifecycle.N n10) {
        return (L) new androidx.lifecycle.L(n10, f13758k).a(L.class);
    }

    @Override // androidx.lifecycle.I
    protected void d() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f13763h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && L.class == obj.getClass()) {
            L l10 = (L) obj;
            if (this.f13759d.equals(l10.f13759d) && this.f13760e.equals(l10.f13760e) && this.f13761f.equals(l10.f13761f)) {
                return true;
            }
        }
        return false;
    }

    void f(Fragment fragment) {
        if (this.f13765j) {
            if (I.N0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f13759d.containsKey(fragment.mWho)) {
                return;
            }
            this.f13759d.put(fragment.mWho, fragment);
            if (I.N0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void g(Fragment fragment, boolean z10) {
        if (I.N0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        i(fragment.mWho, z10);
    }

    void h(String str, boolean z10) {
        if (I.N0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        i(str, z10);
    }

    public int hashCode() {
        return (((this.f13759d.hashCode() * 31) + this.f13760e.hashCode()) * 31) + this.f13761f.hashCode();
    }

    Fragment j(String str) {
        return (Fragment) this.f13759d.get(str);
    }

    L k(Fragment fragment) {
        L l10 = (L) this.f13760e.get(fragment.mWho);
        if (l10 != null) {
            return l10;
        }
        L l11 = new L(this.f13762g);
        this.f13760e.put(fragment.mWho, l11);
        return l11;
    }

    Collection m() {
        return new ArrayList(this.f13759d.values());
    }

    androidx.lifecycle.N n(Fragment fragment) {
        androidx.lifecycle.N n10 = (androidx.lifecycle.N) this.f13761f.get(fragment.mWho);
        if (n10 != null) {
            return n10;
        }
        androidx.lifecycle.N n11 = new androidx.lifecycle.N();
        this.f13761f.put(fragment.mWho, n11);
        return n11;
    }

    boolean o() {
        return this.f13763h;
    }

    void p(Fragment fragment) {
        if (this.f13765j) {
            if (I.N0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f13759d.remove(fragment.mWho) == null || !I.N0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void q(boolean z10) {
        this.f13765j = z10;
    }

    boolean r(Fragment fragment) {
        if (this.f13759d.containsKey(fragment.mWho)) {
            return this.f13762g ? this.f13763h : !this.f13764i;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f13759d.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f13760e.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f13761f.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
