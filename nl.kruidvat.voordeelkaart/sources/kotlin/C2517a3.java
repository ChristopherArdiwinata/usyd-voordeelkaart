package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f70.b2;
import f70.o0;
import f70.p0;
import f70.q0;
import h5.PointerInputChange;
import h5.h0;
import h5.m0;
import h5.n;
import h5.o;
import h5.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.k;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.n0;
import l30.j0;
import l30.v;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p2.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0088\u0001\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012*\b\u0002\u0010\n\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\f\u0010\r\u001a\u0014\u0010\u000f\u001a\u00020\u0003*\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0011*\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014\u001aX\u0010\u0015\u001a\u00020\u0003*\u00020\u00002*\b\u0002\u0010\n\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016\u001a(\u0010\u001b\u001a\u00020\u0011*\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010\u001f\u001a\u00020\u0017*\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a \u0010!\u001a\u0004\u0018\u00010\u0011*\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b!\u0010\"\u001a\u001e\u0010$\u001a\u00020#*\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0080@¢\u0006\u0004\b$\u0010\"\u001aI\u0010,\u001a\u00020&*\u00020%2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(2\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0*H\u0002¢\u0006\u0004\b,\u0010-\"6\u00100\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u001a\u00105\u001a\u00020(8BX\u0082\u0004¢\u0006\f\u0012\u0004\b3\u00104\u001a\u0004\b1\u00102¨\u00066"}, d2 = {"Lh5/h0;", "Lkotlin/Function1;", "Lu4/e;", "Ll30/j0;", "onDoubleTap", "onLongPress", "Lkotlin/Function3;", "Lp2/z1;", "Lkotlin/coroutines/Continuation;", "", "onPress", "onTap", "j", "(Lh5/h0;Lz30/l;Lz30/l;Lz30/q;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/c;", "h", "(Lh5/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/z;", "firstUp", "g", "(Lh5/c;Lh5/z;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lh5/h0;Lz30/q;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requireUnconsumed", "Lh5/p;", "pass", "e", "(Lh5/c;ZLh5/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/n;", "onlyPrimaryMouseButton", "m", "(Lh5/n;ZZ)Z", "s", "(Lh5/c;Lh5/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp2/n1;", "q", "Lf70/o0;", "Lf70/b2;", "resetJob", "Lf70/q0;", "start", "Lkotlin/Function2;", "block", "o", "(Lf70/o0;Lf70/b2;Lf70/q0;Lz30/p;)Lf70/b2;", "a", "Lz30/q;", "NoPressGesture", "l", "()Lf70/q0;", "getCoroutineStartForCurrentDispatchBehavior$annotations", "()V", "coroutineStartForCurrentDispatchBehavior", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2517a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> f59404a = new a(null);

    /* JADX INFO: renamed from: p2.a3$a */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lp2/z1;", "Lu4/e;", "it", "Ll30/j0;", "<anonymous>", "(Lp2/z1;Lu4/e;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59405a;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public final Object c(InterfaceC2626z1 interfaceC2626z1, long j11, Continuation<? super j0> continuation) {
            return new a(continuation).invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC2626z1 interfaceC2626z1, u4.e eVar, Continuation<? super j0> continuation) {
            return c(interfaceC2626z1, eVar.getPackedValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f59405a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p2.a3$b */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", l = {291}, m = "awaitFirstDown", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f59408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59409d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f59410e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59409d = obj;
            this.f59410e |= Integer.MIN_VALUE;
            return C2517a3.e(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: p2.a3$c */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", l = {227}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Lh5/z;", "<anonymous>", "(Lh5/c;)Lh5/z;"}, k = 3, mv = {2, 0, 0})
    static final class c extends k implements p<h5.c, Continuation<? super PointerInputChange>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f59411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f59413d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PointerInputChange f59414e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PointerInputChange pointerInputChange, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f59414e = pointerInputChange;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super PointerInputChange> continuation) {
            return ((c) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f59414e, continuation);
            cVar.f59413d = obj;
            return cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0046 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0044 -> B:12:0x0047). Please report as a decompilation issue!!! */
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
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r11.f59412c
                r2 = 1
                if (r1 == 0) goto L1e
                if (r1 != r2) goto L16
                long r3 = r11.f59411b
                java.lang.Object r1 = r11.f59413d
                h5.c r1 = (h5.c) r1
                l30.v.b(r12)
                r5 = r1
                goto L47
            L16:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1e:
                l30.v.b(r12)
                java.lang.Object r12 = r11.f59413d
                h5.c r12 = (h5.c) r12
                h5.z r1 = r11.f59414e
                long r3 = r1.getUptimeMillis()
                androidx.compose.ui.platform.h3 r1 = r12.getViewConfiguration()
                long r5 = r1.b()
                long r3 = r3 + r5
                r5 = r12
            L35:
                r11.f59413d = r5
                r11.f59411b = r3
                r11.f59412c = r2
                r6 = 0
                r7 = 0
                r9 = 3
                r10 = 0
                r8 = r11
                java.lang.Object r12 = kotlin.C2517a3.f(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L47
                return r0
            L47:
                h5.z r12 = (h5.PointerInputChange) r12
                long r6 = r12.getUptimeMillis()
                int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r1 < 0) goto L35
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: p2.a3$d */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m = "consumeUntilUp", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59417c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59416b = obj;
            this.f59417c |= Integer.MIN_VALUE;
            return C2517a3.h(null, this);
        }
    }

    /* JADX INFO: renamed from: p2.a3$e */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", l = {247}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h0 f59420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> f59421d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<u4.e, j0> f59422e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ C2516a2 f59423f;

        /* JADX INFO: renamed from: p2.a3$e$a */
        /* JADX INFO: compiled from: TapGestureDetector.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", l = {251, 257}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends k implements p<h5.c, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59424b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f59425c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private /* synthetic */ Object f59426d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ o0 f59427e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> f59428f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ l<u4.e, j0> f59429g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ C2516a2 f59430h;

            /* JADX INFO: renamed from: p2.a3$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", l = {254}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0918a extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59431a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> f59432b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59433c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f59434d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0918a(q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, C2516a2 c2516a2, PointerInputChange pointerInputChange, Continuation<? super C0918a> continuation) {
                    super(2, continuation);
                    this.f59432b = qVar;
                    this.f59433c = c2516a2;
                    this.f59434d = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0918a(this.f59432b, this.f59433c, this.f59434d, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0918a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f59431a;
                    if (i11 == 0) {
                        v.b(obj);
                        q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> qVar = this.f59432b;
                        C2516a2 c2516a2 = this.f59433c;
                        u4.e eVarD = u4.e.d(this.f59434d.getPosition());
                        this.f59431a = 1;
                        if (qVar.invoke(c2516a2, eVarD, this) == objF) {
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

            /* JADX INFO: renamed from: p2.a3$e$a$b */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59435a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59436b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(C2516a2 c2516a2, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f59436b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f59436b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f59435a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    this.f59436b.d();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p2.a3$e$a$c */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59437a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59438b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(C2516a2 c2516a2, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f59438b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f59438b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f59437a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    this.f59438b.e();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p2.a3$e$a$d */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$resetJob$1", f = "TapGestureDetector.kt", l = {249}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59439a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59440b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(C2516a2 c2516a2, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f59440b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f59440b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f59439a;
                    if (i11 == 0) {
                        v.b(obj);
                        C2516a2 c2516a2 = this.f59440b;
                        this.f59439a = 1;
                        if (c2516a2.h(this) == objF) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(o0 o0Var, q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, l<? super u4.e, j0> lVar, C2516a2 c2516a2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59427e = o0Var;
                this.f59428f = qVar;
                this.f59429g = lVar;
                this.f59430h = c2516a2;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h5.c cVar, Continuation<? super j0> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f59427e, this.f59428f, this.f59429g, this.f59430h, continuation);
                aVar.f59426d = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x008a, code lost:
            
                if (r0 == r6) goto L19;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r17) {
                /*
                    r16 = this;
                    r3 = r16
                    java.lang.Object r6 = q30.b.f()
                    int r0 = r3.f59425c
                    r7 = 2
                    r8 = 1
                    r9 = 0
                    if (r0 == 0) goto L35
                    if (r0 == r8) goto L25
                    if (r0 != r7) goto L1d
                    java.lang.Object r0 = r3.f59426d
                    f70.b2 r0 = (f70.b2) r0
                    l30.v.b(r17)
                    r11 = r0
                    r0 = r17
                    goto L8d
                L1d:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L25:
                    java.lang.Object r0 = r3.f59424b
                    f70.b2 r0 = (f70.b2) r0
                    java.lang.Object r1 = r3.f59426d
                    h5.c r1 = (h5.c) r1
                    l30.v.b(r17)
                    r11 = r0
                    r0 = r1
                    r1 = r17
                    goto L62
                L35:
                    l30.v.b(r17)
                    java.lang.Object r0 = r3.f59426d
                    h5.c r0 = (h5.c) r0
                    f70.o0 r10 = r3.f59427e
                    f70.q0 r12 = kotlin.C2517a3.c()
                    p2.a3$e$a$d r13 = new p2.a3$e$a$d
                    p2.a2 r1 = r3.f59430h
                    r13.<init>(r1, r9)
                    r14 = 1
                    r15 = 0
                    r11 = 0
                    f70.b2 r10 = f70.i.d(r10, r11, r12, r13, r14, r15)
                    r3.f59426d = r0
                    r3.f59424b = r10
                    r3.f59425c = r8
                    r1 = 0
                    r2 = 0
                    r4 = 3
                    r5 = 0
                    java.lang.Object r1 = kotlin.C2517a3.f(r0, r1, r2, r3, r4, r5)
                    if (r1 != r6) goto L61
                    goto L8c
                L61:
                    r11 = r10
                L62:
                    h5.z r1 = (h5.PointerInputChange) r1
                    r1.a()
                    z30.q<p2.z1, u4.e, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r2 = r3.f59428f
                    z30.q r4 = kotlin.C2517a3.d()
                    if (r2 == r4) goto L80
                    f70.o0 r10 = r3.f59427e
                    p2.a3$e$a$a r13 = new p2.a3$e$a$a
                    z30.q<p2.z1, u4.e, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r2 = r3.f59428f
                    p2.a2 r4 = r3.f59430h
                    r13.<init>(r2, r4, r1, r9)
                    r14 = 2
                    r15 = 0
                    r12 = 0
                    kotlin.C2517a3.p(r10, r11, r12, r13, r14, r15)
                L80:
                    r3.f59426d = r11
                    r3.f59424b = r9
                    r3.f59425c = r7
                    java.lang.Object r0 = kotlin.C2517a3.t(r0, r9, r3, r8, r9)
                    if (r0 != r6) goto L8d
                L8c:
                    return r6
                L8d:
                    h5.z r0 = (h5.PointerInputChange) r0
                    if (r0 != 0) goto La1
                    f70.o0 r10 = r3.f59427e
                    p2.a3$e$a$b r13 = new p2.a3$e$a$b
                    p2.a2 r0 = r3.f59430h
                    r13.<init>(r0, r9)
                    r14 = 2
                    r15 = 0
                    r12 = 0
                    kotlin.C2517a3.p(r10, r11, r12, r13, r14, r15)
                    goto Lc2
                La1:
                    r0.a()
                    f70.o0 r10 = r3.f59427e
                    p2.a3$e$a$c r13 = new p2.a3$e$a$c
                    p2.a2 r1 = r3.f59430h
                    r13.<init>(r1, r9)
                    r14 = 2
                    r15 = 0
                    r12 = 0
                    kotlin.C2517a3.p(r10, r11, r12, r13, r14, r15)
                    z30.l<u4.e, l30.j0> r1 = r3.f59429g
                    if (r1 == 0) goto Lc2
                    long r4 = r0.getPosition()
                    u4.e r0 = u4.e.d(r4)
                    r1.invoke(r0)
                Lc2:
                    l30.j0 r0 = l30.j0.f45804a
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(h0 h0Var, q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, l<? super u4.e, j0> lVar, C2516a2 c2516a2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f59420c = h0Var;
            this.f59421d = qVar;
            this.f59422e = lVar;
            this.f59423f = c2516a2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f59420c, this.f59421d, this.f59422e, this.f59423f, continuation);
            eVar.f59419b = obj;
            return eVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59418a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f59419b;
                h0 h0Var = this.f59420c;
                a aVar = new a(o0Var, this.f59421d, this.f59422e, this.f59423f, null);
                this.f59418a = 1;
                if (C2560j1.d(h0Var, aVar, this) == objF) {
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

    /* JADX INFO: renamed from: p2.a3$f */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", l = {104}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h0 f59443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> f59444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<u4.e, j0> f59445e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l<u4.e, j0> f59446f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ l<u4.e, j0> f59447g;

        /* JADX INFO: renamed from: p2.a3$f$a */
        /* JADX INFO: compiled from: TapGestureDetector.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", l = {105, R.styleable.AppCompatTheme_viewInflaterClass, R.styleable.AppCompatTheme_windowActionModeOverlay, R.styleable.AppCompatTheme_windowFixedWidthMajor, 149, 167, 169, 180}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends k implements p<h5.c, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59448b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59449c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f59450d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f59451e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private /* synthetic */ Object f59452f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ o0 f59453g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> f59454h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ l<u4.e, j0> f59455i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ l<u4.e, j0> f59456j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ l<u4.e, j0> f59457k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C2516a2 f59458l;

            /* JADX INFO: renamed from: p2.a3$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", f = "TapGestureDetector.kt", l = {110}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0919a extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59459a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> f59460b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59461c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f59462d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0919a(q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, C2516a2 c2516a2, PointerInputChange pointerInputChange, Continuation<? super C0919a> continuation) {
                    super(2, continuation);
                    this.f59460b = qVar;
                    this.f59461c = c2516a2;
                    this.f59462d = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0919a(this.f59460b, this.f59461c, this.f59462d, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0919a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f59459a;
                    if (i11 == 0) {
                        v.b(obj);
                        q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> qVar = this.f59460b;
                        C2516a2 c2516a2 = this.f59461c;
                        u4.e eVarD = u4.e.d(this.f59462d.getPosition());
                        this.f59459a = 1;
                        if (qVar.invoke(c2516a2, eVarD, this) == objF) {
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

            /* JADX INFO: renamed from: p2.a3$f$a$b */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59463a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59464b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(C2516a2 c2516a2, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f59464b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f59464b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f59463a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    this.f59464b.e();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p2.a3$f$a$c */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59465a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59466b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(C2516a2 c2516a2, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f59466b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f59466b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f59465a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    this.f59466b.d();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p2.a3$f$a$d */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59467a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59468b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(C2516a2 c2516a2, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f59468b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f59468b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f59467a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    this.f59468b.e();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p2.a3$f$a$e */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", f = "TapGestureDetector.kt", l = {157, 158}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59469a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ b2 f59470b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59471c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(b2 b2Var, C2516a2 c2516a2, Continuation<? super e> continuation) {
                    super(2, continuation);
                    this.f59470b = b2Var;
                    this.f59471c = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new e(this.f59470b, this.f59471c, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
                
                    if (r5.h(r4) == r0) goto L15;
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
                        int r1 = r4.f59469a
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 != r2) goto L12
                        l30.v.b(r5)
                        goto L37
                    L12:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L1a:
                        l30.v.b(r5)
                        goto L2c
                    L1e:
                        l30.v.b(r5)
                        f70.b2 r5 = r4.f59470b
                        r4.f59469a = r3
                        java.lang.Object r5 = r5.X0(r4)
                        if (r5 != r0) goto L2c
                        goto L36
                    L2c:
                        p2.a2 r5 = r4.f59471c
                        r4.f59469a = r2
                        java.lang.Object r5 = r5.h(r4)
                        if (r5 != r0) goto L37
                    L36:
                        return r0
                    L37:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.f.a.e.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: renamed from: p2.a3$f$a$f, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", f = "TapGestureDetector.kt", l = {161}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0920f extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59472a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> f59473b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59474c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f59475d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0920f(q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, C2516a2 c2516a2, PointerInputChange pointerInputChange, Continuation<? super C0920f> continuation) {
                    super(2, continuation);
                    this.f59473b = qVar;
                    this.f59474c = c2516a2;
                    this.f59475d = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0920f(this.f59473b, this.f59474c, this.f59475d, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0920f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f59472a;
                    if (i11 == 0) {
                        v.b(obj);
                        q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> qVar = this.f59473b;
                        C2516a2 c2516a2 = this.f59474c;
                        u4.e eVarD = u4.e.d(this.f59475d.getPosition());
                        this.f59472a = 1;
                        if (qVar.invoke(c2516a2, eVarD, this) == objF) {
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

            /* JADX INFO: renamed from: p2.a3$f$a$g */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class g extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59476a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59477b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                g(C2516a2 c2516a2, Continuation<? super g> continuation) {
                    super(2, continuation);
                    this.f59477b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new g(this.f59477b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f59476a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    this.f59477b.e();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p2.a3$f$a$h */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class h extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59478a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59479b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                h(C2516a2 c2516a2, Continuation<? super h> continuation) {
                    super(2, continuation);
                    this.f59479b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new h(this.f59479b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f59478a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    this.f59479b.d();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p2.a3$f$a$i */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$resetJob$1", f = "TapGestureDetector.kt", l = {108}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class i extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59480a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59481b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                i(C2516a2 c2516a2, Continuation<? super i> continuation) {
                    super(2, continuation);
                    this.f59481b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new i(this.f59481b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f59480a;
                    if (i11 == 0) {
                        v.b(obj);
                        C2516a2 c2516a2 = this.f59481b;
                        this.f59480a = 1;
                        if (c2516a2.h(this) == objF) {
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

            /* JADX INFO: renamed from: p2.a3$f$a$j */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$secondUp$1", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class j extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59482a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2516a2 f59483b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                j(C2516a2 c2516a2, Continuation<? super j> continuation) {
                    super(2, continuation);
                    this.f59483b = c2516a2;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new j(this.f59483b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((j) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f59482a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    this.f59483b.e();
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(o0 o0Var, q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, l<? super u4.e, j0> lVar, l<? super u4.e, j0> lVar2, l<? super u4.e, j0> lVar3, C2516a2 c2516a2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59453g = o0Var;
                this.f59454h = qVar;
                this.f59455i = lVar;
                this.f59456j = lVar2;
                this.f59457k = lVar3;
                this.f59458l = c2516a2;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h5.c cVar, Continuation<? super j0> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f59453g, this.f59454h, this.f59455i, this.f59456j, this.f59457k, this.f59458l, continuation);
                aVar.f59452f = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x00ee, code lost:
            
                if (r1 == r6) goto L80;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x012b, code lost:
            
                if (kotlin.C2517a3.h(r2, r22) == r6) goto L80;
             */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00c7  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00e3  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00f6  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0111  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0141  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x0154  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0165  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x017a  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x01b5  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0229  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x025c  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0273  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x0293  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                /*
                    Method dump skipped, instruction units count: 728
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(h0 h0Var, q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, l<? super u4.e, j0> lVar, l<? super u4.e, j0> lVar2, l<? super u4.e, j0> lVar3, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f59443c = h0Var;
            this.f59444d = qVar;
            this.f59445e = lVar;
            this.f59446f = lVar2;
            this.f59447g = lVar3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f59443c, this.f59444d, this.f59445e, this.f59446f, this.f59447g, continuation);
            fVar.f59442b = obj;
            return fVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59441a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f59442b;
                C2516a2 c2516a2 = new C2516a2(this.f59443c);
                h0 h0Var = this.f59443c;
                a aVar = new a(o0Var, this.f59444d, this.f59445e, this.f59446f, this.f59447g, c2516a2, null);
                this.f59441a = 1;
                if (C2560j1.d(h0Var, aVar, this) == objF) {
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

    /* JADX INFO: renamed from: p2.a3$g */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$launchAwaitingReset$1", f = "TapGestureDetector.kt", l = {498, 500}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2 f59486c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<o0, Continuation<? super j0>, Object> f59487d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(b2 b2Var, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f59486c = b2Var;
            this.f59487d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f59486c, this.f59487d, continuation);
            gVar.f59485b = obj;
            return gVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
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
                int r1 = r4.f59484a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r5)
                goto L49
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                java.lang.Object r1 = r4.f59485b
                f70.o0 r1 = (f70.o0) r1
                l30.v.b(r5)
                goto L3b
            L22:
                l30.v.b(r5)
                java.lang.Object r5 = r4.f59485b
                r1 = r5
                f70.o0 r1 = (f70.o0) r1
                boolean r5 = n2.q0.isDetectTapGesturesImmediateCoroutineDispatchEnabled
                if (r5 == 0) goto L3b
                f70.b2 r5 = r4.f59486c
                r4.f59485b = r1
                r4.f59484a = r3
                java.lang.Object r5 = r5.X0(r4)
                if (r5 != r0) goto L3b
                goto L48
            L3b:
                z30.p<f70.o0, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r5 = r4.f59487d
                r3 = 0
                r4.f59485b = r3
                r4.f59484a = r2
                java.lang.Object r5 = r5.invoke(r1, r4)
                if (r5 != r0) goto L49
            L48:
                return r0
            L49:
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: p2.a3$h */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", l = {384}, m = "waitForLongPress", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59490c;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59489b = obj;
            this.f59490c |= Integer.MIN_VALUE;
            return C2517a3.q(null, null, this);
        }
    }

    /* JADX INFO: renamed from: p2.a3$i */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2", f = "TapGestureDetector.kt", l = {386, 409}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends k implements p<h5.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f59491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f59492c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h5.p f59493d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n0<AbstractC2578n1> f59494e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(h5.p pVar, n0<AbstractC2578n1> n0Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f59493d = pVar;
            this.f59494e = n0Var;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super j0> continuation) {
            return ((i) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f59493d, this.f59494e, continuation);
            iVar.f59492c = obj;
            return iVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            if (kotlin.C2522b3.b(r14) == false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
        
            r13.f59494e.f45123a = kotlin.AbstractC2578n1.c.f59801a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
        
            r14 = r14.c();
            r5 = r14.size();
            r6 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            if (r6 >= r5) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
        
            r7 = r14.get(r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
        
            if (r7.p() != false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (h5.o.f(r7, r1.b(), r1.J0()) == false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x008d, code lost:
        
            r6 = r6 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
        
            r13.f59494e.f45123a = kotlin.AbstractC2578n1.a.f59799a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
        
            r14 = h5.p.Final;
            r13.f59492c = r1;
            r13.f59491b = 2;
            r14 = r1.r0(r14, r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a1, code lost:
        
            if (r14 != r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00bd, code lost:
        
            r13.f59494e.f45123a = kotlin.AbstractC2578n1.a.f59799a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00e3, code lost:
        
            return l30.j0.f45804a;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, p2.n1$a] */
        /* JADX WARN: Type inference failed for: r0v3, types: [T, p2.n1$c] */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, p2.n1$a] */
        /* JADX WARN: Type inference failed for: r1v2, types: [T, p2.n1$b] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a1 -> B:34:0x00a4). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 228
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: p2.a3$j */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", l = {352, 366}, m = "waitForUpOrCancellation", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59498d;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59497c = obj;
            this.f59498d |= Integer.MIN_VALUE;
            return C2517a3.s(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(h5.c r7, boolean r8, h5.p r9, kotlin.coroutines.Continuation<? super h5.PointerInputChange> r10) {
        /*
            boolean r0 = r10 instanceof kotlin.C2517a3.b
            if (r0 == 0) goto L13
            r0 = r10
            p2.a3$b r0 = (kotlin.C2517a3.b) r0
            int r1 = r0.f59410e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59410e = r1
            goto L18
        L13:
            p2.a3$b r0 = new p2.a3$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f59409d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59410e
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r7 = r0.f59408c
            java.lang.Object r8 = r0.f59407b
            h5.p r8 = (h5.p) r8
            java.lang.Object r9 = r0.f59406a
            h5.c r9 = (h5.c) r9
            l30.v.b(r10)
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
            goto L51
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            l30.v.b(r10)
        L42:
            r0.f59406a = r7
            r0.f59407b = r9
            r0.f59408c = r8
            r0.f59410e = r3
            java.lang.Object r10 = r7.r0(r9, r0)
            if (r10 != r1) goto L51
            return r1
        L51:
            h5.n r10 = (h5.n) r10
            r2 = 2
            r4 = 0
            r5 = 0
            boolean r2 = n(r10, r8, r5, r2, r4)
            if (r2 == 0) goto L42
            java.util.List r7 = r10.c()
            java.lang.Object r7 = r7.get(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.e(h5.c, boolean, h5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object f(h5.c cVar, boolean z11, h5.p pVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            pVar = h5.p.Main;
        }
        return e(cVar, z11, pVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(h5.c cVar, PointerInputChange pointerInputChange, Continuation<? super PointerInputChange> continuation) {
        return cVar.g2(cVar.getViewConfiguration().a(), new c(pointerInputChange, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[LOOP:0: B:19:0x0050->B:20:0x0052, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(h5.c r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            boolean r0 = r9 instanceof kotlin.C2517a3.d
            if (r0 == 0) goto L13
            r0 = r9
            p2.a3$d r0 = (kotlin.C2517a3.d) r0
            int r1 = r0.f59417c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59417c = r1
            goto L18
        L13:
            p2.a3$d r0 = new p2.a3$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f59416b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59417c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f59415a
            h5.c r8 = (h5.c) r8
            l30.v.b(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            l30.v.b(r9)
        L38:
            r0.f59415a = r8
            r0.f59417c = r3
            r9 = 0
            java.lang.Object r9 = h5.c.R(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            h5.n r9 = (h5.n) r9
            java.util.List r2 = r9.c()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L50:
            if (r6 >= r4) goto L5e
            java.lang.Object r7 = r2.get(r6)
            h5.z r7 = (h5.PointerInputChange) r7
            r7.a()
            int r6 = r6 + 1
            goto L50
        L5e:
            java.util.List r9 = r9.c()
            int r2 = r9.size()
        L66:
            if (r5 >= r2) goto L78
            java.lang.Object r4 = r9.get(r5)
            h5.z r4 = (h5.PointerInputChange) r4
            boolean r4 = r4.getPressed()
            if (r4 == 0) goto L75
            goto L38
        L75:
            int r5 = r5 + 1
            goto L66
        L78:
            l30.j0 r8 = l30.j0.f45804a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.h(h5.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object i(h0 h0Var, q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, l<? super u4.e, j0> lVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new e(h0Var, qVar, lVar, new C2516a2(h0Var), null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public static final Object j(h0 h0Var, l<? super u4.e, j0> lVar, l<? super u4.e, j0> lVar2, q<? super InterfaceC2626z1, ? super u4.e, ? super Continuation<? super j0>, ? extends Object> qVar, l<? super u4.e, j0> lVar3, Continuation<? super j0> continuation) {
        Object objF = p0.f(new f(h0Var, qVar, lVar2, lVar, lVar3, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public static /* synthetic */ Object k(h0 h0Var, l lVar, l lVar2, q qVar, l lVar3, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = null;
        }
        if ((i11 & 2) != 0) {
            lVar2 = null;
        }
        if ((i11 & 4) != 0) {
            qVar = f59404a;
        }
        if ((i11 & 8) != 0) {
            lVar3 = null;
        }
        return j(h0Var, lVar, lVar2, qVar, lVar3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q0 l() {
        return n2.q0.isDetectTapGesturesImmediateCoroutineDispatchEnabled ? q0.UNDISPATCHED : q0.DEFAULT;
    }

    public static final boolean m(n nVar, boolean z11, boolean z12) {
        if (z12) {
            List<PointerInputChange> listC = nVar.c();
            int size = listC.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    if (!m0.i(listC.get(i11).getType(), m0.INSTANCE.b())) {
                        break;
                    }
                    i11++;
                } else if (!r.e(nVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_BUTTONS java.lang.String())) {
                    return false;
                }
            }
        }
        List<PointerInputChange> listC2 = nVar.c();
        int size2 = listC2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            PointerInputChange pointerInputChange = listC2.get(i12);
            if (!(z11 ? o.a(pointerInputChange) : o.b(pointerInputChange))) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean n(n nVar, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = C2522b3.a();
        }
        return m(nVar, z11, z12);
    }

    private static final b2 o(o0 o0Var, b2 b2Var, q0 q0Var, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar) {
        return f70.k.d(o0Var, null, q0Var, new g(b2Var, pVar, null), 1, null);
    }

    static /* synthetic */ b2 p(o0 o0Var, b2 b2Var, q0 q0Var, p pVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            q0Var = l();
        }
        return o(o0Var, b2Var, q0Var, pVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, p2.n1$a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object q(h5.c r7, h5.p r8, kotlin.coroutines.Continuation<? super kotlin.AbstractC2578n1> r9) {
        /*
            boolean r0 = r9 instanceof kotlin.C2517a3.h
            if (r0 == 0) goto L13
            r0 = r9
            p2.a3$h r0 = (kotlin.C2517a3.h) r0
            int r1 = r0.f59490c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59490c = r1
            goto L18
        L13:
            p2.a3$h r0 = new p2.a3$h
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f59489b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59490c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f59488a
            kotlin.jvm.internal.n0 r7 = (kotlin.jvm.internal.n0) r7
            l30.v.b(r9)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L5e
            goto L5b
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            l30.v.b(r9)
            kotlin.jvm.internal.n0 r9 = new kotlin.jvm.internal.n0
            r9.<init>()
            p2.n1$a r2 = kotlin.AbstractC2578n1.a.f59799a
            r9.f45123a = r2
            androidx.compose.ui.platform.h3 r2 = r7.getViewConfiguration()     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L5e
            long r4 = r2.c()     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L5e
            p2.a3$i r2 = new p2.a3$i     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L5e
            r6 = 0
            r2.<init>(r8, r9, r6)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L5e
            r0.f59488a = r9     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L5e
            r0.f59490c = r3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L5e
            java.lang.Object r7 = r7.E0(r4, r2, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L5e
            if (r7 != r1) goto L5a
            return r1
        L5a:
            r7 = r9
        L5b:
            T r7 = r7.f45123a
            return r7
        L5e:
            p2.n1$c r7 = kotlin.AbstractC2578n1.c.f59801a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.q(h5.c, h5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object r(h5.c cVar, h5.p pVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pVar = h5.p.Main;
        }
        return q(cVar, pVar, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b3, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c0, code lost:
    
        if (r0 == r2) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c0 -> B:13:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object s(h5.c r17, h5.p r18, kotlin.coroutines.Continuation<? super h5.PointerInputChange> r19) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2517a3.s(h5.c, h5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object t(h5.c cVar, h5.p pVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pVar = h5.p.Main;
        }
        return s(cVar, pVar, continuation);
    }
}
