package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import i2.a0;
import i2.k;
import kotlin.C2588q;
import kotlin.C3835g3;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.s;
import l30.v;
import l30.z;
import m20.a;
import n2.b2;
import n2.c2;
import z30.l;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: renamed from: p2.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\b\n*\u0001u\b\u0007\u0018\u0000 )*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0004\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\b\b\u0002\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0087@¢\u0006\u0004\b\u0017\u0010\u0018JJ\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192.\u0010\u001e\u001a*\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 JX\u0010\"\u001a\u00020\u00132\u0006\u0010\n\u001a\u00028\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u001924\u0010\u001e\u001a0\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00020!H\u0086@¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rH\u0000¢\u0006\u0004\b%\u0010&R.\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R.\u00100\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00068\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R(\u00108\u001a\b\u0012\u0004\u0012\u00020\r018\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R<\u0010C\u001a\b\u0012\u0004\u0012\u00020\r092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r098\u0006@@X\u0087.¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\bA\u0010B\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R<\u0010L\u001a\b\u0012\u0004\u0012\u00020\r0D2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0D8\u0006@@X\u0087.¢\u0006\u0018\n\u0004\bE\u0010F\u0012\u0004\bK\u0010B\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR+\u0010W\u001a\u00028\u00002\u0006\u0010Q\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010\u0005R+\u0010[\u001a\u00028\u00002\u0006\u0010Q\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010S\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010\u0005R\u001b\u0010\n\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010UR+\u0010c\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\r8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010_\u001a\u0004\b`\u0010\u000f\"\u0004\ba\u0010bR!\u0010f\u001a\u00020\r8GX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010]\u0012\u0004\be\u0010B\u001a\u0004\bd\u0010\u000fR+\u0010j\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010_\u001a\u0004\bh\u0010\u000f\"\u0004\bi\u0010bR/\u0010n\u001a\u0004\u0018\u00018\u00002\b\u0010Q\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bk\u0010S\u001a\u0004\bl\u0010U\"\u0004\bm\u0010\u0005R7\u0010t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010S\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0014\u0010w\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010vR\u001a\u0010{\u001a\u00020\u00078@X\u0080\u0004¢\u0006\f\u0012\u0004\bz\u0010B\u001a\u0004\bx\u0010yR\u0011\u0010}\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b|\u0010y¨\u0006~"}, d2 = {"Lp2/q;", "T", "", "initialValue", "<init>", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "", "confirmValueChange", "(Ljava/lang/Object;Lz30/l;)V", "targetValue", "R", "(Ljava/lang/Object;)Z", "", "E", "()F", "Lp2/z0;", "newAnchors", "newTarget", "Ll30/j0;", a.f49005b, "(Lp2/z0;Ljava/lang/Object;)V", "velocity", i.f21752m, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln2/b2;", "dragPriority", "Lkotlin/Function3;", "Lp2/a;", "Lkotlin/coroutines/Continuation;", "block", "k", "(Ln2/b2;Lz30/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "j", "(Ljava/lang/Object;Ln2/b2;Lz30/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "C", "(F)F", "a", "Lz30/l;", "p", "()Lz30/l;", "setConfirmValueChange$foundation", "(Lz30/l;)V", "b", "v", i.f21760u, "positionalThreshold", "Lkotlin/Function0;", "c", "Lz30/a;", "A", "()Lz30/a;", "O", "(Lz30/a;)V", "velocityThreshold", "Li2/k;", "value", "d", "Li2/k;", "x", "()Li2/k;", "N", "(Li2/k;)V", "getSnapAnimationSpec$annotations", "()V", "snapAnimationSpec", "Li2/a0;", "e", "Li2/a0;", "r", "()Li2/a0;", i.f21753n, "(Li2/a0;)V", "getDecayAnimationSpec$annotations", "decayAnimationSpec", "Ln2/c2;", "f", "Ln2/c2;", "dragMutex", "<set-?>", "g", "Lz3/i2;", "q", "()Ljava/lang/Object;", "G", "currentValue", "h", "w", "M", "settledValue", "i", "Lz3/t5;", "y", "Lz3/f2;", "u", "K", "(F)V", "offset", "getProgress", "getProgress$annotations", "progress", "l", "t", "J", "lastVelocity", "m", "s", "I", "dragTarget", "n", "o", "()Lp2/z0;", "F", "(Lp2/z0;)V", "anchors", "p2/q$e", "Lp2/q$e;", "anchoredDragScope", "z", "()Z", "getUsePreModifierChangeBehavior$foundation$annotations", "usePreModifierChangeBehavior", "B", "isAnimationRunning", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2588q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private l<? super T, Boolean> confirmValueChange;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public l<? super Float, Float> positionalThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public z30.a<Float> velocityThreshold;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public k<Float> snapAnimationSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public a0<Float> decayAnimationSpec;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final c2 dragMutex;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 settledValue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 targetValue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 offset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 progress;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 lastVelocity;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 dragTarget;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 anchors;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final e anchoredDragScope;

    /* JADX INFO: renamed from: p2.q$b */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", l = {1128}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2588q<T> f59833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2513a, InterfaceC2625z0<T>, Continuation<? super j0>, Object> f59834c;

        /* JADX INFO: renamed from: p2.q$b$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", l = {1129}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lp2/z0;", "latestAnchors", "Ll30/j0;", "<anonymous>", "(Lp2/z0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<InterfaceC2625z0<T>, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59835a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f59836b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ q<InterfaceC2513a, InterfaceC2625z0<T>, Continuation<? super j0>, Object> f59837c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2588q<T> f59838d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(q<? super InterfaceC2513a, ? super InterfaceC2625z0<T>, ? super Continuation<? super j0>, ? extends Object> qVar, C2588q<T> c2588q, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59837c = qVar;
                this.f59838d = c2588q;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2625z0<T> interfaceC2625z0, Continuation<? super j0> continuation) {
                return ((a) create(interfaceC2625z0, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f59837c, this.f59838d, continuation);
                aVar.f59836b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f59835a;
                if (i11 == 0) {
                    v.b(obj);
                    InterfaceC2625z0<T> interfaceC2625z0 = (InterfaceC2625z0) this.f59836b;
                    q<InterfaceC2513a, InterfaceC2625z0<T>, Continuation<? super j0>, Object> qVar = this.f59837c;
                    e eVar = ((C2588q) this.f59838d).anchoredDragScope;
                    this.f59835a = 1;
                    if (qVar.invoke(eVar, interfaceC2625z0, this) == objF) {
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
        b(C2588q<T> c2588q, q<? super InterfaceC2513a, ? super InterfaceC2625z0<T>, ? super Continuation<? super j0>, ? extends Object> qVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f59833b = c2588q;
            this.f59834c = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2625z0 l(C2588q c2588q) {
            return c2588q.o();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new b(this.f59833b, this.f59834c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59832a;
            if (i11 == 0) {
                v.b(obj);
                final C2588q<T> c2588q = this.f59833b;
                z30.a aVar = new z30.a() { // from class: p2.r
                    @Override // z30.a
                    public final Object invoke() {
                        return C2588q.b.l(c2588q);
                    }
                };
                a aVar2 = new a(this.f59834c, this.f59833b, null);
                this.f59832a = 1;
                if (C2553i.B(aVar, aVar2, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            T tB = this.f59833b.o().b(this.f59833b.u());
            if (tB != null) {
                if (Math.abs(this.f59833b.u() - this.f59833b.o().c(tB)) < 0.5f && this.f59833b.p().invoke(tB).booleanValue()) {
                    this.f59833b.M(tB);
                    this.f59833b.G(tB);
                }
            }
            return j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((b) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p2.q$c */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {1173}, m = "anchoredDrag", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f59839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2588q<T> f59840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59841c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C2588q<T> c2588q, Continuation<? super c> continuation) {
            super(continuation);
            this.f59840b = c2588q;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59839a = obj;
            this.f59841c |= Integer.MIN_VALUE;
            return this.f59840b.j(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: p2.q$d */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", l = {1175}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2588q<T> f59843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f59844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ r<InterfaceC2513a, InterfaceC2625z0<T>, T, Continuation<? super j0>, Object> f59845d;

        /* JADX INFO: renamed from: p2.q$d$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", l = {1177}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Ll30/s;", "Lp2/z0;", "<destruct>", "Ll30/j0;", "<anonymous>", "(Ll30/s;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<s<? extends InterfaceC2625z0<T>, ? extends T>, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59846a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f59847b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r<InterfaceC2513a, InterfaceC2625z0<T>, T, Continuation<? super j0>, Object> f59848c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2588q<T> f59849d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(r<? super InterfaceC2513a, ? super InterfaceC2625z0<T>, ? super T, ? super Continuation<? super j0>, ? extends Object> rVar, C2588q<T> c2588q, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59848c = rVar;
                this.f59849d = c2588q;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s<? extends InterfaceC2625z0<T>, ? extends T> sVar, Continuation<? super j0> continuation) {
                return ((a) create(sVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f59848c, this.f59849d, continuation);
                aVar.f59847b = obj;
                return aVar;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to p2.q$d$a for r5v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r5.f59846a
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    l30.v.b(r6)
                    goto L39
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L17:
                    l30.v.b(r6)
                    java.lang.Object r6 = r5.f59847b
                    l30.s r6 = (l30.s) r6
                    java.lang.Object r1 = r6.a()
                    p2.z0 r1 = (kotlin.InterfaceC2625z0) r1
                    java.lang.Object r6 = r6.b()
                    z30.r<p2.a, p2.z0<T>, T, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r3 = r5.f59848c
                    p2.q<T> r4 = r5.f59849d
                    p2.q$e r4 = kotlin.C2588q.d(r4)
                    r5.f59846a = r2
                    java.lang.Object r6 = r3.f(r4, r1, r6, r5)
                    if (r6 != r0) goto L39
                    return r0
                L39:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2588q.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(C2588q<T> c2588q, T t11, r<? super InterfaceC2513a, ? super InterfaceC2625z0<T>, ? super T, ? super Continuation<? super j0>, ? extends Object> rVar, Continuation<? super d> continuation) {
            super(1, continuation);
            this.f59843b = c2588q;
            this.f59844c = t11;
            this.f59845d = rVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final s l(C2588q c2588q) {
            return z.a(c2588q.o(), c2588q.y());
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new d(this.f59843b, this.f59844c, this.f59845d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59842a;
            if (i11 == 0) {
                v.b(obj);
                this.f59843b.I(this.f59844c);
                final C2588q<T> c2588q = this.f59843b;
                z30.a aVar = new z30.a() { // from class: p2.s
                    @Override // z30.a
                    public final Object invoke() {
                        return C2588q.d.l(c2588q);
                    }
                };
                a aVar2 = new a(this.f59845d, this.f59843b, null);
                this.f59842a = 1;
                if (C2553i.B(aVar, aVar2, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            if (this.f59843b.p().invoke(this.f59844c).booleanValue()) {
                ((C2588q) this.f59843b).anchoredDragScope.a(this.f59843b.o().c(this.f59844c), this.f59843b.t());
                this.f59843b.M(this.f59844c);
                this.f59843b.G(this.f59844c);
            }
            return j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((d) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p2.q$e */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"p2/q$e", "Lp2/a;", "", "newOffset", "lastKnownVelocity", "Ll30/j0;", "a", "(FF)V", "", "isMovingForward", "d", "(Z)V", "c", "Ljava/lang/Object;", "getLeftBound", "()Ljava/lang/Object;", "setLeftBound", "(Ljava/lang/Object;)V", "leftBound", "b", "getRightBound", "setRightBound", "rightBound", "F", "getDistance", "()F", "setDistance", "(F)V", "distance", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements InterfaceC2513a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private T leftBound;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private T rightBound;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float distance = Float.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2588q<T> f59853d;

        e(C2588q<T> c2588q) {
            this.f59853d = c2588q;
        }

        @Override // kotlin.InterfaceC2513a
        public void a(float newOffset, float lastKnownVelocity) {
            float fU = this.f59853d.u();
            this.f59853d.K(newOffset);
            this.f59853d.J(lastKnownVelocity);
            if (Float.isNaN(fU)) {
                return;
            }
            d(newOffset >= fU);
        }

        public final void c(boolean isMovingForward) {
            if (this.f59853d.u() == this.f59853d.o().c(this.f59853d.q())) {
                T tA = this.f59853d.o().a(this.f59853d.u() + (isMovingForward ? 1.0f : -1.0f), isMovingForward);
                if (tA == null) {
                    tA = this.f59853d.q();
                }
                if (isMovingForward) {
                    this.leftBound = this.f59853d.q();
                    this.rightBound = tA;
                } else {
                    this.leftBound = tA;
                    this.rightBound = this.f59853d.q();
                }
            } else {
                T tA2 = this.f59853d.o().a(this.f59853d.u(), false);
                if (tA2 == null) {
                    tA2 = this.f59853d.q();
                }
                T tA3 = this.f59853d.o().a(this.f59853d.u(), true);
                if (tA3 == null) {
                    tA3 = this.f59853d.q();
                }
                this.leftBound = tA2;
                this.rightBound = tA3;
            }
            InterfaceC2625z0<T> interfaceC2625z0O = this.f59853d.o();
            T t11 = this.leftBound;
            kotlin.jvm.internal.s.f(t11);
            float fC = interfaceC2625z0O.c(t11);
            InterfaceC2625z0<T> interfaceC2625z0O2 = this.f59853d.o();
            T t12 = this.rightBound;
            kotlin.jvm.internal.s.f(t12);
            this.distance = Math.abs(fC - interfaceC2625z0O2.c(t12));
        }

        public final void d(boolean isMovingForward) {
            c(isMovingForward);
            if (Math.abs(this.f59853d.u() - this.f59853d.o().c(this.f59853d.q())) >= this.distance / 2.0f) {
                T tQ = isMovingForward ? this.rightBound : this.leftBound;
                if (tQ == null) {
                    tQ = this.f59853d.q();
                }
                if (((Boolean) this.f59853d.p().invoke(tQ)).booleanValue()) {
                    this.f59853d.G(tQ);
                }
            }
        }
    }

    public C2588q(T t11) {
        this.confirmValueChange = new l() { // from class: p2.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2588q.n(obj));
            }
        };
        this.dragMutex = new c2();
        this.currentValue = C3886n5.e(t11, null, 2, null);
        this.settledValue = C3886n5.e(t11, null, 2, null);
        this.targetValue = C3837g5.e(new z30.a() { // from class: p2.o
            @Override // z30.a
            public final Object invoke() {
                return C2588q.Q(this.f59808a);
            }
        });
        this.offset = C3835g3.a(Float.NaN);
        this.progress = C3837g5.d(C3837g5.r(), new z30.a() { // from class: p2.p
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(C2588q.D(this.f59813a));
            }
        });
        this.lastVelocity = C3835g3.a(0.0f);
        this.dragTarget = C3886n5.e(null, null, 2, null);
        this.anchors = C3886n5.e(C2553i.A(), null, 2, null);
        this.anchoredDragScope = new e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float D(C2588q c2588q) {
        float fC = c2588q.o().c(c2588q.w());
        float fC2 = c2588q.o().c(c2588q.y()) - fC;
        float fAbs = Math.abs(fC2);
        if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
            return 1.0f;
        }
        float fE = (c2588q.E() - fC) / fC2;
        if (fE < 1.0E-6f) {
            return 0.0f;
        }
        if (fE > 0.999999f) {
            return 1.0f;
        }
        return fE;
    }

    private final void F(InterfaceC2625z0<T> interfaceC2625z0) {
        this.anchors.setValue(interfaceC2625z0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(T t11) {
        this.currentValue.setValue(t11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(T t11) {
        this.dragTarget.setValue(t11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(float f11) {
        this.lastVelocity.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(float f11) {
        this.offset.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(T t11) {
        this.settledValue.setValue(t11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object Q(C2588q c2588q) {
        Object objS = c2588q.s();
        if (objS != null) {
            return objS;
        }
        if (Float.isNaN(c2588q.u())) {
            return c2588q.q();
        }
        T tB = c2588q.o().b(c2588q.u());
        return tB == null ? c2588q.q() : tB;
    }

    private final boolean R(T targetValue) {
        c2 c2Var = this.dragMutex;
        boolean zG = c2Var.g();
        if (!zG) {
            return zG;
        }
        try {
            e eVar = this.anchoredDragScope;
            float fC = o().c(targetValue);
            if (!Float.isNaN(fC)) {
                InterfaceC2513a.b(eVar, fC, 0.0f, 2, null);
                I(null);
            }
            G(targetValue);
            M(targetValue);
            c2Var.i();
            return zG;
        } catch (Throwable th2) {
            c2Var.i();
            throw th2;
        }
    }

    public static /* synthetic */ Object l(C2588q c2588q, Object obj, b2 b2Var, r rVar, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            b2Var = b2.Default;
        }
        return c2588q.j(obj, b2Var, rVar, continuation);
    }

    public static /* synthetic */ Object m(C2588q c2588q, b2 b2Var, q qVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            b2Var = b2.Default;
        }
        return c2588q.k(b2Var, qVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(Object obj) {
        return true;
    }

    private final T s() {
        return this.dragTarget.getValue();
    }

    public final z30.a<Float> A() {
        z30.a<Float> aVar = this.velocityThreshold;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.s.y("velocityThreshold");
        return null;
    }

    public final boolean B() {
        return s() != null;
    }

    public final float C(float delta) {
        return f40.k.m((Float.isNaN(u()) ? 0.0f : u()) + delta, o().e(), o().f());
    }

    public final float E() {
        if (Float.isNaN(u())) {
            s2.e.c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return u();
    }

    public final void H(a0<Float> a0Var) {
        this.decayAnimationSpec = a0Var;
    }

    public final void L(l<? super Float, Float> lVar) {
        this.positionalThreshold = lVar;
    }

    public final void N(k<Float> kVar) {
        this.snapAnimationSpec = kVar;
    }

    public final void O(z30.a<Float> aVar) {
        this.velocityThreshold = aVar;
    }

    @l30.e
    public final Object P(float f11, Continuation<? super Float> continuation) {
        if (!z()) {
            s2.e.a("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
        }
        T tQ = q();
        Object objZ = C2553i.z(o(), E(), f11, v(), A());
        return this.confirmValueChange.invoke(objZ).booleanValue() ? C2553i.x(this, objZ, f11, null, null, continuation, 12, null) : C2553i.x(this, tQ, f11, null, null, continuation, 12, null);
    }

    public final void S(InterfaceC2625z0<T> newAnchors, T newTarget) {
        if (kotlin.jvm.internal.s.e(o(), newAnchors)) {
            return;
        }
        F(newAnchors);
        if (R(newTarget)) {
            return;
        }
        I(newTarget);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(T r6, n2.b2 r7, z30.r<? super kotlin.InterfaceC2513a, ? super kotlin.InterfaceC2625z0<T>, ? super T, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof kotlin.C2588q.c
            if (r0 == 0) goto L13
            r0 = r9
            p2.q$c r0 = (kotlin.C2588q.c) r0
            int r1 = r0.f59841c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59841c = r1
            goto L18
        L13:
            p2.q$c r0 = new p2.q$c
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f59839a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59841c
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r9)     // Catch: java.lang.Throwable -> L2a
            goto L51
        L2a:
            r6 = move-exception
            goto L55
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            l30.v.b(r9)
            p2.z0 r9 = r5.o()
            boolean r9 = r9.d(r6)
            if (r9 == 0) goto L59
            n2.c2 r9 = r5.dragMutex     // Catch: java.lang.Throwable -> L2a
            p2.q$d r2 = new p2.q$d     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r5, r6, r8, r4)     // Catch: java.lang.Throwable -> L2a
            r0.f59841c = r3     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r6 = r9.d(r7, r2, r0)     // Catch: java.lang.Throwable -> L2a
            if (r6 != r1) goto L51
            return r1
        L51:
            r5.I(r4)
            goto L6d
        L55:
            r5.I(r4)
            throw r6
        L59:
            z30.l<? super T, java.lang.Boolean> r7 = r5.confirmValueChange
            java.lang.Object r7 = r7.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L6d
            r5.M(r6)
            r5.G(r6)
        L6d:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2588q.j(java.lang.Object, n2.b2, z30.r, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object k(b2 b2Var, q<? super InterfaceC2513a, ? super InterfaceC2625z0<T>, ? super Continuation<? super j0>, ? extends Object> qVar, Continuation<? super j0> continuation) {
        Object objD = this.dragMutex.d(b2Var, new b(this, qVar, null), continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }

    public final InterfaceC2625z0<T> o() {
        return (InterfaceC2625z0) this.anchors.getValue();
    }

    public final l<T, Boolean> p() {
        return this.confirmValueChange;
    }

    public final T q() {
        return this.currentValue.getValue();
    }

    public final a0<Float> r() {
        a0<Float> a0Var = this.decayAnimationSpec;
        if (a0Var != null) {
            return a0Var;
        }
        kotlin.jvm.internal.s.y("decayAnimationSpec");
        return null;
    }

    public final float t() {
        return this.lastVelocity.a();
    }

    public final float u() {
        return this.offset.a();
    }

    public final l<Float, Float> v() {
        l lVar = this.positionalThreshold;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.s.y("positionalThreshold");
        return null;
    }

    public final T w() {
        return this.settledValue.getValue();
    }

    public final k<Float> x() {
        k<Float> kVar = this.snapAnimationSpec;
        if (kVar != null) {
            return kVar;
        }
        kotlin.jvm.internal.s.y("snapAnimationSpec");
        return null;
    }

    public final T y() {
        return (T) this.targetValue.getValue();
    }

    public final boolean z() {
        return (this.positionalThreshold == null || this.velocityThreshold == null || this.snapAnimationSpec == null || this.decayAnimationSpec == null) ? false : true;
    }

    @l30.e
    public C2588q(T t11, l<? super T, Boolean> lVar) {
        this(t11);
        this.confirmValueChange = lVar;
    }
}
