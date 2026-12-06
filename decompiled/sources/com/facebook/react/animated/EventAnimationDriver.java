package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import com.facebook.react.uimanager.events.TouchEvent;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class EventAnimationDriver implements RCTModernEventEmitter {
    public String eventName;
    private final List<String> eventPath;
    public ValueAnimatedNode valueNode;
    public int viewTag;

    public EventAnimationDriver(String eventName, int i10, List<String> eventPath, ValueAnimatedNode valueNode) {
        q.g(eventName, "eventName");
        q.g(eventPath, "eventPath");
        q.g(valueNode, "valueNode");
        this.eventName = eventName;
        this.viewTag = i10;
        this.eventPath = eventPath;
        this.valueNode = valueNode;
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveEvent(int i10, String eventName, WritableMap writableMap) {
        q.g(eventName, "eventName");
        receiveEvent(-1, i10, eventName, writableMap);
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveTouches(String eventName, WritableArray touches, WritableArray changedIndices) {
        q.g(eventName, "eventName");
        q.g(touches, "touches");
        q.g(changedIndices, "changedIndices");
        throw new UnsupportedOperationException("receiveTouches is not support by native animated events");
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int i10, int i11, String eventName, WritableMap writableMap) {
        q.g(eventName, "eventName");
        receiveEvent(i10, i11, eventName, false, 0, writableMap, 2);
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveTouches(TouchEvent touchEvent) {
        q.g(touchEvent, "touchEvent");
        throw new UnsupportedOperationException("receiveTouches is not support by native animated events");
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int i10, int i11, String eventName, boolean z10, int i12, WritableMap writableMap, int i13) {
        ReadableMap map;
        ReadableMap readableMap;
        q.g(eventName, "eventName");
        if (writableMap != null) {
            int size = this.eventPath.size() - 1;
            int i14 = 0;
            ReadableArray array = null;
            ReadableMap readableMap2 = writableMap;
            while (i14 < size) {
                if (readableMap2 != null) {
                    String str = this.eventPath.get(i14);
                    ReadableType type = readableMap2.getType(str);
                    if (type == ReadableType.Map) {
                        map = readableMap2.getMap(str);
                        readableMap = map;
                        array = null;
                    } else {
                        if (type != ReadableType.Array) {
                            throw new UnexpectedNativeTypeException("Unexpected type " + type + " for key '" + str + "'");
                        }
                        array = readableMap2.getArray(str);
                        readableMap = null;
                    }
                } else {
                    int i15 = Integer.parseInt(this.eventPath.get(i14));
                    ReadableType type2 = array != null ? array.getType(i15) : null;
                    if (type2 == ReadableType.Map) {
                        map = array != null ? array.getMap(i15) : null;
                        readableMap = map;
                        array = null;
                    } else {
                        if (type2 != ReadableType.Array) {
                            throw new UnexpectedNativeTypeException("Unexpected type " + type2 + " for index '" + i15 + "'");
                        }
                        array = array != null ? array.getArray(i15) : null;
                        readableMap = null;
                    }
                }
                i14++;
                readableMap2 = readableMap;
            }
            List<String> list = this.eventPath;
            String str2 = list.get(list.size() - 1);
            if (readableMap2 != null) {
                this.valueNode.nodeValue = readableMap2.getDouble(str2);
                return;
            }
            this.valueNode.nodeValue = array != null ? array.getDouble(Integer.parseInt(str2)) : 0.0d;
            return;
        }
        throw new IllegalArgumentException("Native animated events must have event data.");
    }
}
