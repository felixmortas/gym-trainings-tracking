package E2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class l implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1918a;

    public l(Context context) {
        this.f1918a = context;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, p323y2.i iVar) {
        return new n.a(new R2.d(uri), new b(this.f1918a, uri));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return p336z2.b.c(uri);
    }

    public static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1919a;

        public a(Context context) {
            this.f1919a = context;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new l(this.f1919a);
        }

        @Override // E2.o
        public void d() {
        }
    }

    private static class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String[] f1920c = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f1922b;

        b(Context context, Uri uri) {
            this.f1921a = context;
            this.f1922b = uri;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public p323y2.a d() {
            return p323y2.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            Cursor cursorQuery = this.f1921a.getContentResolver().query(this.f1922b, f1920c, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.f(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f1922b));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
