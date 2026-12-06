package androidx.recyclerview.widget;

import M.A;
import M.B;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1096a;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class k extends C1096a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final RecyclerView f15975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f15976b;

    public static class a extends C1096a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k f15977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f15978b = new WeakHashMap();

        public a(k kVar) {
            this.f15977a = kVar;
        }

        C1096a c(View view) {
            return (C1096a) this.f15978b.remove(view);
        }

        void d(View view) {
            C1096a c1096aL = AbstractC1099b0.l(view);
            if (c1096aL == null || c1096aL == this) {
                return;
            }
            this.f15978b.put(view, c1096aL);
        }

        @Override // androidx.core.view.C1096a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            C1096a c1096a = (C1096a) this.f15978b.get(view);
            return c1096a != null ? c1096a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.core.view.C1096a
        public B getAccessibilityNodeProvider(View view) {
            C1096a c1096a = (C1096a) this.f15978b.get(view);
            return c1096a != null ? c1096a.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            C1096a c1096a = (C1096a) this.f15978b.get(view);
            if (c1096a != null) {
                c1096a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            if (this.f15977a.d() || this.f15977a.f15975a.getLayoutManager() == null) {
                super.onInitializeAccessibilityNodeInfo(view, a10);
                return;
            }
            this.f15977a.f15975a.getLayoutManager().S0(view, a10);
            C1096a c1096a = (C1096a) this.f15978b.get(view);
            if (c1096a != null) {
                c1096a.onInitializeAccessibilityNodeInfo(view, a10);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, a10);
            }
        }

        @Override // androidx.core.view.C1096a
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            C1096a c1096a = (C1096a) this.f15978b.get(view);
            if (c1096a != null) {
                c1096a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C1096a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1096a c1096a = (C1096a) this.f15978b.get(viewGroup);
            return c1096a != null ? c1096a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.C1096a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (this.f15977a.d() || this.f15977a.f15975a.getLayoutManager() == null) {
                return super.performAccessibilityAction(view, i10, bundle);
            }
            C1096a c1096a = (C1096a) this.f15978b.get(view);
            if (c1096a != null) {
                if (c1096a.performAccessibilityAction(view, i10, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            return this.f15977a.f15975a.getLayoutManager().m1(view, i10, bundle);
        }

        @Override // androidx.core.view.C1096a
        public void sendAccessibilityEvent(View view, int i10) {
            C1096a c1096a = (C1096a) this.f15978b.get(view);
            if (c1096a != null) {
                c1096a.sendAccessibilityEvent(view, i10);
            } else {
                super.sendAccessibilityEvent(view, i10);
            }
        }

        @Override // androidx.core.view.C1096a
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            C1096a c1096a = (C1096a) this.f15978b.get(view);
            if (c1096a != null) {
                c1096a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public k(RecyclerView recyclerView) {
        this.f15975a = recyclerView;
        C1096a c1096aC = c();
        if (c1096aC == null || !(c1096aC instanceof a)) {
            this.f15976b = new a(this);
        } else {
            this.f15976b = (a) c1096aC;
        }
    }

    public C1096a c() {
        return this.f15976b;
    }

    boolean d() {
        return this.f15975a.s0();
    }

    @Override // androidx.core.view.C1096a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || d()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().O0(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C1096a
    public void onInitializeAccessibilityNodeInfo(View view, A a10) {
        super.onInitializeAccessibilityNodeInfo(view, a10);
        if (d() || this.f15975a.getLayoutManager() == null) {
            return;
        }
        this.f15975a.getLayoutManager().Q0(a10);
    }

    @Override // androidx.core.view.C1096a
    public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
        if (super.performAccessibilityAction(view, i10, bundle)) {
            return true;
        }
        if (d() || this.f15975a.getLayoutManager() == null) {
            return false;
        }
        return this.f15975a.getLayoutManager().k1(i10, bundle);
    }
}
