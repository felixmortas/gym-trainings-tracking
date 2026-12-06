package E2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class f implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f1887b;

    private interface e {
        Class a();

        void b(Object obj);

        Object c(Resources.Theme theme, Resources resources, int i10);
    }

    f(Context context, e eVar) {
        this.f1886a = context.getApplicationContext();
        this.f1887b = eVar;
    }

    public static o c(Context context) {
        return new a(context);
    }

    public static o e(Context context) {
        return new b(context);
    }

    public static o g(Context context) {
        return new c(context);
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public n.a b(Integer num, int i10, int i11, p323y2.i iVar) {
        Resources.Theme theme = (Resources.Theme) iVar.a(J2.m.f4148b);
        return new n.a(new R2.d(num), new d(theme, theme != null ? theme.getResources() : this.f1886a.getResources(), this.f1887b, num.intValue()));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }

    private static final class a implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1888a;

        a(Context context) {
            this.f1888a = context;
        }

        @Override // E2.f.e
        public Class a() {
            return AssetFileDescriptor.class;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new f(this.f1888a, this);
        }

        @Override // E2.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // E2.f.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }

        @Override // E2.o
        public void d() {
        }
    }

    private static final class b implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1889a;

        b(Context context) {
            this.f1889a = context;
        }

        @Override // E2.f.e
        public Class a() {
            return Drawable.class;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new f(this.f1889a, this);
        }

        @Override // E2.f.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Drawable c(Resources.Theme theme, Resources resources, int i10) {
            return J2.i.a(this.f1889a, i10, theme);
        }

        @Override // E2.o
        public void d() {
        }

        @Override // E2.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable) {
        }
    }

    private static final class c implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1890a;

        c(Context context) {
            this.f1890a = context;
        }

        @Override // E2.f.e
        public Class a() {
            return InputStream.class;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new f(this.f1890a, this);
        }

        @Override // E2.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // E2.f.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public InputStream c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }

        @Override // E2.o
        public void d() {
        }
    }

    private static final class d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources.Theme f1891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Resources f1892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f1893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f1894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f1895e;

        d(Resources.Theme theme, Resources resources, e eVar, int i10) {
            this.f1891a = theme;
            this.f1892b = resources;
            this.f1893c = eVar;
            this.f1894d = i10;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f1893c.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            Object obj = this.f1895e;
            if (obj != null) {
                try {
                    this.f1893c.b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p323y2.a d() {
            return p323y2.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            try {
                Object objC = this.f1893c.c(this.f1891a, this.f1892b, this.f1894d);
                this.f1895e = objC;
                aVar.f(objC);
            } catch (Resources.NotFoundException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
