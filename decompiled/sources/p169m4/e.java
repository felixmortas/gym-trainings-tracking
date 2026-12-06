package p169m4;

import com.facebook.imagepipeline.producers.h0;
import com.facebook.imagepipeline.request.b;

/* JADX INFO: loaded from: classes.dex */
public interface e extends h0 {
    void onRequestCancellation(String str);

    void onRequestFailure(b bVar, String str, Throwable th, boolean z10);

    void onRequestStart(b bVar, Object obj, String str, boolean z10);

    void onRequestSuccess(b bVar, String str, boolean z10);
}
