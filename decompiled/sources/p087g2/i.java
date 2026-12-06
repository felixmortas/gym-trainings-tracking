package p087g2;

import android.app.Activity;
import android.content.Intent;
import cl.json.e;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.appstate.AppStateModule;

/* JADX INFO: loaded from: classes.dex */
public class i extends o {
    public i(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        n(new Intent("com.instagram.share.ADD_TO_STORY"));
    }

    private void q(ReadableMap readableMap) {
        String string;
        if (!n.j("backgroundImage", readableMap) && !n.j("backgroundVideo", readableMap) && !n.j("stickerImage", readableMap)) {
            throw new IllegalArgumentException("Invalid background or sticker assets provided.");
        }
        Activity currentActivity = this.f28297a.getCurrentActivity();
        if (currentActivity == null) {
            r.a("Something went wrong");
            return;
        }
        this.f28298b.putExtra("source_application", readableMap.getString("appId"));
        this.f28298b.putExtra("bottom_background_color", "#906df4");
        this.f28298b.putExtra("top_background_color", "#837DF4");
        if (n.j("attributionURL", readableMap)) {
            this.f28298b.putExtra("content_url", readableMap.getString("attributionURL"));
        }
        if (n.j("backgroundTopColor", readableMap)) {
            this.f28298b.putExtra("top_background_color", readableMap.getString("backgroundTopColor"));
        }
        if (n.j("backgroundBottomColor", readableMap)) {
            this.f28298b.putExtra("bottom_background_color", readableMap.getString("backgroundBottomColor"));
        }
        Boolean boolValueOf = Boolean.FALSE;
        if (n.j("useInternalStorage", readableMap)) {
            boolValueOf = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean bool = boolValueOf;
        if (n.j("linkUrl", readableMap)) {
            this.f28298b.putExtra("link_url", readableMap.getString("linkUrl"));
        }
        if (n.j("linkText", readableMap)) {
            this.f28298b.putExtra("link_text", readableMap.getString("linkText"));
        }
        boolean z10 = n.j("backgroundImage", readableMap) || n.j("backgroundVideo", readableMap);
        if (z10) {
            String str = "image/jpeg";
            if (n.j("backgroundImage", readableMap)) {
                string = readableMap.getString("backgroundImage");
            } else if (n.j("backgroundVideo", readableMap)) {
                string = readableMap.getString("backgroundVideo");
                str = "video/*";
            } else {
                string = "";
            }
            e eVar = new e(string, str, AppStateModule.APP_STATE_BACKGROUND, bool, this.f28297a);
            this.f28298b.setDataAndType(eVar.d(), eVar.c());
            this.f28298b.setFlags(1);
        }
        if (n.j("stickerImage", readableMap)) {
            e eVar2 = new e(readableMap.getString("stickerImage"), "image/png", "sticker", bool, this.f28297a);
            if (!z10) {
                this.f28298b.setType("image/*");
            }
            this.f28298b.putExtra("interactive_asset_uri", eVar2.d());
            currentActivity.grantUriPermission("com.instagram.android", eVar2.d(), 1);
        }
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
        q(readableMap);
        p(readableMap);
    }
}
