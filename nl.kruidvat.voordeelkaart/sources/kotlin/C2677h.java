package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import i2.k;
import kotlin.C2677h;
import kotlin.C3835g3;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC2550h1;
import kotlin.InterfaceC2621y0;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.s;
import l30.v;
import l30.z;
import m20.a;
import n2.b2;
import z30.l;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: renamed from: p3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b*\b\u0001\u0018\u0000 ;*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00011BU\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\b\b\u0002\u0010\u001d\u001a\u00028\u0000¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b!\u0010\"JJ\u0010)\u001a\u00020\u001e2\b\b\u0002\u0010$\u001a\u00020#2.\u0010(\u001a*\b\u0001\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0'\u0012\u0006\u0012\u0004\u0018\u00010\u00020%H\u0086@¢\u0006\u0004\b)\u0010*JX\u0010,\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010$\u001a\u00020#24\u0010(\u001a0\b\u0001\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0'\u0012\u0006\u0012\u0004\u0018\u00010\u00020+H\u0086@¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H\u0000¢\u0006\u0004\b/\u00100R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\b>\u00104R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010H\u001a\u00020C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR+\u0010\u0010\u001a\u00028\u00002\u0006\u0010I\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001b\u0010\u0016\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010MR\u001b\u0010T\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b,\u0010Q\u001a\u0004\bS\u0010MR+\u0010\u000f\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010U\u001a\u0004\bV\u0010\u001a\"\u0004\bW\u0010XR\u001b\u0010[\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Q\u001a\u0004\bZ\u0010\u001aR+\u0010_\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\\\u0010U\u001a\u0004\b]\u0010\u001a\"\u0004\b^\u0010XR/\u0010b\u001a\u0004\u0018\u00018\u00002\b\u0010I\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010K\u001a\u0004\b`\u0010M\"\u0004\ba\u0010OR7\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010K\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u0014\u0010i\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010hR\u0011\u0010l\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006m"}, d2 = {"Lp3/h;", "T", "", "initialValue", "Lkotlin/Function1;", "", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Li2/k;", "animationSpec", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lz30/l;Lz30/a;Li2/k;Lz30/l;)V", "offset", "currentValue", "velocity", "m", "(FLjava/lang/Object;F)Ljava/lang/Object;", "n", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "J", "(Ljava/lang/Object;)Z", "B", "()F", "Lp3/t0;", "newAnchors", "newTarget", "Ll30/j0;", i.f21760u, "(Lp3/t0;Ljava/lang/Object;)V", i.f21753n, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln2/b2;", "dragPriority", "Lkotlin/Function3;", "Lp3/a;", "Lkotlin/coroutines/Continuation;", "block", "j", "(Ln2/b2;Lz30/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "i", "(Ljava/lang/Object;Ln2/b2;Lz30/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "z", "(F)F", "a", "Lz30/l;", "getPositionalThreshold$material", "()Lz30/l;", "b", "Lz30/a;", "getVelocityThreshold$material", "()Lz30/a;", "c", "Li2/k;", "p", "()Li2/k;", "d", "r", "Lp3/r2;", "e", "Lp3/r2;", "dragMutex", "Lp2/h1;", "f", "Lp2/h1;", "u", "()Lp2/h1;", "draggableState", "<set-?>", "g", "Lz3/i2;", "s", "()Ljava/lang/Object;", a.f49006c, "(Ljava/lang/Object;)V", "h", "Lz3/t5;", "x", "q", "closestValue", "Lz3/f2;", "w", "G", "(F)V", "k", "getProgress", "progress", "l", "v", "F", "lastVelocity", "t", "E", "dragTarget", "o", "()Lp3/t0;", "C", "(Lp3/t0;)V", "anchors", "Lp3/a;", "anchoredDragScope", "y", "()Z", "isAnimationRunning", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2677h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<Float, Float> positionalThreshold;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<Float> velocityThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k<Float> animationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l<T, Boolean> confirmValueChange;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C2750r2 dragMutex = new C2750r2();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2550h1 draggableState = new g(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 targetValue = C3837g5.e(new z30.a() { // from class: p3.d
        @Override // z30.a
        public final Object invoke() {
            return C2677h.I(this.f60220a);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 closestValue = C3837g5.e(new z30.a() { // from class: p3.e
        @Override // z30.a
        public final Object invoke() {
            return C2677h.l(this.f60245a);
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 offset = C3835g3.a(Float.NaN);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 progress = C3837g5.d(C3837g5.r(), new z30.a() { // from class: p3.f
        @Override // z30.a
        public final Object invoke() {
            return Float.valueOf(C2677h.A(this.f60278a));
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 lastVelocity = C3835g3.a(0.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 dragTarget = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 anchors = C3886n5.e(C2635b.h(), null, 2, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2628a anchoredDragScope = new f(this);

    /* JADX INFO: renamed from: p3.h$b */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {523}, m = "anchoredDrag", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f60349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2677h<T> f60350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f60351c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C2677h<T> c2677h, Continuation<? super b> continuation) {
            super(continuation);
            this.f60350b = c2677h;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f60349a = obj;
            this.f60351c |= Integer.MIN_VALUE;
            return this.f60350b.j(null, null, this);
        }
    }

    /* JADX INFO: renamed from: p3.h$c */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", l = {524}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends m implements l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2677h<T> f60353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2628a, InterfaceC2760t0<T>, Continuation<? super j0>, Object> f60354c;

        /* JADX INFO: renamed from: p3.h$c$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", l = {525}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lp3/t0;", "latestAnchors", "Ll30/j0;", "<anonymous>", "(Lp3/t0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<InterfaceC2760t0<T>, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60355a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60356b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ q<InterfaceC2628a, InterfaceC2760t0<T>, Continuation<? super j0>, Object> f60357c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2677h<T> f60358d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(q<? super InterfaceC2628a, ? super InterfaceC2760t0<T>, ? super Continuation<? super j0>, ? extends Object> qVar, C2677h<T> c2677h, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60357c = qVar;
                this.f60358d = c2677h;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2760t0<T> interfaceC2760t0, Continuation<? super j0> continuation) {
                return ((a) create(interfaceC2760t0, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f60357c, this.f60358d, continuation);
                aVar.f60356b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f60355a;
                if (i11 == 0) {
                    v.b(obj);
                    InterfaceC2760t0<T> interfaceC2760t0 = (InterfaceC2760t0) this.f60356b;
                    q<InterfaceC2628a, InterfaceC2760t0<T>, Continuation<? super j0>, Object> qVar = this.f60357c;
                    InterfaceC2628a interfaceC2628a = ((C2677h) this.f60358d).anchoredDragScope;
                    this.f60355a = 1;
                    if (qVar.invoke(interfaceC2628a, interfaceC2760t0, this) == objF) {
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
        c(C2677h<T> c2677h, q<? super InterfaceC2628a, ? super InterfaceC2760t0<T>, ? super Continuation<? super j0>, ? extends Object> qVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f60353b = c2677h;
            this.f60354c = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2760t0 l(C2677h c2677h) {
            return c2677h.o();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new c(this.f60353b, this.f60354c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60352a;
            if (i11 == 0) {
                v.b(obj);
                final C2677h<T> c2677h = this.f60353b;
                z30.a aVar = new z30.a() { // from class: p3.i
                    @Override // z30.a
                    public final Object invoke() {
                        return C2677h.c.l(c2677h);
                    }
                };
                a aVar2 = new a(this.f60354c, this.f60353b, null);
                this.f60352a = 1;
                if (C2635b.i(aVar, aVar2, this) == objF) {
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

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((c) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p3.h$d */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {570}, m = "anchoredDrag", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f60359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2677h<T> f60360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f60361c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C2677h<T> c2677h, Continuation<? super d> continuation) {
            super(continuation);
            this.f60360b = c2677h;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f60359a = obj;
            this.f60361c |= Integer.MIN_VALUE;
            return this.f60360b.i(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: p3.h$e */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", l = {572}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class e extends m implements l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2677h<T> f60363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f60364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ r<InterfaceC2628a, InterfaceC2760t0<T>, T, Continuation<? super j0>, Object> f60365d;

        /* JADX INFO: renamed from: p3.h$e$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", l = {574}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Ll30/s;", "Lp3/t0;", "<destruct>", "Ll30/j0;", "<anonymous>", "(Ll30/s;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<s<? extends InterfaceC2760t0<T>, ? extends T>, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60367b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r<InterfaceC2628a, InterfaceC2760t0<T>, T, Continuation<? super j0>, Object> f60368c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2677h<T> f60369d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(r<? super InterfaceC2628a, ? super InterfaceC2760t0<T>, ? super T, ? super Continuation<? super j0>, ? extends Object> rVar, C2677h<T> c2677h, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60368c = rVar;
                this.f60369d = c2677h;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s<? extends InterfaceC2760t0<T>, ? extends T> sVar, Continuation<? super j0> continuation) {
                return ((a) create(sVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f60368c, this.f60369d, continuation);
                aVar.f60367b = obj;
                return aVar;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to p3.h$e$a for r5v1 'this'  java.lang.Object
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
                    int r1 = r5.f60366a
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
                    java.lang.Object r6 = r5.f60367b
                    l30.s r6 = (l30.s) r6
                    java.lang.Object r1 = r6.a()
                    p3.t0 r1 = (kotlin.InterfaceC2760t0) r1
                    java.lang.Object r6 = r6.b()
                    z30.r<p3.a, p3.t0<T>, T, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r3 = r5.f60368c
                    p3.h<T> r4 = r5.f60369d
                    p3.a r4 = kotlin.C2677h.e(r4)
                    r5.f60366a = r2
                    java.lang.Object r6 = r3.f(r4, r1, r6, r5)
                    if (r6 != r0) goto L39
                    return r0
                L39:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2677h.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(C2677h<T> c2677h, T t11, r<? super InterfaceC2628a, ? super InterfaceC2760t0<T>, ? super T, ? super Continuation<? super j0>, ? extends Object> rVar, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f60363b = c2677h;
            this.f60364c = t11;
            this.f60365d = rVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final s l(C2677h c2677h) {
            return z.a(c2677h.o(), c2677h.x());
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new e(this.f60363b, this.f60364c, this.f60365d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60362a;
            if (i11 == 0) {
                v.b(obj);
                this.f60363b.E(this.f60364c);
                final C2677h<T> c2677h = this.f60363b;
                z30.a aVar = new z30.a() { // from class: p3.j
                    @Override // z30.a
                    public final Object invoke() {
                        return C2677h.e.l(c2677h);
                    }
                };
                a aVar2 = new a(this.f60365d, this.f60363b, null);
                this.f60362a = 1;
                if (C2635b.i(aVar, aVar2, this) == objF) {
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

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((e) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p3.h$f */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"p3/h$f", "Lp3/a;", "", "newOffset", "lastKnownVelocity", "Ll30/j0;", "a", "(FF)V", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements InterfaceC2628a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2677h<T> f60370a;

        f(C2677h<T> c2677h) {
            this.f60370a = c2677h;
        }

        @Override // kotlin.InterfaceC2628a
        public void a(float newOffset, float lastKnownVelocity) {
            this.f60370a.G(newOffset);
            this.f60370a.F(lastKnownVelocity);
        }
    }

    /* JADX INFO: renamed from: p3.h$g */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0004*\u0002\u0000\f\b\n\u0018\u00002\u00020\u0001J<\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, d2 = {"p3/h$g", "Lp2/h1;", "Ln2/b2;", "dragPriority", "Lkotlin/Function2;", "Lp2/y0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "a", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p3/h$g$b", "Lp3/h$g$b;", "dragScope", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements InterfaceC2550h1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final b dragScope;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2677h<T> f60372b;

        /* JADX INFO: renamed from: p3.h$g$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", l = {283}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lp3/a;", "Lp3/t0;", "it", "Ll30/j0;", "<anonymous>", "(Lp3/a;Lp3/t0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements q<InterfaceC2628a, InterfaceC2760t0<T>, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60373a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC2621y0, Continuation<? super j0>, Object> f60375c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(p<? super InterfaceC2621y0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f60375c = pVar;
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2628a interfaceC2628a, InterfaceC2760t0<T> interfaceC2760t0, Continuation<? super j0> continuation) {
                return g.this.new a(this.f60375c, continuation).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f60373a;
                if (i11 == 0) {
                    v.b(obj);
                    b bVar = g.this.dragScope;
                    p<InterfaceC2621y0, Continuation<? super j0>, Object> pVar = this.f60375c;
                    this.f60373a = 1;
                    if (pVar.invoke(bVar, this) == objF) {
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

        /* JADX INFO: renamed from: p3.h$g$b */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"p3/h$g$b", "Lp2/y0;", "", "pixels", "Ll30/j0;", "a", "(F)V", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements InterfaceC2621y0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2677h<T> f60376a;

            b(C2677h<T> c2677h) {
                this.f60376a = c2677h;
            }

            @Override // kotlin.InterfaceC2621y0
            public void a(float pixels) {
                InterfaceC2628a.b(((C2677h) this.f60376a).anchoredDragScope, this.f60376a.z(pixels), 0.0f, 2, null);
            }
        }

        g(C2677h<T> c2677h) {
            this.f60372b = c2677h;
            this.dragScope = new b(c2677h);
        }

        @Override // kotlin.InterfaceC2550h1
        public Object a(b2 b2Var, p<? super InterfaceC2621y0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
            Object objJ = this.f60372b.j(b2Var, new a(pVar, null), continuation);
            return objJ == q30.b.f() ? objJ : j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2677h(T t11, l<? super Float, Float> lVar, z30.a<Float> aVar, k<Float> kVar, l<? super T, Boolean> lVar2) {
        this.positionalThreshold = lVar;
        this.velocityThreshold = aVar;
        this.animationSpec = kVar;
        this.confirmValueChange = lVar2;
        this.currentValue = C3886n5.e(t11, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float A(C2677h c2677h) {
        float fC = c2677h.o().c(c2677h.s());
        float fC2 = c2677h.o().c(c2677h.q()) - fC;
        float fAbs = Math.abs(fC2);
        if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
            return 1.0f;
        }
        float fB = (c2677h.B() - fC) / fC2;
        if (fB < 1.0E-6f) {
            return 0.0f;
        }
        if (fB > 0.999999f) {
            return 1.0f;
        }
        return fB;
    }

    private final void C(InterfaceC2760t0<T> interfaceC2760t0) {
        this.anchors.setValue(interfaceC2760t0);
    }

    private final void D(T t11) {
        this.currentValue.setValue(t11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(T t11) {
        this.dragTarget.setValue(t11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(float f11) {
        this.lastVelocity.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(float f11) {
        this.offset.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object I(C2677h c2677h) {
        Object objT = c2677h.t();
        if (objT != null) {
            return objT;
        }
        float fW = c2677h.w();
        return !Float.isNaN(fW) ? c2677h.m(fW, c2677h.s(), 0.0f) : c2677h.s();
    }

    private final boolean J(final T targetValue) {
        return this.dragMutex.e(new z30.a() { // from class: p3.g
            @Override // z30.a
            public final Object invoke() {
                return C2677h.K(this.f60308a, targetValue);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final j0 K(C2677h c2677h, Object obj) {
        InterfaceC2628a interfaceC2628a = c2677h.anchoredDragScope;
        float fC = c2677h.o().c(obj);
        if (!Float.isNaN(fC)) {
            InterfaceC2628a.b(interfaceC2628a, fC, 0.0f, 2, null);
            c2677h.E(null);
        }
        c2677h.D(obj);
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void M(C2677h c2677h, InterfaceC2760t0 interfaceC2760t0, Object obj, int i11, Object obj2) {
        if ((i11 & 2) != 0 && (Float.isNaN(c2677h.w()) || (obj = interfaceC2760t0.b(c2677h.w())) == null)) {
            obj = c2677h.x();
        }
        c2677h.L(interfaceC2760t0, obj);
    }

    public static /* synthetic */ Object k(C2677h c2677h, Object obj, b2 b2Var, r rVar, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            b2Var = b2.Default;
        }
        return c2677h.i(obj, b2Var, rVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object l(C2677h c2677h) {
        Object objT = c2677h.t();
        if (objT != null) {
            return objT;
        }
        float fW = c2677h.w();
        return !Float.isNaN(fW) ? c2677h.n(fW, c2677h.s()) : c2677h.s();
    }

    private final T m(float offset, T currentValue, float velocity) {
        InterfaceC2760t0<T> interfaceC2760t0O = o();
        float fC = interfaceC2760t0O.c(currentValue);
        float fFloatValue = this.velocityThreshold.invoke().floatValue();
        if (fC != offset && !Float.isNaN(fC)) {
            if (fC < offset) {
                if (velocity >= fFloatValue) {
                    T tA = interfaceC2760t0O.a(offset, true);
                    kotlin.jvm.internal.s.f(tA);
                    return tA;
                }
                T tA2 = interfaceC2760t0O.a(offset, true);
                kotlin.jvm.internal.s.f(tA2);
                if (offset >= Math.abs(fC + Math.abs(this.positionalThreshold.invoke(Float.valueOf(Math.abs(interfaceC2760t0O.c(tA2) - fC))).floatValue()))) {
                    return tA2;
                }
            } else {
                if (velocity <= (-fFloatValue)) {
                    T tA3 = interfaceC2760t0O.a(offset, false);
                    kotlin.jvm.internal.s.f(tA3);
                    return tA3;
                }
                T tA4 = interfaceC2760t0O.a(offset, false);
                kotlin.jvm.internal.s.f(tA4);
                float fAbs = Math.abs(fC - Math.abs(this.positionalThreshold.invoke(Float.valueOf(Math.abs(fC - interfaceC2760t0O.c(tA4)))).floatValue()));
                if (offset >= 0.0f ? offset <= fAbs : Math.abs(offset) >= fAbs) {
                    return tA4;
                }
            }
        }
        return currentValue;
    }

    private final T n(float offset, T currentValue) {
        InterfaceC2760t0<T> interfaceC2760t0O = o();
        float fC = interfaceC2760t0O.c(currentValue);
        if (fC != offset && !Float.isNaN(fC)) {
            if (fC < offset) {
                T tA = interfaceC2760t0O.a(offset, true);
                if (tA != null) {
                    return tA;
                }
            } else {
                T tA2 = interfaceC2760t0O.a(offset, false);
                if (tA2 != null) {
                    return tA2;
                }
            }
        }
        return currentValue;
    }

    private final T t() {
        return this.dragTarget.getValue();
    }

    public final float B() {
        if (Float.isNaN(w())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return w();
    }

    public final Object H(float f11, Continuation<? super j0> continuation) {
        T tS = s();
        T tM = m(B(), tS, f11);
        if (this.confirmValueChange.invoke(tM).booleanValue()) {
            Object objF = C2635b.f(this, tM, f11, continuation);
            return objF == q30.b.f() ? objF : j0.f45804a;
        }
        Object objF2 = C2635b.f(this, tS, f11, continuation);
        return objF2 == q30.b.f() ? objF2 : j0.f45804a;
    }

    public final void L(InterfaceC2760t0<T> newAnchors, T newTarget) {
        if (kotlin.jvm.internal.s.e(o(), newAnchors)) {
            return;
        }
        C(newAnchors);
        if (J(newTarget)) {
            return;
        }
        E(newTarget);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(T r7, n2.b2 r8, z30.r<? super kotlin.InterfaceC2628a, ? super kotlin.InterfaceC2760t0<T>, ? super T, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2677h.i(java.lang.Object, n2.b2, z30.r, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(n2.b2 r7, z30.q<? super kotlin.InterfaceC2628a, ? super kotlin.InterfaceC2760t0<T>, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof kotlin.C2677h.b
            if (r0 == 0) goto L13
            r0 = r9
            p3.h$b r0 = (kotlin.C2677h.b) r0
            int r1 = r0.f60351c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60351c = r1
            goto L18
        L13:
            p3.h$b r0 = new p3.h$b
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f60349a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f60351c
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            l30.v.b(r9)     // Catch: java.lang.Throwable -> L2b
            goto L49
        L2b:
            r7 = move-exception
            goto L80
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            l30.v.b(r9)
            p3.r2 r9 = r6.dragMutex     // Catch: java.lang.Throwable -> L2b
            p3.h$c r2 = new p3.h$c     // Catch: java.lang.Throwable -> L2b
            r5 = 0
            r2.<init>(r6, r8, r5)     // Catch: java.lang.Throwable -> L2b
            r0.f60351c = r4     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r7 = r9.d(r7, r2, r0)     // Catch: java.lang.Throwable -> L2b
            if (r7 != r1) goto L49
            return r1
        L49:
            p3.t0 r7 = r6.o()
            float r8 = r6.w()
            java.lang.Object r7 = r7.b(r8)
            if (r7 == 0) goto L7d
            float r8 = r6.w()
            p3.t0 r9 = r6.o()
            float r9 = r9.c(r7)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 > 0) goto L7d
            z30.l<T, java.lang.Boolean> r8 = r6.confirmValueChange
            java.lang.Object r8 = r8.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L7d
            r6.D(r7)
        L7d:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L80:
            p3.t0 r8 = r6.o()
            float r9 = r6.w()
            java.lang.Object r8 = r8.b(r9)
            if (r8 == 0) goto Lb4
            float r9 = r6.w()
            p3.t0 r0 = r6.o()
            float r0 = r0.c(r8)
            float r9 = r9 - r0
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto Lb4
            z30.l<T, java.lang.Boolean> r9 = r6.confirmValueChange
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lb4
            r6.D(r8)
        Lb4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2677h.j(n2.b2, z30.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final InterfaceC2760t0<T> o() {
        return (InterfaceC2760t0) this.anchors.getValue();
    }

    public final k<Float> p() {
        return this.animationSpec;
    }

    public final T q() {
        return (T) this.closestValue.getValue();
    }

    public final l<T, Boolean> r() {
        return this.confirmValueChange;
    }

    public final T s() {
        return this.currentValue.getValue();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final InterfaceC2550h1 getDraggableState() {
        return this.draggableState;
    }

    public final float v() {
        return this.lastVelocity.a();
    }

    public final float w() {
        return this.offset.a();
    }

    public final T x() {
        return (T) this.targetValue.getValue();
    }

    public final boolean y() {
        return t() != null;
    }

    public final float z(float delta) {
        return f40.k.m((Float.isNaN(w()) ? 0.0f : w()) + delta, o().e(), o().f());
    }
}
