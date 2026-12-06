package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.AbstractC1099b0;
import androidx.lifecycle.AbstractC1203g;
import io.sentry.protocol.SentryThread;

/* JADX INFO: loaded from: classes.dex */
class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f13781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P f13782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Fragment f13783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13784d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13785e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f13786a;

        a(View view) {
            this.f13786a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f13786a.removeOnAttachStateChangeListener(this);
            AbstractC1099b0.k0(this.f13786a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13788a;

        static {
            int[] iArr = new int[AbstractC1203g.b.values().length];
            f13788a = iArr;
            try {
                iArr[AbstractC1203g.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13788a[AbstractC1203g.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13788a[AbstractC1203g.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13788a[AbstractC1203g.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    O(B b10, P p10, Fragment fragment) {
        this.f13781a = b10;
        this.f13782b = p10;
        this.f13783c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f13783c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f13783c.mView) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f13783c);
        }
        Bundle bundle = this.f13783c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f13783c.performActivityCreated(bundle2);
        this.f13781a.a(this.f13783c, bundle2, false);
    }

    void b() {
        Fragment fragmentQ0 = I.q0(this.f13783c.mContainer);
        Fragment parentFragment = this.f13783c.getParentFragment();
        if (fragmentQ0 != null && !fragmentQ0.equals(parentFragment)) {
            Fragment fragment = this.f13783c;
            p071f0.c.o(fragment, fragmentQ0, fragment.mContainerId);
        }
        int iJ = this.f13782b.j(this.f13783c);
        Fragment fragment2 = this.f13783c;
        fragment2.mContainer.addView(fragment2.mView, iJ);
    }

    void c() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f13783c);
        }
        Fragment fragment = this.f13783c;
        Fragment fragment2 = fragment.mTarget;
        O oN = null;
        if (fragment2 != null) {
            O oN2 = this.f13782b.n(fragment2.mWho);
            if (oN2 == null) {
                throw new IllegalStateException("Fragment " + this.f13783c + " declared target fragment " + this.f13783c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f13783c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            oN = oN2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (oN = this.f13782b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f13783c + " declared target fragment " + this.f13783c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (oN != null) {
            oN.m();
        }
        Fragment fragment4 = this.f13783c;
        fragment4.mHost = fragment4.mFragmentManager.A0();
        Fragment fragment5 = this.f13783c;
        fragment5.mParentFragment = fragment5.mFragmentManager.D0();
        this.f13781a.g(this.f13783c, false);
        this.f13783c.performAttach();
        this.f13781a.b(this.f13783c, false);
    }

    int d() {
        Fragment fragment = this.f13783c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f13785e;
        int i10 = b.f13788a[fragment.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f13783c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f13785e, 2);
                View view = this.f13783c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f13785e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f13783c;
        if (fragment3.mInDynamicContainer && fragment3.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f13783c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.f13783c;
        ViewGroup viewGroup = fragment4.mContainer;
        Z.d.a aVarS = viewGroup != null ? Z.u(viewGroup, fragment4.getParentFragmentManager()).s(this) : null;
        if (aVarS == Z.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarS == Z.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.f13783c;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.f13783c;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f13783c.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (I.N0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f13783c);
        }
        return iMin;
    }

    void e() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f13783c);
        }
        Bundle bundle = this.f13783c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f13783c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f13781a.h(fragment, bundle2, false);
            this.f13783c.performCreate(bundle2);
            this.f13781a.c(this.f13783c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f13783c.mFromLayout) {
            return;
        }
        if (I.N0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f13783c);
        }
        Bundle bundle = this.f13783c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f13783c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f13783c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = fragment.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f13783c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.w0().c(this.f13783c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f13783c;
                    if (!fragment2.mRestored && !fragment2.mInDynamicContainer) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f13783c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f13783c.mContainerId) + " (" + resourceName + ") for fragment " + this.f13783c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    p071f0.c.n(this.f13783c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f13783c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f13783c.mView != null) {
            if (I.N0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f13783c);
            }
            this.f13783c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f13783c;
            fragment4.mView.setTag(p057e0.b.f27542a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f13783c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (this.f13783c.mView.isAttachedToWindow()) {
                AbstractC1099b0.k0(this.f13783c.mView);
            } else {
                View view = this.f13783c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f13783c.performViewCreated();
            B b10 = this.f13781a;
            Fragment fragment6 = this.f13783c;
            b10.m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f13783c.mView.getVisibility();
            this.f13783c.setPostOnViewCreatedAlpha(this.f13783c.mView.getAlpha());
            Fragment fragment7 = this.f13783c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f13783c.setFocusedView(viewFindFocus);
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f13783c);
                    }
                }
                this.f13783c.mView.setAlpha(0.0f);
            }
        }
        this.f13783c.mState = 2;
    }

    void g() {
        Fragment fragmentF;
        if (I.N0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f13783c);
        }
        Fragment fragment = this.f13783c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        if (z10) {
            Fragment fragment2 = this.f13783c;
            if (!fragment2.mBeingSaved) {
                this.f13782b.B(fragment2.mWho, null);
            }
        }
        if (!z10 && !this.f13782b.p().r(this.f13783c)) {
            String str = this.f13783c.mTargetWho;
            if (str != null && (fragmentF = this.f13782b.f(str)) != null && fragmentF.mRetainInstance) {
                this.f13783c.mTarget = fragmentF;
            }
            this.f13783c.mState = 0;
            return;
        }
        AbstractC1196z abstractC1196z = this.f13783c.mHost;
        if (abstractC1196z instanceof androidx.lifecycle.O) {
            zIsChangingConfigurations = this.f13782b.p().o();
        } else if (abstractC1196z.f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC1196z.f()).isChangingConfigurations();
        }
        if ((z10 && !this.f13783c.mBeingSaved) || zIsChangingConfigurations) {
            this.f13782b.p().g(this.f13783c, false);
        }
        this.f13783c.performDestroy();
        this.f13781a.d(this.f13783c, false);
        for (O o10 : this.f13782b.k()) {
            if (o10 != null) {
                Fragment fragmentK = o10.k();
                if (this.f13783c.mWho.equals(fragmentK.mTargetWho)) {
                    fragmentK.mTarget = this.f13783c;
                    fragmentK.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f13783c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f13782b.f(str2);
        }
        this.f13782b.s(this);
    }

    void h() {
        View view;
        if (I.N0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f13783c);
        }
        Fragment fragment = this.f13783c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f13783c.performDestroyView();
        this.f13781a.n(this.f13783c, false);
        Fragment fragment2 = this.f13783c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.n(null);
        this.f13783c.mInLayout = false;
    }

    void i() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f13783c);
        }
        this.f13783c.performDetach();
        this.f13781a.e(this.f13783c, false);
        Fragment fragment = this.f13783c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f13782b.p().r(this.f13783c)) {
            return;
        }
        if (I.N0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f13783c);
        }
        this.f13783c.initState();
    }

    void j() {
        Fragment fragment = this.f13783c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (I.N0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f13783c);
            }
            Bundle bundle = this.f13783c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f13783c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f13783c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f13783c;
                fragment3.mView.setTag(p057e0.b.f27542a, fragment3);
                Fragment fragment4 = this.f13783c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f13783c.performViewCreated();
                B b10 = this.f13781a;
                Fragment fragment5 = this.f13783c;
                b10.m(fragment5, fragment5.mView, bundle2, false);
                this.f13783c.mState = 2;
            }
        }
    }

    Fragment k() {
        return this.f13783c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f13784d) {
            if (I.N0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f13784d = true;
            boolean z10 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f13783c;
                int i10 = fragment.mState;
                if (iD == i10) {
                    if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f13783c.mBeingSaved) {
                        if (I.N0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f13783c);
                        }
                        this.f13782b.p().g(this.f13783c, true);
                        this.f13782b.s(this);
                        if (I.N0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f13783c);
                        }
                        this.f13783c.initState();
                    }
                    Fragment fragment2 = this.f13783c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            Z zU = Z.u(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f13783c.mHidden) {
                                zU.k(this);
                            } else {
                                zU.m(this);
                            }
                        }
                        Fragment fragment3 = this.f13783c;
                        I i11 = fragment3.mFragmentManager;
                        if (i11 != null) {
                            i11.L0(fragment3);
                        }
                        Fragment fragment4 = this.f13783c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f13783c.mChildFragmentManager.M();
                    }
                    return;
                }
                if (iD <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f13782b.q(fragment.mWho) == null) {
                                this.f13782b.B(this.f13783c.mWho, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f13783c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (I.N0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f13783c);
                            }
                            Fragment fragment5 = this.f13783c;
                            if (fragment5.mBeingSaved) {
                                this.f13782b.B(fragment5.mWho, q());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                r();
                            }
                            Fragment fragment6 = this.f13783c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                Z.u(viewGroup2, fragment6.getParentFragmentManager()).l(this);
                            }
                            this.f13783c.mState = 3;
                            break;
                        case 4:
                            u();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                Z.u(viewGroup3, fragment.getParentFragmentManager()).j(Z.d.b.c(this.f13783c.mView.getVisibility()), this);
                            }
                            this.f13783c.mState = 4;
                            break;
                        case 5:
                            t();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f13784d = false;
        }
    }

    void n() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f13783c);
        }
        this.f13783c.performPause();
        this.f13781a.f(this.f13783c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f13783c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f13783c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f13783c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f13783c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f13783c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            N n10 = (N) this.f13783c.mSavedFragmentState.getParcelable(SentryThread.JsonKeys.STATE);
            if (n10 != null) {
                Fragment fragment3 = this.f13783c;
                fragment3.mTargetWho = n10.f13778m;
                fragment3.mTargetRequestCode = n10.f13779n;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f13783c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = n10.f13780o;
                }
            }
            Fragment fragment4 = this.f13783c;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e10) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + k(), e10);
        }
    }

    void p() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f13783c);
        }
        View focusedView = this.f13783c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (I.N0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f13783c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f13783c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f13783c.setFocusedView(null);
        this.f13783c.performResume();
        this.f13781a.i(this.f13783c, false);
        this.f13782b.B(this.f13783c.mWho, null);
        Fragment fragment = this.f13783c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f13783c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable(SentryThread.JsonKeys.STATE, new N(this.f13783c));
        if (this.f13783c.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.f13783c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f13781a.j(this.f13783c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f13783c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleQ1 = this.f13783c.mChildFragmentManager.q1();
            if (!bundleQ1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleQ1);
            }
            if (this.f13783c.mView != null) {
                r();
            }
            SparseArray<Parcelable> sparseArray = this.f13783c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f13783c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f13783c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f13783c.mView == null) {
            return;
        }
        if (I.N0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f13783c + " with view " + this.f13783c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f13783c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f13783c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f13783c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f13783c.mSavedViewRegistryState = bundle;
    }

    void s(int i10) {
        this.f13785e = i10;
    }

    void t() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f13783c);
        }
        this.f13783c.performStart();
        this.f13781a.k(this.f13783c, false);
    }

    void u() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f13783c);
        }
        this.f13783c.performStop();
        this.f13781a.l(this.f13783c, false);
    }

    O(B b10, P p10, ClassLoader classLoader, AbstractC1195y abstractC1195y, Bundle bundle) {
        this.f13781a = b10;
        this.f13782b = p10;
        Fragment fragmentD = ((N) bundle.getParcelable(SentryThread.JsonKeys.STATE)).d(abstractC1195y, classLoader);
        this.f13783c = fragmentD;
        fragmentD.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentD.setArguments(bundle2);
        if (I.N0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentD);
        }
    }

    O(B b10, P p10, Fragment fragment, Bundle bundle) {
        this.f13781a = b10;
        this.f13782b = p10;
        this.f13783c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}
