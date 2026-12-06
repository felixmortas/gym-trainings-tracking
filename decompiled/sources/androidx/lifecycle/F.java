package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class F extends L.d implements L.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f14028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L.b f14029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f14030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AbstractC1203g f14031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.savedstate.a f14032f;

    public F(Application application, I1.d owner, Bundle bundle) {
        kotlin.jvm.internal.q.g(owner, "owner");
        this.f14032f = owner.getSavedStateRegistry();
        this.f14031e = owner.getLifecycle();
        this.f14030d = bundle;
        this.f14028b = application;
        this.f14029c = application != null ? L.a.f14052f.b(application) : new L.a();
    }

    @Override // androidx.lifecycle.L.b
    public I a(Class modelClass) {
        kotlin.jvm.internal.q.g(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.L.b
    public I b(Class modelClass, p113i0.a extras) {
        kotlin.jvm.internal.q.g(modelClass, "modelClass");
        kotlin.jvm.internal.q.g(extras, "extras");
        String str = (String) extras.a(L.c.f14061d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(C.f14014a) == null || extras.a(C.f14015b) == null) {
            if (this.f14031e != null) {
                return d(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(L.a.f14054h);
        boolean zIsAssignableFrom = AbstractC1197a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? G.c(modelClass, G.f14034b) : G.c(modelClass, G.f14033a);
        if (constructorC == null) {
            return this.f14029c.b(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? G.d(modelClass, constructorC, C.b(extras)) : G.d(modelClass, constructorC, application, C.b(extras));
    }

    @Override // androidx.lifecycle.L.d
    public void c(I viewModel) {
        kotlin.jvm.internal.q.g(viewModel, "viewModel");
        if (this.f14031e != null) {
            androidx.savedstate.a aVar = this.f14032f;
            kotlin.jvm.internal.q.d(aVar);
            AbstractC1203g abstractC1203g = this.f14031e;
            kotlin.jvm.internal.q.d(abstractC1203g);
            LegacySavedStateHandleController.a(viewModel, aVar, abstractC1203g);
        }
    }

    public final I d(String key, Class modelClass) {
        I iD;
        Application application;
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(modelClass, "modelClass");
        AbstractC1203g abstractC1203g = this.f14031e;
        if (abstractC1203g == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC1197a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || this.f14028b == null) ? G.c(modelClass, G.f14034b) : G.c(modelClass, G.f14033a);
        if (constructorC == null) {
            return this.f14028b != null ? this.f14029c.a(modelClass) : L.c.f14059b.a().a(modelClass);
        }
        androidx.savedstate.a aVar = this.f14032f;
        kotlin.jvm.internal.q.d(aVar);
        SavedStateHandleController savedStateHandleControllerB = LegacySavedStateHandleController.b(aVar, abstractC1203g, key, this.f14030d);
        if (!zIsAssignableFrom || (application = this.f14028b) == null) {
            iD = G.d(modelClass, constructorC, savedStateHandleControllerB.c());
        } else {
            kotlin.jvm.internal.q.d(application);
            iD = G.d(modelClass, constructorC, application, savedStateHandleControllerB.c());
        }
        iD.e("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerB);
        return iD;
    }
}
