package p152l0;

import android.view.View;

/* JADX INFO: renamed from: l0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2194a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f31252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31254c;

    /* JADX INFO: renamed from: l0.a$a, reason: collision with other inner class name */
    public static final class C0575a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f31255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f31256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f31257c;

        public C0575a(View view, int i10) {
            this.f31255a = view;
            this.f31256b = i10;
        }

        public C2194a a() {
            return new C2194a(this.f31255a, this.f31256b, this.f31257c);
        }

        public C0575a b(String str) {
            this.f31257c = str;
            return this;
        }
    }

    public C2194a(View view, int i10, String str) {
        this.f31252a = view;
        this.f31253b = i10;
        this.f31254c = str;
    }
}
