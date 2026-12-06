package p193o2;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p219q2.b;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f33294h = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f33297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f33298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f33299e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f33295a = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f33300f = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33301g = true;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a(ReadableMap readableMap) {
            j jVar = new j();
            jVar.f33295a = b.e(readableMap, ViewProps.FONT_SIZE, -1);
            jVar.f33299e = b.e(readableMap, ViewProps.PADDING_BOTTOM, 0);
            jVar.f33298d = b.e(readableMap, ViewProps.PADDING_TOP, 0);
            jVar.f33296b = b.e(readableMap, ViewProps.PADDING_LEFT, 0);
            jVar.f33297c = b.e(readableMap, ViewProps.PADDING_RIGHT, 0);
            jVar.f33300f = b.d(readableMap, ViewProps.OPACITY, 1.0f);
            jVar.f33301g = b.b(readableMap, "subtitlesFollowVideo", true);
            return jVar;
        }

        private a() {
        }
    }

    public final int h() {
        return this.f33295a;
    }

    public final float i() {
        return this.f33300f;
    }

    public final int j() {
        return this.f33299e;
    }

    public final int k() {
        return this.f33296b;
    }

    public final int l() {
        return this.f33297c;
    }

    public final int m() {
        return this.f33298d;
    }
}
