package Z3;

import android.content.Context;
import android.content.Intent;
import com.facebook.C;
import com.facebook.W;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f10086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f10087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0205c f10088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap f10089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p005a4.a f10090e;

    class a implements Consumer {
        a() {
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(W w10) {
            if (c.this.f10088c != null) {
                c.this.f10088c.a(w10);
            }
        }
    }

    class b implements Supplier {
        b() {
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public W get() {
            String string = UUID.randomUUID().toString();
            try {
                c.this.f10087b.put("requestID", string);
                Intent intent = new Intent();
                String string2 = c.this.f10087b.getString("type");
                c.this.f10090e.e(string2, string, c.this.f10087b);
                if (!string2.equals(p005a4.b.GET_ACCESS_TOKEN.toString()) && !string2.equals(p005a4.b.IS_ENV_READY.toString())) {
                    String string3 = c.this.f10086a.getSharedPreferences("com.facebook.gamingservices.cloudgaming:preferences", 0).getString("daemonPackageName", null);
                    if (string3 == null) {
                        return Z3.b.d(new C(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request with a secure connection"), string);
                    }
                    intent.setPackage(string3);
                }
                intent.setAction("com.facebook.gamingservices.DAEMON_REQUEST");
                Iterator<String> itKeys = c.this.f10087b.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    intent.putExtra(next, c.this.f10087b.getString(next));
                }
                CompletableFuture completableFuture = new CompletableFuture();
                c.this.f10089d.put(string, completableFuture);
                c.this.f10086a.sendBroadcast(intent);
                c.this.f10090e.h(string2, string, c.this.f10087b);
                return (W) completableFuture.get();
            } catch (InterruptedException | ExecutionException | JSONException unused) {
                return Z3.b.d(new C(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), string);
            }
        }
    }

    /* JADX INFO: renamed from: Z3.c$c, reason: collision with other inner class name */
    public interface InterfaceC0205c {
        void a(W w10);
    }

    c(Context context, JSONObject jSONObject, InterfaceC0205c interfaceC0205c) {
        this.f10086a = context;
        this.f10087b = jSONObject;
        this.f10088c = interfaceC0205c;
        this.f10089d = Z3.b.g(context).h();
        this.f10090e = p005a4.a.b(context);
    }

    private CompletableFuture f() {
        return CompletableFuture.supplyAsync(new b());
    }

    private void g() {
        f().thenAccept((Consumer) new a());
    }

    public static void h(Context context, JSONObject jSONObject, InterfaceC0205c interfaceC0205c, p005a4.b bVar) {
        try {
            new c(context, jSONObject == null ? new JSONObject().put("type", bVar.toString()) : jSONObject.put("type", bVar.toString()), interfaceC0205c).g();
        } catch (InterruptedException | ExecutionException | JSONException unused) {
            if (interfaceC0205c != null) {
                interfaceC0205c.a(Z3.b.d(new C(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), null));
            }
        }
    }
}
