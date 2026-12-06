package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class LegacySavedStateHandleController {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LegacySavedStateHandleController f14063a = new LegacySavedStateHandleController();

    public static final class a implements androidx.savedstate.a.InterfaceC0278a {
        @Override // androidx.savedstate.a.InterfaceC0278a
        public void a(I1.d owner) {
            kotlin.jvm.internal.q.g(owner, "owner");
            if (!(owner instanceof O)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            N viewModelStore = ((O) owner).getViewModelStore();
            androidx.savedstate.a savedStateRegistry = owner.getSavedStateRegistry();
            Iterator it = viewModelStore.c().iterator();
            while (it.hasNext()) {
                I iB = viewModelStore.b((String) it.next());
                kotlin.jvm.internal.q.d(iB);
                LegacySavedStateHandleController.a(iB, savedStateRegistry, owner.getLifecycle());
            }
            if (viewModelStore.c().isEmpty()) {
                return;
            }
            savedStateRegistry.i(a.class);
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void a(I viewModel, androidx.savedstate.a registry, AbstractC1203g lifecycle) {
        kotlin.jvm.internal.q.g(viewModel, "viewModel");
        kotlin.jvm.internal.q.g(registry, "registry");
        kotlin.jvm.internal.q.g(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.d()) {
            return;
        }
        savedStateHandleController.b(registry, lifecycle);
        f14063a.c(registry, lifecycle);
    }

    public static final SavedStateHandleController b(androidx.savedstate.a registry, AbstractC1203g lifecycle, String str, Bundle bundle) {
        kotlin.jvm.internal.q.g(registry, "registry");
        kotlin.jvm.internal.q.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.q.d(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, B.f14007f.a(registry.b(str), bundle));
        savedStateHandleController.b(registry, lifecycle);
        f14063a.c(registry, lifecycle);
        return savedStateHandleController;
    }

    private final void c(final androidx.savedstate.a aVar, final AbstractC1203g abstractC1203g) {
        AbstractC1203g.b bVarB = abstractC1203g.b();
        if (bVarB == AbstractC1203g.b.INITIALIZED || bVarB.b(AbstractC1203g.b.STARTED)) {
            aVar.i(a.class);
        } else {
            abstractC1203g.a(new InterfaceC1207k() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.InterfaceC1207k
                public void a(InterfaceC1211o source, AbstractC1203g.a event) {
                    kotlin.jvm.internal.q.g(source, "source");
                    kotlin.jvm.internal.q.g(event, "event");
                    if (event == AbstractC1203g.a.ON_START) {
                        abstractC1203g.d(this);
                        aVar.i(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        }
    }
}
