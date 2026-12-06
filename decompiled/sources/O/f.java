package O;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f5211a;

    private interface c {
        Object a();

        Uri b();

        void c();

        Uri d();

        ClipDescription getDescription();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f5211a = new a(uri, clipDescription, uri2);
        } else {
            this.f5211a = new b(uri, clipDescription, uri2);
        }
    }

    public static f f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new f(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f5211a.b();
    }

    public ClipDescription b() {
        return this.f5211a.getDescription();
    }

    public Uri c() {
        return this.f5211a.d();
    }

    public void d() {
        this.f5211a.c();
    }

    public Object e() {
        return this.f5211a.a();
    }

    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f5212a;

        a(Object obj) {
            this.f5212a = (InputContentInfo) obj;
        }

        @Override // O.f.c
        public Object a() {
            return this.f5212a;
        }

        @Override // O.f.c
        public Uri b() {
            return this.f5212a.getContentUri();
        }

        @Override // O.f.c
        public void c() {
            this.f5212a.requestPermission();
        }

        @Override // O.f.c
        public Uri d() {
            return this.f5212a.getLinkUri();
        }

        @Override // O.f.c
        public ClipDescription getDescription() {
            return this.f5212a.getDescription();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f5212a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private f(c cVar) {
        this.f5211a = cVar;
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f5213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClipDescription f5214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f5215c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f5213a = uri;
            this.f5214b = clipDescription;
            this.f5215c = uri2;
        }

        @Override // O.f.c
        public Object a() {
            return null;
        }

        @Override // O.f.c
        public Uri b() {
            return this.f5213a;
        }

        @Override // O.f.c
        public Uri d() {
            return this.f5215c;
        }

        @Override // O.f.c
        public ClipDescription getDescription() {
            return this.f5214b;
        }

        @Override // O.f.c
        public void c() {
        }
    }
}
