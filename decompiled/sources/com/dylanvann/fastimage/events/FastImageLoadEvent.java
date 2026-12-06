package com.dylanvann.fastimage.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: loaded from: classes.dex */
public class FastImageLoadEvent extends Event<FastImageLoadEvent> {
    private final int height;
    private final int width;

    public FastImageLoadEvent(int i10, int i11, int i12, int i13) {
        super(i10, i11);
        this.width = i12;
        this.height = i13;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("width", this.width);
        writableMapCreateMap.putInt("height", this.height);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "onFastImageLoad";
    }
}
