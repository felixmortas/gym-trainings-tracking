package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I;
import androidx.lifecycle.AbstractC1203g;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f19098a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n.b f19099b;

    class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC1203g f19100a;

        a(AbstractC1203g abstractC1203g) {
            this.f19100a = abstractC1203g;
        }

        @Override // com.bumptech.glide.manager.k
        public void onDestroy() {
            l.this.f19098a.remove(this.f19100a);
        }

        @Override // com.bumptech.glide.manager.k
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.k
        public void onStop() {
        }
    }

    private final class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I f19102a;

        b(I i10) {
            this.f19102a = i10;
        }

        private void b(I i10, Set set) {
            List listZ0 = i10.z0();
            int size = listZ0.size();
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = (Fragment) listZ0.get(i11);
                b(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.m mVarA = l.this.a(fragment.getLifecycle());
                if (mVarA != null) {
                    set.add(mVarA);
                }
            }
        }

        @Override // com.bumptech.glide.manager.o
        public Set a() {
            HashSet hashSet = new HashSet();
            b(this.f19102a, hashSet);
            return hashSet;
        }
    }

    l(n.b bVar) {
        this.f19099b = bVar;
    }

    com.bumptech.glide.m a(AbstractC1203g abstractC1203g) {
        S2.l.b();
        return (com.bumptech.glide.m) this.f19098a.get(abstractC1203g);
    }

    com.bumptech.glide.m b(Context context, com.bumptech.glide.c cVar, AbstractC1203g abstractC1203g, I i10, boolean z10) {
        S2.l.b();
        com.bumptech.glide.m mVarA = a(abstractC1203g);
        if (mVarA != null) {
            return mVarA;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(abstractC1203g);
        com.bumptech.glide.m mVarA2 = this.f19099b.a(cVar, lifecycleLifecycle, new b(i10), context);
        this.f19098a.put(abstractC1203g, mVarA2);
        lifecycleLifecycle.c(new a(abstractC1203g));
        if (z10) {
            mVarA2.onStart();
        }
        return mVarA2;
    }
}
