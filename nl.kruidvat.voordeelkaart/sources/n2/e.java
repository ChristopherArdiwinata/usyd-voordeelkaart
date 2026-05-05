package n2;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import kotlin.C2560j1;
import kotlin.C3837g5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J3\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J<\u0010'\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\"\u0010&\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0$\u0012\u0006\u0012\u0004\u0018\u00010%0#H\u0096@¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0000¢\u0006\u0004\b/\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u0010=\u001a\b\u0012\u0004\u0012\u00020\f098\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010<R(\u0010E\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b>\u0010?\u0012\u0004\bD\u0010\u000e\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010?R\u0016\u0010H\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00103R\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00103R\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010LR\u001a\u0010Q\u001a\u00020N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010O\u001a\u0004\b>\u0010PR\u0014\u0010R\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010A¨\u0006S"}, d2 = {"Ln2/e;", "Ln2/h2;", "Landroid/content/Context;", "context", "Ll6/e;", "density", "Lv4/r1;", "glowColor", "Lt2/h3;", "glowDrawPadding", "<init>", "(Landroid/content/Context;Ll6/e;JLt2/h3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll30/j0;", "d", "()V", "Lu4/e;", "delta", "", "p", "(J)Z", "scroll", "", "o", "(J)F", "l", "m", "n", "Lg5/g;", "source", "Lkotlin/Function1;", "performScroll", "f", "(JILz30/l;)J", "Ll6/z;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "performFling", "h", "(JLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu4/k;", "size", "q", "(J)V", "i", "()J", "k", "a", "Ll6/e;", "b", "J", "pointerPosition", "Ln2/u0;", "c", "Ln2/u0;", "edgeEffectWrapper", "Lz3/i2;", "Lz3/i2;", "j", "()Lz3/i2;", "redrawSignal", "e", "Z", "getInvalidationEnabled$foundation", "()Z", "setInvalidationEnabled$foundation", "(Z)V", "getInvalidationEnabled$foundation$annotations", "invalidationEnabled", "scrollCycleInProgress", "g", "containerSize", "Lh5/y;", "pointerId", "Lh5/v0;", "Lh5/v0;", "pointerInputNode", "Ln5/j;", "Ln5/j;", "()Ln5/j;", "node", "isInProgress", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l6.e density;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long pointerPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final u0 edgeEffectWrapper;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<l30.j0> redrawSignal;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean invalidationEnabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean scrollCycleInProgress;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long containerSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long pointerId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final h5.v0 pointerInputNode;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final n5.j node;

    /* JADX INFO: compiled from: AndroidOverscroll.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", f = "AndroidOverscroll.android.kt", l = {688, 720}, m = "applyToFling-BMRW4eQ", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f50566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f50567b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f50569d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f50567b = obj;
            this.f50569d |= Integer.MIN_VALUE;
            return e.this.h(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: AndroidOverscroll.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: compiled from: AndroidOverscroll.android.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1", f = "AndroidOverscroll.android.kt", l = {783, 787}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f50571b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f50572c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e f50573d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f50573d = eVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h5.c cVar, Continuation<? super l30.j0> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f50573d, continuation);
                aVar.f50572c = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
            
                if (r15 != r0) goto L18;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005e -> B:18:0x0061). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 224
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: n2.e.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        b() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            Object objD = C2560j1.d(h0Var, new a(e.this, null), continuation);
            return objD == q30.b.f() ? objD : l30.j0.f45804a;
        }
    }

    public /* synthetic */ e(Context context, l6.e eVar, long j11, t2.h3 h3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, eVar, j11, h3Var);
    }

    private final void d() {
        boolean z11;
        u0 u0Var = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = u0Var.topEffect;
        boolean z12 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z11 = !edgeEffect.isFinished();
        } else {
            z11 = false;
        }
        EdgeEffect edgeEffect2 = u0Var.bottomEffect;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z11 = !edgeEffect2.isFinished() || z11;
        }
        EdgeEffect edgeEffect3 = u0Var.leftEffect;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z11 = !edgeEffect3.isFinished() || z11;
        }
        EdgeEffect edgeEffect4 = u0Var.rightEffect;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z11) {
                z12 = false;
            }
            z11 = z12;
        }
        if (z11) {
            k();
        }
    }

    private final float l(long scroll) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (i() >> 32));
        int i11 = (int) (scroll & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i11) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        EdgeEffect edgeEffectG = this.edgeEffectWrapper.g();
        s0 s0Var = s0.f50787a;
        return s0Var.c(edgeEffectG) == 0.0f ? (-s0Var.e(edgeEffectG, -fIntBitsToFloat2, 1 - fIntBitsToFloat)) * Float.intBitsToFloat((int) (this.containerSize & 4294967295L)) : Float.intBitsToFloat(i11);
    }

    private final float m(long scroll) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (i() & 4294967295L));
        int i11 = (int) (scroll >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i11) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        EdgeEffect edgeEffectI = this.edgeEffectWrapper.i();
        s0 s0Var = s0.f50787a;
        return s0Var.c(edgeEffectI) == 0.0f ? s0Var.e(edgeEffectI, fIntBitsToFloat2, 1 - fIntBitsToFloat) * Float.intBitsToFloat((int) (this.containerSize >> 32)) : Float.intBitsToFloat(i11);
    }

    private final float n(long scroll) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (i() & 4294967295L));
        int i11 = (int) (scroll >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i11) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        EdgeEffect edgeEffectK = this.edgeEffectWrapper.k();
        s0 s0Var = s0.f50787a;
        return s0Var.c(edgeEffectK) == 0.0f ? (-s0Var.e(edgeEffectK, -fIntBitsToFloat2, fIntBitsToFloat)) * Float.intBitsToFloat((int) (this.containerSize >> 32)) : Float.intBitsToFloat(i11);
    }

    private final float o(long scroll) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (i() >> 32));
        int i11 = (int) (scroll & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i11) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        EdgeEffect edgeEffectM = this.edgeEffectWrapper.m();
        s0 s0Var = s0.f50787a;
        return s0Var.c(edgeEffectM) == 0.0f ? s0Var.e(edgeEffectM, fIntBitsToFloat2, fIntBitsToFloat) * Float.intBitsToFloat((int) (this.containerSize & 4294967295L)) : Float.intBitsToFloat(i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean p(long r11) {
        /*
            r10 = this;
            n2.u0 r0 = r10.edgeEffectWrapper
            boolean r0 = r0.s()
            r1 = 32
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L2d
            long r4 = r11 >> r1
            int r0 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r0)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L2d
            n2.s0 r4 = n2.s0.f50787a
            n2.u0 r5 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r5 = r5.i()
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r4.f(r5, r0)
            n2.u0 r0 = r10.edgeEffectWrapper
            boolean r0 = r0.s()
            goto L2e
        L2d:
            r0 = r3
        L2e:
            n2.u0 r4 = r10.edgeEffectWrapper
            boolean r4 = r4.v()
            r5 = 1
            if (r4 == 0) goto L5f
            long r6 = r11 >> r1
            int r1 = (int) r6
            float r4 = java.lang.Float.intBitsToFloat(r1)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 <= 0) goto L5f
            n2.s0 r4 = n2.s0.f50787a
            n2.u0 r6 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r6 = r6.k()
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r4.f(r6, r1)
            if (r0 != 0) goto L5e
            n2.u0 r0 = r10.edgeEffectWrapper
            boolean r0 = r0.v()
            if (r0 == 0) goto L5c
            goto L5e
        L5c:
            r0 = r3
            goto L5f
        L5e:
            r0 = r5
        L5f:
            n2.u0 r1 = r10.edgeEffectWrapper
            boolean r1 = r1.z()
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r1 == 0) goto L94
            long r8 = r11 & r6
            int r1 = (int) r8
            float r4 = java.lang.Float.intBitsToFloat(r1)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L94
            n2.s0 r4 = n2.s0.f50787a
            n2.u0 r8 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r8 = r8.m()
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r4.f(r8, r1)
            if (r0 != 0) goto L93
            n2.u0 r0 = r10.edgeEffectWrapper
            boolean r0 = r0.z()
            if (r0 == 0) goto L91
            goto L93
        L91:
            r0 = r3
            goto L94
        L93:
            r0 = r5
        L94:
            n2.u0 r1 = r10.edgeEffectWrapper
            boolean r1 = r1.p()
            if (r1 == 0) goto Lc2
            long r11 = r11 & r6
            int r11 = (int) r11
            float r12 = java.lang.Float.intBitsToFloat(r11)
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 <= 0) goto Lc2
            n2.s0 r12 = n2.s0.f50787a
            n2.u0 r1 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r1 = r1.g()
            float r11 = java.lang.Float.intBitsToFloat(r11)
            r12.f(r1, r11)
            if (r0 != 0) goto Lc1
            n2.u0 r11 = r10.edgeEffectWrapper
            boolean r11 = r11.p()
            if (r11 == 0) goto Lc0
            goto Lc1
        Lc0:
            return r3
        Lc1:
            return r5
        Lc2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.e.p(long):boolean");
    }

    @Override // n2.h2
    /* JADX INFO: renamed from: e, reason: from getter */
    public n5.j getNode() {
        return this.node;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8 A[PHI: r11
      0x00b8: PHI (r11v9 float) = (r11v8 float), (r11v12 float) binds: [B:43:0x00e9, B:32:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0132 A[PHI: r14
      0x0132: PHI (r14v9 float) = (r14v8 float), (r14v12 float) binds: [B:67:0x0162, B:56:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // n2.h2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long f(long r20, int r22, z30.l<? super u4.e, u4.e> r23) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.e.f(long, int, z30.l):long");
    }

    @Override // n2.h2
    public boolean g() {
        u0 u0Var = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = u0Var.topEffect;
        if (edgeEffect != null && s0.f50787a.c(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = u0Var.bottomEffect;
        if (edgeEffect2 != null && s0.f50787a.c(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = u0Var.leftEffect;
        if (edgeEffect3 != null && s0.f50787a.c(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = u0Var.rightEffect;
        return (edgeEffect4 == null || s0.f50787a.c(edgeEffect4) == 0.0f) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r14.invoke(r12, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0134, code lost:
    
        if (r15 == r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // n2.h2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(long r12, z30.p<? super l6.z, ? super kotlin.coroutines.Continuation<? super l6.z>, ? extends java.lang.Object> r14, kotlin.coroutines.Continuation<? super l30.j0> r15) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.e.h(long, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long i() {
        long jB = this.pointerPosition;
        if ((9223372034707292159L & jB) == 9205357640488583168L) {
            jB = u4.l.b(this.containerSize);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32)) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        return u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jB & 4294967295L)) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public final InterfaceC3848i2<l30.j0> j() {
        return this.redrawSignal;
    }

    public final void k() {
        if (this.invalidationEnabled) {
            this.redrawSignal.setValue(l30.j0.f45804a);
        }
    }

    public final void q(long size) {
        boolean zF = u4.k.f(this.containerSize, u4.k.INSTANCE.b());
        boolean zF2 = u4.k.f(size, this.containerSize);
        this.containerSize = size;
        if (!zF2) {
            u0 u0Var = this.edgeEffectWrapper;
            int iE = b40.a.e(Float.intBitsToFloat((int) (size >> 32)));
            u0Var.C(l6.s.c((((long) b40.a.e(Float.intBitsToFloat((int) (size & 4294967295L)))) & 4294967295L) | (((long) iE) << 32)));
        }
        if (zF || zF2) {
            return;
        }
        d();
    }

    private e(Context context, l6.e eVar, long j11, t2.h3 h3Var) {
        this.density = eVar;
        this.pointerPosition = u4.e.INSTANCE.b();
        u0 u0Var = new u0(context, v4.t1.j(j11));
        this.edgeEffectWrapper = u0Var;
        this.redrawSignal = C3837g5.i(l30.j0.f45804a, C3837g5.k());
        this.invalidationEnabled = true;
        this.containerSize = u4.k.INSTANCE.b();
        this.pointerId = h5.y.a(-1L);
        h5.v0 v0VarA = h5.t0.a(new b());
        this.pointerInputNode = v0VarA;
        this.node = Build.VERSION.SDK_INT >= 31 ? new n3(v0VarA, this, u0Var) : new c1(v0VarA, this, u0Var, h3Var);
    }
}
