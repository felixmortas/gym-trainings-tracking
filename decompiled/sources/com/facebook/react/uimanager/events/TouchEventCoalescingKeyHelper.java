package com.facebook.react.uimanager.events;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes2.dex */
public class TouchEventCoalescingKeyHelper {
    private final SparseIntArray mDownTimeToCoalescingKey = new SparseIntArray();

    public void addCoalescingKey(long j10) {
        this.mDownTimeToCoalescingKey.put((int) j10, 0);
    }

    public short getCoalescingKey(long j10) {
        int i10 = this.mDownTimeToCoalescingKey.get((int) j10, -1);
        if (i10 != -1) {
            return (short) (i10 & 65535);
        }
        throw new RuntimeException("Tried to get non-existent cookie");
    }

    public boolean hasCoalescingKey(long j10) {
        return this.mDownTimeToCoalescingKey.get((int) j10, -1) != -1;
    }

    public void incrementCoalescingKey(long j10) {
        int i10 = (int) j10;
        int i11 = this.mDownTimeToCoalescingKey.get(i10, -1);
        if (i11 == -1) {
            throw new RuntimeException("Tried to increment non-existent cookie");
        }
        this.mDownTimeToCoalescingKey.put(i10, i11 + 1);
    }

    public void removeCoalescingKey(long j10) {
        this.mDownTimeToCoalescingKey.delete((int) j10);
    }
}
