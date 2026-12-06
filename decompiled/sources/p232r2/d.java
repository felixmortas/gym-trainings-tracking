package p232r2;

import com.brentvatne.exoplayer.C1362j;
import com.brentvatne.exoplayer.D;
import com.brentvatne.exoplayer.ReactExoplayerViewManager;
import com.brentvatne.react.VideoDecoderInfoModule;
import com.brentvatne.react.VideoManagerModule;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ReactPackage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f35080a;

    /* JADX WARN: Multi-variable type inference failed */
    public d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.facebook.react.ReactPackage
    public List createNativeModules(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        return AbstractC2399p.n(new VideoDecoderInfoModule(reactContext), new VideoManagerModule(reactContext));
    }

    @Override // com.facebook.react.ReactPackage
    public List createViewManagers(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        D c1362j = this.f35080a;
        if (c1362j == null) {
            c1362j = new C1362j(reactContext, null, 2, null);
        }
        return AbstractC2399p.e(new ReactExoplayerViewManager(c1362j));
    }

    public d(D d10) {
        this.f35080a = d10;
    }

    public /* synthetic */ d(D d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10);
    }
}
