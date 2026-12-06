package com.squareup.wire;

import java.io.IOException;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f26585c = new a(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f26586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f26587b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public k(byte[] bytes, Class messageClass) {
        kotlin.jvm.internal.q.g(bytes, "bytes");
        kotlin.jvm.internal.q.g(messageClass, "messageClass");
        this.f26586a = bytes;
        this.f26587b = messageClass;
    }

    public final Object readResolve() throws StreamCorruptedException {
        try {
            return m.f26615i.a(this.f26587b).d(this.f26586a);
        } catch (IOException e10) {
            throw new StreamCorruptedException(e10.getMessage());
        }
    }
}
