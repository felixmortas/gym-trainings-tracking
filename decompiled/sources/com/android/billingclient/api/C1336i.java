package com.android.billingclient.api;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1336i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.N f18714a;

    /* JADX INFO: renamed from: com.android.billingclient.api.i$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.gms.internal.play_billing.N f18715a;

        /* synthetic */ a(p167m2.G g10) {
        }

        public C1336i a() {
            if (this.f18715a != null) {
                return new C1336i(this, null);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        public a b(List list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (!"play_pass_subs".equals(bVar.c())) {
                    hashSet.add(bVar.c());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f18715a = com.google.android.gms.internal.play_billing.N.m(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.i$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f18717b;

        /* JADX INFO: renamed from: com.android.billingclient.api.i$b$a */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f18718a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f18719b;

            /* synthetic */ a(p167m2.G g10) {
            }

            public b a() {
                if ("first_party".equals(this.f18719b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f18718a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (this.f18719b != null) {
                    return new b(this, null);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            public a b(String str) {
                this.f18718a = str;
                return this;
            }

            public a c(String str) {
                this.f18719b = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, p167m2.G g10) {
            this.f18716a = aVar.f18718a;
            this.f18717b = aVar.f18719b;
        }

        public static a a() {
            return new a(null);
        }

        public final String b() {
            return this.f18716a;
        }

        public final String c() {
            return this.f18717b;
        }
    }

    /* synthetic */ C1336i(a aVar, p167m2.G g10) {
        this.f18714a = aVar.f18715a;
    }

    public static a a() {
        return new a(null);
    }

    public final com.google.android.gms.internal.play_billing.N b() {
        return this.f18714a;
    }

    public final String c() {
        return ((b) this.f18714a.get(0)).c();
    }
}
