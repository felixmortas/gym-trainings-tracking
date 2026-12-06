package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.android.billingclient.api.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1333f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f18646a;

    /* JADX INFO: renamed from: com.android.billingclient.api.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f18647a = new HashSet();

        public a a(int i10) {
            this.f18647a.add(Integer.valueOf(i10));
            return this;
        }

        public C1333f b() {
            return new C1333f(this.f18647a, null);
        }
    }

    /* synthetic */ C1333f(Set set, p167m2.D d10) {
        this.f18646a = new ArrayList(Collections.unmodifiableList(new ArrayList(set)));
    }

    public static a a() {
        return new a();
    }

    final ArrayList b() {
        return this.f18646a;
    }
}
