package p207p3;

import android.content.Context;
import io.sentry.SentryReplayEvent;
import java.io.File;
import p194o3.c;
import p194o3.g;
import p194o3.h;
import p285v3.k;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f33788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f33789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f33790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f33791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f33792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p194o3.a f33793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f33794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p246s3.b f33795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Context f33796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f33797l;

    class a implements n {
        a() {
        }

        @Override // p285v3.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public File get() {
            k.g(d.this.f33796k);
            return d.this.f33796k.getApplicationContext().getCacheDir();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f33799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f33800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n f33801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f33802d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f33803e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f33804f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private j f33805g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p194o3.a f33806h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c f33807i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private p246s3.b f33808j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f33809k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Context f33810l;

        public d n() {
            return new d(this);
        }

        private b(Context context) {
            this.f33799a = 1;
            this.f33800b = "image_cache";
            this.f33802d = 41943040L;
            this.f33803e = SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE;
            this.f33804f = 2097152L;
            this.f33805g = new c();
            this.f33810l = context;
        }
    }

    protected d(b bVar) {
        Context context = bVar.f33810l;
        this.f33796k = context;
        k.j((bVar.f33801c == null && context == null) ? false : true, "Either a non-null context or a base directory path or supplier must be provided.");
        if (bVar.f33801c == null && context != null) {
            bVar.f33801c = new a();
        }
        this.f33786a = bVar.f33799a;
        this.f33787b = (String) k.g(bVar.f33800b);
        this.f33788c = (n) k.g(bVar.f33801c);
        this.f33789d = bVar.f33802d;
        this.f33790e = bVar.f33803e;
        this.f33791f = bVar.f33804f;
        this.f33792g = (j) k.g(bVar.f33805g);
        this.f33793h = bVar.f33806h == null ? g.b() : bVar.f33806h;
        this.f33794i = bVar.f33807i == null ? h.i() : bVar.f33807i;
        this.f33795j = bVar.f33808j == null ? p246s3.c.b() : bVar.f33808j;
        this.f33797l = bVar.f33809k;
    }

    public static b m(Context context) {
        return new b(context);
    }

    public String b() {
        return this.f33787b;
    }

    public n c() {
        return this.f33788c;
    }

    public p194o3.a d() {
        return this.f33793h;
    }

    public c e() {
        return this.f33794i;
    }

    public long f() {
        return this.f33789d;
    }

    public p246s3.b g() {
        return this.f33795j;
    }

    public j h() {
        return this.f33792g;
    }

    public boolean i() {
        return this.f33797l;
    }

    public long j() {
        return this.f33790e;
    }

    public long k() {
        return this.f33791f;
    }

    public int l() {
        return this.f33786a;
    }
}
