package p087g2;

import android.content.ComponentName;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public class w extends o {
    public w(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // p087g2.n
    protected String b() {
        return null;
    }

    @Override // p087g2.n
    protected String h() {
        return "com.whatsapp";
    }

    @Override // p087g2.n
    protected String i() {
        return "market://details?id=com.whatsapp";
    }

    @Override // p087g2.o, p087g2.n
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        if (readableMap.hasKey("whatsAppNumber")) {
            try {
                f().setComponent(new ComponentName("com.whatsapp", "com.whatsapp.Conversation"));
                m();
                Thread.sleep(10L);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        f().setComponent(null);
        m();
    }
}
