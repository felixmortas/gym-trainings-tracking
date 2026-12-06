package com.brentvatne.exoplayer;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.DefaultTimeBar;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.SubtitleView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1364l extends FrameLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f18915g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p193o2.j f18916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f18917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f18918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PlayerView f18919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f18920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f18921f;

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.l$b */
    public static final class b implements l0.F.d {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void D(C1364l c1364l) {
            c1364l.f18919d.requestLayout();
            Integer num = c1364l.f18917b;
            if (num != null) {
                c1364l.f18919d.setResizeMode(num.intValue());
            }
        }

        @Override // l0.F.d
        public void M(p152l0.F player, l0.F.c events) {
            kotlin.jvm.internal.q.g(player, "player");
            kotlin.jvm.internal.q.g(events, "events");
            if (events.a(1) || events.a(7)) {
                C1364l.this.j();
            }
            if (events.a(25)) {
                Integer num = C1364l.this.f18917b;
                if (num != null) {
                    C1364l c1364l = C1364l.this;
                    c1364l.f18919d.setResizeMode(num.intValue());
                }
                C1364l.this.f18919d.requestLayout();
                C1364l.this.requestLayout();
            }
        }

        @Override // l0.F.d
        public void f0(p152l0.K timeline, int i10) {
            kotlin.jvm.internal.q.g(timeline, "timeline");
            PlayerView playerView = C1364l.this.f18919d;
            final C1364l c1364l = C1364l.this;
            playerView.post(new Runnable() { // from class: com.brentvatne.exoplayer.m
                @Override // java.lang.Runnable
                public final void run() {
                    C1364l.b.D(c1364l);
                }
            });
            C1364l.this.j();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1364l(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.q.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(C1364l c1364l) {
        c1364l.measure(View.MeasureSpec.makeMeasureSpec(c1364l.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(c1364l.getHeight(), 1073741824));
        c1364l.layout(c1364l.getLeft(), c1364l.getTop(), c1364l.getRight(), c1364l.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        p152l0.F player = this.f18919d.getPlayer();
        if (player == null) {
            return;
        }
        boolean zR0 = player.r0();
        boolean zB0 = player.b0();
        this.f18918c.setVisibility(zR0 ? 0 : 8);
        DefaultTimeBar defaultTimeBar = (DefaultTimeBar) this.f18919d.findViewById(C1.x.f1243G);
        if (defaultTimeBar != null) {
            defaultTimeBar.setEnabled(!zR0 || zB0);
        }
    }

    @Override // android.view.View
    public void addOnLayoutChangeListener(View.OnLayoutChangeListener listener) {
        kotlin.jvm.internal.q.g(listener, "listener");
        this.f18919d.addOnLayoutChangeListener(listener);
    }

    public final void e() {
        this.f18919d.I();
    }

    public final void f() {
        this.f18919d.requestLayout();
        Integer num = this.f18917b;
        if (num != null) {
            this.f18919d.setResizeMode(num.intValue());
        }
    }

    public final boolean g() {
        p152l0.F player = this.f18919d.getPlayer();
        if (player != null) {
            return player.d0();
        }
        return false;
    }

    public final PlayerView getPlayerView() {
        return this.f18919d;
    }

    public final void i() {
        this.f18919d.U();
    }

    public final void k(int i10) {
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Integer num;
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || (num = this.f18917b) == null) {
            return;
        }
        this.f18919d.setResizeMode(num.intValue());
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(this.f18921f);
    }

    public final void setControllerAutoShow(boolean z10) {
        this.f18919d.setControllerAutoShow(z10);
    }

    public final void setControllerHideOnTouch(boolean z10) {
        this.f18919d.setControllerHideOnTouch(z10);
    }

    public final void setControllerShowTimeoutMs(int i10) {
        this.f18919d.setControllerShowTimeoutMs(i10);
    }

    public final void setControllerVisibilityListener(PlayerView.d dVar) {
        this.f18919d.setControllerVisibilityListener(dVar);
    }

    @Override // android.view.View
    public void setFocusable(boolean z10) {
        this.f18919d.setFocusable(z10);
    }

    public final void setFullscreenButtonClickListener(PlayerView.e eVar) {
        this.f18919d.setFullscreenButtonClickListener(eVar);
    }

    public final void setPlayer(ExoPlayer exoPlayer) {
        p152l0.F player = this.f18919d.getPlayer();
        if (player != null) {
            player.t(this.f18920e);
        }
        this.f18919d.setPlayer(exoPlayer);
        if (exoPlayer != null) {
            exoPlayer.l(this.f18920e);
            Integer num = this.f18917b;
            if (num != null) {
                this.f18919d.setResizeMode(num.intValue());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0010 A[PHI: r1
      0x0010: PHI (r1v1 int) = (r1v0 int), (r1v2 int), (r1v3 int), (r1v4 int) binds: [B:5:0x0004, B:7:0x0007, B:9:0x000a, B:11:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void setResizeMode(int i10) {
        int i11 = 0;
        if (i10 != 0) {
            int i12 = 1;
            if (i10 != 1) {
                i12 = 2;
                if (i10 != 2) {
                    i12 = 3;
                    if (i10 != 3) {
                        i12 = 4;
                        if (i10 == 4) {
                            i11 = i12;
                        }
                    } else {
                        i11 = i12;
                    }
                } else {
                    i11 = i12;
                }
            } else {
                i11 = i12;
            }
        }
        this.f18919d.setResizeMode(i11);
        this.f18917b = Integer.valueOf(i11);
        this.f18919d.requestLayout();
        requestLayout();
    }

    public final void setShowSubtitleButton(boolean z10) {
        this.f18919d.setShowSubtitleButton(z10);
    }

    public final void setShutterColor(int i10) {
        this.f18919d.setShutterBackgroundColor(i10);
    }

    public final void setSubtitleStyle(p193o2.j style) {
        kotlin.jvm.internal.q.g(style, "style");
        SubtitleView subtitleView = this.f18919d.getSubtitleView();
        if (subtitleView != null) {
            subtitleView.e();
            subtitleView.f();
            if (style.h() > 0) {
                subtitleView.b(2, style.h());
            }
            subtitleView.setPadding(style.k(), style.m(), style.l(), style.j());
            if (style.i() == 0.0f) {
                subtitleView.setVisibility(8);
            } else {
                subtitleView.setAlpha(style.i());
                subtitleView.setVisibility(0);
            }
        }
        this.f18916a = style;
    }

    public final void setUseController(boolean z10) {
        this.f18919d.setUseController(z10);
        if (z10) {
            this.f18919d.setControllerAutoShow(true);
            this.f18919d.setControllerHideOnTouch(true);
            this.f18919d.U();
        }
    }

    public /* synthetic */ C1364l(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1364l(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.q.g(context, "context");
        this.f18916a = new p193o2.j();
        TextView textView = new TextView(context);
        textView.setText("LIVE");
        textView.setTextColor(-1);
        textView.setTextSize(12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-65536);
        gradientDrawable.setCornerRadius(6.0f);
        textView.setBackground(gradientDrawable);
        textView.setPadding(12, 4, 12, 4);
        textView.setVisibility(8);
        this.f18918c = textView;
        PlayerView playerView = new PlayerView(context);
        playerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        playerView.setShutterBackgroundColor(0);
        playerView.setUseController(true);
        playerView.setControllerAutoShow(true);
        playerView.setControllerHideOnTouch(true);
        playerView.setControllerShowTimeoutMs(5000);
        playerView.setShowSubtitleButton(false);
        playerView.setUseArtwork(false);
        playerView.setDefaultArtwork(null);
        playerView.setResizeMode(0);
        this.f18919d = playerView;
        addView(playerView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(16, 16, 16, 16);
        addView(textView, layoutParams);
        this.f18920e = new b();
        this.f18921f = new Runnable() { // from class: com.brentvatne.exoplayer.k
            @Override // java.lang.Runnable
            public final void run() {
                C1364l.h(this.f18914a);
            }
        };
    }
}
