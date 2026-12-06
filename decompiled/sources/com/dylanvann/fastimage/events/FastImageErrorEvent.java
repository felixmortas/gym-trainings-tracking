package com.dylanvann.fastimage.events;

import app.notifee.core.event.LogEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: loaded from: classes.dex */
public class FastImageErrorEvent extends Event<FastImageErrorEvent> {
    private final ReadableMap mSource;

    public FastImageErrorEvent(int i10, int i11, ReadableMap readableMap) {
        super(i10, i11);
        this.mSource = readableMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (this.mSource != null) {
            writableMapCreateMap.putString(LogEvent.LEVEL_ERROR, "Invalid source prop:" + this.mSource);
        }
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "onFastImageError";
    }
}
