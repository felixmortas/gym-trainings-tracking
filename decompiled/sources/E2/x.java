package E2;

import android.content.ContentResolver;
import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class x implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f1968b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f1969a;

    public interface c {
        com.bumptech.glide.load.data.d a(Uri uri);
    }

    public x(c cVar) {
        this.f1969a = cVar;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, p323y2.i iVar) {
        return new n.a(new R2.d(uri), this.f1969a.a(uri));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return f1968b.contains(uri.getScheme());
    }

    public static final class a implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f1970a;

        public a(ContentResolver contentResolver) {
            this.f1970a = contentResolver;
        }

        @Override // E2.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f1970a, uri);
        }

        @Override // E2.o
        public n e(r rVar) {
            return new x(this);
        }

        @Override // E2.o
        public void d() {
        }
    }

    public static class b implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f1971a;

        public b(ContentResolver contentResolver) {
            this.f1971a = contentResolver;
        }

        @Override // E2.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f1971a, uri);
        }

        @Override // E2.o
        public n e(r rVar) {
            return new x(this);
        }

        @Override // E2.o
        public void d() {
        }
    }

    public static class d implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f1972a;

        public d(ContentResolver contentResolver) {
            this.f1972a = contentResolver;
        }

        @Override // E2.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f1972a, uri);
        }

        @Override // E2.o
        public n e(r rVar) {
            return new x(this);
        }

        @Override // E2.o
        public void d() {
        }
    }
}
