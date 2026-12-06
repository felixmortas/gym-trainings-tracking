package V3;

import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8723a = new b();

    private b() {
    }

    public static final W3.b.a a(Map componentAttribution, Map shortcutAttribution, Map map, Map map2, Rect rect, String str, PointF pointF, Map map3, Object obj, boolean z10, Uri uri) {
        q.g(componentAttribution, "componentAttribution");
        q.g(shortcutAttribution, "shortcutAttribution");
        W3.b.a aVar = new W3.b.a();
        if (rect != null) {
            aVar.f8914h = rect.width();
            aVar.f8915i = rect.height();
        }
        aVar.f8916j = str;
        if (pointF != null) {
            aVar.f8917k = Float.valueOf(pointF.x);
            aVar.f8918l = Float.valueOf(pointF.y);
        }
        aVar.f8912f = obj;
        aVar.f8919m = z10;
        aVar.f8913g = uri;
        aVar.f8909c = map;
        aVar.f8910d = map3;
        aVar.f8908b = shortcutAttribution;
        aVar.f8907a = componentAttribution;
        aVar.f8911e = map2;
        return aVar;
    }
}
