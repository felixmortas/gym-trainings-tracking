package com.facebook.react.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class BridgelessReactStateTracker {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "BridgelessReact";
    private final boolean shouldTrackStates;
    private final List<String> states = Collections.synchronizedList(new ArrayList());

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public BridgelessReactStateTracker(boolean z10) {
        this.shouldTrackStates = z10;
    }

    protected final void enterState(String state) {
        kotlin.jvm.internal.q.g(state, "state");
        p298w3.a.I(TAG, state);
        if (this.shouldTrackStates) {
            this.states.add(state);
        }
    }
}
