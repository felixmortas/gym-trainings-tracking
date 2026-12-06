package F2;

import E2.n;
import E2.o;
import E2.r;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public final class d implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f2251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f2252d;

    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: F2.d$d, reason: collision with other inner class name */
    private static final class C0054d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String[] f2255k = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f2257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n f2258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f2259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f2260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f2261f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final i f2262g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Class f2263h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f2264i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d f2265j;

        C0054d(Context context, n nVar, n nVar2, Uri uri, int i10, int i11, i iVar, Class cls) {
            this.f2256a = context.getApplicationContext();
            this.f2257b = nVar;
            this.f2258c = nVar2;
            this.f2259d = uri;
            this.f2260e = i10;
            this.f2261f = i11;
            this.f2262g = iVar;
            this.f2263h = cls;
        }

        private n.a c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f2257b.b(h(this.f2259d), this.f2260e, this.f2261f, this.f2262g);
            }
            if (p336z2.b.a(this.f2259d)) {
                return this.f2258c.b(this.f2259d, this.f2260e, this.f2261f, this.f2262g);
            }
            return this.f2258c.b(g() ? MediaStore.setRequireOriginal(this.f2259d) : this.f2259d, this.f2260e, this.f2261f, this.f2262g);
        }

        private com.bumptech.glide.load.data.d f() {
            n.a aVarC = c();
            if (aVarC != null) {
                return aVarC.f1931c;
            }
            return null;
        }

        private boolean g() {
            return this.f2256a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f2256a.getContentResolver().query(uri, f2255k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 == 0) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f2263h;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d dVar = this.f2265j;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f2264i = true;
            com.bumptech.glide.load.data.d dVar = this.f2265j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p323y2.a d() {
            return p323y2.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(h hVar, com.bumptech.glide.load.data.d.a aVar) {
            try {
                com.bumptech.glide.load.data.d dVarF = f();
                if (dVarF == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f2259d));
                    return;
                }
                this.f2265j = dVarF;
                if (this.f2264i) {
                    cancel();
                } else {
                    dVarF.e(hVar, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    d(Context context, n nVar, n nVar2, Class cls) {
        this.f2249a = context.getApplicationContext();
        this.f2250b = nVar;
        this.f2251c = nVar2;
        this.f2252d = cls;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, i iVar) {
        return new n.a(new R2.d(uri), new C0054d(this.f2249a, this.f2250b, this.f2251c, uri, i10, i11, iVar, this.f2252d));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && p336z2.b.c(uri);
    }

    private static abstract class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f2254b;

        a(Context context, Class cls) {
            this.f2253a = context;
            this.f2254b = cls;
        }

        @Override // E2.o
        public final n e(r rVar) {
            return new d(this.f2253a, rVar.d(File.class, this.f2254b), rVar.d(Uri.class, this.f2254b), this.f2254b);
        }

        @Override // E2.o
        public final void d() {
        }
    }
}
