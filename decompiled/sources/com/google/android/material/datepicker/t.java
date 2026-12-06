package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class t<S> extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f22428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1733a f22429d;

    class a extends x {
        a() {
        }

        @Override // com.google.android.material.datepicker.x
        public void a() {
            Iterator it = t.this.f22453a.iterator();
            while (it.hasNext()) {
                ((x) it.next()).a();
            }
        }

        @Override // com.google.android.material.datepicker.x
        public void b(Object obj) {
            Iterator it = t.this.f22453a.iterator();
            while (it.hasNext()) {
                ((x) it.next()).b(obj);
            }
        }
    }

    static t x(j jVar, int i10, C1733a c1733a) {
        t tVar = new t();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", jVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c1733a);
        tVar.setArguments(bundle);
        return tVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f22427b = bundle.getInt("THEME_RES_ID_KEY");
        this.f22428c = (j) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f22429d = (C1733a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f22428c.n(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f22427b)), viewGroup, bundle, this.f22429d, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f22427b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f22428c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f22429d);
    }
}
