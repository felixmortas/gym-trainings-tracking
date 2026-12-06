package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1334g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18651b;

    /* JADX INFO: renamed from: com.android.billingclient.api.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f18652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18653b;

        private a() {
        }

        public C1334g a() {
            if (!this.f18652a) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new C1334g(true, this.f18653b);
        }

        public a b() {
            this.f18652a = true;
            return this;
        }

        public a c() {
            this.f18653b = true;
            return this;
        }
    }

    private C1334g(boolean z10, boolean z11) {
        this.f18650a = z10;
        this.f18651b = z11;
    }

    public static a c() {
        return new a();
    }

    boolean a() {
        return this.f18650a;
    }

    boolean b() {
        return this.f18651b;
    }
}
