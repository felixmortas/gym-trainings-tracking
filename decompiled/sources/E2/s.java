package E2;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class s implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f1954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f1955b;

    public s(Resources resources, n nVar) {
        this.f1955b = resources;
        this.f1954a = nVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f1955b.getResourcePackageName(num.intValue()) + '/' + this.f1955b.getResourceTypeName(num.intValue()) + '/' + this.f1955b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Integer num, int i10, int i11, p323y2.i iVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f1954a.b(uriD, i10, i11, iVar);
    }

    @Override // E2.n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }

    public static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f1956a;

        public a(Resources resources) {
            this.f1956a = resources;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new s(this.f1956a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // E2.o
        public void d() {
        }
    }

    public static class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f1957a;

        public b(Resources resources) {
            this.f1957a = resources;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new s(this.f1957a, rVar.d(Uri.class, InputStream.class));
        }

        @Override // E2.o
        public void d() {
        }
    }

    public static class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f1958a;

        public c(Resources resources) {
            this.f1958a = resources;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new s(this.f1958a, w.c());
        }

        @Override // E2.o
        public void d() {
        }
    }
}
