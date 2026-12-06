package com.squareup.wire;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum H {
    PROTO_2("proto2"),
    PROTO_3("proto3");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26554a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f26553f = Cb.a.a(a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f26549b = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    H(String str) {
        this.f26554a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f26554a;
    }
}
