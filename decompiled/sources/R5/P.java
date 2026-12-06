package R5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class P extends Fragment implements InterfaceC0854g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final WeakHashMap f6445d = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6446a = Collections.synchronizedMap(new p242s.a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6447b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f6448c;

    public static P x(AbstractActivityC1191u abstractActivityC1191u) {
        P p10;
        WeakHashMap weakHashMap = f6445d;
        WeakReference weakReference = (WeakReference) weakHashMap.get(abstractActivityC1191u);
        if (weakReference != null && (p10 = (P) weakReference.get()) != null) {
            return p10;
        }
        try {
            P p11 = (P) abstractActivityC1191u.getSupportFragmentManager().n0("SupportLifecycleFragmentImpl");
            if (p11 == null || p11.isRemoving()) {
                p11 = new P();
                abstractActivityC1191u.getSupportFragmentManager().r().e(p11, "SupportLifecycleFragmentImpl").h();
            }
            weakHashMap.put(abstractActivityC1191u, new WeakReference(p11));
            return p11;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
        }
    }

    @Override // R5.InterfaceC0854g
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (this.f6446a.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.f6446a.put(str, lifecycleCallback);
        if (this.f6447b > 0) {
            new p091g6.e(Looper.getMainLooper()).post(new O(this, lifecycleCallback, str));
        }
    }

    @Override // R5.InterfaceC0854g
    public final LifecycleCallback d(String str, Class cls) {
        return (LifecycleCallback) cls.cast(this.f6446a.get(str));
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f6446a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // R5.InterfaceC0854g
    public final /* synthetic */ Activity l() {
        return getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Iterator it = this.f6446a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6447b = 1;
        this.f6448c = bundle;
        for (Map.Entry entry : this.f6446a.entrySet()) {
            ((LifecycleCallback) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f6447b = 5;
        Iterator it = this.f6446a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f6447b = 3;
        Iterator it = this.f6446a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f6446a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f6447b = 2;
        Iterator it = this.f6446a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).j();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f6447b = 4;
        Iterator it = this.f6446a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).k();
        }
    }
}
