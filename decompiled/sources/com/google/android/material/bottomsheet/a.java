package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.C1129q0;
import androidx.core.view.L0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class a extends C1129q0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f22050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f22053d;

    public a(View view) {
        super(0);
        this.f22053d = new int[2];
        this.f22050a = view;
    }

    @Override // androidx.core.view.C1129q0.b
    public void onEnd(C1129q0 c1129q0) {
        this.f22050a.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.C1129q0.b
    public void onPrepare(C1129q0 c1129q0) {
        this.f22050a.getLocationOnScreen(this.f22053d);
        this.f22051b = this.f22053d[1];
    }

    @Override // androidx.core.view.C1129q0.b
    public L0 onProgress(L0 l10, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1129q0 c1129q0 = (C1129q0) it.next();
            if ((c1129q0.c() & L0.n.b()) != 0) {
                this.f22050a.setTranslationY(p223q6.a.c(this.f22052c, 0, c1129q0.b()));
                break;
            }
        }
        return l10;
    }

    @Override // androidx.core.view.C1129q0.b
    public C1129q0.a onStart(C1129q0 c1129q0, C1129q0.a aVar) {
        this.f22050a.getLocationOnScreen(this.f22053d);
        int i10 = this.f22051b - this.f22053d[1];
        this.f22052c = i10;
        this.f22050a.setTranslationY(i10);
        return aVar;
    }
}
