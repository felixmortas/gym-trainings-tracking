package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.view.InterfaceC1139w;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.C1213q;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1191u extends ComponentActivity implements androidx.core.app.b.e {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    boolean mResumed;
    final C1194x mFragments = C1194x.b(new a());
    final C1213q mFragmentLifecycleRegistry = new C1213q(this);
    boolean mStopped = true;

    /* JADX INFO: renamed from: androidx.fragment.app.u$a */
    class a extends AbstractC1196z implements androidx.core.content.e, androidx.core.content.f, androidx.core.app.q, androidx.core.app.r, androidx.lifecycle.O, androidx.activity.H, p070f.f, I1.d, M, InterfaceC1139w {
        public a() {
            super(AbstractActivityC1191u.this);
        }

        @Override // androidx.fragment.app.M
        public void a(I i10, Fragment fragment) {
            AbstractActivityC1191u.this.onAttachFragment(fragment);
        }

        @Override // androidx.core.view.InterfaceC1139w
        public void addMenuProvider(androidx.core.view.B b10) {
            AbstractActivityC1191u.this.addMenuProvider(b10);
        }

        @Override // androidx.core.content.e
        public void addOnConfigurationChangedListener(L.a aVar) {
            AbstractActivityC1191u.this.addOnConfigurationChangedListener(aVar);
        }

        @Override // androidx.core.app.q
        public void addOnMultiWindowModeChangedListener(L.a aVar) {
            AbstractActivityC1191u.this.addOnMultiWindowModeChangedListener(aVar);
        }

        @Override // androidx.core.app.r
        public void addOnPictureInPictureModeChangedListener(L.a aVar) {
            AbstractActivityC1191u.this.addOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // androidx.core.content.f
        public void addOnTrimMemoryListener(L.a aVar) {
            AbstractActivityC1191u.this.addOnTrimMemoryListener(aVar);
        }

        @Override // androidx.fragment.app.AbstractC1193w
        public View c(int i10) {
            return AbstractActivityC1191u.this.findViewById(i10);
        }

        @Override // androidx.fragment.app.AbstractC1193w
        public boolean d() {
            Window window = AbstractActivityC1191u.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p070f.f
        public p070f.e getActivityResultRegistry() {
            return AbstractActivityC1191u.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.InterfaceC1211o
        public AbstractC1203g getLifecycle() {
            return AbstractActivityC1191u.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.H
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return AbstractActivityC1191u.this.getOnBackPressedDispatcher();
        }

        @Override // I1.d
        public androidx.savedstate.a getSavedStateRegistry() {
            return AbstractActivityC1191u.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.O
        public androidx.lifecycle.N getViewModelStore() {
            return AbstractActivityC1191u.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.AbstractC1196z
        public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            AbstractActivityC1191u.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC1196z
        public LayoutInflater k() {
            return AbstractActivityC1191u.this.getLayoutInflater().cloneInContext(AbstractActivityC1191u.this);
        }

        @Override // androidx.fragment.app.AbstractC1196z
        public boolean m(String str) {
            return androidx.core.app.b.x(AbstractActivityC1191u.this, str);
        }

        @Override // androidx.fragment.app.AbstractC1196z
        public void p() {
            q();
        }

        public void q() {
            AbstractActivityC1191u.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.AbstractC1196z
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public AbstractActivityC1191u j() {
            return AbstractActivityC1191u.this;
        }

        @Override // androidx.core.view.InterfaceC1139w
        public void removeMenuProvider(androidx.core.view.B b10) {
            AbstractActivityC1191u.this.removeMenuProvider(b10);
        }

        @Override // androidx.core.content.e
        public void removeOnConfigurationChangedListener(L.a aVar) {
            AbstractActivityC1191u.this.removeOnConfigurationChangedListener(aVar);
        }

        @Override // androidx.core.app.q
        public void removeOnMultiWindowModeChangedListener(L.a aVar) {
            AbstractActivityC1191u.this.removeOnMultiWindowModeChangedListener(aVar);
        }

        @Override // androidx.core.app.r
        public void removeOnPictureInPictureModeChangedListener(L.a aVar) {
            AbstractActivityC1191u.this.removeOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // androidx.core.content.f
        public void removeOnTrimMemoryListener(L.a aVar) {
            AbstractActivityC1191u.this.removeOnTrimMemoryListener(aVar);
        }
    }

    public AbstractActivityC1191u() {
        u();
    }

    public static /* synthetic */ Bundle s(AbstractActivityC1191u abstractActivityC1191u) {
        abstractActivityC1191u.markFragmentsCreated();
        abstractActivityC1191u.mFragmentLifecycleRegistry.i(AbstractC1203g.a.ON_STOP);
        return new Bundle();
    }

    private void u() {
        getSavedStateRegistry().h(LIFECYCLE_TAG, new androidx.savedstate.a.c() { // from class: androidx.fragment.app.q
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return AbstractActivityC1191u.s(this.f13987a);
            }
        });
        addOnConfigurationChangedListener(new L.a() { // from class: androidx.fragment.app.r
            @Override // L.a
            public final void accept(Object obj) {
                this.f13988a.mFragments.m();
            }
        });
        addOnNewIntentListener(new L.a() { // from class: androidx.fragment.app.s
            @Override // L.a
            public final void accept(Object obj) {
                this.f13989a.mFragments.m();
            }
        });
        addOnContextAvailableListener(new p056e.b() { // from class: androidx.fragment.app.t
            @Override // p056e.b
            public final void a(Context context) {
                this.f13990a.mFragments.a(null);
            }
        });
    }

    private static boolean v(I i10, AbstractC1203g.b bVar) {
        boolean zV = false;
        for (Fragment fragment : i10.z0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zV |= v(fragment.getChildFragmentManager(), bVar);
                }
                V v10 = fragment.mViewLifecycleOwner;
                if (v10 != null && v10.getLifecycle().b().b(AbstractC1203g.b.STARTED)) {
                    fragment.mViewLifecycleOwner.f(bVar);
                    zV = true;
                }
                if (fragment.mLifecycleRegistry.b().b(AbstractC1203g.b.STARTED)) {
                    fragment.mLifecycleRegistry.n(bVar);
                    zV = true;
                }
            }
        }
        return zV;
    }

    final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.n(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.l().a0(str, fileDescriptor, printWriter, strArr);
        }
    }

    public I getSupportFragmentManager() {
        return this.mFragments.l();
    }

    @Deprecated
    public androidx.loader.app.a getSupportLoaderManager() {
        return androidx.loader.app.a.b(this);
    }

    void markFragmentsCreated() {
        while (v(getSupportFragmentManager(), AbstractC1203g.b.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.m();
        super.onActivityResult(i10, i11, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.i(AbstractC1203g.a.ON_CREATE);
        this.mFragments.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mFragments.f();
        this.mFragmentLifecycleRegistry.i(AbstractC1203g.a.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.g();
        this.mFragmentLifecycleRegistry.i(AbstractC1203g.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.mFragments.m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.k();
    }

    protected void onResumeFragments() {
        this.mFragmentLifecycleRegistry.i(AbstractC1203g.a.ON_RESUME);
        this.mFragments.h();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.mFragments.m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.c();
        }
        this.mFragments.k();
        this.mFragmentLifecycleRegistry.i(AbstractC1203g.a.ON_START);
        this.mFragments.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.j();
        this.mFragmentLifecycleRegistry.i(AbstractC1203g.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(androidx.core.app.v vVar) {
        androidx.core.app.b.v(this, vVar);
    }

    public void setExitSharedElementCallback(androidx.core.app.v vVar) {
        androidx.core.app.b.w(this, vVar);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i10) {
        startActivityFromFragment(fragment, intent, i10, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            androidx.core.app.b.z(this, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        androidx.core.app.b.r(this);
    }

    public void supportPostponeEnterTransition() {
        androidx.core.app.b.s(this);
    }

    public void supportStartPostponedEnterTransition() {
        androidx.core.app.b.A(this);
    }

    @Override // androidx.core.app.b.e
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 == -1) {
            androidx.core.app.b.y(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i10, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }
}
