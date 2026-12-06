package com.facebook.react.common;

import com.facebook.proguard.annotations.DoNotStrip;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class JavascriptException extends RuntimeException {
    private String extraDataAsJson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavascriptException(String jsStackTrace) {
        super(jsStackTrace);
        q.g(jsStackTrace, "jsStackTrace");
    }

    public final String getExtraDataAsJson() {
        return this.extraDataAsJson;
    }

    public final void setExtraDataAsJson(String str) {
        this.extraDataAsJson = str;
    }
}
