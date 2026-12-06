package com.facebook.react.animated;

import Rb.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class AnimatedNode {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_ANIMATED_NODE_CHILD_COUNT = 1;
    public static final int INITIAL_BFS_COLOR = 0;
    public int BFSColor;
    public int activeIncomingNodes;
    public List<AnimatedNode> children;
    public int tag = -1;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void addChild(AnimatedNode child) {
        q.g(child, "child");
        List arrayList = this.children;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.children = arrayList;
        }
        arrayList.add(child);
        child.onAttachedToNode(this);
    }

    public void onAttachedToNode(AnimatedNode parent) {
        q.g(parent, "parent");
    }

    public void onDetachedFromNode(AnimatedNode parent) {
        q.g(parent, "parent");
    }

    public abstract String prettyPrint();

    public final String prettyPrintWithChildren() {
        String str;
        List<AnimatedNode> list = this.children;
        String strK0 = list != null ? AbstractC2399p.k0(list, " ", null, null, 0, null, null, 62, null) : null;
        String strPrettyPrint = prettyPrint();
        if (strK0 == null || m.b0(strK0)) {
            str = "";
        } else {
            str = " children: " + strK0;
        }
        return strPrettyPrint + str;
    }

    public final void removeChild(AnimatedNode child) {
        q.g(child, "child");
        List<AnimatedNode> list = this.children;
        if (list == null) {
            return;
        }
        child.onDetachedFromNode(this);
        list.remove(child);
    }

    public void update() {
    }
}
