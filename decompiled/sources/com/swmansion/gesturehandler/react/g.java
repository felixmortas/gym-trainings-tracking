package com.swmansion.gesturehandler.react;

import F9.AbstractC0771d;
import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements F9.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f26704a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f26705b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f26706c = new SparseArray();

    private final synchronized void d(final AbstractC0771d abstractC0771d) {
        try {
            Integer num = (Integer) this.f26705b.get(abstractC0771d.R());
            if (num != null) {
                this.f26705b.remove(abstractC0771d.R());
                ArrayList arrayList = (ArrayList) this.f26706c.get(num.intValue());
                if (arrayList != null) {
                    synchronized (arrayList) {
                        arrayList.remove(abstractC0771d);
                    }
                    if (arrayList.size() == 0) {
                        this.f26706c.remove(num.intValue());
                    }
                }
            }
            if (abstractC0771d.U() != null) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.e(abstractC0771d);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AbstractC0771d abstractC0771d) {
        abstractC0771d.o();
    }

    private final synchronized void k(int i10, AbstractC0771d abstractC0771d) {
        try {
            if (this.f26705b.get(abstractC0771d.R()) != null) {
                throw new IllegalStateException(("Handler " + abstractC0771d + " already attached").toString());
            }
            this.f26705b.put(abstractC0771d.R(), Integer.valueOf(i10));
            Object obj = this.f26706c.get(i10);
            if (obj == null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(abstractC0771d);
                this.f26706c.put(i10, arrayList);
            } else {
                synchronized (obj) {
                    ((ArrayList) obj).add(abstractC0771d);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // F9.j
    public synchronized ArrayList a(View view) {
        q.g(view, "view");
        return i(view.getId());
    }

    public final synchronized boolean c(int i10, int i11, int i12) {
        boolean z10;
        AbstractC0771d abstractC0771d = (AbstractC0771d) this.f26704a.get(i10);
        if (abstractC0771d != null) {
            d(abstractC0771d);
            abstractC0771d.r0(i12);
            k(i11, abstractC0771d);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10;
    }

    public final synchronized void f() {
        this.f26704a.clear();
        this.f26705b.clear();
        this.f26706c.clear();
    }

    public final synchronized void g(int i10) {
        AbstractC0771d abstractC0771d = (AbstractC0771d) this.f26704a.get(i10);
        if (abstractC0771d != null) {
            d(abstractC0771d);
            this.f26704a.remove(i10);
        }
    }

    public final synchronized AbstractC0771d h(int i10) {
        return (AbstractC0771d) this.f26704a.get(i10);
    }

    public final synchronized ArrayList i(int i10) {
        return (ArrayList) this.f26706c.get(i10);
    }

    public final synchronized void j(AbstractC0771d handler) {
        q.g(handler, "handler");
        this.f26704a.put(handler.R(), handler);
    }
}
