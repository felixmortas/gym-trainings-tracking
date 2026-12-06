package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.view.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1102d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f12974a;

    /* JADX INFO: renamed from: androidx.core.view.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f12975a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f12975a = new b(clipData, i10);
            } else {
                this.f12975a = new C0239d(clipData, i10);
            }
        }

        public C1102d a() {
            return this.f12975a.a();
        }

        public a b(Bundle bundle) {
            this.f12975a.setExtras(bundle);
            return this;
        }

        public a c(int i10) {
            this.f12975a.c(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f12975a.b(uri);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$b */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f12976a;

        b(ClipData clipData, int i10) {
            this.f12976a = AbstractC1108g.a(clipData, i10);
        }

        @Override // androidx.core.view.C1102d.c
        public C1102d a() {
            return new C1102d(new e(this.f12976a.build()));
        }

        @Override // androidx.core.view.C1102d.c
        public void b(Uri uri) {
            this.f12976a.setLinkUri(uri);
        }

        @Override // androidx.core.view.C1102d.c
        public void c(int i10) {
            this.f12976a.setFlags(i10);
        }

        @Override // androidx.core.view.C1102d.c
        public void setExtras(Bundle bundle) {
            this.f12976a.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$c */
    private interface c {
        C1102d a();

        void b(Uri uri);

        void c(int i10);

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    private static final class C0239d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f12977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f12980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f12981e;

        C0239d(ClipData clipData, int i10) {
            this.f12977a = clipData;
            this.f12978b = i10;
        }

        @Override // androidx.core.view.C1102d.c
        public C1102d a() {
            return new C1102d(new g(this));
        }

        @Override // androidx.core.view.C1102d.c
        public void b(Uri uri) {
            this.f12980d = uri;
        }

        @Override // androidx.core.view.C1102d.c
        public void c(int i10) {
            this.f12979c = i10;
        }

        @Override // androidx.core.view.C1102d.c
        public void setExtras(Bundle bundle) {
            this.f12981e = bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$e */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f12982a;

        e(ContentInfo contentInfo) {
            this.f12982a = AbstractC1100c.a(L.g.g(contentInfo));
        }

        @Override // androidx.core.view.C1102d.f
        public ContentInfo a() {
            return this.f12982a;
        }

        @Override // androidx.core.view.C1102d.f
        public int b() {
            return this.f12982a.getSource();
        }

        @Override // androidx.core.view.C1102d.f
        public ClipData c() {
            return this.f12982a.getClip();
        }

        @Override // androidx.core.view.C1102d.f
        public int d() {
            return this.f12982a.getFlags();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f12982a + "}";
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$f */
    private interface f {
        ContentInfo a();

        int b();

        ClipData c();

        int d();
    }

    /* JADX INFO: renamed from: androidx.core.view.d$g */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f12983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f12985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f12986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f12987e;

        g(C0239d c0239d) {
            this.f12983a = (ClipData) L.g.g(c0239d.f12977a);
            this.f12984b = L.g.c(c0239d.f12978b, 0, 5, "source");
            this.f12985c = L.g.f(c0239d.f12979c, 1);
            this.f12986d = c0239d.f12980d;
            this.f12987e = c0239d.f12981e;
        }

        @Override // androidx.core.view.C1102d.f
        public ContentInfo a() {
            return null;
        }

        @Override // androidx.core.view.C1102d.f
        public int b() {
            return this.f12984b;
        }

        @Override // androidx.core.view.C1102d.f
        public ClipData c() {
            return this.f12983a;
        }

        @Override // androidx.core.view.C1102d.f
        public int d() {
            return this.f12985c;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f12983a.getDescription());
            sb2.append(", source=");
            sb2.append(C1102d.e(this.f12984b));
            sb2.append(", flags=");
            sb2.append(C1102d.a(this.f12985c));
            if (this.f12986d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f12986d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f12987e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    C1102d(f fVar) {
        this.f12974a = fVar;
    }

    static String a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static String e(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static C1102d g(ContentInfo contentInfo) {
        return new C1102d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f12974a.c();
    }

    public int c() {
        return this.f12974a.d();
    }

    public int d() {
        return this.f12974a.b();
    }

    public ContentInfo f() {
        ContentInfo contentInfoA = this.f12974a.a();
        Objects.requireNonNull(contentInfoA);
        return AbstractC1100c.a(contentInfoA);
    }

    public String toString() {
        return this.f12974a.toString();
    }
}
