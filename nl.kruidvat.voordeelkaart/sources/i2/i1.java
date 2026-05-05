package i2;

import com.adyen.threeds2.R;
import kotlin.C3791a2;
import kotlin.C3835g3;
import kotlin.C3886n5;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 j*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002*/B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\u00062\b\b\u0001\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0017\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ,\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00028\u00002\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001eH\u0086@¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0010¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0010¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\u0006H\u0000¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\u0006H\u0000¢\u0006\u0004\b(\u0010\bR+\u0010\u0017\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010\u0005R+\u00101\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010+\u001a\u0004\b/\u0010,\"\u0004\b0\u0010\u0005R\"\u00105\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00102\u001a\u0004\b3\u0010,\"\u0004\b4\u0010\u0005R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010=\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010?R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b8\u0010C\"\u0004\bD\u0010ER*\u0010M\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010F8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010S\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00108R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\r0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R \u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR \u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010c¨\u0006k"}, d2 = {"Li2/i1;", m20.a.f49005b, "Li2/s2;", "initialState", "<init>", "(Ljava/lang/Object;)V", "Ll30/j0;", "E", "()V", "Q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", m20.a.f49006c, "z", "Li2/i1$b;", "animation", "", "deltaPlayTimeNanos", "O", "(Li2/i1$b;J)V", "a0", "Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "T", "targetState", "Y", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fraction", "R", "(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/h0;", "animationSpec", "B", "(Ljava/lang/Object;Li2/h0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/g2;", "transition", "f", "(Li2/g2;)V", "g", "M", "N", "<set-?>", "b", "Lz3/i2;", "()Ljava/lang/Object;", "X", "c", "a", "d", "currentState", "Ljava/lang/Object;", "G", "U", "composedTargetState", "e", "Li2/g2;", "J", "K", "()J", "setTotalDurationNanos$animation_core", "(J)V", "totalDurationNanos", "Lkotlin/Function0;", "Lz30/a;", "recalculateTotalDurationNanos", "h", "Lz3/f2;", "()F", "W", "(F)V", "Lf70/n;", "i", "Lf70/n;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lf70/n;", "V", "(Lf70/n;)V", "compositionContinuation", "Lo70/a;", "j", "Lo70/a;", "I", "()Lo70/a;", "compositionContinuationMutex", "Li2/c1;", "k", "Li2/c1;", "mutatorMutex", "l", "lastFrameTimeNanos", "Lf2/q0;", "m", "Lf2/q0;", "initialValueAnimations", "n", "Li2/i1$b;", "currentAnimation", "Lkotlin/Function1;", "o", "Lz30/l;", "firstFrameLambda", "p", "F", "durationScale", "q", "animateOneFrameLambda", "r", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i1<S> extends s2<S> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final a f36165r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f36166s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final o f36167t = new o(0.0f);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final o f36168u = new o(1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 targetState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private S composedTargetState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private g2<S> transition;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long totalDurationNanos;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> recalculateTotalDurationNanos;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 fraction;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private f70.n<? super S> compositionContinuation;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final o70.a compositionContinuationMutex;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final c1 mutatorMutex;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long lastFrameTimeNanos;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final f2.q0<b> initialValueAnimations;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private b currentAnimation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Long, l30.j0> firstFrameLambda;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float durationScale;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Long, l30.j0> animateOneFrameLambda;

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Li2/i1$a;", "", "<init>", "()V", "Li2/o;", "ZeroVelocity", "Li2/o;", "b", "()Li2/o;", "Target1", "a", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final o a() {
            return i1.f36168u;
        }

        public final o b() {
            return i1.f36167t;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010.\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b \u0010)\"\u0004\b-\u0010+R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b/\u0010\rR\"\u00102\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b1\u0010\r¨\u00063"}, d2 = {"Li2/i1$b;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "a", "J", "e", "()J", "n", "(J)V", "progressNanos", "Li2/p3;", "Li2/o;", "b", "Li2/p3;", "()Li2/p3;", "i", "(Li2/p3;)V", "animationSpec", "", "c", "Z", "h", "()Z", "k", "(Z)V", "isComplete", "", "d", "F", "g", "()F", "o", "(F)V", "value", "Li2/o;", "f", "()Li2/o;", "setStart", "(Li2/o;)V", "start", "m", "initialVelocity", "l", "durationNanos", "j", "animationSpecDuration", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long progressNanos;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private p3<o> animationSpec;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isComplete;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private float value;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private o start = new o(0.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private o initialVelocity;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private long durationNanos;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private long animationSpecDuration;

        public final p3<o> a() {
            return this.animationSpec;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getAnimationSpecDuration() {
            return this.animationSpecDuration;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getDurationNanos() {
            return this.durationNanos;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final o getInitialVelocity() {
            return this.initialVelocity;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getProgressNanos() {
            return this.progressNanos;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final o getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsComplete() {
            return this.isComplete;
        }

        public final void i(p3<o> p3Var) {
            this.animationSpec = p3Var;
        }

        public final void j(long j11) {
            this.animationSpecDuration = j11;
        }

        public final void k(boolean z11) {
            this.isComplete = z11;
        }

        public final void l(long j11) {
            this.durationNanos = j11;
        }

        public final void m(o oVar) {
            this.initialVelocity = oVar;
        }

        public final void n(long j11) {
            this.progressNanos = j11;
        }

        public final void o(float f11) {
            this.value = f11;
        }

        public String toString() {
            return "progress nanos: " + this.progressNanos + ", animationSpec: " + this.animationSpec + ", isComplete: " + this.isComplete + ", value: " + this.value + ", start: " + this.start + ", initialVelocity: " + this.initialVelocity + ", durationNanos: " + this.durationNanos + ", animationSpecDuration: " + this.animationSpecDuration;
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", f = "Transition.kt", l = {600}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<S> f36194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i1<S> f36195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ S f36196d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h0<Float> f36197e;

        /* JADX INFO: compiled from: Transition.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", f = "Transition.kt", l = {2174, 613, 615, 669, 671}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f36198a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f36199b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f36200c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ i1<S> f36201d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ S f36202e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ g2<S> f36203f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ h0<Float> f36204g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i1<S> i1Var, S s11, g2<S> g2Var, h0<Float> h0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f36201d = i1Var;
                this.f36202e = s11;
                this.f36203f = g2Var;
                this.f36204g = h0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f36201d, this.f36202e, this.f36203f, this.f36204g, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:74:0x01e8, code lost:
            
                if (r2.Z(r18) != r0) goto L76;
             */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 504
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: i2.i1.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g2<S> g2Var, i1<S> i1Var, S s11, h0<Float> h0Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f36194b = g2Var;
            this.f36195c = i1Var;
            this.f36196d = s11;
            this.f36197e = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new c(this.f36194b, this.f36195c, this.f36196d, this.f36197e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f36193a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(this.f36195c, this.f36196d, this.f36194b, this.f36197e, null);
                this.f36193a = 1;
                if (f70.p0.f(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            this.f36194b.H();
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((c) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", l = {354, 357}, m = "runAnimations", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f36205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i1<S> f36206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36207c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i1<S> i1Var, Continuation<? super d> continuation) {
            super(continuation);
            this.f36206b = i1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36205a = obj;
            this.f36207c |= Integer.MIN_VALUE;
            return this.f36206b.Q(this);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3", f = "Transition.kt", l = {489}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ S f36209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ S f36210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i1<S> f36211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g2<S> f36212e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f36213f;

        /* JADX INFO: compiled from: Transition.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1", f = "Transition.kt", l = {511}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f36214a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f36215b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ S f36216c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ S f36217d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ i1<S> f36218e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ g2<S> f36219f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ float f36220g;

            /* JADX INFO: renamed from: i2.i1$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Transition.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1", f = "Transition.kt", l = {507}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0506a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f36221a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ i1<S> f36222b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0506a(i1<S> i1Var, Continuation<? super C0506a> continuation) {
                    super(2, continuation);
                    this.f36222b = i1Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C0506a(this.f36222b, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C0506a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f36221a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        i1<S> i1Var = this.f36222b;
                        this.f36221a = 1;
                        if (i1Var.Q(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    return l30.j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(S s11, S s12, i1<S> i1Var, g2<S> g2Var, float f11, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f36216c = s11;
                this.f36217d = s12;
                this.f36218e = i1Var;
                this.f36219f = g2Var;
                this.f36220g = f11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f36216c, this.f36217d, this.f36218e, this.f36219f, this.f36220g, continuation);
                aVar.f36215b = obj;
                return aVar;
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f36214a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    f70.o0 o0Var = (f70.o0) this.f36215b;
                    if (kotlin.jvm.internal.s.e(this.f36216c, this.f36217d)) {
                        ((i1) this.f36218e).currentAnimation = null;
                        if (kotlin.jvm.internal.s.e(this.f36218e.a(), this.f36216c)) {
                            return l30.j0.f45804a;
                        }
                    } else {
                        this.f36218e.L();
                    }
                    if (!kotlin.jvm.internal.s.e(this.f36216c, this.f36217d)) {
                        this.f36219f.Z(this.f36216c);
                        this.f36219f.Q(0L);
                        this.f36218e.X(this.f36216c);
                        this.f36219f.M(this.f36220g);
                    }
                    this.f36218e.W(this.f36220g);
                    if (((i1) this.f36218e).initialValueAnimations.h()) {
                        f70.k.d(o0Var, null, null, new C0506a(this.f36218e, null), 3, null);
                    } else {
                        ((i1) this.f36218e).lastFrameTimeNanos = Long.MIN_VALUE;
                    }
                    i1<S> i1Var = this.f36218e;
                    this.f36214a = 1;
                    if (i1Var.a0(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                this.f36218e.T();
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(S s11, S s12, i1<S> i1Var, g2<S> g2Var, float f11, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f36209b = s11;
            this.f36210c = s12;
            this.f36211d = i1Var;
            this.f36212e = g2Var;
            this.f36213f = f11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new e(this.f36209b, this.f36210c, this.f36211d, this.f36212e, this.f36213f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f36208a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(this.f36209b, this.f36210c, this.f36211d, this.f36212e, this.f36213f, null);
                this.f36208a = 1;
                if (f70.p0.f(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((e) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState$snapTo$2", f = "Transition.kt", l = {458}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i1<S> f36224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ S f36225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g2<S> f36226d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(i1<S> i1Var, S s11, g2<S> g2Var, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f36224b = i1Var;
            this.f36225c = s11;
            this.f36226d = g2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new f(this.f36224b, this.f36225c, this.f36226d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f36223a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f36224b.E();
                ((i1) this.f36224b).lastFrameTimeNanos = Long.MIN_VALUE;
                this.f36224b.W(0.0f);
                S s11 = this.f36225c;
                float f11 = kotlin.jvm.internal.s.e(s11, this.f36224b.a()) ? -4.0f : kotlin.jvm.internal.s.e(s11, this.f36224b.b()) ? -5.0f : -3.0f;
                this.f36226d.Z(this.f36225c);
                this.f36226d.Q(0L);
                this.f36224b.X(this.f36225c);
                this.f36224b.W(0.0f);
                this.f36224b.d(this.f36225c);
                this.f36226d.M(f11);
                if (f11 == -3.0f) {
                    i1<S> i1Var = this.f36224b;
                    this.f36223a = 1;
                    if (i1Var.a0(this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            this.f36226d.H();
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((f) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", l = {544, 2169}, m = "waitForComposition", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i1<S> f36229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36230d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(i1<S> i1Var, Continuation<? super g> continuation) {
            super(continuation);
            this.f36229c = i1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36228b = obj;
            this.f36230d |= Integer.MIN_VALUE;
            return this.f36229c.Z(this);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", l = {520, 2169}, m = "waitForCompositionAfterTargetStateChange", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i1<S> f36233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36234d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(i1<S> i1Var, Continuation<? super h> continuation) {
            super(continuation);
            this.f36233c = i1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36232b = obj;
            this.f36234d |= Integer.MIN_VALUE;
            return this.f36233c.a0(this);
        }
    }

    public i1(S s11) {
        super(null);
        this.targetState = C3886n5.e(s11, null, 2, null);
        this.currentState = C3886n5.e(s11, null, 2, null);
        this.composedTargetState = s11;
        this.recalculateTotalDurationNanos = new z30.a() { // from class: i2.f1
            @Override // z30.a
            public final Object invoke() {
                return i1.P(this.f36109a);
            }
        };
        this.fraction = C3835g3.a(0.0f);
        this.compositionContinuationMutex = o70.g.b(false, 1, null);
        this.mutatorMutex = new c1();
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        this.initialValueAnimations = new f2.q0<>(0, 1, null);
        this.firstFrameLambda = new z30.l() { // from class: i2.g1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i1.F(this.f36115a, ((Long) obj).longValue());
            }
        };
        this.animateOneFrameLambda = new z30.l() { // from class: i2.h1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i1.A(this.f36160a, ((Long) obj).longValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(i1 i1Var, long j11) {
        long j12 = j11 - i1Var.lastFrameTimeNanos;
        i1Var.lastFrameTimeNanos = j11;
        long jF = b40.a.f(j12 / ((double) i1Var.durationScale));
        if (i1Var.initialValueAnimations.h()) {
            f2.q0<b> q0Var = i1Var.initialValueAnimations;
            Object[] objArr = q0Var.content;
            int i11 = q0Var._size;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                b bVar = (b) objArr[i13];
                i1Var.O(bVar, jF);
                bVar.k(true);
            }
            g2<S> g2Var = i1Var.transition;
            if (g2Var != null) {
                g2Var.Y();
            }
            f2.q0<b> q0Var2 = i1Var.initialValueAnimations;
            int i14 = q0Var2._size;
            Object[] objArr2 = q0Var2.content;
            f40.g gVarW = f40.k.w(0, i14);
            int first = gVarW.getFirst();
            int last = gVarW.getLast();
            if (first <= last) {
                while (true) {
                    objArr2[first - i12] = objArr2[first];
                    if (((b) objArr2[first]).getIsComplete()) {
                        i12++;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
            kotlin.collections.n.y(objArr2, null, i14 - i12, i14);
            q0Var2._size -= i12;
        }
        b bVar2 = i1Var.currentAnimation;
        if (bVar2 != null) {
            bVar2.l(i1Var.totalDurationNanos);
            i1Var.O(bVar2, jF);
            i1Var.W(bVar2.getValue());
            if (bVar2.getValue() == 1.0f) {
                i1Var.currentAnimation = null;
            }
            i1Var.T();
        }
        return l30.j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object C(i1 i1Var, Object obj, h0 h0Var, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = i1Var.b();
        }
        if ((i11 & 2) != 0) {
            h0Var = null;
        }
        return i1Var.B(obj, h0Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object D(Continuation<? super l30.j0> continuation) {
        if (this.lastFrameTimeNanos == Long.MIN_VALUE) {
            Object objC = C3791a2.c(this.firstFrameLambda, continuation);
            return objC == q30.b.f() ? objC : l30.j0.f45804a;
        }
        Object objZ = z(continuation);
        return objZ == q30.b.f() ? objZ : l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        g2<S> g2Var = this.transition;
        if (g2Var != null) {
            g2Var.n();
        }
        this.initialValueAnimations.u();
        if (this.currentAnimation != null) {
            this.currentAnimation = null;
            W(1.0f);
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(i1 i1Var, long j11) {
        i1Var.lastFrameTimeNanos = j11;
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        g2<S> g2Var = this.transition;
        if (g2Var == null) {
            return;
        }
        b bVar = this.currentAnimation;
        if (bVar == null) {
            if (this.totalDurationNanos <= 0 || J() == 1.0f || kotlin.jvm.internal.s.e(a(), b())) {
                bVar = null;
            } else {
                bVar = new b();
                bVar.o(J());
                long j11 = this.totalDurationNanos;
                bVar.l(j11);
                bVar.j(b40.a.f(j11 * (1.0d - ((double) J()))));
                bVar.getStart().e(0, J());
            }
        }
        if (bVar != null) {
            bVar.l(this.totalDurationNanos);
            this.initialValueAnimations.n(bVar);
            g2Var.P(bVar);
        }
        this.currentAnimation = null;
    }

    private final void O(b animation, long deltaPlayTimeNanos) {
        long progressNanos = animation.getProgressNanos() + deltaPlayTimeNanos;
        animation.n(progressNanos);
        long animationSpecDuration = animation.getAnimationSpecDuration();
        if (progressNanos >= animationSpecDuration) {
            animation.o(1.0f);
            return;
        }
        p3<o> p3VarA = animation.a();
        if (p3VarA == null) {
            float f11 = progressNanos / animationSpecDuration;
            animation.o((animation.getStart().a(0) * (1 - f11)) + (f11 * 1.0f));
        } else {
            o start = animation.getStart();
            o oVar = f36168u;
            o initialVelocity = animation.getInitialVelocity();
            if (initialVelocity == null) {
                initialVelocity = f36167t;
            }
            animation.o(f40.k.m(((o) p3VarA.f(progressNanos, start, oVar, initialVelocity)).a(0), 0.0f, 1.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(i1 i1Var) {
        g2<S> g2Var = i1Var.transition;
        i1Var.totalDurationNanos = g2Var != null ? g2Var.y() : 0L;
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof i2.i1.d
            if (r0 == 0) goto L13
            r0 = r10
            i2.i1$d r0 = (i2.i1.d) r0
            int r1 = r0.f36207c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36207c = r1
            goto L18
        L13:
            i2.i1$d r0 = new i2.i1$d
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f36205a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f36207c
            r3 = 2
            r4 = 1
            r5 = -9223372036854775808
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            goto L33
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L33:
            l30.v.b(r10)
            goto L6f
        L37:
            l30.v.b(r10)
            f2.q0<i2.i1$b> r10 = r9.initialValueAnimations
            boolean r10 = r10.g()
            if (r10 == 0) goto L49
            i2.i1$b r10 = r9.currentAnimation
            if (r10 != 0) goto L49
            l30.j0 r10 = l30.j0.f45804a
            return r10
        L49:
            p30.h r10 = r0.getContext()
            float r10 = i2.a2.E(r10)
            r2 = 0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 != 0) goto L5e
            r9.E()
            r9.lastFrameTimeNanos = r5
            l30.j0 r10 = l30.j0.f45804a
            return r10
        L5e:
            long r7 = r9.lastFrameTimeNanos
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 != 0) goto L6f
            z30.l<java.lang.Long, l30.j0> r10 = r9.firstFrameLambda
            r0.f36207c = r4
            java.lang.Object r10 = kotlin.C3791a2.c(r10, r0)
            if (r10 != r1) goto L6f
            goto L89
        L6f:
            f2.q0<i2.i1$b> r10 = r9.initialValueAnimations
            boolean r10 = r10.h()
            if (r10 != 0) goto L81
            i2.i1$b r10 = r9.currentAnimation
            if (r10 == 0) goto L7c
            goto L81
        L7c:
            r9.lastFrameTimeNanos = r5
            l30.j0 r10 = l30.j0.f45804a
            return r10
        L81:
            r0.f36207c = r3
            java.lang.Object r10 = r9.z(r0)
            if (r10 != r1) goto L6f
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.i1.Q(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object S(i1 i1Var, float f11, Object obj, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = i1Var.b();
        }
        return i1Var.R(f11, obj, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        g2<S> g2Var = this.transition;
        if (g2Var == null) {
            return;
        }
        g2Var.O(b40.a.f(((double) J()) * g2Var.y()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(float f11) {
        this.fraction.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Z(kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof i2.i1.g
            if (r0 == 0) goto L13
            r0 = r7
            i2.i1$g r0 = (i2.i1.g) r0
            int r1 = r0.f36230d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36230d = r1
            goto L18
        L13:
            i2.i1$g r0 = new i2.i1$g
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f36228b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f36230d
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.f36227a
            l30.v.b(r7)
            goto L7e
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            java.lang.Object r2 = r0.f36227a
            l30.v.b(r7)
            r7 = r2
            goto L52
        L3e:
            l30.v.b(r7)
            java.lang.Object r7 = r6.b()
            o70.a r2 = r6.compositionContinuationMutex
            r0.f36227a = r7
            r0.f36230d = r5
            java.lang.Object r2 = o70.a.C0881a.a(r2, r4, r0, r5, r4)
            if (r2 != r1) goto L52
            goto L7b
        L52:
            r0.f36227a = r7
            r0.f36230d = r3
            f70.p r2 = new f70.p
            kotlin.coroutines.Continuation r3 = q30.b.c(r0)
            r2.<init>(r3, r5)
            r2.B()
            r6.V(r2)
            o70.a r3 = r6.getCompositionContinuationMutex()
            o70.a.C0881a.c(r3, r4, r5, r4)
            java.lang.Object r2 = r2.u()
            java.lang.Object r3 = q30.b.f()
            if (r2 != r3) goto L79
            kotlin.coroutines.jvm.internal.h.c(r0)
        L79:
            if (r2 != r1) goto L7c
        L7b:
            return r1
        L7c:
            r0 = r7
            r7 = r2
        L7e:
            boolean r7 = kotlin.jvm.internal.s.e(r7, r0)
            if (r7 == 0) goto L87
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L87:
            r0 = -9223372036854775808
            r6.lastFrameTimeNanos = r0
            java.util.concurrent.CancellationException r7 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "targetState while waiting for composition"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.i1.Z(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a0(kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof i2.i1.h
            if (r0 == 0) goto L13
            r0 = r7
            i2.i1$h r0 = (i2.i1.h) r0
            int r1 = r0.f36234d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36234d = r1
            goto L18
        L13:
            i2.i1$h r0 = new i2.i1$h
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f36232b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f36234d
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.f36231a
            l30.v.b(r7)
            goto L8c
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            java.lang.Object r2 = r0.f36231a
            l30.v.b(r7)
            r7 = r2
            goto L52
        L3e:
            l30.v.b(r7)
            java.lang.Object r7 = r6.b()
            o70.a r2 = r6.compositionContinuationMutex
            r0.f36231a = r7
            r0.f36234d = r5
            java.lang.Object r2 = o70.a.C0881a.a(r2, r4, r0, r5, r4)
            if (r2 != r1) goto L52
            goto L89
        L52:
            S r2 = r6.composedTargetState
            boolean r2 = kotlin.jvm.internal.s.e(r7, r2)
            if (r2 == 0) goto L60
            o70.a r7 = r6.compositionContinuationMutex
            o70.a.C0881a.c(r7, r4, r5, r4)
            goto L92
        L60:
            r0.f36231a = r7
            r0.f36234d = r3
            f70.p r2 = new f70.p
            kotlin.coroutines.Continuation r3 = q30.b.c(r0)
            r2.<init>(r3, r5)
            r2.B()
            r6.V(r2)
            o70.a r3 = r6.getCompositionContinuationMutex()
            o70.a.C0881a.c(r3, r4, r5, r4)
            java.lang.Object r2 = r2.u()
            java.lang.Object r3 = q30.b.f()
            if (r2 != r3) goto L87
            kotlin.coroutines.jvm.internal.h.c(r0)
        L87:
            if (r2 != r1) goto L8a
        L89:
            return r1
        L8a:
            r0 = r7
            r7 = r2
        L8c:
            boolean r1 = kotlin.jvm.internal.s.e(r7, r0)
            if (r1 == 0) goto L95
        L92:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L95:
            r1 = -9223372036854775808
            r6.lastFrameTimeNanos = r1
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "snapTo() was canceled because state was changed to "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r7 = " instead of "
            r2.append(r7)
            r2.append(r0)
            java.lang.String r7 = r2.toString()
            r1.<init>(r7)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.i1.a0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Object z(Continuation<? super l30.j0> continuation) {
        float fE = a2.E(continuation.getContext());
        if (fE <= 0.0f) {
            E();
            return l30.j0.f45804a;
        }
        this.durationScale = fE;
        Object objC = C3791a2.c(this.animateOneFrameLambda, continuation);
        return objC == q30.b.f() ? objC : l30.j0.f45804a;
    }

    public final Object B(S s11, h0<Float> h0Var, Continuation<? super l30.j0> continuation) {
        g2<S> g2Var = this.transition;
        if (g2Var == null) {
            return l30.j0.f45804a;
        }
        Object objE = c1.e(this.mutatorMutex, null, new c(g2Var, this, s11, h0Var, null), continuation, 1, null);
        return objE == q30.b.f() ? objE : l30.j0.f45804a;
    }

    public final S G() {
        return this.composedTargetState;
    }

    public final f70.n<S> H() {
        return this.compositionContinuation;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final o70.a getCompositionContinuationMutex() {
        return this.compositionContinuationMutex;
    }

    public final float J() {
        return this.fraction.a();
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final long getTotalDurationNanos() {
        return this.totalDurationNanos;
    }

    public final void M() {
        r2.v().k(this, r2.f36360a, this.recalculateTotalDurationNanos);
    }

    public final void N() {
        long j11 = this.totalDurationNanos;
        M();
        long j12 = this.totalDurationNanos;
        if (j11 != j12) {
            b bVar = this.currentAnimation;
            if (bVar == null) {
                if (j12 != 0) {
                    T();
                    return;
                }
                return;
            }
            long progressNanos = bVar.getProgressNanos();
            long j13 = this.totalDurationNanos;
            if (progressNanos > j13) {
                E();
                return;
            }
            bVar.l(j13);
            if (bVar.a() == null) {
                bVar.j(b40.a.f((1.0d - ((double) bVar.getStart().a(0))) * this.totalDurationNanos));
            }
        }
    }

    public final Object R(float f11, S s11, Continuation<? super l30.j0> continuation) {
        boolean z11 = false;
        if (0.0f <= f11 && f11 <= 1.0f) {
            z11 = true;
        }
        if (!z11) {
            d1.a("Expecting fraction between 0 and 1. Got " + f11);
        }
        g2<S> g2Var = this.transition;
        if (g2Var == null) {
            return l30.j0.f45804a;
        }
        Object objE = c1.e(this.mutatorMutex, null, new e(s11, b(), this, g2Var, f11, null), continuation, 1, null);
        return objE == q30.b.f() ? objE : l30.j0.f45804a;
    }

    public final void U(S s11) {
        this.composedTargetState = s11;
    }

    public final void V(f70.n<? super S> nVar) {
        this.compositionContinuation = nVar;
    }

    public void X(S s11) {
        this.targetState.setValue(s11);
    }

    public final Object Y(S s11, Continuation<? super l30.j0> continuation) {
        g2<S> g2Var = this.transition;
        if (g2Var == null) {
            return l30.j0.f45804a;
        }
        if (kotlin.jvm.internal.s.e(a(), s11) && kotlin.jvm.internal.s.e(b(), s11)) {
            return l30.j0.f45804a;
        }
        Object objE = c1.e(this.mutatorMutex, null, new f(this, s11, g2Var, null), continuation, 1, null);
        return objE == q30.b.f() ? objE : l30.j0.f45804a;
    }

    @Override // i2.s2
    public S a() {
        return (S) this.currentState.getValue();
    }

    @Override // i2.s2
    public S b() {
        return (S) this.targetState.getValue();
    }

    @Override // i2.s2
    public void d(S s11) {
        this.currentState.setValue(s11);
    }

    @Override // i2.s2
    public void f(g2<S> transition) {
        g2<S> g2Var = this.transition;
        if (!(g2Var == null || kotlin.jvm.internal.s.e(transition, g2Var))) {
            d1.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.transition + ", new instance: " + transition);
        }
        this.transition = transition;
    }

    @Override // i2.s2
    public void g() {
        this.transition = null;
        r2.v().g(this);
    }
}
