package com.swmansion.gesturehandler.react;

import F9.AbstractC0771d;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.Event;
import io.sentry.protocol.SentryThread;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f26719d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final L.f f26720e = new L.f(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private G9.b f26721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26723c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WritableMap a(G9.b dataBuilder, int i10, int i11) {
            q.g(dataBuilder, "dataBuilder");
            WritableMap writableMapCreateMap = Arguments.createMap();
            q.d(writableMapCreateMap);
            dataBuilder.a(writableMapCreateMap);
            writableMapCreateMap.putInt(SentryThread.JsonKeys.STATE, i10);
            writableMapCreateMap.putInt("oldState", i11);
            q.f(writableMapCreateMap, "apply(...)");
            return writableMapCreateMap;
        }

        public final k b(AbstractC0771d handler, int i10, int i11, G9.b dataBuilder) {
            q.g(handler, "handler");
            q.g(dataBuilder, "dataBuilder");
            k kVar = (k) k.f26720e.acquire();
            if (kVar == null) {
                kVar = new k(null);
            }
            kVar.b(handler, i10, i11, dataBuilder);
            return kVar;
        }

        private a() {
        }
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(AbstractC0771d abstractC0771d, int i10, int i11, G9.b bVar) {
        View viewU = abstractC0771d.U();
        q.d(viewU);
        super.init(UIManagerHelper.getSurfaceId(viewU), viewU.getId());
        this.f26721a = bVar;
        this.f26722b = i10;
        this.f26723c = i11;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        a aVar = f26719d;
        G9.b bVar = this.f26721a;
        q.d(bVar);
        return aVar.a(bVar, this.f26722b, this.f26723c);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "onGestureHandlerStateChange";
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void onDispose() {
        this.f26721a = null;
        this.f26722b = 0;
        this.f26723c = 0;
        f26720e.release(this);
    }

    private k() {
    }
}
