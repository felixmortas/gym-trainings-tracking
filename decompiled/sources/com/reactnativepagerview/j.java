package com.reactnativepagerview;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends RecyclerView.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f26347d = new ArrayList();

    public final View A(int i10) {
        Object obj = this.f26347d.get(i10);
        q.f(obj, "get(...)");
        return (View) obj;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void o(k holder, int i10) {
        q.g(holder, "holder");
        FrameLayout frameLayoutN = holder.N();
        View viewA = A(i10);
        holder.H(false);
        if (frameLayoutN.getChildCount() > 0) {
            frameLayoutN.removeAllViews();
        }
        if (viewA.getParent() != null) {
            ViewParent parent = viewA.getParent();
            q.e(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((FrameLayout) parent).removeView(viewA);
        }
        frameLayoutN.addView(viewA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public k q(ViewGroup parent, int i10) {
        q.g(parent, "parent");
        return k.f26348u.a(parent);
    }

    public final void D() {
        int size = this.f26347d.size();
        int i10 = 1;
        if (1 <= size) {
            while (true) {
                Object obj = this.f26347d.get(i10 - 1);
                q.f(obj, "get(...)");
                View view = (View) obj;
                ViewParent parent = view.getParent();
                if ((parent != null ? parent.getParent() : null) != null) {
                    ViewParent parent2 = view.getParent().getParent();
                    q.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    Object parent3 = view.getParent();
                    q.e(parent3, "null cannot be cast to non-null type android.view.View");
                    ((ViewGroup) parent2).removeView((View) parent3);
                }
                if (i10 == size) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        int size2 = this.f26347d.size();
        this.f26347d.clear();
        l(0, size2);
    }

    public final void E(View child) {
        q.g(child, "child");
        int iIndexOf = this.f26347d.indexOf(child);
        if (iIndexOf > -1) {
            F(iIndexOf);
        }
    }

    public final void F(int i10) {
        if (i10 < 0 || i10 >= this.f26347d.size()) {
            return;
        }
        this.f26347d.remove(i10);
        m(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f26347d.size();
    }

    public final void z(View child, int i10) {
        q.g(child, "child");
        this.f26347d.add(i10, child);
        k(i10);
    }
}
