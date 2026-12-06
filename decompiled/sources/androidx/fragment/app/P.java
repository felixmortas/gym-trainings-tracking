package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f13789a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f13790b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f13791c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private L f13792d;

    P() {
    }

    void A(L l10) {
        this.f13792d = l10;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.f13791c.put(str, bundle) : (Bundle) this.f13791c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.f13789a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f13789a) {
            this.f13789a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f13790b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f13790b.get(str) != null;
    }

    void d(int i10) {
        for (O o10 : this.f13790b.values()) {
            if (o10 != null) {
                o10.s(i10);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f13790b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (O o10 : this.f13790b.values()) {
                printWriter.print(str);
                if (o10 != null) {
                    Fragment fragmentK = o10.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f13789a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = (Fragment) this.f13789a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        O o10 = (O) this.f13790b.get(str);
        if (o10 != null) {
            return o10.k();
        }
        return null;
    }

    Fragment g(int i10) {
        for (int size = this.f13789a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f13789a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (O o10 : this.f13790b.values()) {
            if (o10 != null) {
                Fragment fragmentK = o10.k();
                if (fragmentK.mFragmentId == i10) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f13789a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f13789a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (O o10 : this.f13790b.values()) {
            if (o10 != null) {
                Fragment fragmentK = o10.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (O o10 : this.f13790b.values()) {
            if (o10 != null && (fragmentFindFragmentByWho = o10.k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f13789a.indexOf(fragment);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = (Fragment) this.f13789a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f13789a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f13789a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List k() {
        ArrayList arrayList = new ArrayList();
        for (O o10 : this.f13790b.values()) {
            if (o10 != null) {
                arrayList.add(o10);
            }
        }
        return arrayList;
    }

    List l() {
        ArrayList arrayList = new ArrayList();
        for (O o10 : this.f13790b.values()) {
            if (o10 != null) {
                arrayList.add(o10.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap m() {
        return this.f13791c;
    }

    O n(String str) {
        return (O) this.f13790b.get(str);
    }

    List o() {
        ArrayList arrayList;
        if (this.f13789a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f13789a) {
            arrayList = new ArrayList(this.f13789a);
        }
        return arrayList;
    }

    L p() {
        return this.f13792d;
    }

    Bundle q(String str) {
        return (Bundle) this.f13791c.get(str);
    }

    void r(O o10) {
        Fragment fragmentK = o10.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.f13790b.put(fragmentK.mWho, o10);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.f13792d.f(fragmentK);
            } else {
                this.f13792d.p(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (I.N0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    void s(O o10) {
        Fragment fragmentK = o10.k();
        if (fragmentK.mRetainInstance) {
            this.f13792d.p(fragmentK);
        }
        if (this.f13790b.get(fragmentK.mWho) == o10 && ((O) this.f13790b.put(fragmentK.mWho, null)) != null && I.N0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    void t() {
        Iterator it = this.f13789a.iterator();
        while (it.hasNext()) {
            O o10 = (O) this.f13790b.get(((Fragment) it.next()).mWho);
            if (o10 != null) {
                o10.m();
            }
        }
        for (O o11 : this.f13790b.values()) {
            if (o11 != null) {
                o11.m();
                Fragment fragmentK = o11.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.f13791c.containsKey(fragmentK.mWho)) {
                        B(fragmentK.mWho, o11.q());
                    }
                    s(o11);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.f13789a) {
            this.f13789a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void v() {
        this.f13790b.clear();
    }

    void w(List list) {
        this.f13789a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (I.N0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    void x(HashMap map) {
        this.f13791c.clear();
        this.f13791c.putAll(map);
    }

    ArrayList y() {
        ArrayList arrayList = new ArrayList(this.f13790b.size());
        for (O o10 : this.f13790b.values()) {
            if (o10 != null) {
                Fragment fragmentK = o10.k();
                B(fragmentK.mWho, o10.q());
                arrayList.add(fragmentK.mWho);
                if (I.N0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentK.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    ArrayList z() {
        synchronized (this.f13789a) {
            try {
                if (this.f13789a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f13789a.size());
                for (Fragment fragment : this.f13789a) {
                    arrayList.add(fragment.mWho);
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.mWho + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
