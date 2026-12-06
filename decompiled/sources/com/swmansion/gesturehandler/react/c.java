package com.swmansion.gesturehandler.react;

import F9.AbstractC0771d;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.Event;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f26693d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final L.f f26694e = new L.f(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private G9.b f26695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f26696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26697c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ c c(a aVar, AbstractC0771d abstractC0771d, G9.b bVar, boolean z10, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return aVar.b(abstractC0771d, bVar, z10);
        }

        public final WritableMap a(G9.b dataBuilder) {
            q.g(dataBuilder, "dataBuilder");
            WritableMap writableMapCreateMap = Arguments.createMap();
            q.d(writableMapCreateMap);
            dataBuilder.a(writableMapCreateMap);
            q.f(writableMapCreateMap, "apply(...)");
            return writableMapCreateMap;
        }

        public final c b(AbstractC0771d handler, G9.b dataBuilder, boolean z10) {
            q.g(handler, "handler");
            q.g(dataBuilder, "dataBuilder");
            c cVar = (c) c.f26694e.acquire();
            if (cVar == null) {
                cVar = new c(null);
            }
            cVar.b(handler, dataBuilder, z10);
            return cVar;
        }

        private a() {
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(AbstractC0771d abstractC0771d, G9.b bVar, boolean z10) {
        View viewU = abstractC0771d.U();
        q.d(viewU);
        super.init(UIManagerHelper.getSurfaceId(viewU), viewU.getId());
        this.f26695a = bVar;
        this.f26697c = z10;
        this.f26696b = abstractC0771d.G();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public boolean canCoalesce() {
        return true;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return this.f26696b;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        a aVar = f26693d;
        G9.b bVar = this.f26695a;
        q.d(bVar);
        return aVar.a(bVar);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return this.f26697c ? "topGestureHandlerEvent" : "onGestureHandlerEvent";
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void onDispose() {
        this.f26695a = null;
        f26694e.release(this);
    }

    private c() {
    }
}
