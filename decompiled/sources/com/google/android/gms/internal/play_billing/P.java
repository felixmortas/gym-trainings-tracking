package com.google.android.gms.internal.play_billing;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f21486a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f21487b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    O f21488c;

    public final P a(Object obj, Object obj2) {
        int i10 = this.f21487b + 1;
        Object[] objArr = this.f21486a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            if (i11 > length) {
                length = length + (length >> 1) + 1;
                if (length < i11) {
                    int iHighestOneBit = Integer.highestOneBit(i11 - 1);
                    length = iHighestOneBit + iHighestOneBit;
                }
                if (length < 0) {
                    length = ViewDefaults.NUMBER_OF_LINES;
                }
            }
            this.f21486a = Arrays.copyOf(objArr, length);
        }
        I.a(obj, obj2);
        Object[] objArr2 = this.f21486a;
        int i12 = this.f21487b;
        int i13 = i12 + i12;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.f21487b = i12 + 1;
        return this;
    }

    public final Q b() {
        O o10 = this.f21488c;
        if (o10 != null) {
            throw o10.a();
        }
        C1615b0 c1615b0G = C1615b0.g(this.f21487b, this.f21486a, this);
        O o11 = this.f21488c;
        if (o11 == null) {
            return c1615b0G;
        }
        throw o11.a();
    }
}
