package C3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    @p285v3.d
    default long now() {
        return TimeUnit.NANOSECONDS.toMillis(nowNanos());
    }

    @p285v3.d
    long nowNanos();
}
