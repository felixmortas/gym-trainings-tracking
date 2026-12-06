package p087g2;

import android.provider.Telephony;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public class m extends o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ReactApplicationContext f28296h;

    public m(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f28296h = reactApplicationContext;
    }

    @Override // p087g2.n
    protected String b() {
        return null;
    }

    @Override // p087g2.n
    protected String h() {
        return Telephony.Sms.getDefaultSmsPackage(this.f28296h);
    }

    @Override // p087g2.n
    protected String i() {
        return "market://details?id=com.android.mms";
    }

    @Override // p087g2.o, p087g2.n
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        m();
    }
}
