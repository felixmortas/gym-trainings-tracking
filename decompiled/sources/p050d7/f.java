package p050d7;

import I.m;
import R6.e;
import T6.a;
import U6.C0994c;
import U6.D;
import U6.InterfaceC0995d;
import U6.g;
import U6.q;
import android.content.Context;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p078f7.b;
import p185n7.i;
import p197o6.AbstractC2263i;
import p197o6.l;

/* JADX INFO: loaded from: classes2.dex */
public class f implements i, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f27491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f27492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f27493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f27494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f27495e;

    private f(final Context context, final String str, Set set, b bVar, Executor executor) {
        this(new b() { // from class: d7.c
            @Override // p078f7.b
            public final Object get() {
                return f.d(context, str);
            }
        }, set, executor, bVar, context);
    }

    public static /* synthetic */ String c(f fVar) {
        String string;
        synchronized (fVar) {
            try {
                q qVar = (q) fVar.f27491a.get();
                List listC = qVar.c();
                qVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < listC.size(); i10++) {
                    r rVar = (r) listC.get(i10);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", rVar.c());
                    jSONObject.put("dates", new JSONArray((Collection) rVar.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    public static /* synthetic */ q d(Context context, String str) {
        return new q(context, str);
    }

    public static /* synthetic */ f e(D d10, InterfaceC0995d interfaceC0995d) {
        return new f((Context) interfaceC0995d.a(Context.class), ((e) interfaceC0995d.a(e.class)).n(), interfaceC0995d.b(g.class), interfaceC0995d.g(i.class), (Executor) interfaceC0995d.f(d10));
    }

    public static /* synthetic */ Void f(f fVar) {
        synchronized (fVar) {
            ((q) fVar.f27491a.get()).k(System.currentTimeMillis(), ((i) fVar.f27493c.get()).a());
        }
        return null;
    }

    public static C0994c g() {
        final D dA = D.a(a.class, Executor.class);
        return C0994c.f(f.class, i.class, j.class).b(q.k(Context.class)).b(q.k(e.class)).b(q.m(g.class)).b(q.l(i.class)).b(q.j(dA)).e(new g() { // from class: d7.b
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return f.e(dA, interfaceC0995d);
            }
        }).d();
    }

    @Override // p050d7.i
    public AbstractC2263i a() {
        return !m.a(this.f27492b) ? l.e("") : l.c(this.f27495e, new Callable() { // from class: d7.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.c(this.f27489a);
            }
        });
    }

    @Override // p050d7.j
    public synchronized j.a b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = (q) this.f27491a.get();
        if (!qVar.i(jCurrentTimeMillis)) {
            return j.a.NONE;
        }
        qVar.g();
        return j.a.GLOBAL;
    }

    public AbstractC2263i h() {
        if (this.f27494d.size() <= 0) {
            return l.e(null);
        }
        return !m.a(this.f27492b) ? l.e(null) : l.c(this.f27495e, new Callable() { // from class: d7.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.f(this.f27490a);
            }
        });
    }

    f(b bVar, Set set, Executor executor, b bVar2, Context context) {
        this.f27491a = bVar;
        this.f27494d = set;
        this.f27495e = executor;
        this.f27493c = bVar2;
        this.f27492b = context;
    }
}
