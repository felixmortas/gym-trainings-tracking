package com.oblador.keychain;

import T.f;
import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class DataStorePrefsStorage$prefs$2 extends AbstractC2192n implements Function1 {
    DataStorePrefsStorage$prefs$2(Object obj) {
        super(1, obj, DataStorePrefsStorage.class, "sharedPreferencesMigration", "sharedPreferencesMigration(Landroid/content/Context;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<f> invoke(Context p10) {
        q.g(p10, "p0");
        return ((DataStorePrefsStorage) this.receiver).sharedPreferencesMigration(p10);
    }
}
