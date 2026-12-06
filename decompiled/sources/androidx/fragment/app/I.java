package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.C1057b;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.view.InterfaceC1139w;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1211o;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.common.Constants;
import io.sentry.protocol.SentryThread;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static boolean f13685U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    static boolean f13686V = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    Fragment f13687A;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p070f.c f13692F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p070f.c f13693G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p070f.c f13694H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f13696J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f13697K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f13698L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f13699M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f13700N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ArrayList f13701O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ArrayList f13702P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private ArrayList f13703Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private L f13704R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private p071f0.c.C0533c f13705S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13708b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f13711e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f13713g;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AbstractC1196z f13730x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AbstractC1193w f13731y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Fragment f13732z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f13707a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P f13709c = new P();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f13710d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A f13712f = new A(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    C1172a f13714h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f13715i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.activity.F f13716j = new b(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f13717k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f13718l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map f13719m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f13720n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList f13721o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final B f13722p = new B(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList f13723q = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final L.a f13724r = new L.a() { // from class: androidx.fragment.app.C
        @Override // L.a
        public final void accept(Object obj) {
            I.f(this.f13632a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final L.a f13725s = new L.a() { // from class: androidx.fragment.app.D
        @Override // L.a
        public final void accept(Object obj) {
            I.a(this.f13633a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final L.a f13726t = new L.a() { // from class: androidx.fragment.app.E
        @Override // L.a
        public final void accept(Object obj) {
            I.e(this.f13634a, (androidx.core.app.i) obj);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final L.a f13727u = new L.a() { // from class: androidx.fragment.app.F
        @Override // L.a
        public final void accept(Object obj) {
            I.d(this.f13635a, (androidx.core.app.t) obj);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final androidx.core.view.B f13728v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f13729w = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC1195y f13688B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private AbstractC1195y f13689C = new d();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private a0 f13690D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private a0 f13691E = new e();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    ArrayDeque f13695I = new ArrayDeque();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Runnable f13706T = new f();

    class a implements p070f.b {
        a() {
        }

        @Override // p070f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            l lVar = (l) I.this.f13695I.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVar.f13743a;
            int i11 = lVar.f13744b;
            Fragment fragmentI = I.this.f13709c.i(str);
            if (fragmentI != null) {
                fragmentI.onRequestPermissionsResult(i11, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    class b extends androidx.activity.F {
        b(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.F
        public void c() {
            if (I.N0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + I.f13686V + " fragment manager " + I.this);
            }
            if (I.f13686V) {
                I.this.s();
            }
        }

        @Override // androidx.activity.F
        public void d() {
            if (I.N0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + I.f13686V + " fragment manager " + I.this);
            }
            I.this.J0();
        }

        @Override // androidx.activity.F
        public void e(C1057b c1057b) {
            if (I.N0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + I.f13686V + " fragment manager " + I.this);
            }
            I i10 = I.this;
            if (i10.f13714h != null) {
                Iterator it = i10.y(new ArrayList(Collections.singletonList(I.this.f13714h)), 0, 1).iterator();
                while (it.hasNext()) {
                    ((Z) it.next()).A(c1057b);
                }
                Iterator it2 = I.this.f13721o.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.session.b.a(it2.next());
                    throw null;
                }
            }
        }

        @Override // androidx.activity.F
        public void f(C1057b c1057b) {
            if (I.N0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + I.f13686V + " fragment manager " + I.this);
            }
            if (I.f13686V) {
                I.this.b0();
                I.this.i1();
            }
        }
    }

    class c implements androidx.core.view.B {
        c() {
        }

        @Override // androidx.core.view.B
        public void a(Menu menu) {
            I.this.O(menu);
        }

        @Override // androidx.core.view.B
        public void b(Menu menu) {
            I.this.S(menu);
        }

        @Override // androidx.core.view.B
        public boolean c(MenuItem menuItem) {
            return I.this.N(menuItem);
        }

        @Override // androidx.core.view.B
        public void d(Menu menu, MenuInflater menuInflater) {
            I.this.G(menu, menuInflater);
        }
    }

    class d extends AbstractC1195y {
        d() {
        }

        @Override // androidx.fragment.app.AbstractC1195y
        public Fragment a(ClassLoader classLoader, String str) {
            return I.this.A0().b(I.this.A0().f(), str, null);
        }
    }

    class e implements a0 {
        e() {
        }

        @Override // androidx.fragment.app.a0
        public Z a(ViewGroup viewGroup) {
            return new C1177f(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            I.this.e0(true);
        }
    }

    class g implements M {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f13739a;

        g(Fragment fragment) {
            this.f13739a = fragment;
        }

        @Override // androidx.fragment.app.M
        public void a(I i10, Fragment fragment) {
            this.f13739a.onAttachFragment(fragment);
        }
    }

    class h implements p070f.b {
        h() {
        }

        @Override // p070f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p070f.a aVar) {
            l lVar = (l) I.this.f13695I.pollLast();
            if (lVar == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVar.f13743a;
            int i10 = lVar.f13744b;
            Fragment fragmentI = I.this.f13709c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i10, aVar.j(), aVar.d());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    class i implements p070f.b {
        i() {
        }

        @Override // p070f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p070f.a aVar) {
            l lVar = (l) I.this.f13695I.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVar.f13743a;
            int i10 = lVar.f13744b;
            Fragment fragmentI = I.this.f13709c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i10, aVar.j(), aVar.d());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    static class j extends p084g.a {
        j() {
        }

        @Override // p084g.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, p070f.g gVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentD = gVar.d();
            if (intentD != null && (bundleExtra = intentD.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentD.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentD.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    gVar = new f.g.a(gVar.v()).b(null).c(gVar.o(), gVar.j()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", gVar);
            if (I.N0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p084g.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p070f.a c(int i10, Intent intent) {
            return new p070f.a(i10, intent);
        }
    }

    public static abstract class k {
        @Deprecated
        public void onFragmentActivityCreated(I i10, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentAttached(I i10, Fragment fragment, Context context) {
        }

        public void onFragmentCreated(I i10, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentDestroyed(I i10, Fragment fragment) {
        }

        public void onFragmentDetached(I i10, Fragment fragment) {
        }

        public void onFragmentPaused(I i10, Fragment fragment) {
        }

        public void onFragmentPreAttached(I i10, Fragment fragment, Context context) {
        }

        public void onFragmentPreCreated(I i10, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentResumed(I i10, Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(I i10, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentStarted(I i10, Fragment fragment) {
        }

        public void onFragmentStopped(I i10, Fragment fragment) {
        }

        public void onFragmentViewCreated(I i10, Fragment fragment, View view, Bundle bundle) {
        }

        public void onFragmentViewDestroyed(I i10, Fragment fragment) {
        }
    }

    interface m {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    private class n implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f13745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f13746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f13747c;

        n(String str, int i10, int i11) {
            this.f13745a = str;
            this.f13746b = i10;
            this.f13747c = i11;
        }

        @Override // androidx.fragment.app.I.m
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = I.this.f13687A;
            if (fragment == null || this.f13746b >= 0 || this.f13745a != null || !fragment.getChildFragmentManager().d1()) {
                return I.this.g1(arrayList, arrayList2, this.f13745a, this.f13746b, this.f13747c);
            }
            return false;
        }
    }

    class o implements m {
        o() {
        }

        @Override // androidx.fragment.app.I.m
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            boolean zH1 = I.this.h1(arrayList, arrayList2);
            if (!I.this.f13721o.isEmpty() && arrayList.size() > 0) {
                ((Boolean) arrayList2.get(arrayList.size() - 1)).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(I.this.s0((C1172a) it.next()));
                }
                Iterator it2 = I.this.f13721o.iterator();
                while (it2.hasNext()) {
                    android.support.v4.media.session.b.a(it2.next());
                    Iterator it3 = linkedHashSet.iterator();
                    if (it3.hasNext()) {
                        throw null;
                    }
                }
            }
            return zH1;
        }
    }

    private void A1() {
        synchronized (this.f13707a) {
            try {
                if (!this.f13707a.isEmpty()) {
                    this.f13716j.j(true);
                    if (N0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z10 = u0() > 0 && S0(this.f13732z);
                if (N0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z10);
                }
                this.f13716j.j(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Fragment H0(View view) {
        Object tag = view.getTag(p057e0.b.f27542a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean N0(int i10) {
        return f13685U || Log.isLoggable("FragmentManager", i10);
    }

    private boolean O0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.t();
    }

    private void P(Fragment fragment) {
        if (fragment == null || !fragment.equals(j0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private boolean P0() {
        Fragment fragment = this.f13732z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f13732z.getParentFragmentManager().P0();
    }

    private void W(int i10) {
        try {
            this.f13708b = true;
            this.f13709c.d(i10);
            Y0(i10, false);
            Iterator it = x().iterator();
            while (it.hasNext()) {
                ((Z) it.next()).q();
            }
            this.f13708b = false;
            e0(true);
        } catch (Throwable th) {
            this.f13708b = false;
            throw th;
        }
    }

    private void Z() {
        if (this.f13700N) {
            this.f13700N = false;
            x1();
        }
    }

    public static /* synthetic */ void a(I i10, Integer num) {
        if (i10.P0() && num.intValue() == 80) {
            i10.J(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        Iterator it = x().iterator();
        while (it.hasNext()) {
            ((Z) it.next()).q();
        }
    }

    public static /* synthetic */ void c(I i10) {
        Iterator it = i10.f13721o.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public static /* synthetic */ void d(I i10, androidx.core.app.t tVar) {
        if (i10.P0()) {
            i10.R(tVar.a(), false);
        }
    }

    private void d0(boolean z10) {
        if (this.f13708b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f13730x == null) {
            if (!this.f13699M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f13730x.h().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            u();
        }
        if (this.f13701O == null) {
            this.f13701O = new ArrayList();
            this.f13702P = new ArrayList();
        }
    }

    public static /* synthetic */ void e(I i10, androidx.core.app.i iVar) {
        if (i10.P0()) {
            i10.K(iVar.a(), false);
        }
    }

    public static /* synthetic */ void f(I i10, Configuration configuration) {
        if (i10.P0()) {
            i10.D(configuration, false);
        }
    }

    private boolean f1(String str, int i10, int i11) {
        e0(false);
        d0(true);
        Fragment fragment = this.f13687A;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().d1()) {
            return true;
        }
        boolean zG1 = g1(this.f13701O, this.f13702P, str, i10, i11);
        if (zG1) {
            this.f13708b = true;
            try {
                l1(this.f13701O, this.f13702P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        A1();
        Z();
        this.f13709c.b();
        return zG1;
    }

    private static void g0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        while (i10 < i11) {
            C1172a c1172a = (C1172a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                c1172a.u(-1);
                c1172a.A();
            } else {
                c1172a.u(1);
                c1172a.z();
            }
            i10++;
        }
    }

    private void h0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        boolean z10 = ((C1172a) arrayList.get(i10)).f13810r;
        ArrayList arrayList3 = this.f13703Q;
        if (arrayList3 == null) {
            this.f13703Q = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f13703Q.addAll(this.f13709c.o());
        Fragment fragmentE0 = E0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            C1172a c1172a = (C1172a) arrayList.get(i12);
            fragmentE0 = !((Boolean) arrayList2.get(i12)).booleanValue() ? c1172a.B(this.f13703Q, fragmentE0) : c1172a.E(this.f13703Q, fragmentE0);
            z11 = z11 || c1172a.f13801i;
        }
        this.f13703Q.clear();
        if (!z10 && this.f13729w >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator it = ((C1172a) arrayList.get(i13)).f13795c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = ((Q.a) it.next()).f13813b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f13709c.r(z(fragment));
                    }
                }
            }
        }
        g0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
        if (z11 && !this.f13721o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(s0((C1172a) it2.next()));
            }
            if (this.f13714h == null) {
                Iterator it3 = this.f13721o.iterator();
                while (it3.hasNext()) {
                    android.support.v4.media.session.b.a(it3.next());
                    Iterator it4 = linkedHashSet.iterator();
                    if (it4.hasNext()) {
                        throw null;
                    }
                }
                Iterator it5 = this.f13721o.iterator();
                while (it5.hasNext()) {
                    android.support.v4.media.session.b.a(it5.next());
                    Iterator it6 = linkedHashSet.iterator();
                    if (it6.hasNext()) {
                        throw null;
                    }
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            C1172a c1172a2 = (C1172a) arrayList.get(i14);
            if (zBooleanValue) {
                for (int size = c1172a2.f13795c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = ((Q.a) c1172a2.f13795c.get(size)).f13813b;
                    if (fragment2 != null) {
                        z(fragment2).m();
                    }
                }
            } else {
                Iterator it7 = c1172a2.f13795c.iterator();
                while (it7.hasNext()) {
                    Fragment fragment3 = ((Q.a) it7.next()).f13813b;
                    if (fragment3 != null) {
                        z(fragment3).m();
                    }
                }
            }
        }
        Y0(this.f13729w, true);
        for (Z z12 : y(arrayList, i10, i11)) {
            z12.D(zBooleanValue);
            z12.z();
            z12.n();
        }
        while (i10 < i11) {
            C1172a c1172a3 = (C1172a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue() && c1172a3.f13895v >= 0) {
                c1172a3.f13895v = -1;
            }
            c1172a3.D();
            i10++;
        }
        if (z11) {
            n1();
        }
    }

    private int k0(String str, int i10, boolean z10) {
        if (this.f13710d.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f13710d.size() - 1;
        }
        int size = this.f13710d.size() - 1;
        while (size >= 0) {
            C1172a c1172a = (C1172a) this.f13710d.get(size);
            if ((str != null && str.equals(c1172a.C())) || (i10 >= 0 && i10 == c1172a.f13895v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f13710d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C1172a c1172a2 = (C1172a) this.f13710d.get(size - 1);
            if ((str == null || !str.equals(c1172a2.C())) && (i10 < 0 || i10 != c1172a2.f13895v)) {
                break;
            }
            size--;
        }
        return size;
    }

    public static Fragment l0(View view) {
        Fragment fragmentQ0 = q0(view);
        if (fragmentQ0 != null) {
            return fragmentQ0;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    private void l1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!((C1172a) arrayList.get(i10)).f13810r) {
                if (i11 != i10) {
                    h0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                    while (i11 < size && ((Boolean) arrayList2.get(i11)).booleanValue() && !((C1172a) arrayList.get(i11)).f13810r) {
                        i11++;
                    }
                }
                h0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            h0(arrayList, arrayList2, i11, size);
        }
    }

    private void n1() {
        if (this.f13721o.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f13721o.get(0));
        throw null;
    }

    public static I p0(View view) {
        AbstractActivityC1191u abstractActivityC1191u;
        Fragment fragmentQ0 = q0(view);
        if (fragmentQ0 != null) {
            if (fragmentQ0.isAdded()) {
                return fragmentQ0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentQ0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                abstractActivityC1191u = null;
                break;
            }
            if (context instanceof AbstractActivityC1191u) {
                abstractActivityC1191u = (AbstractActivityC1191u) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (abstractActivityC1191u != null) {
            return abstractActivityC1191u.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    static int p1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    static Fragment q0(View view) {
        while (view != null) {
            Fragment fragmentH0 = H0(view);
            if (fragmentH0 != null) {
                return fragmentH0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void r0() {
        Iterator it = x().iterator();
        while (it.hasNext()) {
            ((Z) it.next()).r();
        }
    }

    private boolean t0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f13707a) {
            if (this.f13707a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f13707a.size();
                boolean zA = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zA |= ((m) this.f13707a.get(i10)).a(arrayList, arrayList2);
                }
                this.f13707a.clear();
                this.f13730x.h().removeCallbacks(this.f13706T);
                return zA;
            } catch (Throwable th) {
                this.f13707a.clear();
                this.f13730x.h().removeCallbacks(this.f13706T);
                throw th;
            }
        }
    }

    private void u() {
        if (U0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void v() {
        this.f13708b = false;
        this.f13702P.clear();
        this.f13701O.clear();
    }

    private L v0(Fragment fragment) {
        return this.f13704R.k(fragment);
    }

    private void v1(Fragment fragment) {
        ViewGroup viewGroupX0 = x0(fragment);
        if (viewGroupX0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupX0.getTag(p057e0.b.f27544c) == null) {
            viewGroupX0.setTag(p057e0.b.f27544c, fragment);
        }
        ((Fragment) viewGroupX0.getTag(p057e0.b.f27544c)).setPopDirection(fragment.getPopDirection());
    }

    private void w() {
        boolean zO;
        AbstractC1196z abstractC1196z = this.f13730x;
        if (abstractC1196z instanceof androidx.lifecycle.O) {
            zO = this.f13709c.p().o();
        } else {
            zO = abstractC1196z.f() instanceof Activity ? !((Activity) this.f13730x.f()).isChangingConfigurations() : true;
        }
        if (zO) {
            Iterator it = this.f13718l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C1174c) it.next()).f13911a.iterator();
                while (it2.hasNext()) {
                    this.f13709c.p().h((String) it2.next(), false);
                }
            }
        }
    }

    private Set x() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f13709c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((O) it.next()).k().mContainer;
            if (viewGroup != null) {
                hashSet.add(Z.v(viewGroup, F0()));
            }
        }
        return hashSet;
    }

    private ViewGroup x0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f13731y.d()) {
            View viewC = this.f13731y.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    private void x1() {
        Iterator it = this.f13709c.k().iterator();
        while (it.hasNext()) {
            b1((O) it.next());
        }
    }

    private void y1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
        AbstractC1196z abstractC1196z = this.f13730x;
        if (abstractC1196z != null) {
            try {
                abstractC1196z.i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw runtimeException;
            }
        }
        try {
            a0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw runtimeException;
        }
    }

    void A(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (N0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f13709c.u(fragment);
            if (O0(fragment)) {
                this.f13696J = true;
            }
            v1(fragment);
        }
    }

    public AbstractC1196z A0() {
        return this.f13730x;
    }

    void B() {
        this.f13697K = false;
        this.f13698L = false;
        this.f13704R.q(false);
        W(4);
    }

    LayoutInflater.Factory2 B0() {
        return this.f13712f;
    }

    void C() {
        this.f13697K = false;
        this.f13698L = false;
        this.f13704R.q(false);
        W(0);
    }

    B C0() {
        return this.f13722p;
    }

    void D(Configuration configuration, boolean z10) {
        if (z10 && (this.f13730x instanceof androidx.core.content.e)) {
            y1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.D(configuration, true);
                }
            }
        }
    }

    Fragment D0() {
        return this.f13732z;
    }

    boolean E(MenuItem menuItem) {
        if (this.f13729w < 1) {
            return false;
        }
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public Fragment E0() {
        return this.f13687A;
    }

    void F() {
        this.f13697K = false;
        this.f13698L = false;
        this.f13704R.q(false);
        W(1);
    }

    a0 F0() {
        a0 a0Var = this.f13690D;
        if (a0Var != null) {
            return a0Var;
        }
        Fragment fragment = this.f13732z;
        return fragment != null ? fragment.mFragmentManager.F0() : this.f13691E;
    }

    boolean G(Menu menu, MenuInflater menuInflater) {
        if (this.f13729w < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null && R0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f13711e != null) {
            for (int i10 = 0; i10 < this.f13711e.size(); i10++) {
                Fragment fragment2 = (Fragment) this.f13711e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f13711e = arrayList;
        return z10;
    }

    public p071f0.c.C0533c G0() {
        return this.f13705S;
    }

    void H() {
        this.f13699M = true;
        e0(true);
        b0();
        w();
        W(-1);
        Object obj = this.f13730x;
        if (obj instanceof androidx.core.content.f) {
            ((androidx.core.content.f) obj).removeOnTrimMemoryListener(this.f13725s);
        }
        Object obj2 = this.f13730x;
        if (obj2 instanceof androidx.core.content.e) {
            ((androidx.core.content.e) obj2).removeOnConfigurationChangedListener(this.f13724r);
        }
        Object obj3 = this.f13730x;
        if (obj3 instanceof androidx.core.app.q) {
            ((androidx.core.app.q) obj3).removeOnMultiWindowModeChangedListener(this.f13726t);
        }
        Object obj4 = this.f13730x;
        if (obj4 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj4).removeOnPictureInPictureModeChangedListener(this.f13727u);
        }
        Object obj5 = this.f13730x;
        if ((obj5 instanceof InterfaceC1139w) && this.f13732z == null) {
            ((InterfaceC1139w) obj5).removeMenuProvider(this.f13728v);
        }
        this.f13730x = null;
        this.f13731y = null;
        this.f13732z = null;
        if (this.f13713g != null) {
            this.f13716j.h();
            this.f13713g = null;
        }
        p070f.c cVar = this.f13692F;
        if (cVar != null) {
            cVar.d();
            this.f13693G.d();
            this.f13694H.d();
        }
    }

    void I() {
        W(1);
    }

    androidx.lifecycle.N I0(Fragment fragment) {
        return this.f13704R.n(fragment);
    }

    void J(boolean z10) {
        if (z10 && (this.f13730x instanceof androidx.core.content.f)) {
            y1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.J(true);
                }
            }
        }
    }

    void J0() {
        this.f13715i = true;
        e0(true);
        this.f13715i = false;
        if (!f13686V || this.f13714h == null) {
            if (this.f13716j.g()) {
                if (N0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                d1();
                return;
            } else {
                if (N0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.f13713g.k();
                return;
            }
        }
        if (!this.f13721o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(s0(this.f13714h));
            Iterator it = this.f13721o.iterator();
            while (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        Iterator it3 = this.f13714h.f13795c.iterator();
        while (it3.hasNext()) {
            Fragment fragment = ((Q.a) it3.next()).f13813b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator it4 = y(new ArrayList(Collections.singletonList(this.f13714h)), 0, 1).iterator();
        while (it4.hasNext()) {
            ((Z) it4.next()).f();
        }
        Iterator it5 = this.f13714h.f13795c.iterator();
        while (it5.hasNext()) {
            Fragment fragment2 = ((Q.a) it5.next()).f13813b;
            if (fragment2 != null && fragment2.mContainer == null) {
                z(fragment2).m();
            }
        }
        this.f13714h = null;
        A1();
        if (N0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.f13716j.g() + " for  FragmentManager " + this);
        }
    }

    void K(boolean z10, boolean z11) {
        if (z11 && (this.f13730x instanceof androidx.core.app.q)) {
            y1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.K(z10, true);
                }
            }
        }
    }

    void K0(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        v1(fragment);
    }

    void L(Fragment fragment) {
        Iterator it = this.f13723q.iterator();
        while (it.hasNext()) {
            ((M) it.next()).a(this, fragment);
        }
    }

    void L0(Fragment fragment) {
        if (fragment.mAdded && O0(fragment)) {
            this.f13696J = true;
        }
    }

    void M() {
        for (Fragment fragment : this.f13709c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.M();
            }
        }
    }

    public boolean M0() {
        return this.f13699M;
    }

    boolean N(MenuItem menuItem) {
        if (this.f13729w < 1) {
            return false;
        }
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void O(Menu menu) {
        if (this.f13729w < 1) {
            return;
        }
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    void Q() {
        W(5);
    }

    boolean Q0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    void R(boolean z10, boolean z11) {
        if (z11 && (this.f13730x instanceof androidx.core.app.r)) {
            y1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.R(z10, true);
                }
            }
        }
    }

    boolean R0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    boolean S(Menu menu) {
        boolean z10 = false;
        if (this.f13729w < 1) {
            return false;
        }
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null && R0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    boolean S0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        I i10 = fragment.mFragmentManager;
        return fragment.equals(i10.E0()) && S0(i10.f13732z);
    }

    void T() {
        A1();
        P(this.f13687A);
    }

    boolean T0(int i10) {
        return this.f13729w >= i10;
    }

    void U() {
        this.f13697K = false;
        this.f13698L = false;
        this.f13704R.q(false);
        W(7);
    }

    public boolean U0() {
        return this.f13697K || this.f13698L;
    }

    void V() {
        this.f13697K = false;
        this.f13698L = false;
        this.f13704R.q(false);
        W(5);
    }

    void V0(Fragment fragment, String[] strArr, int i10) {
        if (this.f13694H == null) {
            this.f13730x.l(fragment, strArr, i10);
            return;
        }
        this.f13695I.addLast(new l(fragment.mWho, i10));
        this.f13694H.b(strArr);
    }

    void W0(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.f13692F == null) {
            this.f13730x.n(fragment, intent, i10, bundle);
            return;
        }
        this.f13695I.addLast(new l(fragment.mWho, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f13692F.b(intent);
    }

    void X() {
        this.f13698L = true;
        this.f13704R.q(true);
        W(4);
    }

    void X0(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        if (this.f13693G == null) {
            this.f13730x.o(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (N0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        p070f.g gVarA = new f.g.a(intentSender).b(intent).c(i12, i11).a();
        this.f13695I.addLast(new l(fragment.mWho, i10));
        if (N0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.f13693G.b(gVarA);
    }

    void Y() {
        W(2);
    }

    void Y0(int i10, boolean z10) {
        AbstractC1196z abstractC1196z;
        if (this.f13730x == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f13729w) {
            this.f13729w = i10;
            this.f13709c.t();
            x1();
            if (this.f13696J && (abstractC1196z = this.f13730x) != null && this.f13729w == 7) {
                abstractC1196z.p();
                this.f13696J = false;
            }
        }
    }

    void Z0() {
        if (this.f13730x == null) {
            return;
        }
        this.f13697K = false;
        this.f13698L = false;
        this.f13704R.q(false);
        for (Fragment fragment : this.f13709c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public void a0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f13709c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f13711e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = (Fragment) this.f13711e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f13710d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size2; i11++) {
                C1172a c1172a = (C1172a) this.f13710d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c1172a.toString());
                c1172a.x(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f13717k.get());
        synchronized (this.f13707a) {
            try {
                int size3 = this.f13707a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        m mVar = (m) this.f13707a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(mVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f13730x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f13731y);
        if (this.f13732z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f13732z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f13729w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f13697K);
        printWriter.print(" mStopped=");
        printWriter.print(this.f13698L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f13699M);
        if (this.f13696J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f13696J);
        }
    }

    public final void a1(FragmentContainerView fragmentContainerView) {
        View view;
        for (O o10 : this.f13709c.k()) {
            Fragment fragmentK = o10.k();
            if (fragmentK.mContainerId == fragmentContainerView.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = fragmentContainerView;
                o10.b();
                o10.m();
            }
        }
    }

    void b1(O o10) {
        Fragment fragmentK = o10.k();
        if (fragmentK.mDeferStart) {
            if (this.f13708b) {
                this.f13700N = true;
            } else {
                fragmentK.mDeferStart = false;
                o10.m();
            }
        }
    }

    void c0(m mVar, boolean z10) {
        if (!z10) {
            if (this.f13730x == null) {
                if (!this.f13699M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            u();
        }
        synchronized (this.f13707a) {
            try {
                if (this.f13730x == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f13707a.add(mVar);
                    r1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void c1(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            c0(new n(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean d1() {
        return f1(null, -1, 0);
    }

    boolean e0(boolean z10) {
        C1172a c1172a;
        d0(z10);
        boolean z11 = false;
        if (!this.f13715i && (c1172a = this.f13714h) != null) {
            c1172a.f13894u = false;
            c1172a.v();
            if (N0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f13714h + " as part of execPendingActions for actions " + this.f13707a);
            }
            this.f13714h.w(false, false);
            this.f13707a.add(0, this.f13714h);
            Iterator it = this.f13714h.f13795c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((Q.a) it.next()).f13813b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f13714h = null;
        }
        while (t0(this.f13701O, this.f13702P)) {
            z11 = true;
            this.f13708b = true;
            try {
                l1(this.f13701O, this.f13702P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        A1();
        Z();
        this.f13709c.b();
        return z11;
    }

    public boolean e1(int i10, int i11) {
        if (i10 >= 0) {
            return f1(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    void f0(m mVar, boolean z10) {
        if (z10 && (this.f13730x == null || this.f13699M)) {
            return;
        }
        d0(z10);
        C1172a c1172a = this.f13714h;
        boolean z11 = false;
        if (c1172a != null) {
            c1172a.f13894u = false;
            c1172a.v();
            if (N0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f13714h + " as part of execSingleAction for action " + mVar);
            }
            this.f13714h.w(false, false);
            boolean zA = this.f13714h.a(this.f13701O, this.f13702P);
            Iterator it = this.f13714h.f13795c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((Q.a) it.next()).f13813b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f13714h = null;
            z11 = zA;
        }
        boolean zA2 = mVar.a(this.f13701O, this.f13702P);
        if (z11 || zA2) {
            this.f13708b = true;
            try {
                l1(this.f13701O, this.f13702P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        A1();
        Z();
        this.f13709c.b();
    }

    boolean g1(ArrayList arrayList, ArrayList arrayList2, String str, int i10, int i11) {
        int iK0 = k0(str, i10, (i11 & 1) != 0);
        if (iK0 < 0) {
            return false;
        }
        for (int size = this.f13710d.size() - 1; size >= iK0; size--) {
            arrayList.add((C1172a) this.f13710d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    boolean h1(ArrayList arrayList, ArrayList arrayList2) {
        if (N0(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + this.f13707a);
        }
        if (this.f13710d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            return false;
        }
        ArrayList arrayList3 = this.f13710d;
        C1172a c1172a = (C1172a) arrayList3.get(arrayList3.size() - 1);
        this.f13714h = c1172a;
        Iterator it = c1172a.f13795c.iterator();
        while (it.hasNext()) {
            Fragment fragment = ((Q.a) it.next()).f13813b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return g1(arrayList, arrayList2, null, -1, 0);
    }

    public boolean i0() {
        boolean zE0 = e0(true);
        r0();
        return zE0;
    }

    void i1() {
        c0(new o(), false);
    }

    Fragment j0(String str) {
        return this.f13709c.f(str);
    }

    public void j1(k kVar, boolean z10) {
        this.f13722p.o(kVar, z10);
    }

    void k(C1172a c1172a) {
        this.f13710d.add(c1172a);
    }

    void k1(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f13709c.u(fragment);
        if (O0(fragment)) {
            this.f13696J = true;
        }
        fragment.mRemoving = true;
        v1(fragment);
    }

    O l(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            p071f0.c.f(fragment, str);
        }
        if (N0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        O oZ = z(fragment);
        fragment.mFragmentManager = this;
        this.f13709c.r(oZ);
        if (!fragment.mDetached) {
            this.f13709c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (O0(fragment)) {
                this.f13696J = true;
            }
        }
        return oZ;
    }

    public void m(M m10) {
        this.f13723q.add(m10);
    }

    public Fragment m0(int i10) {
        return this.f13709c.g(i10);
    }

    void m1(Fragment fragment) {
        this.f13704R.p(fragment);
    }

    void n(Fragment fragment) {
        this.f13704R.f(fragment);
    }

    public Fragment n0(String str) {
        return this.f13709c.h(str);
    }

    int o() {
        return this.f13717k.getAndIncrement();
    }

    Fragment o0(String str) {
        return this.f13709c.i(str);
    }

    void o1(Parcelable parcelable) {
        O o10;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f13730x.f().getClassLoader());
                this.f13719m.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f13730x.f().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f13709c.x(map);
        K k10 = (K) bundle3.getParcelable(SentryThread.JsonKeys.STATE);
        if (k10 == null) {
            return;
        }
        this.f13709c.v();
        Iterator it = k10.f13750a.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f13709c.B((String) it.next(), null);
            if (bundleB != null) {
                Fragment fragmentJ = this.f13704R.j(((N) bundleB.getParcelable(SentryThread.JsonKeys.STATE)).f13767b);
                if (fragmentJ != null) {
                    if (N0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentJ);
                    }
                    o10 = new O(this.f13722p, this.f13709c, fragmentJ, bundleB);
                } else {
                    o10 = new O(this.f13722p, this.f13709c, this.f13730x.f().getClassLoader(), y0(), bundleB);
                }
                Fragment fragmentK = o10.k();
                fragmentK.mSavedFragmentState = bundleB;
                fragmentK.mFragmentManager = this;
                if (N0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.mWho + "): " + fragmentK);
                }
                o10.o(this.f13730x.f().getClassLoader());
                this.f13709c.r(o10);
                o10.s(this.f13729w);
            }
        }
        for (Fragment fragment : this.f13704R.m()) {
            if (!this.f13709c.c(fragment.mWho)) {
                if (N0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + k10.f13750a);
                }
                this.f13704R.p(fragment);
                fragment.mFragmentManager = this;
                O o11 = new O(this.f13722p, this.f13709c, fragment);
                o11.s(1);
                o11.m();
                fragment.mRemoving = true;
                o11.m();
            }
        }
        this.f13709c.w(k10.f13751b);
        if (k10.f13752c != null) {
            this.f13710d = new ArrayList(k10.f13752c.length);
            int i10 = 0;
            while (true) {
                C1173b[] c1173bArr = k10.f13752c;
                if (i10 >= c1173bArr.length) {
                    break;
                }
                C1172a c1172aJ = c1173bArr[i10].j(this);
                if (N0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + c1172aJ.f13895v + "): " + c1172aJ);
                    PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
                    c1172aJ.y("  ", printWriter, false);
                    printWriter.close();
                }
                this.f13710d.add(c1172aJ);
                i10++;
            }
        } else {
            this.f13710d = new ArrayList();
        }
        this.f13717k.set(k10.f13753d);
        String str3 = k10.f13754e;
        if (str3 != null) {
            Fragment fragmentJ0 = j0(str3);
            this.f13687A = fragmentJ0;
            P(fragmentJ0);
        }
        ArrayList arrayList = k10.f13755f;
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f13718l.put((String) arrayList.get(i11), (C1174c) k10.f13756g.get(i11));
            }
        }
        this.f13695I = new ArrayDeque(k10.f13757h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void p(AbstractC1196z abstractC1196z, AbstractC1193w abstractC1193w, Fragment fragment) {
        String str;
        if (this.f13730x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f13730x = abstractC1196z;
        this.f13731y = abstractC1193w;
        this.f13732z = fragment;
        if (fragment != null) {
            m(new g(fragment));
        } else if (abstractC1196z instanceof M) {
            m((M) abstractC1196z);
        }
        if (this.f13732z != null) {
            A1();
        }
        if (abstractC1196z instanceof androidx.activity.H) {
            androidx.activity.H h10 = (androidx.activity.H) abstractC1196z;
            OnBackPressedDispatcher onBackPressedDispatcher = h10.getOnBackPressedDispatcher();
            this.f13713g = onBackPressedDispatcher;
            InterfaceC1211o interfaceC1211o = h10;
            if (fragment != null) {
                interfaceC1211o = fragment;
            }
            onBackPressedDispatcher.h(interfaceC1211o, this.f13716j);
        }
        if (fragment != null) {
            this.f13704R = fragment.mFragmentManager.v0(fragment);
        } else if (abstractC1196z instanceof androidx.lifecycle.O) {
            this.f13704R = L.l(((androidx.lifecycle.O) abstractC1196z).getViewModelStore());
        } else {
            this.f13704R = new L(false);
        }
        this.f13704R.q(U0());
        this.f13709c.A(this.f13704R);
        Object obj = this.f13730x;
        if ((obj instanceof I1.d) && fragment == null) {
            androidx.savedstate.a savedStateRegistry = ((I1.d) obj).getSavedStateRegistry();
            savedStateRegistry.h("android:support:fragments", new androidx.savedstate.a.c() { // from class: androidx.fragment.app.G
                @Override // androidx.savedstate.a.c
                public final Bundle a() {
                    return this.f13683a.q1();
                }
            });
            Bundle bundleB = savedStateRegistry.b("android:support:fragments");
            if (bundleB != null) {
                o1(bundleB);
            }
        }
        Object obj2 = this.f13730x;
        if (obj2 instanceof p070f.f) {
            p070f.e activityResultRegistry = ((p070f.f) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR;
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f13692F = activityResultRegistry.m(str2 + "StartActivityForResult", new p084g.h(), new h());
            this.f13693G = activityResultRegistry.m(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f13694H = activityResultRegistry.m(str2 + "RequestPermissions", new p084g.g(), new a());
        }
        Object obj3 = this.f13730x;
        if (obj3 instanceof androidx.core.content.e) {
            ((androidx.core.content.e) obj3).addOnConfigurationChangedListener(this.f13724r);
        }
        Object obj4 = this.f13730x;
        if (obj4 instanceof androidx.core.content.f) {
            ((androidx.core.content.f) obj4).addOnTrimMemoryListener(this.f13725s);
        }
        Object obj5 = this.f13730x;
        if (obj5 instanceof androidx.core.app.q) {
            ((androidx.core.app.q) obj5).addOnMultiWindowModeChangedListener(this.f13726t);
        }
        Object obj6 = this.f13730x;
        if (obj6 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj6).addOnPictureInPictureModeChangedListener(this.f13727u);
        }
        Object obj7 = this.f13730x;
        if ((obj7 instanceof InterfaceC1139w) && fragment == null) {
            ((InterfaceC1139w) obj7).addMenuProvider(this.f13728v);
        }
    }

    void q(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f13709c.a(fragment);
            if (N0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (O0(fragment)) {
                this.f13696J = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle q1() {
        C1173b[] c1173bArr;
        Bundle bundle = new Bundle();
        r0();
        b0();
        e0(true);
        this.f13697K = true;
        this.f13704R.q(true);
        ArrayList arrayListY = this.f13709c.y();
        HashMap mapM = this.f13709c.m();
        if (!mapM.isEmpty()) {
            ArrayList arrayListZ = this.f13709c.z();
            int size = this.f13710d.size();
            if (size > 0) {
                c1173bArr = new C1173b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    c1173bArr[i10] = new C1173b((C1172a) this.f13710d.get(i10));
                    if (N0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f13710d.get(i10));
                    }
                }
            } else {
                c1173bArr = null;
            }
            K k10 = new K();
            k10.f13750a = arrayListY;
            k10.f13751b = arrayListZ;
            k10.f13752c = c1173bArr;
            k10.f13753d = this.f13717k.get();
            Fragment fragment = this.f13687A;
            if (fragment != null) {
                k10.f13754e = fragment.mWho;
            }
            k10.f13755f.addAll(this.f13718l.keySet());
            k10.f13756g.addAll(this.f13718l.values());
            k10.f13757h = new ArrayList(this.f13695I);
            bundle.putParcelable(SentryThread.JsonKeys.STATE, k10);
            for (String str : this.f13719m.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f13719m.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) mapM.get(str2));
            }
        } else if (N0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public Q r() {
        return new C1172a(this);
    }

    void r1() {
        synchronized (this.f13707a) {
            try {
                if (this.f13707a.size() == 1) {
                    this.f13730x.h().removeCallbacks(this.f13706T);
                    this.f13730x.h().post(this.f13706T);
                    A1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void s() {
        if (N0(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + this.f13714h);
        }
        C1172a c1172a = this.f13714h;
        if (c1172a != null) {
            c1172a.f13894u = false;
            c1172a.v();
            this.f13714h.q(true, new Runnable() { // from class: androidx.fragment.app.H
                @Override // java.lang.Runnable
                public final void run() {
                    I.c(this.f13684a);
                }
            });
            this.f13714h.g();
            this.f13715i = true;
            i0();
            this.f13715i = false;
            this.f13714h = null;
        }
    }

    Set s0(C1172a c1172a) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < c1172a.f13795c.size(); i10++) {
            Fragment fragment = ((Q.a) c1172a.f13795c.get(i10)).f13813b;
            if (fragment != null && c1172a.f13801i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    void s1(Fragment fragment, boolean z10) {
        ViewGroup viewGroupX0 = x0(fragment);
        if (viewGroupX0 == null || !(viewGroupX0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupX0).setDrawDisappearingViewsLast(!z10);
    }

    boolean t() {
        boolean zO0 = false;
        for (Fragment fragment : this.f13709c.l()) {
            if (fragment != null) {
                zO0 = O0(fragment);
            }
            if (zO0) {
                return true;
            }
        }
        return false;
    }

    void t1(Fragment fragment, AbstractC1203g.b bVar) {
        if (fragment.equals(j0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f13732z;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f13732z)));
            sb2.append("}");
        } else {
            AbstractC1196z abstractC1196z = this.f13730x;
            if (abstractC1196z != null) {
                sb2.append(abstractC1196z.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f13730x)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public int u0() {
        return this.f13710d.size() + (this.f13714h != null ? 1 : 0);
    }

    void u1(Fragment fragment) {
        if (fragment == null || (fragment.equals(j0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f13687A;
            this.f13687A = fragment;
            P(fragment2);
            P(this.f13687A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    AbstractC1193w w0() {
        return this.f13731y;
    }

    void w1(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    Set y(ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator it = ((C1172a) arrayList.get(i10)).f13795c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((Q.a) it.next()).f13813b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(Z.u(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    public AbstractC1195y y0() {
        AbstractC1195y abstractC1195y = this.f13688B;
        if (abstractC1195y != null) {
            return abstractC1195y;
        }
        Fragment fragment = this.f13732z;
        return fragment != null ? fragment.mFragmentManager.y0() : this.f13689C;
    }

    O z(Fragment fragment) {
        O oN = this.f13709c.n(fragment.mWho);
        if (oN != null) {
            return oN;
        }
        O o10 = new O(this.f13722p, this.f13709c, fragment);
        o10.o(this.f13730x.f().getClassLoader());
        o10.s(this.f13729w);
        return o10;
    }

    public List z0() {
        return this.f13709c.o();
    }

    public void z1(k kVar) {
        this.f13722p.p(kVar);
    }

    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f13743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13744b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        l(String str, int i10) {
            this.f13743a = str;
            this.f13744b = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f13743a);
            parcel.writeInt(this.f13744b);
        }

        l(Parcel parcel) {
            this.f13743a = parcel.readString();
            this.f13744b = parcel.readInt();
        }
    }
}
