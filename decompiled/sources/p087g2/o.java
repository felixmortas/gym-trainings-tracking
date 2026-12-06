package p087g2;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.amazon.device.simplesignin.a.a.a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f28302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f28303g;

    public o(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f28302f = null;
        this.f28303g = null;
    }

    @Override // p087g2.n
    public void l(ReadableMap readableMap) {
        String strI;
        System.out.println(h());
        if (h() != null || b() != null || i() != null) {
            if (n.k(h(), this.f28297a)) {
                System.out.println("INSTALLED");
                if (a() != null) {
                    f().setComponent(new ComponentName(h(), a()));
                } else {
                    f().setPackage(h());
                }
                super.l(readableMap);
                return;
            }
            System.out.println("NOT INSTALLED");
            if (b() != null) {
                strI = b().replace("{url}", n.o(readableMap.getString("url"))).replace("{message}", n.o(readableMap.getString("message")));
            } else {
                strI = i() != null ? i() : "";
            }
            n(new Intent(new Intent("android.intent.action.VIEW", Uri.parse(strI))));
        }
        super.l(readableMap);
    }

    @Override // p087g2.n
    protected void m() {
        p(null);
    }

    protected void p(ReadableMap readableMap) {
        if (!this.f28301e.hasKey("forceDialog") || !this.f28301e.getBoolean("forceDialog")) {
            f().addFlags(268435456);
            this.f28297a.startActivity(f());
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean(a.f18389s, true);
            writableMapCreateMap.putString("message", f().getPackage());
            r.b(writableMapCreateMap);
            return;
        }
        Activity currentActivity = this.f28297a.getCurrentActivity();
        if (currentActivity == null) {
            r.a("Something went wrong");
            return;
        }
        if (readableMap != null && !n.j("social", readableMap)) {
            throw new IllegalArgumentException("social is empty");
        }
        if (r.d()) {
            Intent intentCreateChooser = Intent.createChooser(f(), this.f28299c, r.c(this.f28297a));
            intentCreateChooser.addFlags(1073741824);
            currentActivity.startActivityForResult(intentCreateChooser, 16845);
            return;
        }
        Intent intentCreateChooser2 = Intent.createChooser(f(), this.f28299c);
        intentCreateChooser2.addFlags(1073741824);
        currentActivity.startActivityForResult(intentCreateChooser2, 16845);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putBoolean(a.f18389s, true);
        writableMapCreateMap2.putString("message", "OK");
        r.b(writableMapCreateMap2);
    }
}
