package com.onesignal.core.internal.config.impl;

import Ab.d;
import com.onesignal.common.modeling.e;
import com.onesignal.common.modeling.h;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.onesignal.core.internal.startup.b, e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0406a f23935d = new C0406a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f23936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M7.c f23937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.b f23938c;

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.impl.a$a, reason: collision with other inner class name */
    public static final class C0406a {
        public /* synthetic */ C0406a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0406a() {
        }
    }

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f23942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f23943e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, a aVar, d dVar) {
            super(1, dVar);
            this.f23942d = str;
            this.f23943e = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new b(this.f23942d, this.f23943e, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0067  */
        /* JADX WARN: Code duplicated, block: B:20:0x0074  */
        /* JADX WARN: Code duplicated, block: B:23:0x00d5 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x00da  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ec A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00f9 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0106 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x0113 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0120 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x012d A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x013a A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0147 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x0154 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0165 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0176 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x018b A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01a0 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x01b5 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x01ca A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x01df A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x01f4 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0209 A[Catch: a -> 0x0029, TryCatch #0 {a -> 0x0029, blocks: (B:15:0x0047, B:18:0x0068, B:21:0x0076, B:23:0x00d5, B:25:0x00db, B:27:0x00ec, B:28:0x00f3, B:30:0x00f9, B:31:0x0100, B:33:0x0106, B:34:0x010d, B:36:0x0113, B:37:0x011a, B:39:0x0120, B:40:0x0127, B:42:0x012d, B:43:0x0134, B:45:0x013a, B:46:0x0141, B:48:0x0147, B:49:0x014e, B:51:0x0154, B:52:0x015f, B:54:0x0165, B:55:0x016c, B:57:0x0176, B:58:0x0181, B:60:0x018b, B:61:0x0196, B:63:0x01a0, B:64:0x01ab, B:66:0x01b5, B:67:0x01c0, B:69:0x01ca, B:70:0x01d5, B:72:0x01df, B:73:0x01ea, B:75:0x01f4, B:76:0x01ff, B:78:0x0209, B:79:0x0210, B:10:0x0025), top: B:95:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x0298  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0250 -> B:92:0x0296). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0292 -> B:91:0x0295). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:60:0x018b
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 667
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.config.impl.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a(com.onesignal.core.internal.config.b _configModelStore, M7.c _paramsBackendService, com.onesignal.user.internal.subscriptions.b _subscriptionManager) {
        q.g(_configModelStore, "_configModelStore");
        q.g(_paramsBackendService, "_paramsBackendService");
        q.g(_subscriptionManager, "_subscriptionManager");
        this.f23936a = _configModelStore;
        this.f23937b = _paramsBackendService;
        this.f23938c = _subscriptionManager;
    }

    private final void e() {
        String appId = ((com.onesignal.core.internal.config.a) this.f23936a.a()).getAppId();
        if (appId.length() == 0) {
            return;
        }
        com.onesignal.common.threading.c.d(new b(appId, this, null));
    }

    @Override // com.onesignal.common.modeling.e
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        if (q.b(args.e(), "appId")) {
            e();
        }
    }

    @Override // com.onesignal.common.modeling.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void M(com.onesignal.core.internal.config.a model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        if (q.b(tag, "NORMAL")) {
            e();
        }
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f23936a.B(this);
        e();
    }
}
