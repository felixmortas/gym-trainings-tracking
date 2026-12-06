package io.sentry.android.replay.util;

import io.sentry.util.Random;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class SamplingKt {
    public static final boolean sample(Random random, Double d10) {
        q.g(random, "<this>");
        return d10 != null && d10.doubleValue() >= random.nextDouble();
    }
}
