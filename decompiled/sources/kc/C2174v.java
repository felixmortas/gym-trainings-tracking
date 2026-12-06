package kc;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* JADX INFO: renamed from: kc.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2174v extends C2166m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final jc.b f30980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2174v(InterfaceC2178z writer, jc.b json) {
        super(writer);
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(json, "json");
        this.f30980c = json;
    }

    @Override // kc.C2166m
    public void b() {
        o(true);
        this.f30981d++;
    }

    @Override // kc.C2166m
    public void c() {
        o(false);
        k(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        int i10 = this.f30981d;
        for (int i11 = 0; i11 < i10; i11++) {
            k(this.f30980c.f().m());
        }
    }

    @Override // kc.C2166m
    public void d() {
        if (a()) {
            o(false);
        } else {
            c();
        }
    }

    @Override // kc.C2166m
    public void p() {
        f(' ');
    }

    @Override // kc.C2166m
    public void q() {
        this.f30981d--;
    }
}
