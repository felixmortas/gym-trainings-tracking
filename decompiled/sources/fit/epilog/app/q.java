package fit.epilog.app;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.widget.ImageView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ThemedReactContext;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f28162a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ThemedReactContext context) {
        super(context);
        kotlin.jvm.internal.q.g(context, "context");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        p.f28158a.f(this);
    }

    public final void a() {
        setImageDrawable(null);
        this.f28162a = null;
    }

    public final void setPhoto(ReadableMap readableMap) {
        String string;
        String string2;
        a();
        if (readableMap != null) {
            p pVar = p.f28158a;
            if (pVar.d() && (string = readableMap.getString("sessionKey")) != null && (string2 = readableMap.getString("base64")) != null && string.length() != 0 && kotlin.jvm.internal.q.b(string, pVar.e()) && string2.length() <= 16777216) {
                try {
                    vb.r.a aVar = p293vb.r.f36884b;
                    byte[] bArrDecode = Base64.decode(string2, 2);
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    this.f28162a = bitmapDecodeByteArray;
                    setImageBitmap(bitmapDecodeByteArray);
                    p293vb.r.b(p293vb.H.f36859a);
                } catch (Throwable th) {
                    vb.r.a aVar2 = p293vb.r.f36884b;
                    p293vb.r.b(p293vb.s.a(th));
                }
            }
        }
    }
}
