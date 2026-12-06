package E7;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.mkuczera.haptic.NativeHapticFeedbackSpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Map f2005a = new HashMap();

    static {
        int i10;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            f2005a.put("impactLight", new n(7, 0.3f, new q(new long[]{0, 20})));
            f2005a.put("impactMedium", new n(1, 0.6f, new q(new long[]{0, 40})));
            f2005a.put("impactHeavy", new n(2, 1.0f, new q(new long[]{0, 60})));
            f2005a.put("rigid", new n(1, 0.9f, new q(new long[]{0, 30})));
            f2005a.put("soft", new n(7, 0.3f, new q(new long[]{0, 10})));
            f2005a.put("selection", new n(7, 0.4f, new q(new long[]{0, 10})));
            f2005a.put("notificationSuccess", new q(new long[]{0, 40, 60, 20}));
            f2005a.put("notificationWarning", new q(new long[]{0, 20, 60, 40}));
            f2005a.put("notificationError", new q(new long[]{0, 20, 40, 30, 40, 40}));
            i10 = 2;
        } else {
            f2005a.put("impactLight", new q(new long[]{0, 20}));
            f2005a.put("impactMedium", new q(new long[]{0, 40}));
            f2005a.put("impactHeavy", new q(new long[]{0, 60}));
            f2005a.put("notificationSuccess", new q(new long[]{0, 40, 60, 20}));
            f2005a.put("notificationWarning", new q(new long[]{0, 20, 60, 40}));
            f2005a.put("notificationError", new q(new long[]{0, 20, 40, 30, 40, 40}));
            i10 = 2;
            f2005a.put("rigid", new q(new long[]{0, 30}));
            f2005a.put("soft", new q(new long[]{0, 10}));
            f2005a.put("selection", new q(new long[]{0, 10}));
        }
        long[] jArr = new long[i10];
        // fill-array-data instruction
        jArr[0] = 0;
        jArr[1] = 15;
        f2005a.put("clockTick", new q(jArr));
        long[] jArr2 = new long[i10];
        // fill-array-data instruction
        jArr2[0] = 0;
        jArr2[1] = 20;
        f2005a.put("contextClick", new q(jArr2));
        long[] jArr3 = new long[i10];
        // fill-array-data instruction
        jArr3[0] = 0;
        jArr3[1] = 20;
        f2005a.put("keyboardPress", new q(jArr3));
        long[] jArr4 = new long[i10];
        // fill-array-data instruction
        jArr4[0] = 0;
        jArr4[1] = 10;
        f2005a.put("keyboardRelease", new q(jArr4));
        long[] jArr5 = new long[i10];
        // fill-array-data instruction
        jArr5[0] = 0;
        jArr5[1] = 20;
        f2005a.put("keyboardTap", new q(jArr5));
        long[] jArr6 = new long[i10];
        // fill-array-data instruction
        jArr6[0] = 0;
        jArr6[1] = 40;
        f2005a.put("longPress", new q(jArr6));
        long[] jArr7 = new long[i10];
        // fill-array-data instruction
        jArr7[0] = 0;
        jArr7[1] = 10;
        f2005a.put("textHandleMove", new q(jArr7));
        long[] jArr8 = new long[i10];
        // fill-array-data instruction
        jArr8[0] = 0;
        jArr8[1] = 20;
        f2005a.put("virtualKey", new q(jArr8));
        long[] jArr9 = new long[i10];
        // fill-array-data instruction
        jArr9[0] = 0;
        jArr9[1] = 10;
        f2005a.put("virtualKeyRelease", new q(jArr9));
        f2005a.put("confirm", new q(new long[]{0, 40, 60, 20}));
        f2005a.put("reject", new q(new long[]{0, 60, 40, 30}));
        f2005a.put("gestureStart", new q(new long[]{0, 15}));
        f2005a.put("gestureEnd", new q(new long[]{0, 20}));
        f2005a.put("segmentTick", new q(new long[]{0, 10}));
        f2005a.put("segmentFrequentTick", new q(new long[]{0, 8}));
        f2005a.put("toggleOn", new q(new long[]{0, 15, 30, 25}));
        f2005a.put("toggleOff", new q(new long[]{0, 25, 30, 15}));
        f2005a.put("dragStart", new q(new long[]{0, 15}));
        f2005a.put("gestureThresholdActivate", new q(new long[]{0, 20}));
        f2005a.put("gestureThresholdDeactivate", new q(new long[]{0, 10}));
        if (i11 >= 29) {
            f2005a.put("effectClick", new p(0));
            f2005a.put("effectDoubleClick", new p(1));
            f2005a.put("effectHeavyClick", new p(5));
            f2005a.put("effectTick", new p(2));
            return;
        }
        f2005a.put("effectClick", new q(new long[]{0, 20}));
        f2005a.put("effectDoubleClick", new q(new long[]{0, 20, 40, 20}));
        f2005a.put("effectHeavyClick", new q(new long[]{0, 50}));
        f2005a.put("effectTick", new q(new long[]{0, 15}));
    }

    public static a b(String str) {
        return (a) f2005a.get(str);
    }

    public static void c(Vibrator vibrator, ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            return;
        }
        int size = readableArray.size();
        ArrayList<ReadableMap> arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = readableArray.getMap(i10);
            if (map != null) {
                arrayList.add(map);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: E7.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ReadableMap readableMap = (ReadableMap) obj;
                ReadableMap readableMap2 = (ReadableMap) obj2;
                return Double.compare(readableMap.hasKey(com.amazon.a.a.h.a.f17560b) ? readableMap.getDouble(com.amazon.a.a.h.a.f17560b) : 0.0d, readableMap2.hasKey(com.amazon.a.a.h.a.f17560b) ? readableMap2.getDouble(com.amazon.a.a.h.a.f17560b) : 0.0d);
            }
        });
        int size2 = arrayList.size() * 2;
        long[] jArr = new long[size2];
        int[] iArr = new int[size2];
        int i11 = 0;
        long j10 = 0;
        for (ReadableMap readableMap : arrayList) {
            if (readableMap != null) {
                long j11 = readableMap.hasKey(com.amazon.a.a.h.a.f17560b) ? (long) readableMap.getDouble(com.amazon.a.a.h.a.f17560b) : 0L;
                long j12 = readableMap.hasKey("duration") ? (long) readableMap.getDouble("duration") : 50L;
                int iRound = (int) Math.round((readableMap.hasKey("intensity") ? readableMap.getDouble("intensity") : 0.5d) * 255.0d);
                jArr[i11] = Math.max(0L, j11 - j10);
                iArr[i11] = 0;
                int i12 = i11 + 1;
                jArr[i12] = j12;
                iArr[i12] = Math.max(1, Math.min(SetSpanOperation.SPAN_MAX_PRIORITY, iRound));
                i11 += 2;
                j10 = j11 + j12;
            }
        }
        long[] jArr2 = new long[i11];
        int[] iArr2 = new int[i11];
        System.arraycopy(jArr, 0, jArr2, 0, i11);
        System.arraycopy(iArr, 0, iArr2, 0, i11);
        try {
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 33) {
                VibrationEffect vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr2, iArr2, -1);
                g.a();
                vibrator.vibrate(vibrationEffectCreateWaveform, f.a().setUsage(18).build());
            } else if (i13 >= 26) {
                vibrator.vibrate(VibrationEffect.createWaveform(jArr2, iArr2, -1));
            } else {
                vibrator.vibrate(jArr2, -1);
            }
        } catch (Exception e10) {
            Log.w(NativeHapticFeedbackSpec.NAME, "vibratePattern failed", e10);
        }
    }
}
