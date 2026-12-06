package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1331d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f18610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.N f18611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f18612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18613g;

    /* JADX INFO: renamed from: com.android.billingclient.api.d$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f18616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList f18617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f18618e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c.a f18619f;

        /* synthetic */ a(p167m2.x xVar) {
            c.a aVarA = c.a();
            c.a.e(aVarA);
            this.f18619f = aVarA;
        }

        public C1331d a() {
            ArrayList arrayList = this.f18617d;
            boolean z10 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            List list = this.f18616c;
            boolean z11 = (list == null || list.isEmpty()) ? false : true;
            if (!z10 && !z11) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            if (z10 && z11) {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            p167m2.x xVar = null;
            if (!z10) {
                List list2 = this.f18616c;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((b) it.next()) == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                    }
                }
            } else {
                if (this.f18617d.contains(null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                }
                if (this.f18617d.size() > 1) {
                    android.support.v4.media.session.b.a(this.f18617d.get(0));
                    throw null;
                }
            }
            C1331d c1331d = new C1331d(xVar);
            if (z10) {
                android.support.v4.media.session.b.a(this.f18617d.get(0));
                throw null;
            }
            c1331d.f18607a = z11 && !((b) this.f18616c.get(0)).b().i().isEmpty();
            c1331d.f18608b = this.f18614a;
            c1331d.f18609c = this.f18615b;
            c1331d.f18610d = this.f18619f.a();
            ArrayList arrayList2 = this.f18617d;
            c1331d.f18612f = arrayList2 != null ? new ArrayList(arrayList2) : new ArrayList();
            c1331d.f18613g = this.f18618e;
            List list3 = this.f18616c;
            c1331d.f18611e = list3 != null ? com.google.android.gms.internal.play_billing.N.m(list3) : com.google.android.gms.internal.play_billing.N.n();
            return c1331d;
        }

        public a b(boolean z10) {
            this.f18618e = z10;
            return this;
        }

        public a c(String str) {
            this.f18614a = str;
            return this;
        }

        public a d(List list) {
            this.f18616c = new ArrayList(list);
            return this;
        }

        public a e(c cVar) {
            this.f18619f = c.c(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1335h f18620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f18621b;

        /* JADX INFO: renamed from: com.android.billingclient.api.d$b$a */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private C1335h f18622a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f18623b;

            /* synthetic */ a(p167m2.x xVar) {
            }

            public b a() {
                com.google.android.gms.internal.play_billing.A.c(this.f18622a, "ProductDetails is required for constructing ProductDetailsParams.");
                return new b(this, null);
            }

            public a b(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("offerToken can not be empty");
                }
                this.f18623b = str;
                return this;
            }

            public a c(C1335h c1335h) {
                this.f18622a = c1335h;
                if (c1335h.c() != null) {
                    c1335h.c().getClass();
                    C1335h.b bVarC = c1335h.c();
                    if (bVarC.b() != null) {
                        this.f18623b = bVarC.b();
                    }
                }
                return this;
            }
        }

        /* synthetic */ b(a aVar, p167m2.x xVar) {
            this.f18620a = aVar.f18622a;
            this.f18621b = aVar.f18623b;
        }

        public static a a() {
            return new a(null);
        }

        public final C1335h b() {
            return this.f18620a;
        }

        public final String c() {
            return this.f18621b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.d$c */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f18626c = 0;

        /* JADX INFO: renamed from: com.android.billingclient.api.d$c$a */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f18627a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f18628b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f18629c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f18630d = 0;

            /* synthetic */ a(p167m2.x xVar) {
            }

            static /* synthetic */ a e(a aVar) {
                aVar.f18629c = true;
                return aVar;
            }

            public c a() {
                boolean z10 = true;
                p167m2.x xVar = null;
                if (TextUtils.isEmpty(this.f18627a) && TextUtils.isEmpty(null)) {
                    z10 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.f18628b);
                if (z10 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f18629c && !z10 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                c cVar = new c(xVar);
                cVar.f18624a = this.f18627a;
                cVar.f18626c = this.f18630d;
                cVar.f18625b = this.f18628b;
                return cVar;
            }

            public a b(String str) {
                this.f18627a = str;
                return this;
            }

            public a c(String str) {
                this.f18628b = str;
                return this;
            }

            public a d(int i10) {
                this.f18630d = i10;
                return this;
            }

            public final a f(String str) {
                this.f18627a = str;
                return this;
            }
        }

        /* synthetic */ c(p167m2.x xVar) {
        }

        public static a a() {
            return new a(null);
        }

        static /* bridge */ /* synthetic */ a c(c cVar) {
            a aVarA = a();
            aVarA.f(cVar.f18624a);
            aVarA.d(cVar.f18626c);
            aVarA.c(cVar.f18625b);
            return aVarA;
        }

        final int b() {
            return this.f18626c;
        }

        final String d() {
            return this.f18624a;
        }

        final String e() {
            return this.f18625b;
        }
    }

    /* synthetic */ C1331d(p167m2.x xVar) {
    }

    public static a a() {
        return new a(null);
    }

    public int b() {
        return 0;
    }

    public final int c() {
        return this.f18610d.b();
    }

    public long d() {
        return 0L;
    }

    final C1332e e() {
        C1335h.b bVar;
        if (this.f18611e.isEmpty()) {
            return W.f18539i;
        }
        b bVar2 = (b) this.f18611e.get(0);
        for (int i10 = 1; i10 < this.f18611e.size(); i10++) {
            b bVar3 = (b) this.f18611e.get(i10);
            if (!bVar3.b().f().equals(bVar2.b().f()) && !bVar3.b().f().equals("play_pass_subs")) {
                return W.a(5, "All products should have same ProductType.");
            }
        }
        String strI = bVar2.b().i();
        HashMap map = new HashMap();
        HashSet<String> hashSet = new HashSet();
        com.google.android.gms.internal.play_billing.N n10 = this.f18611e;
        int size = n10.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar4 = (b) n10.get(i11);
            if (bVar4.b().g() != null && bVar4.c() == null) {
                return W.a(5, String.format("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: %s", bVar4.b().e()));
            }
            if (map.containsKey(bVar4.b().e())) {
                return W.a(5, String.format("ProductId can not be duplicated. Invalid product id: %s.", bVar4.b().e()));
            }
            map.put(bVar4.b().e(), bVar4);
            if (!bVar2.b().f().equals("play_pass_subs") && !bVar4.b().f().equals("play_pass_subs") && !strI.equals(bVar4.b().i())) {
                return W.a(5, "All products must have the same package name.");
            }
        }
        for (String str : hashSet) {
            if (map.containsKey(str)) {
                return W.a(5, String.format("OldProductId must not be one of the products to be purchased. Invalid old product id: %s.", str));
            }
        }
        List listD = bVar2.b().d();
        String strC = bVar2.c();
        if (strC != null && listD != null) {
            Iterator it = listD.iterator();
            do {
                if (!it.hasNext()) {
                    bVar = null;
                    break;
                }
                bVar = (C1335h.b) it.next();
            } while (!strC.equals(bVar.b()));
            if (bVar != null && bVar.e() != null) {
                return W.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return W.f18539i;
    }

    public final String f() {
        return this.f18608b;
    }

    public final String g() {
        return this.f18609c;
    }

    public String h() {
        return null;
    }

    public final String i() {
        return this.f18610d.d();
    }

    public final String j() {
        return this.f18610d.e();
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f18612f);
        return arrayList;
    }

    public final List l() {
        return this.f18611e;
    }

    public final boolean t() {
        return this.f18613g;
    }

    final boolean u() {
        if (this.f18608b != null || this.f18609c != null || this.f18610d.e() != null || this.f18610d.b() != 0 || this.f18607a || this.f18613g) {
            return true;
        }
        com.google.android.gms.internal.play_billing.N n10 = this.f18611e;
        if (n10 != null) {
            int size = n10.size();
            for (int i10 = 0; i10 < size; i10++) {
            }
        }
        return false;
    }
}
