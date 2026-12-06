package p087g2;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import cl.json.NativeRNShareSpec;
import cl.json.e;
import com.amazon.device.simplesignin.a.a.a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import io.sentry.rrweb.RRWebVideoEvent;

/* JADX INFO: loaded from: classes.dex */
public class h extends o {
    public h(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private String q(String str) {
        String[] strArrSplit = str.split("/");
        return strArrSplit[strArrSplit.length - 1];
    }

    @Override // p087g2.n
    protected String b() {
        return null;
    }

    @Override // p087g2.n
    protected String h() {
        return "com.instagram.android";
    }

    @Override // p087g2.n
    protected String i() {
        return "https://play.google.com/store/apps/details?id=com.instagram.android";
    }

    @Override // p087g2.o, p087g2.n
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        if (!n.j("type", readableMap)) {
            Log.e(NativeRNShareSpec.NAME, "No type provided");
            return;
        }
        String string = readableMap.getString("type");
        if (string.startsWith("text")) {
            s(this.f28299c);
            return;
        }
        if (!n.j("url", readableMap)) {
            Log.e(NativeRNShareSpec.NAME, "No url provided");
            return;
        }
        String string2 = readableMap.getString("url");
        if (string2.startsWith("instagram://")) {
            t(string2);
            return;
        }
        String strQ = q(string);
        r(string2, this.f28299c, Boolean.valueOf(string.startsWith("image")), strQ);
    }

    protected void r(String str, String str2, Boolean bool, String str3) {
        e eVar;
        Boolean boolValueOf = Boolean.valueOf(n.j("useInternalStorage", this.f28301e) && this.f28301e.getBoolean("useInternalStorage"));
        if (bool.booleanValue()) {
            eVar = new e(str, "image/" + str3, "image", boolValueOf, this.f28297a);
        } else {
            eVar = new e(str, "video/" + str3, RRWebVideoEvent.EVENT_TAG, boolValueOf, this.f28297a);
        }
        Uri uriD = eVar.d();
        Intent intent = new Intent("android.intent.action.SEND");
        if (bool.booleanValue()) {
            intent.setType("image/*");
        } else {
            intent.setType("video/*");
        }
        intent.putExtra("android.intent.extra.STREAM", uriD);
        intent.setPackage("com.instagram.android");
        Intent intent2 = new Intent("com.instagram.share.ADD_TO_STORY");
        intent2.setDataAndType(uriD, str3);
        intent2.addFlags(1);
        intent2.setPackage("com.instagram.android");
        Intent intentCreateChooser = Intent.createChooser(intent, str2);
        intentCreateChooser.addFlags(268435456);
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent2});
        this.f28297a.getCurrentActivity().grantUriPermission("com.instagram.android", uriD, 1);
        this.f28297a.startActivity(intentCreateChooser);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean(a.f18389s, true);
        writableMapCreateMap.putString("message", f().getPackage());
        r.b(writableMapCreateMap);
    }

    protected void s(String str) {
        f().setPackage("com.instagram.android");
        f().setType("text/plain");
        f().setAction("android.intent.action.SEND");
        super.m();
    }

    protected void t(String str) {
        Uri uri = Uri.parse(str);
        f().setAction("android.intent.action.VIEW");
        f().setData(uri);
        super.m();
    }
}
