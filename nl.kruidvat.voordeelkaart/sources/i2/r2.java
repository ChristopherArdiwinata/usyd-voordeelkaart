package i2;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i2.g2;
import i2.g2.a;
import i2.g2.d;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.u;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0013R\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0001\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001ao\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00028\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001c2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001f\u0010 \u001ak\u0010$\u001a\u00020#\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020!R\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00028\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cH\u0003¢\u0006\u0004\b$\u0010%\"$\u0010*\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030'\u0012\u0004\u0012\u00020#0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u001b\u00100\u001a\u00020+8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"T", "targetState", "", "label", "Li2/g2;", "z", "(Ljava/lang/Object;Ljava/lang/String;Lz3/q;II)Li2/g2;", "Li2/s2;", "transitionState", "w", "(Li2/s2;Ljava/lang/String;Lz3/q;II)Li2/g2;", "Li2/a1;", "y", "(Li2/a1;Ljava/lang/String;Lz3/q;II)Li2/g2;", m20.a.f49005b, "Li2/s;", "V", "Li2/u2;", "typeConverter", "Li2/g2$a;", "r", "(Li2/g2;Li2/u2;Ljava/lang/String;Lz3/q;II)Li2/g2$a;", "initialState", "childLabel", "p", "(Li2/g2;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Lz3/q;I)Li2/g2;", "initialValue", "targetValue", "Li2/h0;", "animationSpec", "Lz3/t5;", "t", "(Li2/g2;Ljava/lang/Object;Ljava/lang/Object;Li2/h0;Li2/u2;Ljava/lang/String;Lz3/q;I)Lz3/t5;", "Li2/g2$d;", "transitionAnimation", "Ll30/j0;", "m", "(Li2/g2;Li2/g2$d;Ljava/lang/Object;Ljava/lang/Object;Li2/h0;Lz3/q;I)V", "Lkotlin/Function1;", "Li2/i1;", "a", "Lz30/l;", "SeekableTransitionStateTotalDurationChanged", "Landroidx/compose/runtime/snapshots/k;", "b", "Ll30/m;", "v", "()Landroidx/compose/runtime/snapshots/k;", "SeekableStateObserver", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z30.l<i1<?>, l30.j0> f36360a = new z30.l() { // from class: i2.k2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return r2.l((i1) obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l30.m f36361b = l30.n.a(l30.q.NONE, new z30.a() { // from class: i2.l2
        @Override // z30.a
        public final Object invoke() {
            return r2.j();
        }
    });

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"i2/r2$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2 f36362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f36363b;

        public a(g2 g2Var, g2 g2Var2) {
            this.f36362a = g2Var;
            this.f36363b = g2Var2;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f36362a.L(this.f36363b);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"i2/r2$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2 f36364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2.a f36365b;

        public b(g2 g2Var, g2.a aVar) {
            this.f36364a = g2Var;
            this.f36365b = aVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f36364a.J(this.f36365b);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"i2/r2$c", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2 f36366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2.d f36367b;

        public c(g2 g2Var, g2.d dVar) {
            this.f36366a = g2Var;
            this.f36367b = dVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f36366a.K(this.f36367b);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", f = "Transition.kt", l = {2174}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ s2<T> f36371d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(s2<T> s2Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f36371d = s2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f36371d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o70.a compositionContinuationMutex;
            s2 s2Var;
            Object objF = q30.b.f();
            int i11 = this.f36370c;
            if (i11 == 0) {
                l30.v.b(obj);
                ((i1) this.f36371d).M();
                compositionContinuationMutex = ((i1) this.f36371d).getCompositionContinuationMutex();
                s2 s2Var2 = this.f36371d;
                this.f36368a = compositionContinuationMutex;
                this.f36369b = s2Var2;
                this.f36370c = 1;
                if (compositionContinuationMutex.g(null, this) == objF) {
                    return objF;
                }
                s2Var = s2Var2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s2Var = (s2) this.f36369b;
                compositionContinuationMutex = (o70.a) this.f36368a;
                l30.v.b(obj);
            }
            try {
                ((i1) s2Var).U(((i1) s2Var).b());
                f70.n nVarH = ((i1) s2Var).H();
                if (nVarH != null) {
                    u.Companion companion = l30.u.INSTANCE;
                    nVarH.resumeWith(l30.u.b(((i1) s2Var).b()));
                }
                ((i1) s2Var).V(null);
                l30.j0 j0Var = l30.j0.f45804a;
                compositionContinuationMutex.k(null);
                return l30.j0.f45804a;
            } catch (Throwable th2) {
                compositionContinuationMutex.k(null);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"i2/r2$e", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2 f36372a;

        public e(g2 g2Var) {
            this.f36372a = g2Var;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f36372a.E();
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"i2/r2$f", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2 f36373a;

        public f(g2 g2Var) {
            this.f36373a = g2Var;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f36373a.E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 A(g2 g2Var, C3812d1 c3812d1) {
        return new f(g2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.snapshots.k j() {
        androidx.compose.runtime.snapshots.k kVar = new androidx.compose.runtime.snapshots.k(new z30.l() { // from class: i2.n2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return r2.k((z30.a) obj);
            }
        });
        kVar.q();
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(i1 i1Var) {
        i1Var.N();
        return l30.j0.f45804a;
    }

    private static final <S, T, V extends s> void m(final g2<S> g2Var, final g2<S>.d<T, V> dVar, final T t11, final T t12, final h0<T> h0Var, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(867041821);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(g2Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(dVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= (i11 & 512) == 0 ? interfaceC3901qJ.X(t11) : interfaceC3901qJ.G(t11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= (i11 & 4096) == 0 ? interfaceC3901qJ.X(t12) : interfaceC3901qJ.G(t12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= (32768 & i11) == 0 ? interfaceC3901qJ.X(h0Var) : interfaceC3901qJ.G(h0Var) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i12 & 9363) != 9362, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(867041821, i12, -1, "androidx.compose.animation.core.UpdateInitialAndTargetValues (Transition.kt:1907)");
            }
            if (g2Var.C()) {
                dVar.N(t11, t12, h0Var);
            } else {
                dVar.P(t12, h0Var);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: i2.q2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r2.n(g2Var, dVar, t11, t12, h0Var, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(g2 g2Var, g2.d dVar, Object obj, Object obj2, h0 h0Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        m(g2Var, dVar, obj, obj2, h0Var, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final <S, T> g2<T> p(final g2<S> g2Var, T t11, T t12, String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-198307638, i11, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1780)");
        }
        int i12 = (i11 & 14) ^ 6;
        boolean z11 = true;
        boolean z12 = (i12 > 4 && interfaceC3901q.X(g2Var)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new g2(new a1(t11), g2Var, g2Var.getLabel() + " > " + str);
            interfaceC3901q.w(objE);
        }
        final g2<T> g2Var2 = (g2) objE;
        if ((i12 <= 4 || !interfaceC3901q.X(g2Var)) && (i11 & 6) != 4) {
            z11 = false;
        }
        boolean zX = interfaceC3901q.X(g2Var2) | z11;
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: i2.i2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return r2.q(g2Var, g2Var2, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3833g1.c(g2Var2, (z30.l) objE2, interfaceC3901q, 0);
        if (g2Var.C()) {
            g2Var2.N(t11, t12, g2Var.getLastSeekedTimeNanos());
        } else {
            g2Var2.Z(t12);
            g2Var2.R(false);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return g2Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 q(g2 g2Var, g2 g2Var2, C3812d1 c3812d1) {
        g2Var.g(g2Var2);
        return new a(g2Var, g2Var2);
    }

    public static final <S, T, V extends s> g2<S>.a<T, V> r(final g2<S> g2Var, u2<T, V> u2Var, String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (C3804c0.m()) {
            C3804c0.q(-1714122528, i11, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1738)");
        }
        int i13 = (i11 & 14) ^ 6;
        boolean z11 = true;
        boolean z12 = (i13 > 4 && interfaceC3901q.X(g2Var)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = g2Var.new a(u2Var, str);
            interfaceC3901q.w(objE);
        }
        final g2<S>.a<T, V> aVar = (g2.a) objE;
        if ((i13 <= 4 || !interfaceC3901q.X(g2Var)) && (i11 & 6) != 4) {
            z11 = false;
        }
        boolean zG = interfaceC3901q.G(aVar) | z11;
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: i2.j2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return r2.s(g2Var, aVar, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3833g1.c(aVar, (z30.l) objE2, interfaceC3901q, 0);
        if (g2Var.C()) {
            aVar.d();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 s(g2 g2Var, g2.a aVar, C3812d1 c3812d1) {
        return new b(g2Var, aVar);
    }

    public static final <S, T, V extends s> InterfaceC3928t5<T> t(final g2<S> g2Var, T t11, T t12, h0<T> h0Var, u2<T, V> u2Var, String str, InterfaceC3901q interfaceC3901q, int i11) throws Throwable {
        androidx.compose.runtime.snapshots.g gVar;
        if (C3804c0.m()) {
            C3804c0.q(-304821198, i11, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1869)");
        }
        int i12 = i11 & 14;
        int i13 = i12 ^ 6;
        boolean z11 = (i13 > 4 && interfaceC3901q.X(g2Var)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                gVar = gVarE;
                try {
                    Object dVar = g2Var.new d(t11, n.i(u2Var, t12), u2Var, str);
                    companion.l(gVarD, gVar, lVarG);
                    interfaceC3901q.w(dVar);
                    objE = dVar;
                } catch (Throwable th2) {
                    th = th2;
                    companion.l(gVarD, gVar, lVarG);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                gVar = gVarE;
            }
        }
        final g2.d dVar2 = (g2.d) objE;
        int i14 = (i11 >> 3) & 8;
        int i15 = i11 << 3;
        m(g2Var, dVar2, t11, t12, h0Var, interfaceC3901q, (i14 << 9) | (i14 << 6) | i12 | (i15 & 896) | (i15 & 7168) | (57344 & i15));
        boolean zX = interfaceC3901q.X(dVar2) | ((i13 > 4 && interfaceC3901q.X(g2Var)) || (i11 & 6) == 4);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: i2.p2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return r2.u(g2Var, dVar2, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3833g1.c(dVar2, (z30.l) objE2, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 u(g2 g2Var, g2.d dVar, C3812d1 c3812d1) {
        g2Var.f(dVar);
        return new c(g2Var, dVar);
    }

    public static final androidx.compose.runtime.snapshots.k v() {
        return (androidx.compose.runtime.snapshots.k) f36361b.getValue();
    }

    public static final <T> g2<T> w(s2<T> s2Var, String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            str = null;
        }
        if (C3804c0.m()) {
            C3804c0.q(1643203617, i11, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:804)");
        }
        int i13 = (i11 & 14) ^ 6;
        boolean z11 = true;
        boolean z12 = (i13 > 4 && interfaceC3901q.X(s2Var)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                Object g2Var = new g2((s2) s2Var, str);
                companion.l(gVarD, gVarE, lVarG);
                interfaceC3901q.w(g2Var);
                objE = g2Var;
            } catch (Throwable th2) {
                companion.l(gVarD, gVarE, lVarG);
                throw th2;
            }
        }
        final g2<T> g2Var2 = (g2) objE;
        if (s2Var instanceof i1) {
            interfaceC3901q.Y(-1357607479);
            i1 i1Var = (i1) s2Var;
            Object objA = i1Var.a();
            Object objB = i1Var.b();
            if ((i13 <= 4 || !interfaceC3901q.X(s2Var)) && (i11 & 6) != 4) {
                z11 = false;
            }
            Object objE2 = interfaceC3901q.E();
            if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new d(s2Var, null);
                interfaceC3901q.w(objE2);
            }
            C3833g1.e(objA, objB, (z30.p) objE2, interfaceC3901q, 0);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(-1357145920);
            g2Var2.h(s2Var.b(), interfaceC3901q, 0);
            interfaceC3901q.R();
        }
        boolean zX = interfaceC3901q.X(g2Var2);
        Object objE3 = interfaceC3901q.E();
        if (zX || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.l() { // from class: i2.o2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return r2.x(g2Var2, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        C3833g1.c(g2Var2, (z30.l) objE3, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return g2Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 x(g2 g2Var, C3812d1 c3812d1) {
        return new e(g2Var);
    }

    @l30.e
    public static final <T> g2<T> y(a1<T> a1Var, String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            str = null;
        }
        if (C3804c0.m()) {
            C3804c0.q(882913843, i11, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:863)");
        }
        g2<T> g2VarW = w(a1Var, str, interfaceC3901q, i11 & R.styleable.AppCompatTheme_windowNoTitle, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return g2VarW;
    }

    public static final <T> g2<T> z(T t11, String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            str = null;
        }
        if (C3804c0.m()) {
            C3804c0.q(2029166765, i11, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:87)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new g2(t11, str);
            interfaceC3901q.w(objE);
        }
        final g2<T> g2Var = (g2) objE;
        g2Var.h(t11, interfaceC3901q, (i11 & 8) | 48 | (i11 & 14));
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = new z30.l() { // from class: i2.m2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return r2.A(g2Var, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3833g1.c(g2Var, (z30.l) objE2, interfaceC3901q, 54);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return g2Var;
    }
}
