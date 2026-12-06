package com.facebook.react.views.swiperefresh;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: loaded from: classes2.dex */
public final class RefreshEvent extends Event<RefreshEvent> {
    public RefreshEvent(int i10) {
        this(-1, i10);
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topRefresh";
    }

    public RefreshEvent(int i10, int i11) {
        super(i10, i11);
    }
}
