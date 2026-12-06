package p193o2;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f33270r = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f33271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f33272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33274d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f33279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f33280j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f33283m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f33284n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f33285o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h f33287q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f33275e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f33276f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f33277g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f33278h = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f33281k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f33282l = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p193o2.b f33286p = new p193o2.b();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Uri a(Context context, String str) {
            Resources resources = context.getResources();
            q.f(resources, "getResources(...)");
            String packageName = context.getPackageName();
            q.f(packageName, "getPackageName(...)");
            int identifier = resources.getIdentifier(str, "drawable", packageName);
            if (identifier == 0) {
                identifier = resources.getIdentifier(str, "raw", packageName);
            }
            if (identifier > 0) {
                return new Uri.Builder().scheme("android.resource").path(String.valueOf(identifier)).build();
            }
            p219q2.a.a("Source", "cannot find identifier");
            return null;
        }

        private final boolean b(String str) {
            if (str == null) {
                return false;
            }
            Locale locale = Locale.getDefault();
            q.f(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            q.f(lowerCase, "toLowerCase(...)");
            return q.b(lowerCase, "http") || q.b(lowerCase, "https") || q.b(lowerCase, "content") || q.b(lowerCase, "file") || q.b(lowerCase, "rtsp") || q.b(lowerCase, "asset");
        }

        public final i c(ReadableMap readableMap, Context context) {
            q.g(context, "context");
            i iVar = new i();
            if (readableMap != null) {
                String strH = p219q2.b.h(readableMap, "uri", null);
                if (strH != null && !TextUtils.isEmpty(strH)) {
                    Uri uriA = Uri.parse(strH);
                    if (uriA == null) {
                        p219q2.a.a("Source", "Invalid uri:" + strH);
                        return iVar;
                    }
                    if (!b(uriA.getScheme()) && (uriA = a(context, strH)) == null) {
                        p219q2.a.a("Source", "cannot find identifier");
                        return iVar;
                    }
                    iVar.f33271a = strH;
                    iVar.H(uriA);
                    iVar.B(p219q2.b.b(readableMap, "isLocalAssetFile", false));
                    iVar.t(p219q2.b.b(readableMap, "isAsset", false));
                    iVar.F(p219q2.b.e(readableMap, "startPosition", -1));
                    iVar.y(p219q2.b.e(readableMap, "cropStart", -1));
                    iVar.x(p219q2.b.e(readableMap, "cropEnd", -1));
                    iVar.w(p219q2.b.e(readableMap, "contentStartTime", -1));
                    iVar.A(p219q2.b.h(readableMap, "type", null));
                    iVar.z(f.f33254e.a(p219q2.b.f(readableMap, "drm")));
                    iVar.v(d.f33232f.a(p219q2.b.f(readableMap, "cmcd")));
                    iVar.G(p219q2.b.b(readableMap, "textTracksAllowChunklessPreparation", true));
                    iVar.E(h.f33268b.a(p219q2.b.a(readableMap, "textTracks")));
                    iVar.D(p219q2.b.e(readableMap, "minLoadRetryCount", 3));
                    iVar.u(p193o2.b.f33206l.c(p219q2.b.f(readableMap, "bufferConfig")));
                    ReadableArray readableArrayA = p219q2.b.a(readableMap, "requestHeaders");
                    if (readableArrayA != null && readableArrayA.size() > 0) {
                        int size = readableArrayA.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ReadableMap map = readableArrayA.getMap(i10);
                            String string = map != null ? map.getString(SubscriberAttributeKt.JSON_NAME_KEY) : null;
                            String string2 = map != null ? map.getString("value") : null;
                            if (string != null && string2 != null) {
                                iVar.j().put(string, string2);
                            }
                        }
                    }
                    iVar.C(b.f33288f.a(p219q2.b.f(readableMap, "metadata")));
                    return iVar;
                }
                p219q2.a.a("Source", "isEmpty uri:" + strH);
            }
            return iVar;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f33288f = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f33289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f33290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f33291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f33292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Uri f33293e;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(ReadableMap readableMap) {
                if (readableMap == null) {
                    return null;
                }
                b bVar = new b();
                bVar.j(p219q2.b.g(readableMap, "title"));
                bVar.i(p219q2.b.g(readableMap, "subtitle"));
                bVar.g(p219q2.b.g(readableMap, "description"));
                bVar.f(p219q2.b.g(readableMap, "artist"));
                try {
                    bVar.h(Uri.parse(p219q2.b.g(readableMap, "imageUri")));
                    return bVar;
                } catch (Exception unused) {
                    p219q2.a.b("Source", "Could not parse imageUri in metadata");
                    return bVar;
                }
            }

            private a() {
            }
        }

        public final String a() {
            return this.f33292d;
        }

        public final String b() {
            return this.f33291c;
        }

        public final Uri c() {
            return this.f33293e;
        }

        public final String d() {
            return this.f33290b;
        }

        public final String e() {
            return this.f33289a;
        }

        public final void f(String str) {
            this.f33292d = str;
        }

        public final void g(String str) {
            this.f33291c = str;
        }

        public final void h(Uri uri) {
            this.f33293e = uri;
        }

        public final void i(String str) {
            this.f33290b = str;
        }

        public final void j(String str) {
            this.f33289a = str;
        }
    }

    public final void A(String str) {
        this.f33279i = str;
    }

    public final void B(boolean z10) {
        this.f33273c = z10;
    }

    public final void C(b bVar) {
        this.f33280j = bVar;
    }

    public final void D(int i10) {
        this.f33281k = i10;
    }

    public final void E(h hVar) {
        this.f33287q = hVar;
    }

    public final void F(int i10) {
        this.f33275e = i10;
    }

    public final void G(boolean z10) {
        this.f33284n = z10;
    }

    public final void H(Uri uri) {
        this.f33272b = uri;
    }

    public final p193o2.a b() {
        return null;
    }

    public final p193o2.b c() {
        return this.f33286p;
    }

    public final d d() {
        return this.f33285o;
    }

    public final int e() {
        return this.f33278h;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (q.b(this.f33272b, iVar.f33272b) && this.f33276f == iVar.f33276f && this.f33277g == iVar.f33277g && this.f33275e == iVar.f33275e && q.b(this.f33279i, iVar.f33279i) && q.b(this.f33283m, iVar.f33283m) && this.f33278h == iVar.f33278h && q.b(this.f33285o, iVar.f33285o) && q.b(this.f33287q, iVar.f33287q) && q.b(null, null) && this.f33281k == iVar.f33281k && this.f33273c == iVar.f33273c && this.f33274d == iVar.f33274d && q.b(this.f33286p, iVar.f33286p)) {
                return true;
            }
        }
        return false;
    }

    public final int f() {
        return this.f33277g;
    }

    public final int g() {
        return this.f33276f;
    }

    public final f h() {
        return this.f33283m;
    }

    public int hashCode() {
        return Objects.hash(this.f33271a, this.f33272b, Integer.valueOf(this.f33275e), Integer.valueOf(this.f33276f), Integer.valueOf(this.f33277g), this.f33279i, this.f33280j, this.f33282l);
    }

    public final String i() {
        return this.f33279i;
    }

    public final Map j() {
        return this.f33282l;
    }

    public final b k() {
        return this.f33280j;
    }

    public final int l() {
        return this.f33281k;
    }

    public final h m() {
        return this.f33287q;
    }

    public final int n() {
        return this.f33275e;
    }

    public final boolean o() {
        return this.f33284n;
    }

    public final Uri p() {
        return this.f33272b;
    }

    public final boolean q() {
        return this.f33274d;
    }

    public final boolean r(i source) {
        q.g(source, "source");
        return q.b(this, source);
    }

    public final boolean s() {
        return this.f33273c;
    }

    public final void t(boolean z10) {
        this.f33274d = z10;
    }

    public final void u(p193o2.b bVar) {
        q.g(bVar, "<set-?>");
        this.f33286p = bVar;
    }

    public final void v(d dVar) {
        this.f33285o = dVar;
    }

    public final void w(int i10) {
        this.f33278h = i10;
    }

    public final void x(int i10) {
        this.f33277g = i10;
    }

    public final void y(int i10) {
        this.f33276f = i10;
    }

    public final void z(f fVar) {
        this.f33283m = fVar;
    }
}
