package F2;

import E2.n;
import E2.o;
import E2.r;
import H2.L;
import android.content.Context;
import android.net.Uri;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2247a;

    public c(Context context) {
        this.f2247a = context.getApplicationContext();
    }

    private boolean e(i iVar) {
        Long l10 = (Long) iVar.a(L.f3389d);
        return l10 != null && l10.longValue() == -1;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, i iVar) {
        if (p336z2.b.e(i10, i11) && e(iVar)) {
            return new n.a(new R2.d(uri), p336z2.c.g(this.f2247a, uri));
        }
        return null;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return p336z2.b.d(uri);
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2248a;

        public a(Context context) {
            this.f2248a = context;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new c(this.f2248a);
        }

        @Override // E2.o
        public void d() {
        }
    }
}
