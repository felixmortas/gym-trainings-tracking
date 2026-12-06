package com.facebook.react.uimanager;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.TouchesHelper;

/* JADX INFO: loaded from: classes2.dex */
public class OnLayoutEvent extends Event<OnLayoutEvent> {
    private static final L.f EVENTS_POOL = new L.f(20);
    private int mHeight;
    private int mWidth;
    private int mX;
    private int mY;

    private OnLayoutEvent() {
    }

    @Deprecated
    public static OnLayoutEvent obtain(int i10, int i11, int i12, int i13, int i14) {
        return obtain(-1, i10, i11, i12, i13, i14);
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", PixelUtil.toDIPFromPixel(this.mX));
        writableMapCreateMap.putDouble("y", PixelUtil.toDIPFromPixel(this.mY));
        writableMapCreateMap.putDouble("width", PixelUtil.toDIPFromPixel(this.mWidth));
        writableMapCreateMap.putDouble("height", PixelUtil.toDIPFromPixel(this.mHeight));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("layout", writableMapCreateMap);
        writableMapCreateMap2.putInt(TouchesHelper.TARGET_KEY, getViewTag());
        return writableMapCreateMap2;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topLayout";
    }

    @Deprecated
    protected void init(int i10, int i11, int i12, int i13, int i14) {
        init(-1, i10, i11, i12, i13, i14);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void onDispose() {
        EVENTS_POOL.release(this);
    }

    public static OnLayoutEvent obtain(int i10, int i11, int i12, int i13, int i14, int i15) {
        OnLayoutEvent onLayoutEvent = (OnLayoutEvent) EVENTS_POOL.acquire();
        if (onLayoutEvent == null) {
            onLayoutEvent = new OnLayoutEvent();
        }
        OnLayoutEvent onLayoutEvent2 = onLayoutEvent;
        onLayoutEvent2.init(i10, i11, i12, i13, i14, i15);
        return onLayoutEvent2;
    }

    protected void init(int i10, int i11, int i12, int i13, int i14, int i15) {
        super.init(i10, i11);
        this.mX = i12;
        this.mY = i13;
        this.mWidth = i14;
        this.mHeight = i15;
    }
}
