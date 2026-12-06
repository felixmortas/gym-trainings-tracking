package p087g2;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public class g extends o {
    public g(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // p087g2.n
    protected String b() {
        return "https://plus.google.com/share?url={url}";
    }

    @Override // p087g2.n
    protected String h() {
        return "com.google.android.apps.plus";
    }

    @Override // p087g2.n
    protected String i() {
        return "market://details?id=com.google.android.apps.plus";
    }

    @Override // p087g2.o, p087g2.n
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        m();
    }
}
