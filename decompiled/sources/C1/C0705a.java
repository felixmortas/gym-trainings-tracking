package C1;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import p191o0.N;

/* JADX INFO: renamed from: C1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0705a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0705a f1192g = new C0705a(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f1198f;

    public C0705a(int i10, int i11, int i12, int i13, int i14, Typeface typeface) {
        this.f1193a = i10;
        this.f1194b = i11;
        this.f1195c = i12;
        this.f1196d = i13;
        this.f1197e = i14;
        this.f1198f = typeface;
    }

    public static C0705a a(CaptioningManager.CaptionStyle captionStyle) {
        return N.f33109a >= 21 ? b(captionStyle) : new C0705a(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    private static C0705a b(CaptioningManager.CaptionStyle captionStyle) {
        return new C0705a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f1192g.f1193a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f1192g.f1194b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f1192g.f1195c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f1192g.f1196d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f1192g.f1197e, captionStyle.getTypeface());
    }
}
