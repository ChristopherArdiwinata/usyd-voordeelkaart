package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f70.b2;
import f70.d2;
import f70.k;
import f70.o0;
import f70.p0;
import h5.PointerInputChange;
import h5.n;
import h5.q;
import i2.AnimationState;
import i2.a2;
import i2.g0;
import i2.j;
import i2.o;
import java.util.List;
import kotlin.C2594r1;
import kotlin.C3791a2;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.n0;
import l30.j0;
import l30.v;
import l6.z;
import m20.a;
import n2.q0;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p2.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MouseWheelScrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001IBC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\t*\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ8\u0010!\u001a\u00020\t*\u00020\u00022\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0082@¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010(\u001a\u0004\u0018\u00010'*\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b(\u0010)J\u001a\u0010*\u001a\u00020'*\b\u0012\u0004\u0012\u00020'0&H\u0082@¢\u0006\u0004\b*\u0010+J+\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.\"\u0004\b\u0000\u0010!2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000,H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u00020#*\u00020\u00022\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\t2\u0006\u00102\u001a\u00020'H\u0002¢\u0006\u0004\b5\u00106J,\u0010:\u001a\u00020\t*\u00020\u00022\u0006\u00102\u001a\u00020'2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0082@¢\u0006\u0004\b:\u0010;JL\u0010D\u001a\u00020\t*\u00020\u001f2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020=0<2\u0006\u0010?\u001a\u0002072\u0006\u0010A\u001a\u00020@2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020#0BH\u0082@¢\u0006\u0004\bD\u0010EJ\u001b\u0010G\u001a\u000207*\u00020\u001f2\u0006\u0010F\u001a\u000207H\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR0\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lp2/r1;", "", "Lp2/z2;", "scrollingLogic", "Lp2/b2;", "mouseWheelScrollConfig", "Lkotlin/Function2;", "Ll6/z;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "onScrollStopped", "Ll6/e;", "density", "<init>", "(Lp2/z2;Lp2/b2;Lz30/p;Ll6/e;)V", a.f49006c, "(Ll6/e;)V", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "Ll6/s;", "bounds", "x", "(Lh5/n;Lh5/p;J)V", "Lf70/o0;", "coroutineScope", "y", "(Lf70/o0;)V", "s", "(Lh5/n;)V", "Lp2/v1;", "block", "E", "(Lp2/z2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "w", "(Lh5/n;J)Z", "Lh70/g;", "Lp2/r1$a;", "z", "(Lh70/g;)Lp2/r1$a;", "q", "(Lh70/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "builderAction", "Lw60/h;", "C", "(Lz30/a;)Lw60/h;", "Lu4/e;", "scrollDelta", "r", "(Lp2/z2;J)Z", "B", "(Lp2/r1$a;)V", "", "threshold", "speed", "u", "(Lp2/z2;Lp2/r1$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/m;", "Li2/o;", "animationState", "targetValue", "", "durationMillis", "Lkotlin/Function1;", "shouldCancelAnimation", "o", "(Lp2/v1;Li2/m;FILz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "t", "(Lp2/v1;F)F", "a", "Lp2/z2;", "b", "Lp2/b2;", "c", "Lz30/p;", "d", "Ll6/e;", "e", "Lh70/g;", "channel", "f", "Z", "isScrolling", "Lf70/b2;", "g", "Lf70/b2;", "receivingMouseWheelEventsJob", "Lp2/u1;", "h", "Lp2/u1;", "velocityTracker", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2594r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2627z2 scrollingLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2521b2 mouseWheelScrollConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p<z, Continuation<? super j0>, Object> onScrollStopped;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l6.e density;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isScrolling;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b2 receivingMouseWheelEventsJob;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h70.g<MouseWheelScrollDelta> channel = h70.j.b(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final C2606u1 velocityTracker = new C2606u1();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p2.r1$a, reason: from toString */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lp2/r1$a;", "", "Lu4/e;", "value", "", "timeMillis", "", "shouldApplyImmediately", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "f", "(Lp2/r1$a;)Lp2/r1$a;", "a", "(JJZ)Lp2/r1$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "J", "e", "()J", "b", "d", "c", "Z", "()Z", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* data */ class MouseWheelScrollDelta {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final long value;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final long timeMillis;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean shouldApplyImmediately;

        public /* synthetic */ MouseWheelScrollDelta(long j11, long j12, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(j11, j12, z11);
        }

        public static /* synthetic */ MouseWheelScrollDelta b(MouseWheelScrollDelta mouseWheelScrollDelta, long j11, long j12, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = mouseWheelScrollDelta.value;
            }
            long j13 = j11;
            if ((i11 & 2) != 0) {
                j12 = mouseWheelScrollDelta.timeMillis;
            }
            long j14 = j12;
            if ((i11 & 4) != 0) {
                z11 = mouseWheelScrollDelta.shouldApplyImmediately;
            }
            return mouseWheelScrollDelta.a(j13, j14, z11);
        }

        public final MouseWheelScrollDelta a(long value, long timeMillis, boolean shouldApplyImmediately) {
            return new MouseWheelScrollDelta(value, timeMillis, shouldApplyImmediately, null);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getShouldApplyImmediately() {
            return this.shouldApplyImmediately;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getTimeMillis() {
            return this.timeMillis;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MouseWheelScrollDelta)) {
                return false;
            }
            MouseWheelScrollDelta mouseWheelScrollDelta = (MouseWheelScrollDelta) other;
            return u4.e.j(this.value, mouseWheelScrollDelta.value) && this.timeMillis == mouseWheelScrollDelta.timeMillis && this.shouldApplyImmediately == mouseWheelScrollDelta.shouldApplyImmediately;
        }

        public final MouseWheelScrollDelta f(MouseWheelScrollDelta other) {
            return new MouseWheelScrollDelta(u4.e.q(this.value, other.value), Math.max(this.timeMillis, other.timeMillis), this.shouldApplyImmediately, null);
        }

        public int hashCode() {
            return (((u4.e.o(this.value) * 31) + Long.hashCode(this.timeMillis)) * 31) + Boolean.hashCode(this.shouldApplyImmediately);
        }

        public String toString() {
            return "MouseWheelScrollDelta(value=" + ((Object) u4.e.s(this.value)) + ", timeMillis=" + this.timeMillis + ", shouldApplyImmediately=" + this.shouldApplyImmediately + ')';
        }

        private MouseWheelScrollDelta(long j11, long j12, boolean z11) {
            this.value = j11;
            this.timeMillis = j12;
            this.shouldApplyImmediately = z11;
        }
    }

    /* JADX INFO: renamed from: p2.r1$b */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2", f = "MouseWheelScrollable.kt", l = {198}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lp2/r1$a;", "<anonymous>", "(Lf70/o0;)Lp2/r1$a;"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super MouseWheelScrollDelta>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h70.g<MouseWheelScrollDelta> f59922c;

        /* JADX INFO: renamed from: p2.r1$b$a */
        /* JADX INFO: compiled from: MouseWheelScrollable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2$job$1", f = "MouseWheelScrollable.kt", l = {194}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59923a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f59924b;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final j0 l(long j11) {
                return j0.f45804a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f59924b = obj;
                return aVar;
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                o0 o0Var;
                Object objF = q30.b.f();
                int i11 = this.f59923a;
                if (i11 == 0) {
                    v.b(obj);
                    o0Var = (o0) this.f59924b;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o0Var = (o0) this.f59924b;
                    v.b(obj);
                }
                while (d2.n(o0Var.getCoroutineContext())) {
                    l lVar = new l() { // from class: p2.s1
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return C2594r1.b.a.l(((Long) obj2).longValue());
                        }
                    };
                    this.f59924b = o0Var;
                    this.f59923a = 1;
                    if (C3791a2.c(lVar, this) == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(h70.g<MouseWheelScrollDelta> gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f59922c = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f59922c, continuation);
            bVar.f59921b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super MouseWheelScrollDelta> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [f70.b2] */
        /* JADX WARN: Type inference failed for: r1v3, types: [f70.b2] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            ?? r12 = this.f59920a;
            try {
                if (r12 == 0) {
                    v.b(obj);
                    b2 b2VarD = k.d((o0) this.f59921b, null, null, new a(null), 3, null);
                    h70.g<MouseWheelScrollDelta> gVar = this.f59922c;
                    this.f59921b = b2VarD;
                    this.f59920a = 1;
                    obj = gVar.h(this);
                    r12 = b2VarD;
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (r12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    b2 b2Var = (b2) this.f59921b;
                    v.b(obj);
                    r12 = b2Var;
                }
                MouseWheelScrollDelta mouseWheelScrollDelta = (MouseWheelScrollDelta) obj;
                b2.a.a(r12, null, 1, null);
                return mouseWheelScrollDelta;
            } catch (Throwable th2) {
                b2.a.a(r12, null, 1, null);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p2.r1$c */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", l = {288, 346}, m = "dispatchMouseWheelScroll", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f59927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59928d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f59930f;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59928d = obj;
            this.f59930f |= Integer.MIN_VALUE;
            return C2594r1.this.u(null, null, 0.0f, 0.0f, this);
        }
    }

    /* JADX INFO: renamed from: p2.r1$d */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3", f = "MouseWheelScrollable.kt", l = {297, 310, 334}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/v1;", "Ll30/j0;", "<anonymous>", "(Lp2/v1;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements p<InterfaceC2610v1, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f59935e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ k0 f59936f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ n0<AnimationState<Float, o>> f59937g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ n0<MouseWheelScrollDelta> f59938h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f59939i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ C2594r1 f59940j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ float f59941k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C2627z2 f59942l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k0 k0Var, n0<AnimationState<Float, o>> n0Var, n0<MouseWheelScrollDelta> n0Var2, float f11, C2594r1 c2594r1, float f12, C2627z2 c2627z2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f59936f = k0Var;
            this.f59937g = n0Var;
            this.f59938h = n0Var2;
            this.f59939i = f11;
            this.f59940j = c2594r1;
            this.f59941k = f12;
            this.f59942l = c2627z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v4, types: [T, p2.r1$a] */
        public static final boolean m(C2594r1 c2594r1, n0 n0Var, k0 k0Var, C2627z2 c2627z2, kotlin.jvm.internal.j0 j0Var, float f11) {
            MouseWheelScrollDelta mouseWheelScrollDeltaZ = c2594r1.z(c2594r1.channel);
            if (mouseWheelScrollDeltaZ != null) {
                c2594r1.B(mouseWheelScrollDeltaZ);
                ?? F = ((MouseWheelScrollDelta) n0Var.f45123a).f(mouseWheelScrollDeltaZ);
                n0Var.f45123a = F;
                k0Var.f45119a = q0.isMouseWheel1DAxisLockingEnabled ? c2627z2.I(c2627z2.A(F.getValue())) : c2627z2.G(c2627z2.A(F.getValue()));
                j0Var.f45117a = !C2582o1.d(r2 - f11);
            }
            return mouseWheelScrollDeltaZ != null;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f59936f, this.f59937g, this.f59938h, this.f59939i, this.f59940j, this.f59941k, this.f59942l, continuation);
            dVar.f59935e = obj;
            return dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x012b  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x015d  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x018e  */
        /* JADX WARN: Type inference failed for: r2v12, types: [T, i2.m] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x014f -> B:30:0x0151). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x015d -> B:13:0x0067). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 401
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2594r1.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.p
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2610v1 interfaceC2610v1, Continuation<? super j0> continuation) {
            return ((d) create(interfaceC2610v1, continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p2.r1$e */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", l = {266}, m = "dispatchMouseWheelScroll$waitNextScrollDelta", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f59945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f59946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f59947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f59948f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f59949g;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59948f = obj;
            this.f59949g |= Integer.MIN_VALUE;
            return C2594r1.v(null, null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: p2.r1$f */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2", f = "MouseWheelScrollable.kt", l = {266}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lp2/r1$a;", "<anonymous>", "(Lf70/o0;)Lp2/r1$a;"}, k = 3, mv = {2, 0, 0})
    static final class f extends m implements p<o0, Continuation<? super MouseWheelScrollDelta>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59950a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2594r1.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super MouseWheelScrollDelta> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59950a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            C2594r1 c2594r1 = C2594r1.this;
            h70.g gVar = c2594r1.channel;
            this.f59950a = 1;
            Object objQ = c2594r1.q(gVar, this);
            return objQ == objF ? objF : objQ;
        }
    }

    /* JADX INFO: renamed from: p2.r1$g */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1", f = "MouseWheelScrollable.kt", l = {135, 138}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59953b;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = C2594r1.this.new g(continuation);
            gVar.f59953b = obj;
            return gVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
            /*
                r12 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r12.f59952a
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L26
                if (r1 != r3) goto L1e
                java.lang.Object r1 = r12.f59953b
                f70.o0 r1 = (f70.o0) r1
                l30.v.b(r13)     // Catch: java.lang.Throwable -> L19
                r10 = r12
            L17:
                r13 = r1
                goto L35
            L19:
                r0 = move-exception
                r13 = r0
                r10 = r12
                goto L94
            L1e:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L26:
                java.lang.Object r1 = r12.f59953b
                f70.o0 r1 = (f70.o0) r1
                l30.v.b(r13)     // Catch: java.lang.Throwable -> L19
                goto L54
            L2e:
                l30.v.b(r13)
                java.lang.Object r13 = r12.f59953b
                f70.o0 r13 = (f70.o0) r13
            L35:
                p30.h r1 = r13.getCoroutineContext()     // Catch: java.lang.Throwable -> L88
                boolean r1 = f70.d2.n(r1)     // Catch: java.lang.Throwable -> L88
                if (r1 == 0) goto L8b
                p2.r1 r1 = kotlin.C2594r1.this     // Catch: java.lang.Throwable -> L88
                h70.g r1 = kotlin.C2594r1.h(r1)     // Catch: java.lang.Throwable -> L88
                r12.f59953b = r13     // Catch: java.lang.Throwable -> L88
                r12.f59952a = r4     // Catch: java.lang.Throwable -> L88
                java.lang.Object r1 = r1.h(r12)     // Catch: java.lang.Throwable -> L88
                if (r1 != r0) goto L51
                r10 = r12
                goto L84
            L51:
                r11 = r1
                r1 = r13
                r13 = r11
            L54:
                r7 = r13
                p2.r1$a r7 = (kotlin.C2594r1.MouseWheelScrollDelta) r7     // Catch: java.lang.Throwable -> L88
                p2.r1 r13 = kotlin.C2594r1.this     // Catch: java.lang.Throwable -> L88
                l6.e r13 = kotlin.C2594r1.i(r13)     // Catch: java.lang.Throwable -> L88
                float r5 = kotlin.C2582o1.b()     // Catch: java.lang.Throwable -> L88
                float r8 = r13.O1(r5)     // Catch: java.lang.Throwable -> L88
                p2.r1 r13 = kotlin.C2594r1.this     // Catch: java.lang.Throwable -> L88
                l6.e r13 = kotlin.C2594r1.i(r13)     // Catch: java.lang.Throwable -> L88
                float r5 = kotlin.C2582o1.a()     // Catch: java.lang.Throwable -> L88
                float r9 = r13.O1(r5)     // Catch: java.lang.Throwable -> L88
                p2.r1 r5 = kotlin.C2594r1.this     // Catch: java.lang.Throwable -> L88
                p2.z2 r6 = kotlin.C2594r1.j(r5)     // Catch: java.lang.Throwable -> L88
                r12.f59953b = r1     // Catch: java.lang.Throwable -> L88
                r12.f59952a = r3     // Catch: java.lang.Throwable -> L88
                r10 = r12
                java.lang.Object r13 = kotlin.C2594r1.f(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L85
                if (r13 != r0) goto L17
            L84:
                return r0
            L85:
                r0 = move-exception
            L86:
                r13 = r0
                goto L94
            L88:
                r0 = move-exception
                r10 = r12
                goto L86
            L8b:
                r10 = r12
                p2.r1 r13 = kotlin.C2594r1.this
                kotlin.C2594r1.k(r13, r2)
                l30.j0 r13 = l30.j0.f45804a
                return r13
            L94:
                p2.r1 r0 = kotlin.C2594r1.this
                kotlin.C2594r1.k(r0, r2)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2594r1.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: p2.r1$h */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$untilNull$1", f = "MouseWheelScrollable.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lw60/j;", "Ll30/j0;", "<anonymous>", "(Lw60/j;)V"}, k = 3, mv = {2, 0, 0})
    static final class h<E> extends kotlin.coroutines.jvm.internal.k implements p<w60.j<? super E>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f59957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<E> f59958e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(z30.a<? extends E> aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f59958e = aVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w60.j<? super E> jVar, Continuation<? super j0> continuation) {
            return ((h) create(jVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f59958e, continuation);
            hVar.f59957d = obj;
            return hVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:15:0x003b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003a -> B:15:0x003b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f59956c
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r4.f59955b
                java.lang.Object r3 = r4.f59957d
                w60.j r3 = (w60.j) r3
                l30.v.b(r5)
                goto L3b
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1d:
                l30.v.b(r5)
                java.lang.Object r5 = r4.f59957d
                w60.j r5 = (w60.j) r5
                r3 = r5
            L25:
                z30.a<E> r5 = r4.f59958e
                java.lang.Object r1 = r5.invoke()
                if (r1 == 0) goto L3a
                r4.f59957d = r3
                r4.f59955b = r1
                r4.f59956c = r2
                java.lang.Object r5 = r3.b(r1, r4)
                if (r5 != r0) goto L3b
                return r0
            L3a:
                r1 = 0
            L3b:
                if (r1 != 0) goto L25
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2594r1.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: p2.r1$i */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", l = {150}, m = "userScroll", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f59959a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59961c;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59959a = obj;
            this.f59961c |= Integer.MIN_VALUE;
            return C2594r1.this.E(null, null, this);
        }
    }

    /* JADX INFO: renamed from: p2.r1$j */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$userScroll$2", f = "MouseWheelScrollable.kt", l = {150}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2627z2 f59963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC2610v1, Continuation<? super j0>, Object> f59964c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(C2627z2 c2627z2, p<? super InterfaceC2610v1, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f59963b = c2627z2;
            this.f59964c = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new j(this.f59963b, this.f59964c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59962a;
            if (i11 == 0) {
                v.b(obj);
                C2627z2 c2627z2 = this.f59963b;
                n2.b2 b2Var = n2.b2.UserInput;
                p<InterfaceC2610v1, Continuation<? super j0>, Object> pVar = this.f59964c;
                this.f59962a = 1;
                if (c2627z2.B(b2Var, pVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2594r1(C2627z2 c2627z2, InterfaceC2521b2 interfaceC2521b2, p<? super z, ? super Continuation<? super j0>, ? extends Object> pVar, l6.e eVar) {
        this.scrollingLogic = c2627z2;
        this.mouseWheelScrollConfig = interfaceC2521b2;
        this.onScrollStopped = pVar;
        this.density = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MouseWheelScrollDelta A(h70.g gVar) {
        return (MouseWheelScrollDelta) h70.k.f(gVar.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(MouseWheelScrollDelta scrollDelta) {
        this.velocityTracker.a(scrollDelta.getTimeMillis(), scrollDelta.getValue());
    }

    private final <E> w60.h<E> C(z30.a<? extends E> builderAction) {
        return w60.k.b(new h(builderAction, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object E(kotlin.C2627z2 r5, z30.p<? super kotlin.InterfaceC2610v1, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof kotlin.C2594r1.i
            if (r0 == 0) goto L13
            r0 = r7
            p2.r1$i r0 = (kotlin.C2594r1.i) r0
            int r1 = r0.f59961c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59961c = r1
            goto L18
        L13:
            p2.r1$i r0 = new p2.r1$i
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f59959a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59961c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r7)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            l30.v.b(r7)
            r4.isScrolling = r3
            p2.r1$j r7 = new p2.r1$j
            r2 = 0
            r7.<init>(r5, r6, r2)
            r0.f59961c = r3
            java.lang.Object r5 = f70.w2.c(r7, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r5 = 0
            r4.isScrolling = r5
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2594r1.E(p2.z2, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o(final InterfaceC2610v1 interfaceC2610v1, AnimationState<Float, o> animationState, float f11, int i11, final l<? super Float, Boolean> lVar, Continuation<? super j0> continuation) {
        final k0 k0Var = new k0();
        k0Var.f45119a = animationState.getValue().floatValue();
        Object objX = a2.x(animationState, kotlin.coroutines.jvm.internal.b.c(f11), i2.l.l(i11, 0, g0.e(), 2, null), true, new l() { // from class: p2.q1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2594r1.p(k0Var, this, interfaceC2610v1, lVar, (j) obj);
            }
        }, continuation);
        return objX == q30.b.f() ? objX : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(k0 k0Var, C2594r1 c2594r1, InterfaceC2610v1 interfaceC2610v1, l lVar, i2.j jVar) {
        float fFloatValue = ((Number) jVar.e()).floatValue() - k0Var.f45119a;
        if (!C2582o1.d(fFloatValue)) {
            if (!C2582o1.d(fFloatValue - c2594r1.t(interfaceC2610v1, fFloatValue))) {
                jVar.a();
                return j0.f45804a;
            }
            k0Var.f45119a += fFloatValue;
        }
        if (((Boolean) lVar.invoke(Float.valueOf(k0Var.f45119a))).booleanValue()) {
            jVar.a();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q(h70.g<MouseWheelScrollDelta> gVar, Continuation<? super MouseWheelScrollDelta> continuation) {
        return p0.f(new b(gVar, null), continuation);
    }

    private final boolean r(C2627z2 c2627z2, long j11) {
        float fI = q0.isMouseWheel1DAxisLockingEnabled ? c2627z2.I(c2627z2.A(j11)) : c2627z2.G(c2627z2.A(j11));
        if (fI == 0.0f) {
            return false;
        }
        return fI > 0.0f ? c2627z2.getScrollableState().e() : c2627z2.getScrollableState().c();
    }

    private final void s(n nVar) {
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        for (int i11 = 0; i11 < size; i11++) {
            listC.get(i11).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float t(InterfaceC2610v1 interfaceC2610v1, float f11) {
        C2627z2 c2627z2 = this.scrollingLogic;
        return c2627z2.G(c2627z2.A(interfaceC2610v1.b(c2627z2.H(c2627z2.z(f11)), g5.g.INSTANCE.b())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0107, code lost:
    
        if (r0.invoke(r1, r9) == r10) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, p2.r1$a] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, i2.m] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(kotlin.C2627z2 r23, kotlin.C2594r1.MouseWheelScrollDelta r24, float r25, float r26, kotlin.coroutines.Continuation<? super l30.j0> r27) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2594r1.u(p2.z2, p2.r1$a, float, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, p2.r1$a] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, i2.m] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object v(kotlin.C2594r1 r21, kotlin.jvm.internal.n0<kotlin.C2594r1.MouseWheelScrollDelta> r22, kotlin.jvm.internal.k0 r23, kotlin.C2627z2 r24, kotlin.jvm.internal.n0<i2.AnimationState<java.lang.Float, i2.o>> r25, long r26, kotlin.coroutines.Continuation<? super java.lang.Boolean> r28) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2594r1.v(p2.r1, kotlin.jvm.internal.n0, kotlin.jvm.internal.k0, p2.z2, kotlin.jvm.internal.n0, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean w(n pointerEvent, long bounds) {
        long jA = this.mouseWheelScrollConfig.a(this.density, pointerEvent, bounds);
        if (r(this.scrollingLogic, jA)) {
            return h70.k.i(this.channel.a(new MouseWheelScrollDelta(jA, ((PointerInputChange) u.s0(pointerEvent.c())).getUptimeMillis(), !this.mouseWheelScrollConfig.b() || this.mouseWheelScrollConfig.c(pointerEvent), null)));
        }
        return this.isScrolling;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MouseWheelScrollDelta z(final h70.g<MouseWheelScrollDelta> gVar) {
        MouseWheelScrollDelta mouseWheelScrollDeltaF = null;
        for (MouseWheelScrollDelta mouseWheelScrollDelta : C(new z30.a() { // from class: p2.p1
            @Override // z30.a
            public final Object invoke() {
                return C2594r1.A(gVar);
            }
        })) {
            mouseWheelScrollDeltaF = mouseWheelScrollDeltaF == null ? mouseWheelScrollDelta : mouseWheelScrollDeltaF.f(mouseWheelScrollDelta);
        }
        return mouseWheelScrollDeltaF;
    }

    public final void D(l6.e density) {
        this.density = density;
    }

    public final void x(n pointerEvent, h5.p pass, long bounds) {
        int i11 = 0;
        if (!q0.isMouseWheel1DAxisLockingEnabled) {
            if (pass == h5.p.Main && q.i(pointerEvent.getType(), q.INSTANCE.f())) {
                List<PointerInputChange> listC = pointerEvent.c();
                int size = listC.size();
                while (i11 < size) {
                    if (listC.get(i11).p()) {
                        return;
                    } else {
                        i11++;
                    }
                }
                if (w(pointerEvent, bounds)) {
                    s(pointerEvent);
                    return;
                }
                return;
            }
            return;
        }
        if (q.i(pointerEvent.getType(), q.INSTANCE.f())) {
            List<PointerInputChange> listC2 = pointerEvent.c();
            int size2 = listC2.size();
            while (i11 < size2) {
                if (listC2.get(i11).p()) {
                    return;
                } else {
                    i11++;
                }
            }
            if (pass == h5.p.Initial && this.isScrolling) {
                w(pointerEvent, bounds);
                s(pointerEvent);
            }
            if (pass == h5.p.Main && !this.isScrolling && w(pointerEvent, bounds)) {
                s(pointerEvent);
            }
        }
    }

    public final void y(o0 coroutineScope) {
        if (this.receivingMouseWheelEventsJob == null) {
            this.receivingMouseWheelEventsJob = k.d(coroutineScope, null, null, new g(null), 3, null);
        }
    }
}
