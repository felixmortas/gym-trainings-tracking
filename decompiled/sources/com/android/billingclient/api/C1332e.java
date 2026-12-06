package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1332e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18636c;

    /* JADX INFO: renamed from: com.android.billingclient.api.e$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18638b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f18639c = "";

        /* synthetic */ a(p167m2.y yVar) {
        }

        public C1332e a() {
            C1332e c1332e = new C1332e();
            c1332e.f18634a = this.f18637a;
            c1332e.f18635b = this.f18638b;
            c1332e.f18636c = this.f18639c;
            return c1332e;
        }

        public a b(String str) {
            this.f18639c = str;
            return this;
        }

        public a c(int i10) {
            this.f18638b = i10;
            return this;
        }

        public a d(int i10) {
            this.f18637a = i10;
            return this;
        }
    }

    public static a d() {
        return new a(null);
    }

    public String a() {
        return this.f18636c;
    }

    public int b() {
        return this.f18635b;
    }

    public int c() {
        return this.f18634a;
    }

    public String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.V.j(this.f18634a) + ", Debug Message: " + this.f18636c;
    }
}
