package com.facebook.reactnative.androidsdk;

import F4.G;
import app.notifee.core.event.LogEvent;
import com.facebook.AbstractC1421m;
import com.facebook.C1378a;
import com.facebook.C1512z;
import com.facebook.InterfaceC1508v;
import com.facebook.r;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import io.sentry.protocol.FeatureFlag;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.facebook.login.widget.f {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final r f20453B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final EventDispatcher f20454C;

    class a extends AbstractC1421m {
        a() {
        }

        @Override // com.facebook.AbstractC1421m
        protected void d(C1378a c1378a, C1378a c1378a2) {
            if (c1378a2 == null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("type", "logoutFinished");
                c.this.f20454C.dispatchEvent(new d(UIManagerHelper.getSurfaceId((ReactContext) c.this.getContext()), c.this.getId(), writableMapCreateMap));
            }
        }
    }

    class b implements InterfaceC1508v {
        b() {
        }

        @Override // com.facebook.InterfaceC1508v
        public void a() {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("type", "loginFinished");
            writableMapCreateMap.putString(LogEvent.LEVEL_ERROR, null);
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putBoolean("isCancelled", true);
            writableMapCreateMap.putMap(FeatureFlag.JsonKeys.RESULT, writableMapCreateMap2);
            c.this.f20454C.dispatchEvent(new d(UIManagerHelper.getSurfaceId((ReactContext) c.this.getContext()), c.this.getId(), writableMapCreateMap));
        }

        @Override // com.facebook.InterfaceC1508v
        public void b(C1512z c1512z) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("type", "loginFinished");
            writableMapCreateMap.putString(LogEvent.LEVEL_ERROR, c1512z.toString());
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putBoolean("isCancelled", false);
            writableMapCreateMap.putMap(FeatureFlag.JsonKeys.RESULT, writableMapCreateMap2);
            c.this.f20454C.dispatchEvent(new d(UIManagerHelper.getSurfaceId((ReactContext) c.this.getContext()), c.this.getId(), writableMapCreateMap));
        }

        @Override // com.facebook.InterfaceC1508v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(G g10) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("type", "loginFinished");
            writableMapCreateMap.putString(LogEvent.LEVEL_ERROR, null);
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putBoolean("isCancelled", false);
            writableMapCreateMap2.putArray("grantedPermissions", Arguments.fromJavaArgs(c.this.L(g10.c())));
            writableMapCreateMap2.putArray("declinedPermissions", Arguments.fromJavaArgs(c.this.L(g10.b())));
            writableMapCreateMap.putMap(FeatureFlag.JsonKeys.RESULT, writableMapCreateMap2);
            c.this.f20454C.dispatchEvent(new d(UIManagerHelper.getSurfaceId((ReactContext) c.this.getContext()), c.this.getId(), writableMapCreateMap));
        }
    }

    public c(ThemedReactContext themedReactContext, r rVar) {
        super(themedReactContext);
        setToolTipMode(com.facebook.login.widget.f.d.NEVER_DISPLAY);
        this.f20453B = rVar;
        this.f20454C = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) getContext(), getId());
        K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] L(Set set) {
        String[] strArr = new String[set.size()];
        Iterator it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = (String) it.next();
            i10++;
        }
        return strArr;
    }

    public void K() {
        new a();
        C(this.f20453B, new b());
    }
}
