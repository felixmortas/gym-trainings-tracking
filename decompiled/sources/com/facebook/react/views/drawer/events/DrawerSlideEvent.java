package com.facebook.react.views.drawer.events;

import com.amazon.device.iap.internal.c.b;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class DrawerSlideEvent extends Event<DrawerSlideEvent> {
    public static final Companion Companion = new Companion(null);
    public static final String EVENT_NAME = "topDrawerSlide";
    private final float offset;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DrawerSlideEvent(int i10, float f10) {
        this(-1, i10, f10);
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        q.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putDouble(b.as, getOffset());
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return EVENT_NAME;
    }

    public final float getOffset() {
        return this.offset;
    }

    public DrawerSlideEvent(int i10, int i11, float f10) {
        super(i10, i11);
        this.offset = f10;
    }
}
