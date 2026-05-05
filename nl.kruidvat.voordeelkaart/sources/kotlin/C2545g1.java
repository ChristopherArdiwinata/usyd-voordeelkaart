package kotlin;

import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import f70.q0;
import h5.m0;
import kotlin.AbstractC2559j0;
import kotlin.C2545g1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.z;
import n2.b2;
import u4.e;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p2.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012(\u0010\u0014\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e\u0012(\u0010\u0016\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e\u0012\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0010*\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ@\u0010!\u001a\u00020\u00122.\u0010 \u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00120\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001eH\u0096@¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+J§\u0001\u0010,\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00062(\u0010\u0014\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2(\u0010\u0016\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b,\u0010\u0019R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R8\u0010\u0014\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R8\u0010\u0016\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00102¨\u00067"}, d2 = {"Lp2/g1;", "Lp2/s0;", "Lp2/h1;", "state", "Lkotlin/Function1;", "Lh5/m0;", "", "canDrag", "Lp2/y1;", "orientation", "enabled", "Lr2/m;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lf70/o0;", "Lu4/e;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onDragStarted", "", "onDragStopped", "reverseDirection", "<init>", "(Lp2/h1;Lz30/l;Lp2/y1;ZLr2/m;ZLz30/q;Lz30/q;Z)V", "Ll6/z;", "g4", "(J)J", "h4", "Lkotlin/Function2;", "Lp2/j0$b;", "forEachDelta", "p3", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "F3", "(J)V", "Lp2/j0$d;", "event", "G3", "(Lp2/j0$d;)V", "X3", "()Z", "i4", "y1", "Lp2/h1;", "W1", "Lp2/y1;", "X1", "Z", "Y1", "Lz30/q;", "Z1", "a2", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2545g1 extends AbstractC2597s0 {

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private boolean startDragImmediately;

    /* JADX INFO: renamed from: Y1, reason: from kotlin metadata */
    private q<? super o0, ? super e, ? super Continuation<? super j0>, ? extends Object> onDragStarted;

    /* JADX INFO: renamed from: Z1, reason: from kotlin metadata */
    private q<? super o0, ? super Float, ? super Continuation<? super j0>, ? extends Object> onDragStopped;

    /* JADX INFO: renamed from: a2, reason: collision with root package name and from kotlin metadata */
    private boolean reverseDirection;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2550h1 state;

    /* JADX INFO: renamed from: p2.g1$a */
    /* JADX INFO: compiled from: Draggable.kt */
    @f(c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", f = "Draggable.kt", l = {317}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/y0;", "Ll30/j0;", "<anonymous>", "(Lp2/y0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<InterfaceC2621y0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<l<? super AbstractC2559j0.b, j0>, Continuation<? super j0>, Object> f59586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2545g1 f59587d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super l<? super AbstractC2559j0.b, j0>, ? super Continuation<? super j0>, ? extends Object> pVar, C2545g1 c2545g1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59586c = pVar;
            this.f59587d = c2545g1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(InterfaceC2621y0 interfaceC2621y0, C2545g1 c2545g1, AbstractC2559j0.b bVar) {
            interfaceC2621y0.a(C2535e1.j(c2545g1.h4(bVar.getDelta()), c2545g1.orientation));
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f59586c, this.f59587d, continuation);
            aVar.f59585b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59584a;
            if (i11 == 0) {
                v.b(obj);
                final InterfaceC2621y0 interfaceC2621y0 = (InterfaceC2621y0) this.f59585b;
                p<l<? super AbstractC2559j0.b, j0>, Continuation<? super j0>, Object> pVar = this.f59586c;
                final C2545g1 c2545g1 = this.f59587d;
                l<? super AbstractC2559j0.b, j0> lVar = new l() { // from class: p2.f1
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C2545g1.a.m(interfaceC2621y0, c2545g1, (AbstractC2559j0.b) obj2);
                    }
                };
                this.f59584a = 1;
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
        public final Object invoke(InterfaceC2621y0 interfaceC2621y0, Continuation<? super j0> continuation) {
            return ((a) create(interfaceC2621y0, continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p2.g1$b */
    /* JADX INFO: compiled from: Draggable.kt */
    @f(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1", f = "Draggable.kt", l = {326}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59589b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f59591d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f59591d = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = C2545g1.this.new b(this.f59591d, continuation);
            bVar.f59589b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59588a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f59589b;
                q qVar = C2545g1.this.onDragStarted;
                e eVarD = e.d(this.f59591d);
                this.f59588a = 1;
                if (qVar.invoke(o0Var, eVarD, this) == objF) {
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

    /* JADX INFO: renamed from: p2.g1$c */
    /* JADX INFO: compiled from: Draggable.kt */
    @f(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1", f = "Draggable.kt", l = {333}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59593b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractC2559j0.d f59595d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AbstractC2559j0.d dVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f59595d = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = C2545g1.this.new c(this.f59595d, continuation);
            cVar.f59593b = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59592a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f59593b;
                q qVar = C2545g1.this.onDragStopped;
                Float fC = kotlin.coroutines.jvm.internal.b.c(C2535e1.k(C2545g1.this.g4(this.f59595d.getVelocity()), C2545g1.this.orientation));
                this.f59592a = 1;
                if (qVar.invoke(o0Var, fC, this) == objF) {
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

    public C2545g1(InterfaceC2550h1 interfaceC2550h1, l<? super m0, Boolean> lVar, EnumC2622y1 enumC2622y1, boolean z11, r2.m mVar, boolean z12, q<? super o0, ? super e, ? super Continuation<? super j0>, ? extends Object> qVar, q<? super o0, ? super Float, ? super Continuation<? super j0>, ? extends Object> qVar2, boolean z13) {
        super(lVar, z11, mVar, enumC2622y1);
        this.state = interfaceC2550h1;
        this.orientation = enumC2622y1;
        this.startDragImmediately = z12;
        this.onDragStarted = qVar;
        this.onDragStopped = qVar2;
        this.reverseDirection = z13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long g4(long j11) {
        return z.m(j11, this.reverseDirection ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long h4(long j11) {
        return e.r(j11, this.reverseDirection ? -1.0f : 1.0f);
    }

    @Override // kotlin.AbstractC2597s0
    public void F3(long startedPosition) {
        if (!getIsAttached() || s.e(this.onDragStarted, C2535e1.f59559a)) {
            return;
        }
        k.d(y2(), null, q0.UNDISPATCHED, new b(startedPosition, null), 1, null);
    }

    @Override // kotlin.AbstractC2597s0
    public void G3(AbstractC2559j0.d event) {
        if (!getIsAttached() || s.e(this.onDragStopped, C2535e1.f59560b)) {
            return;
        }
        k.d(y2(), null, q0.UNDISPATCHED, new c(event, null), 1, null);
    }

    @Override // kotlin.AbstractC2597s0
    /* JADX INFO: renamed from: X3, reason: from getter */
    public boolean getStartDragImmediately() {
        return this.startDragImmediately;
    }

    public final void i4(InterfaceC2550h1 state, l<? super m0, Boolean> canDrag, EnumC2622y1 orientation, boolean enabled, r2.m interactionSource, boolean startDragImmediately, q<? super o0, ? super e, ? super Continuation<? super j0>, ? extends Object> onDragStarted, q<? super o0, ? super Float, ? super Continuation<? super j0>, ? extends Object> onDragStopped, boolean reverseDirection) {
        boolean z11;
        boolean z12 = true;
        if (s.e(this.state, state)) {
            z11 = false;
        } else {
            this.state = state;
            z11 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z11 = true;
        }
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z12 = z11;
        }
        this.onDragStarted = onDragStarted;
        this.onDragStopped = onDragStopped;
        this.startDragImmediately = startDragImmediately;
        Z3(canDrag, enabled, interactionSource, orientation, z12);
    }

    @Override // kotlin.AbstractC2597s0
    public Object p3(p<? super l<? super AbstractC2559j0.b, j0>, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objA = this.state.a(b2.UserInput, new a(pVar, this, null), continuation);
        return objA == q30.b.f() ? objA : j0.f45804a;
    }
}
