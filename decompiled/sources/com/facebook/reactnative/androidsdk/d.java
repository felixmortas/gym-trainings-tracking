package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.views.textinput.ReactTextChangedEvent;

/* JADX INFO: loaded from: classes2.dex */
public class d extends Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WritableMap f20457a;

    public d(int i10, int i11, WritableMap writableMap) {
        super(i10, i11);
        this.f20457a = writableMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        return this.f20457a;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return ReactTextChangedEvent.EVENT_NAME;
    }
}
