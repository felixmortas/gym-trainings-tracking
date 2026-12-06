package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.StateWrapper;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class MountItemFactory {
    public static final MountItemFactory INSTANCE = new MountItemFactory();

    private MountItemFactory() {
    }

    public static final MountItem createDestroyViewMountItem(int i10, int i11) {
        return new DestroyUnmountedViewMountItem(i10, i11);
    }

    public static final DispatchCommandMountItem createDispatchCommandMountItem(int i10, int i11, int i12, ReadableArray readableArray) {
        return new DispatchIntCommandMountItem(i10, i11, i12, readableArray);
    }

    public static final MountItem createIntBufferBatchMountItem(int i10, int[] intBuf, Object[] objBuf, int i11) {
        q.g(intBuf, "intBuf");
        q.g(objBuf, "objBuf");
        return new IntBufferBatchMountItem(i10, intBuf, objBuf, i11);
    }

    public static final MountItem createPreAllocateViewMountItem(int i10, int i11, String component, ReadableMap readableMap, StateWrapper stateWrapper, boolean z10) {
        q.g(component, "component");
        return new PreAllocateViewMountItem(i10, i11, component, readableMap, stateWrapper, z10);
    }

    public static final MountItem createSendAccessibilityEventMountItem(int i10, int i11, int i12) {
        return new SendAccessibilityEventMountItem(i10, i11, i12);
    }

    public static final DispatchCommandMountItem createDispatchCommandMountItem(int i10, int i11, String commandId, ReadableArray readableArray) {
        q.g(commandId, "commandId");
        return new DispatchStringCommandMountItem(i10, i11, commandId, readableArray);
    }
}
