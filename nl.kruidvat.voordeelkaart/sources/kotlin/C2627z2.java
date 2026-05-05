package kotlin;

import androidx.compose.foundation.gestures.FlingCancellationException;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import g5.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.a0;
import l6.z;
import n2.b2;
import n2.h2;
import u4.e;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p2.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001`\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\"\u001a\u00020\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010\u0019J\u0011\u0010&\u001a\u00020\u001e*\u00020\u0015¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b(\u0010\u0019J\u0011\u0010)\u001a\u00020\u0015*\u00020\u001e¢\u0006\u0004\b)\u0010\u0017J\u0011\u0010*\u001a\u00020\u0015*\u00020\u001e¢\u0006\u0004\b*\u0010\u0017J\u0011\u0010+\u001a\u00020\u0014*\u00020\u0015¢\u0006\u0004\b+\u0010'J\u0011\u0010,\u001a\u00020\u0015*\u00020\u0015¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b.\u0010\u0019J\u0017\u0010/\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b/\u0010\u0019J \u00103\u001a\u0002022\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\nH\u0086@¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\n¢\u0006\u0004\b8\u00109J>\u0010A\u001a\u0002022\b\b\u0002\u0010;\u001a\u00020:2\"\u0010@\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020=\u0012\n\u0012\b\u0012\u0004\u0012\u0002020>\u0012\u0006\u0012\u0004\u0018\u00010?0<H\u0086@¢\u0006\u0004\bA\u0010BJ?\u0010C\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\n¢\u0006\u0004\bE\u00109R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010LR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010MR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010Z\u001a\u00020\n2\u0006\u0010X\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bY\u0010Q\u001a\u0004\bF\u00109R\u0016\u0010\\\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010*R\u0016\u0010_\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR \u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010i\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u00109¨\u0006j"}, d2 = {"Lp2/z2;", "Lp2/e2;", "Lp2/u2;", "scrollableState", "Ln2/h2;", "overscrollEffect", "Lp2/i1;", "flingBehavior", "Lp2/y1;", "orientation", "", "reverseDirection", "Lg5/b;", "nestedScrollDispatcher", "Lp2/x1;", "onScrollChangedDispatcher", "Lkotlin/Function0;", "isScrollableNodeAttached", "<init>", "(Lp2/u2;Ln2/h2;Lp2/i1;Lp2/y1;ZLg5/b;Lp2/x1;Lz30/a;)V", "Ll6/z;", "", "F", "(J)F", "E", "(J)J", "newValue", i.f21760u, "(JF)J", "Lp2/f2;", "Lu4/e;", "delta", "Lg5/g;", "source", "x", "(Lp2/f2;JI)J", "scroll", "s", i.f21753n, "(F)J", m20.a.f49006c, "G", "I", "J", "z", "(F)F", "A", "b", "initialVelocity", "isMouseWheel", "Ll30/j0;", "w", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "available", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "()Z", "Ln2/b2;", "scrollPriority", "Lkotlin/Function2;", "Lp2/v1;", "Lkotlin/coroutines/Continuation;", "", "block", "B", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(Lp2/u2;Lp2/y1;Ln2/h2;ZLp2/i1;Lg5/b;)Z", "v", "a", "Lp2/u2;", "t", "()Lp2/u2;", "setScrollableState", "(Lp2/u2;)V", "Ln2/h2;", "Lp2/i1;", "d", "Lp2/y1;", "e", "Z", "f", "Lg5/b;", "g", "Lp2/x1;", "h", "Lz30/a;", "value", "i", "isFlinging", "j", "latestScrollSource", "k", "Lp2/f2;", "outerStateScope", "p2/z2$c", "l", "Lp2/z2$c;", "nestedScrollScope", "Lkotlin/Function1;", "m", "Lz30/l;", "performScrollForOverscroll", "u", "shouldDispatchOverscroll", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2627z2 implements InterfaceC2536e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2607u2 scrollableState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private h2 overscrollEffect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2555i1 flingBehavior;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean reverseDirection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private g5.b nestedScrollDispatcher;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2618x1 onScrollChangedDispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final z30.a<Boolean> isScrollableNodeAttached;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isFlinging;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int latestScrollSource = g.INSTANCE.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2541f2 outerStateScope = C2571l2.f59754b;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final c nestedScrollScope = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final l<u4.e, u4.e> performScrollForOverscroll = new l() { // from class: p2.y2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C2627z2.y(this.f60069a, (e) obj);
        }
    };

    /* JADX INFO: renamed from: p2.z2$a */
    /* JADX INFO: compiled from: Scrollable.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollingLogic", f = "Scrollable.kt", l = {857}, m = "doFlingAnimation-QWom1Mo", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f60088b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60090d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f60088b = obj;
            this.f60090d |= Integer.MIN_VALUE;
            return C2627z2.this.c(0L, this);
        }
    }

    /* JADX INFO: renamed from: p2.z2$b */
    /* JADX INFO: compiled from: Scrollable.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", l = {890}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/v1;", "Ll30/j0;", "<anonymous>", "(Lp2/v1;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<InterfaceC2610v1, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f60093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f60095e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ m0 f60097g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f60098h;

        /* JADX INFO: renamed from: p2.z2$b$a */
        /* JADX INFO: compiled from: Scrollable.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"p2/z2$b$a", "Lp2/f2;", "", "pixels", "d", "(F)F", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC2541f2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2627z2 f60099a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC2610v1 f60100b;

            a(C2627z2 c2627z2, InterfaceC2610v1 interfaceC2610v1) {
                this.f60099a = c2627z2;
                this.f60100b = interfaceC2610v1;
            }

            @Override // kotlin.InterfaceC2541f2
            public float d(float pixels) {
                if (Math.abs(pixels) != 0.0f && !((Boolean) this.f60099a.isScrollableNodeAttached.invoke()).booleanValue()) {
                    throw new FlingCancellationException();
                }
                C2627z2 c2627z2 = this.f60099a;
                return c2627z2.z(c2627z2.G(this.f60100b.a(c2627z2.A(c2627z2.H(pixels)), g.INSTANCE.a())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m0 m0Var, long j11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60097g = m0Var;
            this.f60098h = j11;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2610v1 interfaceC2610v1, Continuation<? super j0> continuation) {
            return ((b) create(interfaceC2610v1, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = C2627z2.this.new b(this.f60097g, this.f60098h, continuation);
            bVar.f60095e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            C2627z2 c2627z2;
            m0 m0Var;
            C2627z2 c2627z22;
            long j11;
            Object objF = q30.b.f();
            int i11 = this.f60094d;
            if (i11 == 0) {
                v.b(obj);
                a aVar = new a(C2627z2.this, (InterfaceC2610v1) this.f60095e);
                c2627z2 = C2627z2.this;
                m0 m0Var2 = this.f60097g;
                long j12 = this.f60098h;
                InterfaceC2555i1 interfaceC2555i1 = c2627z2.flingBehavior;
                long j13 = m0Var2.f45122a;
                float fZ = c2627z2.z(c2627z2.F(j12));
                this.f60095e = c2627z2;
                this.f60091a = c2627z2;
                this.f60092b = m0Var2;
                this.f60093c = j13;
                this.f60094d = 1;
                Object objA = interfaceC2555i1.a(aVar, fZ, this);
                if (objA == objF) {
                    return objF;
                }
                m0Var = m0Var2;
                obj = objA;
                c2627z22 = c2627z2;
                j11 = j13;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = this.f60093c;
                m0Var = (m0) this.f60092b;
                c2627z2 = (C2627z2) this.f60091a;
                c2627z22 = (C2627z2) this.f60095e;
                v.b(obj);
            }
            m0Var.f45122a = c2627z2.L(j11, c2627z22.z(((Number) obj).floatValue()));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p2.z2$c */
    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"p2/z2$c", "Lp2/v1;", "Lu4/e;", "offset", "Lg5/g;", "source", "b", "(JI)J", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC2610v1 {
        c() {
        }

        @Override // kotlin.InterfaceC2610v1
        public long a(long offset, int source) {
            C2627z2.this.latestScrollSource = source;
            h2 h2Var = C2627z2.this.overscrollEffect;
            if (h2Var != null && C2627z2.this.u()) {
                return h2Var.f(offset, C2627z2.this.latestScrollSource, C2627z2.this.performScrollForOverscroll);
            }
            return C2627z2.this.x(C2627z2.this.outerStateScope, offset, source);
        }

        @Override // kotlin.InterfaceC2610v1
        public long b(long offset, int source) {
            return C2627z2.this.x(C2627z2.this.outerStateScope, offset, source);
        }
    }

    /* JADX INFO: renamed from: p2.z2$d */
    /* JADX INFO: compiled from: Scrollable.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", f = "Scrollable.kt", l = {833, 836, 839}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll6/z;", "velocity", "<anonymous>", "(Ll6/z;)Ll6/z;"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements p<z, Continuation<? super z>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f60102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f60103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ long f60104c;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Object c(long j11, Continuation<? super z> continuation) {
            return ((d) create(z.b(j11), continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = C2627z2.this.new d(continuation);
            dVar.f60104c = ((z) obj).getPackedValue();
            return dVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(z zVar, Continuation<? super z> continuation) {
            return c(zVar.getPackedValue(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            if (r0 != r6) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                r13 = this;
                java.lang.Object r6 = q30.b.f()
                int r0 = r13.f60103b
                r1 = 3
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L35
                if (r0 == r3) goto L2e
                if (r0 == r2) goto L25
                if (r0 != r1) goto L1d
                long r0 = r13.f60102a
                long r2 = r13.f60104c
                l30.v.b(r14)
                r7 = r2
                r3 = r0
                r0 = r14
                goto L88
            L1d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L25:
                long r2 = r13.f60102a
                long r7 = r13.f60104c
                l30.v.b(r14)
                r0 = r14
                goto L68
            L2e:
                long r3 = r13.f60104c
                l30.v.b(r14)
                r0 = r14
                goto L4c
            L35:
                l30.v.b(r14)
                long r7 = r13.f60104c
                p2.z2 r0 = kotlin.C2627z2.this
                g5.b r0 = kotlin.C2627z2.g(r0)
                r13.f60104c = r7
                r13.f60103b = r3
                java.lang.Object r0 = r0.c(r7, r13)
                if (r0 != r6) goto L4b
                goto L87
            L4b:
                r3 = r7
            L4c:
                l6.z r0 = (l6.z) r0
                long r7 = r0.getPackedValue()
                long r7 = l6.z.k(r3, r7)
                p2.z2 r0 = kotlin.C2627z2.this
                r13.f60104c = r3
                r13.f60102a = r7
                r13.f60103b = r2
                java.lang.Object r0 = r0.c(r7, r13)
                if (r0 != r6) goto L65
                goto L87
            L65:
                r11 = r7
                r7 = r3
                r2 = r11
            L68:
                l6.z r0 = (l6.z) r0
                long r9 = r0.getPackedValue()
                p2.z2 r0 = kotlin.C2627z2.this
                g5.b r0 = kotlin.C2627z2.g(r0)
                long r2 = l6.z.k(r2, r9)
                r13.f60104c = r7
                r13.f60102a = r9
                r13.f60103b = r1
                r5 = r13
                r1 = r2
                r3 = r9
                java.lang.Object r0 = r0.a(r1, r3, r5)
                if (r0 != r6) goto L88
            L87:
                return r6
            L88:
                l6.z r0 = (l6.z) r0
                long r0 = r0.getPackedValue()
                long r0 = l6.z.k(r3, r0)
                long r0 = l6.z.k(r7, r0)
                l6.z r0 = l6.z.b(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2627z2.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: p2.z2$e */
    /* JADX INFO: compiled from: Scrollable.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", f = "Scrollable.kt", l = {914}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends m implements p<InterfaceC2541f2, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60107b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC2610v1, Continuation<? super j0>, Object> f60109d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(p<? super InterfaceC2610v1, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f60109d = pVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super j0> continuation) {
            return ((e) create(interfaceC2541f2, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = C2627z2.this.new e(this.f60109d, continuation);
            eVar.f60107b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60106a;
            if (i11 == 0) {
                v.b(obj);
                C2627z2.this.outerStateScope = (InterfaceC2541f2) this.f60107b;
                p<InterfaceC2610v1, Continuation<? super j0>, Object> pVar = this.f60109d;
                c cVar = C2627z2.this.nestedScrollScope;
                this.f60106a = 1;
                if (pVar.invoke(cVar, this) == objF) {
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

    public C2627z2(InterfaceC2607u2 interfaceC2607u2, h2 h2Var, InterfaceC2555i1 interfaceC2555i1, EnumC2622y1 enumC2622y1, boolean z11, g5.b bVar, InterfaceC2618x1 interfaceC2618x1, z30.a<Boolean> aVar) {
        this.scrollableState = interfaceC2607u2;
        this.overscrollEffect = h2Var;
        this.flingBehavior = interfaceC2555i1;
        this.orientation = enumC2622y1;
        this.reverseDirection = z11;
        this.nestedScrollDispatcher = bVar;
        this.onScrollChangedDispatcher = interfaceC2618x1;
        this.isScrollableNodeAttached = aVar;
    }

    private final long E(long j11) {
        return this.orientation == EnumC2622y1.Horizontal ? z.e(j11, 0.0f, 0.0f, 1, null) : z.e(j11, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float F(long j11) {
        return this.orientation == EnumC2622y1.Horizontal ? z.h(j11) : z.i(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long L(long j11, float f11) {
        return this.orientation == EnumC2622y1.Horizontal ? z.e(j11, f11, 0.0f, 2, null) : z.e(j11, 0.0f, f11, 1, null);
    }

    private final long s(long scroll) {
        return H(z(this.scrollableState.f(z(G(scroll)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u() {
        return this.scrollableState.e() || this.scrollableState.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long x(InterfaceC2541f2 interfaceC2541f2, long j11, int i11) {
        long jD = this.nestedScrollDispatcher.d(j11, i11);
        long jP = u4.e.p(j11, jD);
        long jA = A(H(interfaceC2541f2.d(G(A(D(jP))))));
        this.onScrollChangedDispatcher.x0(jA);
        return u4.e.q(u4.e.q(jD, jA), this.nestedScrollDispatcher.b(jA, u4.e.p(jP, jA), i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e y(C2627z2 c2627z2, u4.e eVar) {
        return u4.e.d(c2627z2.x(c2627z2.outerStateScope, eVar.getPackedValue(), c2627z2.latestScrollSource));
    }

    public final long A(long j11) {
        return this.reverseDirection ? u4.e.r(j11, -1.0f) : j11;
    }

    public final Object B(b2 b2Var, p<? super InterfaceC2610v1, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objD = this.scrollableState.d(b2Var, new e(pVar, null), continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }

    public final boolean C() {
        if (this.scrollableState.b()) {
            return true;
        }
        h2 h2Var = this.overscrollEffect;
        return h2Var != null ? h2Var.g() : false;
    }

    public final long D(long j11) {
        return this.orientation == EnumC2622y1.Horizontal ? u4.e.g(j11, 0.0f, 0.0f, 1, null) : u4.e.g(j11, 0.0f, 0.0f, 2, null);
    }

    public final float G(long j11) {
        return Float.intBitsToFloat((int) (this.orientation == EnumC2622y1.Horizontal ? j11 >> 32 : j11 & 4294967295L));
    }

    public final long H(float f11) {
        if (f11 == 0.0f) {
            return u4.e.INSTANCE.c();
        }
        if (this.orientation == EnumC2622y1.Horizontal) {
            return u4.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        return u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
    }

    public final float I(long j11) {
        int i11 = (int) (4294967295L & j11);
        int i12 = (int) (j11 >> 32);
        if (((float) Math.atan2(Math.abs(Float.intBitsToFloat(i11)), Math.abs(Float.intBitsToFloat(i12)))) >= 0.7853981633974483d) {
            if (this.orientation == EnumC2622y1.Vertical) {
                return Float.intBitsToFloat(i11);
            }
            return 0.0f;
        }
        if (this.orientation == EnumC2622y1.Horizontal) {
            return Float.intBitsToFloat(i12);
        }
        return 0.0f;
    }

    public final long J(float f11) {
        return f11 == 0.0f ? z.INSTANCE.a() : this.orientation == EnumC2622y1.Horizontal ? a0.a(f11, 0.0f) : a0.a(0.0f, f11);
    }

    public final boolean K(InterfaceC2607u2 scrollableState, EnumC2622y1 orientation, h2 overscrollEffect, boolean reverseDirection, InterfaceC2555i1 flingBehavior, g5.b nestedScrollDispatcher) {
        boolean z11;
        boolean z12 = true;
        if (s.e(this.scrollableState, scrollableState)) {
            z11 = false;
        } else {
            this.scrollableState = scrollableState;
            z11 = true;
        }
        this.overscrollEffect = overscrollEffect;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z11 = true;
        }
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z12 = z11;
        }
        this.flingBehavior = flingBehavior;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        return z12;
    }

    @Override // kotlin.InterfaceC2536e2
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsFlinging() {
        return this.isFlinging;
    }

    @Override // kotlin.InterfaceC2536e2
    public long b(long scroll) {
        return this.scrollableState.b() ? u4.e.INSTANCE.c() : s(scroll);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.InterfaceC2536e2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(long r12, kotlin.coroutines.Continuation<? super l6.z> r14) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r14 instanceof kotlin.C2627z2.a
            if (r0 == 0) goto L13
            r0 = r14
            p2.z2$a r0 = (kotlin.C2627z2.a) r0
            int r1 = r0.f60090d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60090d = r1
            goto L18
        L13:
            p2.z2$a r0 = new p2.z2$a
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f60088b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f60090d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r12 = r0.f60087a
            kotlin.jvm.internal.m0 r12 = (kotlin.jvm.internal.m0) r12
            l30.v.b(r14)     // Catch: java.lang.Throwable -> L2f
            r6 = r11
            goto L5d
        L2f:
            r0 = move-exception
            r12 = r0
            r6 = r11
            goto L6c
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3b:
            l30.v.b(r14)
            kotlin.jvm.internal.m0 r7 = new kotlin.jvm.internal.m0
            r7.<init>()
            r7.f45122a = r12
            r11.isFlinging = r4
            n2.b2 r14 = n2.b2.Default     // Catch: java.lang.Throwable -> L69
            p2.z2$b r5 = new p2.z2$b     // Catch: java.lang.Throwable -> L69
            r10 = 0
            r6 = r11
            r8 = r12
            r5.<init>(r7, r8, r10)     // Catch: java.lang.Throwable -> L66
            r0.f60087a = r7     // Catch: java.lang.Throwable -> L66
            r0.f60090d = r4     // Catch: java.lang.Throwable -> L66
            java.lang.Object r12 = r11.B(r14, r5, r0)     // Catch: java.lang.Throwable -> L66
            if (r12 != r1) goto L5c
            return r1
        L5c:
            r12 = r7
        L5d:
            r6.isFlinging = r3
            long r12 = r12.f45122a
            l6.z r12 = l6.z.b(r12)
            return r12
        L66:
            r0 = move-exception
        L67:
            r12 = r0
            goto L6c
        L69:
            r0 = move-exception
            r6 = r11
            goto L67
        L6c:
            r6.isFlinging = r3
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2627z2.c(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final InterfaceC2607u2 getScrollableState() {
        return this.scrollableState;
    }

    public final boolean v() {
        return this.orientation == EnumC2622y1.Vertical;
    }

    public final Object w(long j11, boolean z11, Continuation<? super j0> continuation) {
        if (z11 && !C2571l2.h(this.flingBehavior)) {
            return j0.f45804a;
        }
        long jE = E(j11);
        d dVar = new d(null);
        h2 h2Var = this.overscrollEffect;
        if (h2Var == null || !u()) {
            Object objInvoke = dVar.invoke(z.b(jE), continuation);
            return objInvoke == q30.b.f() ? objInvoke : j0.f45804a;
        }
        Object objH = h2Var.h(jE, dVar, continuation);
        return objH == q30.b.f() ? objH : j0.f45804a;
    }

    public final float z(float f11) {
        return this.reverseDirection ? f11 * (-1) : f11;
    }
}
