package kotlin;

import com.adyen.threeds2.R;
import i2.k;
import i2.o;
import i2.o3;
import i2.p3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import l30.j0;

/* JADX INFO: renamed from: p2.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UpdatableAnimationState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u0000 !2\u00020\u0001:\u0001\u0010B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\f\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0086@\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lp2/j3;", "", "Li2/k;", "", "animationSpec", "<init>", "(Li2/k;)V", "Lkotlin/Function1;", "Ll30/j0;", "beforeFrame", "Lkotlin/Function0;", "afterFrame", "c", "(Lz30/l;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/p3;", "Li2/o;", "a", "Li2/p3;", "vectorizedSpec", "", "b", "J", "lastFrameTime", "Li2/o;", "lastVelocity", "", "d", "Z", "isRunning", "e", "F", "getValue", "()F", "f", "(F)V", "value", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2562j3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f59712f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f59713g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final o f59714h = new o(0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p3<o> vectorizedSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long lastFrameTime = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private o lastVelocity = f59714h;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isRunning;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float value;

    /* JADX INFO: renamed from: p2.j3$a */
    /* JADX INFO: compiled from: UpdatableAnimationState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lp2/j3$a;", "", "<init>", "()V", "", "", "a", "(F)Z", "VisibilityThreshold", "F", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(float f11) {
            return Math.abs(f11) < 0.01f;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: p2.j3$b */
    /* JADX INFO: compiled from: UpdatableAnimationState.kt */
    @f(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", l = {R.styleable.AppCompatTheme_spinnerStyle, 151}, m = "animateToZero", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f59722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59723d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f59725f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59723d = obj;
            this.f59725f |= Integer.MIN_VALUE;
            return C2562j3.this.c(null, null, this);
        }
    }

    public C2562j3(k<Float> kVar) {
        this.vectorizedSpec = kVar.a(o3.L(l.f45120a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(C2562j3 c2562j3, float f11, z30.l lVar, long j11) {
        if (c2562j3.lastFrameTime == Long.MIN_VALUE) {
            c2562j3.lastFrameTime = j11;
        }
        o oVar = new o(c2562j3.value);
        long jC = f11 == 0.0f ? c2562j3.vectorizedSpec.c(new o(c2562j3.value), f59714h, c2562j3.lastVelocity) : b40.a.g((j11 - c2562j3.lastFrameTime) / f11);
        p3<o> p3Var = c2562j3.vectorizedSpec;
        o oVar2 = f59714h;
        float value = ((o) p3Var.f(jC, oVar, oVar2, c2562j3.lastVelocity)).getValue();
        c2562j3.lastVelocity = (o) c2562j3.vectorizedSpec.g(jC, oVar, oVar2, c2562j3.lastVelocity);
        c2562j3.lastFrameTime = j11;
        float f12 = c2562j3.value - value;
        c2562j3.value = value;
        lVar.invoke(Float.valueOf(f12));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(C2562j3 c2562j3, z30.l lVar, long j11) {
        float f11 = c2562j3.value;
        c2562j3.value = 0.0f;
        lVar.invoke(Float.valueOf(f11));
        return j0.f45804a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
    
        if (kotlin.C3791a2.c(r14, r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077 A[Catch: all -> 0x0035, PHI: r12 r13 r14
      0x0077: PHI (r12v4 float) = (r12v2 float), (r12v5 float) binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r13v6 z30.l<? super java.lang.Float, l30.j0>) = (r13v2 z30.l<? super java.lang.Float, l30.j0>), (r13v7 z30.l<? super java.lang.Float, l30.j0>) binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r14v16 z30.a<l30.j0>) = (r14v8 z30.a<l30.j0>), (r14v17 z30.a<l30.j0>) binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[Catch: all -> 0x0035, PHI: r13 r14
      0x009c: PHI (r13v3 z30.l<? super java.lang.Float, l30.j0>) = (r13v6 z30.l<? super java.lang.Float, l30.j0>), (r13v7 z30.l<? super java.lang.Float, l30.j0>) binds: [B:31:0x007f, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
      0x009c: PHI (r14v11 z30.a<l30.j0>) = (r14v16 z30.a<l30.j0>), (r14v17 z30.a<l30.j0>) binds: [B:31:0x007f, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0092 -> B:35:0x0095). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(z30.l<? super java.lang.Float, l30.j0> r12, z30.a<l30.j0> r13, kotlin.coroutines.Continuation<? super l30.j0> r14) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2562j3.c(z30.l, z30.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f(float f11) {
        this.value = f11;
    }
}
