package kotlin;

import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import com.adyen.threeds2.R;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import n6.a;

/* JADX INFO: renamed from: x2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrefetchScheduler.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u000b2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0017\u001dB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\tJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u001c\u0010)\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010#R\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lx2/b;", "Lx2/y2;", "Lx2/a3;", "Landroid/view/View$OnAttachStateChangeListener;", "Ljava/lang/Runnable;", "Landroid/view/Choreographer$FrameCallback;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "h", "()Z", "Ll30/j0;", "i", "()V", "run", "", "frameTimeNanos", "doFrame", "(J)V", "Lx2/w2;", "prefetchRequest", "b", "(Lx2/w2;)V", "c", "v", "onViewAttachedToWindow", "onViewDetachedFromWindow", "a", "Landroid/view/View;", "Ljava/util/PriorityQueue;", "Lx2/b3;", "Ljava/util/PriorityQueue;", "prefetchRequests", "Z", "prefetchScheduled", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "d", "Landroid/view/Choreographer;", "choreographer", "Lx2/b$b;", "e", "Lx2/b$b;", "scope", "f", "isActive", "g", "J", "frameStartTimeNanos", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ViewOnAttachStateChangeListenerC3617b implements InterfaceC3717y2, InterfaceC3616a3, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f85313i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static long f85314j;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean prefetchScheduled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isActive;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long frameStartTimeNanos;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PriorityQueue<C3621b3> prefetchRequests = new PriorityQueue<>(11, new Comparator() { // from class: x2.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ViewOnAttachStateChangeListenerC3617b.g((C3621b3) obj, (C3621b3) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Choreographer choreographer = Choreographer.getInstance();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C1264b scope = new C1264b();

    /* JADX INFO: renamed from: x2.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lx2/b$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Ll30/j0;", "b", "(Landroid/view/View;)V", "", "frameIntervalNs", "J", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void b(android.view.View r5) {
            /*
                r4 = this;
                long r0 = kotlin.ViewOnAttachStateChangeListenerC3617b.e()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L2c
                android.view.Display r0 = r5.getDisplay()
                boolean r5 = r5.isInEditMode()
                if (r5 != 0) goto L21
                if (r0 == 0) goto L21
                float r5 = r0.getRefreshRate()
                r0 = 1106247680(0x41f00000, float:30.0)
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 < 0) goto L21
                goto L23
            L21:
                r5 = 1114636288(0x42700000, float:60.0)
            L23:
                r0 = 1000000000(0x3b9aca00, float:0.0047237873)
                float r0 = (float) r0
                float r0 = r0 / r5
                long r0 = (long) r0
                kotlin.ViewOnAttachStateChangeListenerC3617b.f(r0)
            L2c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.ViewOnAttachStateChangeListenerC3617b.Companion.b(android.view.View):void");
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: x2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lx2/b$b;", "Lx2/x2;", "<init>", "()V", "", "a", "()J", "", "Z", "b", "()Z", "c", "(Z)V", "isFrameIdle", "J", "getNextFrameTimeNs", "d", "(J)V", "nextFrameTimeNs", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1264b implements InterfaceC3713x2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isFrameIdle;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long nextFrameTimeNs;

        @Override // kotlin.InterfaceC3713x2
        public long a() {
            if (this.isFrameIdle) {
                return Long.MAX_VALUE;
            }
            return Math.max(0L, this.nextFrameTimeNs - System.nanoTime());
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsFrameIdle() {
            return this.isFrameIdle;
        }

        public final void c(boolean z11) {
            this.isFrameIdle = z11;
        }

        public final void d(long j11) {
            this.nextFrameTimeNs = j11;
        }
    }

    public ViewOnAttachStateChangeListenerC3617b(View view) {
        this.view = view;
        INSTANCE.b(view);
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            onViewAttachedToWindow(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(C3621b3 c3621b3, C3621b3 c3621b32) {
        return s.k(c3621b32.getPriority(), c3621b3.getPriority());
    }

    private final boolean h() {
        long jA = this.scope.a();
        a.a("compose:lazy:prefetch:available_time_nanos", jA);
        boolean z11 = true;
        if (jA > 0) {
            C3621b3 c3621b3Peek = this.prefetchRequests.peek();
            s.f(c3621b3Peek);
            if (!c3621b3Peek.getRequest().b(this.scope)) {
                this.prefetchRequests.poll();
                z11 = false;
            }
            this.scope.c(false);
        }
        return z11;
    }

    private final void i() {
        if (this.prefetchScheduled) {
            return;
        }
        this.prefetchScheduled = true;
        this.view.post(this);
    }

    @Override // kotlin.InterfaceC3616a3
    public void b(InterfaceC3709w2 prefetchRequest) {
        this.prefetchRequests.add(new C3621b3(C3621b3.INSTANCE.b(), prefetchRequest));
        i();
    }

    @Override // kotlin.InterfaceC3616a3
    public void c(InterfaceC3709w2 prefetchRequest) {
        this.prefetchRequests.add(new C3621b3(C3621b3.INSTANCE.a(), prefetchRequest));
        i();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long frameTimeNanos) {
        if (this.isActive) {
            this.frameStartTimeNanos = frameTimeNanos;
            this.view.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v11) {
        this.isActive = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v11) {
        this.isActive = false;
        this.view.removeCallbacks(this);
        this.choreographer.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.prefetchRequests.isEmpty() || !this.prefetchScheduled || !this.isActive || this.view.getWindowVisibility() != 0) {
            this.prefetchScheduled = false;
            return;
        }
        long nanos = TimeUnit.MILLISECONDS.toNanos(this.view.getDrawingTime());
        this.scope.c(System.nanoTime() > (((long) 2) * f85314j) + nanos);
        this.scope.d(Math.max(this.frameStartTimeNanos, nanos) + f85314j);
        boolean zH = false;
        while (!this.prefetchRequests.isEmpty() && !zH) {
            if (this.scope.getIsFrameIdle()) {
                Trace.beginSection("compose:lazy:prefetch:idle_frame");
                try {
                    zH = h();
                } finally {
                    Trace.endSection();
                }
            } else {
                zH = h();
            }
        }
        if (zH) {
            this.choreographer.postFrameCallback(this);
        } else {
            this.prefetchScheduled = false;
        }
        a.a("compose:lazy:prefetch:available_time_nanos", 0L);
    }
}
