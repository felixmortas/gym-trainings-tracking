package com.swmansion.gesturehandler.react;

import F9.AbstractC0771d;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.Event;
import io.sentry.protocol.SentryThread;
import io.sentry.rrweb.RRWebInteractionEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends Event {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f26724c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final L.f f26725d = new L.f(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WritableMap f26726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f26727b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WritableMap a(AbstractC0771d handler) {
            q.g(handler, "handler");
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("handlerTag", handler.R());
            writableMapCreateMap.putInt(SentryThread.JsonKeys.STATE, handler.Q());
            writableMapCreateMap.putInt("numberOfTouches", handler.T());
            writableMapCreateMap.putInt("eventType", handler.S());
            writableMapCreateMap.putInt(RRWebInteractionEvent.JsonKeys.POINTER_TYPE, handler.O());
            WritableArray writableArrayR = handler.r();
            if (writableArrayR != null) {
                writableMapCreateMap.putArray("changedTouches", writableArrayR);
            }
            WritableArray writableArrayQ = handler.q();
            if (writableArrayQ != null) {
                writableMapCreateMap.putArray("allTouches", writableArrayQ);
            }
            if (handler.Y() && handler.Q() == 4) {
                writableMapCreateMap.putInt(SentryThread.JsonKeys.STATE, 2);
            }
            q.f(writableMapCreateMap, "apply(...)");
            return writableMapCreateMap;
        }

        public final l b(AbstractC0771d handler) {
            q.g(handler, "handler");
            l lVar = (l) l.f26725d.acquire();
            if (lVar == null) {
                lVar = new l(null);
            }
            lVar.b(handler);
            return lVar;
        }

        private a() {
        }
    }

    public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(AbstractC0771d abstractC0771d) {
        View viewU = abstractC0771d.U();
        q.d(viewU);
        super.init(UIManagerHelper.getSurfaceId(viewU), viewU.getId());
        this.f26726a = f26724c.a(abstractC0771d);
        this.f26727b = abstractC0771d.G();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public boolean canCoalesce() {
        return true;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return this.f26727b;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        return this.f26726a;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "onGestureHandlerEvent";
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void onDispose() {
        this.f26726a = null;
        f26725d.release(this);
    }

    private l() {
    }
}
