package p008a7;

import Y6.e;
import Y6.f;
import Y6.g;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Z6.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Y6.d f10285e = new Y6.d() { // from class: a7.a
        @Override // Y6.d
        public final void a(Object obj, Object obj2) {
            d.c(obj, (e) obj2);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f10286f = new f() { // from class: a7.b
        @Override // Y6.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).b((String) obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f10287g = new f() { // from class: a7.c
        @Override // Y6.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).e(((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f10288h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10289a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f10290b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Y6.d f10291c = f10285e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10292d = false;

    class a implements Y6.a {
        a() {
        }

        @Override // Y6.a
        public void a(Object obj, Writer writer) {
            e eVar = new e(writer, d.this.f10289a, d.this.f10290b, d.this.f10291c, d.this.f10292d);
            eVar.h(obj, false);
            eVar.p();
        }
    }

    private static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f10294a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f10294a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // Y6.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, g gVar) {
            gVar.b(f10294a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f10286f);
        m(Boolean.class, f10287g);
        m(Date.class, f10288h);
    }

    public static /* synthetic */ void c(Object obj, e eVar) {
        throw new Y6.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public Y6.a i() {
        return new a();
    }

    public d j(Z6.a aVar) {
        aVar.a(this);
        return this;
    }

    public d k(boolean z10) {
        this.f10292d = z10;
        return this;
    }

    @Override // Z6.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public d a(Class cls, Y6.d dVar) {
        this.f10289a.put(cls, dVar);
        this.f10290b.remove(cls);
        return this;
    }

    public d m(Class cls, f fVar) {
        this.f10290b.put(cls, fVar);
        this.f10289a.remove(cls);
        return this;
    }
}
