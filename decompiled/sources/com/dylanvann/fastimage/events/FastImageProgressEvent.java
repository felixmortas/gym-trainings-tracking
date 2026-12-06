package com.dylanvann.fastimage.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: loaded from: classes.dex */
public class FastImageProgressEvent extends Event<FastImageProgressEvent> {
    private final int mBytesRead;
    private final int mExpectedLength;

    public FastImageProgressEvent(int i10, int i11, int i12, int i13) {
        super(i10, i11);
        this.mBytesRead = i12;
        this.mExpectedLength = i13;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("loaded", this.mBytesRead);
        writableMapCreateMap.putInt("total", this.mExpectedLength);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "onFastImageProgress";
    }
}
