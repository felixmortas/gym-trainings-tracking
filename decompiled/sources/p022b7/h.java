package p022b7;

import Y6.d;
import Y6.e;
import Z6.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f16935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f16937c;

    public static final class a implements b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final d f16938d = new d() { // from class: b7.g
            @Override // Y6.d
            public final void a(Object obj, Object obj2) {
                h.a.b(obj, (e) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f16939a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f16940b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f16941c = f16938d;

        public static /* synthetic */ void b(Object obj, e eVar) {
            throw new Y6.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f16939a), new HashMap(this.f16940b), this.f16941c);
        }

        public a d(Z6.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // Z6.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a(Class cls, d dVar) {
            this.f16939a.put(cls, dVar);
            this.f16940b.remove(cls);
            return this;
        }
    }

    h(Map map, Map map2, d dVar) {
        this.f16935a = map;
        this.f16936b = map2;
        this.f16937c = dVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new f(outputStream, this.f16935a, this.f16936b, this.f16937c).q(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
