package p087g2;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public class d extends o {
    public d(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // p087g2.n
    protected String b() {
        return "https://www.facebook.com/sharer/sharer.php?u={url}";
    }

    @Override // p087g2.n
    protected String h() {
        return "com.facebook.katana";
    }

    @Override // p087g2.n
    protected String i() {
        return null;
    }

    @Override // p087g2.o, p087g2.n
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        m();
    }
}
