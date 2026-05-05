package kotlin;

import android.view.KeyEvent;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f5.a;
import f70.o0;
import h5.PointerInputChange;
import h5.n;
import h5.q;
import java.util.List;
import kotlin.AbstractC2559j0;
import kotlin.C2603t2;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import l6.z;
import n2.a1;
import n2.b2;
import n2.h2;
import n2.q0;
import n5.a2;
import t4.m0;
import t4.n0;
import t4.s0;
import u5.g0;
import u5.i0;
import z2.k;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p2.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BO\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010\u001aJ@\u0010)\u001a\u00020\u00182.\u0010(\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00180$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180&\u0012\u0006\u0012\u0004\u0018\u00010'0#H\u0096@¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00182\u0006\u0010+\u001a\u00020 H\u0016¢\u0006\u0004\b,\u0010\u001aJ\u0017\u0010/\u001a\u00020\u00182\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b1\u00102JU\u00103\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0018H\u0016¢\u0006\u0004\b5\u0010\u001cJ\u000f\u00106\u001a\u00020\u0018H\u0016¢\u0006\u0004\b6\u0010\u001cJ\u0017\u00108\u001a\u00020\r2\u0006\u0010.\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\r2\u0006\u0010.\u001a\u000207H\u0016¢\u0006\u0004\b:\u00109J'\u0010A\u001a\u00020\u00182\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0013\u0010D\u001a\u00020\u0018*\u00020CH\u0016¢\u0006\u0004\bD\u0010ER\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010M\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u00102R\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR*\u0010m\u001a\u0016\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020\r\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR4\u0010o\u001a \b\u0001\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0&\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006t"}, d2 = {"Lp2/t2;", "Lp2/s0;", "Lf5/g;", "Ln5/a2;", "Lp2/x1;", "Lp2/u2;", "state", "Ln2/h2;", "overscrollEffect", "Lp2/i1;", "flingBehavior", "Lp2/y1;", "orientation", "", "enabled", "reverseDirection", "Lr2/m;", "interactionSource", "Lp2/x;", "bringIntoViewSpec", "<init>", "(Lp2/u2;Ln2/h2;Lp2/i1;Lp2/y1;ZZLr2/m;Lp2/x;)V", "Ll6/z;", "velocity", "Ll30/j0;", "m4", "(J)V", "k4", "()V", "r4", "o4", "i4", "Lu4/e;", "delta", "x0", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lp2/j0$b;", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "p3", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "F3", "Lp2/j0$d;", "event", "G3", "(Lp2/j0$d;)V", "X3", "()Z", "q4", "(Lp2/u2;Lp2/y1;Ln2/h2;ZZLp2/i1;Lr2/m;Lp2/x;)V", "I2", i.f21753n, "Lf5/b;", "w1", "(Landroid/view/KeyEvent;)Z", "d1", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "Lu5/i0;", "s2", "(Lu5/i0;)V", "y1", "Ln2/h2;", "W1", "Lp2/i1;", "X1", "Z", "D2", "shouldAutoInvalidate", "Lg5/b;", "Y1", "Lg5/b;", "nestedScrollDispatcher", "Lp2/g2;", "Z1", "Lp2/g2;", "scrollableContainerNode", "Lp2/h2;", "a2", "Lp2/h2;", "defaultFlingBehavior", "Lp2/z2;", "b2", "Lp2/z2;", "scrollingLogic", "Lp2/n2;", "c2", "Lp2/n2;", "nestedScrollConnection", "Lt4/m0;", "d2", "Lt4/m0;", "focusTargetModifierNode", "Lp2/a0;", "e2", "Lp2/a0;", "contentInViewNode", "", "f2", "Lz30/p;", "scrollByAction", "g2", "scrollByOffsetAction", "Lp2/r1;", "h2", "Lp2/r1;", "mouseWheelScrollingLogic", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2603t2 extends AbstractC2597s0 implements f5.g, a2, InterfaceC2618x1 {

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private InterfaceC2555i1 flingBehavior;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: Y1, reason: from kotlin metadata */
    private final g5.b nestedScrollDispatcher;

    /* JADX INFO: renamed from: Z1, reason: from kotlin metadata */
    private final C2546g2 scrollableContainerNode;

    /* JADX INFO: renamed from: a2, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2551h2 defaultFlingBehavior;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final C2627z2 scrollingLogic;

    /* JADX INFO: renamed from: c2, reason: collision with root package name and from kotlin metadata */
    private final C2579n2 nestedScrollConnection;

    /* JADX INFO: renamed from: d2, reason: collision with root package name and from kotlin metadata */
    private final m0 focusTargetModifierNode;

    /* JADX INFO: renamed from: e2, reason: collision with root package name and from kotlin metadata */
    private final C2514a0 contentInViewNode;

    /* JADX INFO: renamed from: f2, reason: collision with root package name and from kotlin metadata */
    private p<? super Float, ? super Float, Boolean> scrollByAction;

    /* JADX INFO: renamed from: g2, reason: collision with root package name and from kotlin metadata */
    private p<? super u4.e, ? super Continuation<? super u4.e>, ? extends Object> scrollByOffsetAction;

    /* JADX INFO: renamed from: h2, reason: collision with root package name and from kotlin metadata */
    private C2594r1 mouseWheelScrollingLogic;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private h2 overscrollEffect;

    /* JADX INFO: renamed from: p2.t2$a */
    /* JADX INFO: compiled from: Scrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", f = "Scrollable.kt", l = {371}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/v1;", "Ll30/j0;", "<anonymous>", "(Lp2/v1;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<InterfaceC2610v1, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<l<? super AbstractC2559j0.b, j0>, Continuation<? super j0>, Object> f60027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2627z2 f60028d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super l<? super AbstractC2559j0.b, j0>, ? super Continuation<? super j0>, ? extends Object> pVar, C2627z2 c2627z2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60027c = pVar;
            this.f60028d = c2627z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(InterfaceC2610v1 interfaceC2610v1, C2627z2 c2627z2, AbstractC2559j0.b bVar) {
            interfaceC2610v1.a(u4.e.r(c2627z2.D(bVar.getDelta()), bVar.getIsIndirectPointerEvent() ? -1.0f : 1.0f), g5.g.INSTANCE.b());
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f60027c, this.f60028d, continuation);
            aVar.f60026b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60025a;
            if (i11 == 0) {
                v.b(obj);
                final InterfaceC2610v1 interfaceC2610v1 = (InterfaceC2610v1) this.f60026b;
                p<l<? super AbstractC2559j0.b, j0>, Continuation<? super j0>, Object> pVar = this.f60027c;
                final C2627z2 c2627z2 = this.f60028d;
                l<? super AbstractC2559j0.b, j0> lVar = new l() { // from class: p2.s2
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C2603t2.a.m(interfaceC2610v1, c2627z2, (AbstractC2559j0.b) obj2);
                    }
                };
                this.f60025a = 1;
                if (pVar.invoke(lVar, this) == objF) {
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

        @Override // z30.p
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2610v1 interfaceC2610v1, Continuation<? super j0> continuation) {
            return ((a) create(interfaceC2610v1, continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p2.t2$b */
    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.a implements p<z, Continuation<? super j0>, Object> {
        b(Object obj) {
            super(2, obj, C2603t2.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4);
        }

        public final Object a(long j11, Continuation<? super j0> continuation) {
            return C2603t2.l4((C2603t2) this.f45098a, j11, continuation);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(z zVar, Continuation<? super j0> continuation) {
            return a(zVar.getPackedValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: p2.t2$c */
    /* JADX INFO: compiled from: Scrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", f = "Scrollable.kt", l = {395}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2559j0.d f60030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2603t2 f60031c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AbstractC2559j0.d dVar, C2603t2 c2603t2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f60030b = dVar;
            this.f60031c = c2603t2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f60030b, this.f60031c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60029a;
            if (i11 == 0) {
                v.b(obj);
                float f11 = this.f60030b.getIsIndirectPointerEvent() ? -1.0f : 1.0f;
                C2627z2 c2627z2 = this.f60031c.scrollingLogic;
                long jM = z.m(this.f60030b.getVelocity(), f11);
                this.f60029a = 1;
                if (c2627z2.w(jM, false, this) == objF) {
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

    /* JADX INFO: renamed from: p2.t2$d */
    /* JADX INFO: compiled from: Scrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", f = "Scrollable.kt", l = {532}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60032a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f60034c;

        /* JADX INFO: renamed from: p2.t2$d$a */
        /* JADX INFO: compiled from: Scrollable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", f = "Scrollable.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/v1;", "Ll30/j0;", "<anonymous>", "(Lp2/v1;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<InterfaceC2610v1, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60035a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f60036b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f60037c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j11, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60037c = j11;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2610v1 interfaceC2610v1, Continuation<? super j0> continuation) {
                return ((a) create(interfaceC2610v1, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f60037c, continuation);
                aVar.f60036b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f60035a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                ((InterfaceC2610v1) this.f60036b).b(this.f60037c, g5.g.INSTANCE.b());
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60034c = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2603t2.this.new d(this.f60034c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60032a;
            if (i11 == 0) {
                v.b(obj);
                C2627z2 c2627z2 = C2603t2.this.scrollingLogic;
                b2 b2Var = b2.UserInput;
                a aVar = new a(this.f60034c, null);
                this.f60032a = 1;
                if (c2627z2.B(b2Var, aVar, this) == objF) {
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

    /* JADX INFO: renamed from: p2.t2$e */
    /* JADX INFO: compiled from: Scrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.ScrollableNode$onWheelScrollStopped$1", f = "Scrollable.kt", l = {404}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60038a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f60040c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j11, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f60040c = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2603t2.this.new e(this.f60040c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60038a;
            if (i11 == 0) {
                v.b(obj);
                C2627z2 c2627z2 = C2603t2.this.scrollingLogic;
                long j11 = this.f60040c;
                this.f60038a = 1;
                if (c2627z2.w(j11, true, this) == objF) {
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

    /* JADX INFO: renamed from: p2.t2$f */
    /* JADX INFO: compiled from: Scrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", f = "Scrollable.kt", l = {575}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60041a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f60043c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f60044d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(float f11, float f12, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f60043c = f11;
            this.f60044d = f12;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2603t2.this.new f(this.f60043c, this.f60044d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60041a;
            if (i11 == 0) {
                v.b(obj);
                C2627z2 c2627z2 = C2603t2.this.scrollingLogic;
                float f11 = this.f60043c;
                float f12 = this.f60044d;
                long jE = u4.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L));
                this.f60041a = 1;
                if (C2571l2.n(c2627z2, jE, this) == objF) {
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

    /* JADX INFO: renamed from: p2.t2$g */
    /* JADX INFO: compiled from: Scrollable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", l = {579}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu4/e;", "offset", "<anonymous>", "(Lu4/e;)Lu4/e;"}, k = 3, mv = {2, 0, 0})
    static final class g extends m implements p<u4.e, Continuation<? super u4.e>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f60046b;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Object c(long j11, Continuation<? super u4.e> continuation) {
            return ((g) create(u4.e.d(j11), continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = C2603t2.this.new g(continuation);
            gVar.f60046b = ((u4.e) obj).getPackedValue();
            return gVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(u4.e eVar, Continuation<? super u4.e> continuation) {
            return c(eVar.getPackedValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60045a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            long j11 = this.f60046b;
            C2627z2 c2627z2 = C2603t2.this.scrollingLogic;
            this.f60045a = 1;
            Object objN = C2571l2.n(c2627z2, j11, this);
            return objN == objF ? objF : objN;
        }
    }

    public C2603t2(InterfaceC2607u2 interfaceC2607u2, h2 h2Var, InterfaceC2555i1 interfaceC2555i1, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, r2.m mVar, InterfaceC2616x interfaceC2616x) {
        super(C2571l2.f(), z11, mVar, enumC2622y1);
        this.overscrollEffect = h2Var;
        this.flingBehavior = interfaceC2555i1;
        g5.b bVar = new g5.b();
        this.nestedScrollDispatcher = bVar;
        this.scrollableContainerNode = (C2546g2) Z2(new C2546g2(z11));
        InterfaceC2551h2 interfaceC2551h2A = C2619x2.a();
        this.defaultFlingBehavior = interfaceC2551h2A;
        h2 h2Var2 = this.overscrollEffect;
        InterfaceC2555i1 interfaceC2555i12 = this.flingBehavior;
        C2627z2 c2627z2 = new C2627z2(interfaceC2607u2, h2Var2, interfaceC2555i12 == null ? interfaceC2551h2A : interfaceC2555i12, enumC2622y1, z12, bVar, this, new z30.a() { // from class: p2.o2
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C2603t2.n4(this.f59812a));
            }
        });
        this.scrollingLogic = c2627z2;
        C2579n2 c2579n2 = new C2579n2(c2627z2, z11);
        this.nestedScrollConnection = c2579n2;
        this.focusTargetModifierNode = (m0) Z2(n0.b(s0.INSTANCE.b(), null, 2, null));
        C2514a0 c2514a0 = (C2514a0) Z2(new C2514a0(enumC2622y1, c2627z2, z12, interfaceC2616x, new z30.a() { // from class: p2.p2
            @Override // z30.a
            public final Object invoke() {
                return C2603t2.j4(this.f59815a);
            }
        }));
        this.contentInViewNode = c2514a0;
        Z2(g5.f.c(c2579n2, bVar));
        Z2(new k(c2514a0));
        if (q0.isKeepInViewFocusObservationChangeEnabled) {
            return;
        }
        Z2(new a1(new l() { // from class: p2.q2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2603t2.f4(this.f59906a, (InterfaceC2371a0) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f4(C2603t2 c2603t2, InterfaceC2371a0 interfaceC2371a0) {
        c2603t2.contentInViewNode.t3(interfaceC2371a0);
        return j0.f45804a;
    }

    private final void i4() {
        this.scrollByAction = null;
        this.scrollByOffsetAction = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.g j4(C2603t2 c2603t2) {
        return n0.c(c2603t2.focusTargetModifierNode);
    }

    private final void k4() {
        if (this.mouseWheelScrollingLogic == null) {
            this.mouseWheelScrollingLogic = new C2594r1(this.scrollingLogic, C2604u.a(this), new b(this), n5.k.m(this));
        }
        C2594r1 c2594r1 = this.mouseWheelScrollingLogic;
        if (c2594r1 != null) {
            c2594r1.y(y2());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object l4(C2603t2 c2603t2, long j11, Continuation continuation) {
        c2603t2.m4(j11);
        return j0.f45804a;
    }

    private final void m4(long velocity) {
        f70.k.d(this.nestedScrollDispatcher.e(), null, null, new e(velocity, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n4(C2603t2 c2603t2) {
        return c2603t2.getIsAttached();
    }

    private final void o4() {
        this.scrollByAction = new p() { // from class: p2.r2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C2603t2.p4(this.f59965a, ((Float) obj).floatValue(), ((Float) obj2).floatValue()));
            }
        };
        this.scrollByOffsetAction = new g(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p4(C2603t2 c2603t2, float f11, float f12) {
        f70.k.d(c2603t2.y2(), null, null, c2603t2.new f(f11, f12, null), 3, null);
        return true;
    }

    private final void r4() {
        if (getIsAttached()) {
            this.defaultFlingBehavior.b(n5.k.m(this));
        }
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // kotlin.AbstractC2597s0
    public void G3(AbstractC2559j0.d event) {
        f70.k.d(this.nestedScrollDispatcher.e(), null, null, new c(event, this, null), 3, null);
    }

    @Override // n5.j, n5.w1
    public void H() {
        E1();
        r4();
        C2594r1 c2594r1 = this.mouseWheelScrollingLogic;
        if (c2594r1 != null) {
            c2594r1.D(n5.k.m(this));
        }
    }

    @Override // o4.m.c
    public void I2() {
        r4();
        C2594r1 c2594r1 = this.mouseWheelScrollingLogic;
        if (c2594r1 != null) {
            c2594r1.D(n5.k.m(this));
        }
    }

    @Override // kotlin.AbstractC2597s0
    /* JADX INFO: renamed from: X3 */
    public boolean getStartDragImmediately() {
        return this.scrollingLogic.C();
    }

    @Override // f5.g
    public boolean d1(KeyEvent event) {
        return false;
    }

    @Override // kotlin.AbstractC2597s0, n5.w1
    public void h0(n pointerEvent, h5.p pass, long bounds) {
        List<PointerInputChange> listC = pointerEvent.c();
        int size = listC.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                break;
            }
            if (t3().invoke(h5.m0.f(listC.get(i11).getType())).booleanValue()) {
                super.h0(pointerEvent, pass, bounds);
                break;
            }
            i11++;
        }
        if (getEnabled()) {
            if (pass == h5.p.Initial && q.i(pointerEvent.getType(), q.INSTANCE.f())) {
                k4();
            }
            C2594r1 c2594r1 = this.mouseWheelScrollingLogic;
            if (c2594r1 != null) {
                c2594r1.x(pointerEvent, pass, bounds);
            }
        }
    }

    @Override // kotlin.AbstractC2597s0
    public Object p3(p<? super l<? super AbstractC2559j0.b, j0>, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        C2627z2 c2627z2 = this.scrollingLogic;
        Object objB = c2627z2.B(b2.UserInput, new a(pVar, c2627z2, null), continuation);
        return objB == q30.b.f() ? objB : j0.f45804a;
    }

    public final void q4(InterfaceC2607u2 state, EnumC2622y1 orientation, h2 overscrollEffect, boolean enabled, boolean reverseDirection, InterfaceC2555i1 flingBehavior, r2.m interactionSource, InterfaceC2616x bringIntoViewSpec) {
        boolean z11;
        if (getEnabled() != enabled) {
            this.nestedScrollConnection.a(enabled);
            this.scrollableContainerNode.a3(enabled);
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z12 = z11;
        boolean zK = this.scrollingLogic.K(state, orientation, overscrollEffect, reverseDirection, flingBehavior == null ? this.defaultFlingBehavior : flingBehavior, this.nestedScrollDispatcher);
        this.contentInViewNode.x3(orientation, reverseDirection, bringIntoViewSpec);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        Z3(C2571l2.f(), enabled, interactionSource, this.scrollingLogic.v() ? EnumC2622y1.Vertical : EnumC2622y1.Horizontal, zK);
        if (z12) {
            i4();
            n5.b2.b(this);
        }
    }

    @Override // n5.a2
    public void s2(i0 i0Var) {
        if (getEnabled() && (this.scrollByAction == null || this.scrollByOffsetAction == null)) {
            o4();
        }
        p<? super Float, ? super Float, Boolean> pVar = this.scrollByAction;
        if (pVar != null) {
            g0.T(i0Var, null, pVar, 1, null);
        }
        p<? super u4.e, ? super Continuation<? super u4.e>, ? extends Object> pVar2 = this.scrollByOffsetAction;
        if (pVar2 != null) {
            g0.U(i0Var, pVar2);
        }
    }

    @Override // f5.g
    public boolean w1(KeyEvent event) {
        long jE;
        if (!getEnabled()) {
            return false;
        }
        long jA = f5.d.a(event);
        a.Companion companion = f5.a.INSTANCE;
        if ((!f5.a.G(jA, companion.w()) && !f5.a.G(f5.d.a(event), companion.x())) || !f5.c.e(f5.d.b(event), f5.c.INSTANCE.a()) || f5.d.e(event)) {
            return false;
        }
        if (this.scrollingLogic.v()) {
            int viewportSize = (int) (this.contentInViewNode.getViewportSize() & 4294967295L);
            jE = u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f5.a.G(f5.d.a(event), companion.x()) ? viewportSize : -viewportSize)) & 4294967295L));
        } else {
            int viewportSize2 = (int) (this.contentInViewNode.getViewportSize() >> 32);
            jE = u4.e.e((((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f5.a.G(f5.d.a(event), companion.x()) ? viewportSize2 : -viewportSize2)) << 32));
        }
        f70.k.d(y2(), null, null, new d(jE, null), 3, null);
        return true;
    }

    @Override // kotlin.InterfaceC2618x1
    public void x0(long delta) {
        if (getIsAttached()) {
            n5.k.e(this, delta);
        }
    }

    @Override // kotlin.AbstractC2597s0
    public void F3(long startedPosition) {
    }
}
