package F2;

import E2.n;
import E2.o;
import E2.r;
import android.content.Context;
import android.net.Uri;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2245a;

    public b(Context context) {
        this.f2245a = context.getApplicationContext();
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, i iVar) {
        if (p336z2.b.e(i10, i11)) {
            return new n.a(new R2.d(uri), p336z2.c.f(this.f2245a, uri));
        }
        return null;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return p336z2.b.b(uri);
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2246a;

        public a(Context context) {
            this.f2246a = context;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new b(this.f2246a);
        }

        @Override // E2.o
        public void d() {
        }
    }
}
