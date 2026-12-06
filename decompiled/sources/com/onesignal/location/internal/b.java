package com.onesignal.location.internal;

import Ab.d;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.onesignal.location.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24917a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Exception b() {
            return new Exception("Must include gradle module com.onesignal:Location in order to use this functionality!");
        }

        private a() {
        }
    }

    @Override // com.onesignal.location.a
    public void a(boolean z10) throws Exception {
        throw f24917a.b();
    }

    @Override // com.onesignal.location.a
    public Object c(d dVar) throws Exception {
        throw f24917a.b();
    }

    @Override // com.onesignal.location.a
    public boolean d() throws Exception {
        throw f24917a.b();
    }
}
