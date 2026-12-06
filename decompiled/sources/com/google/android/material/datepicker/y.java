package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
abstract class y extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final LinkedHashSet f22453a = new LinkedHashSet();

    y() {
    }

    boolean v(x xVar) {
        return this.f22453a.add(xVar);
    }

    void w() {
        this.f22453a.clear();
    }
}
