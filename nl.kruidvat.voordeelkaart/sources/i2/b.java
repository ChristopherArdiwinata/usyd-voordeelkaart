package i2;

import com.adyen.threeds2.R;
import i2.b;
import i2.s;
import java.util.concurrent.CancellationException;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Animatable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B;\b\u0007\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJZ\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u000f\u001a\u00028\u00002 \u0010\u0012\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\u00112\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001d\u0010\u001eJb\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\u001f\u001a\u00028\u00002\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\b\b\u0002\u0010\u000f\u001a\u00028\u00002\"\b\u0002\u0010\u0012\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b\"\u0010#JV\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\u000f\u001a\u00028\u00002\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000$2\"\b\u0002\u0010\u0012\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b)\u0010*J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+¢\u0006\u0004\b,\u0010-R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R&\u0010=\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R+\u0010E\u001a\u00020>2\u0006\u0010?\u001a\u00020>8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR+\u0010\u001f\u001a\u00028\u00002\u0006\u0010?\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010@\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010\u001b\u001a\u0004\u0018\u00018\u00002\b\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u00103\u001a\u0004\bK\u0010HR(\u0010\u001c\u001a\u0004\u0018\u00018\u00002\b\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u00103\u001a\u0004\bM\u0010HR\u0014\u0010P\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010OR \u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010X\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0019\u0010V\u0012\u0004\bW\u0010\u001aR\u001a\u0010Z\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b;\u0010V\u0012\u0004\bY\u0010\u001aR\u0016\u0010[\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010VR\u0016\u0010\\\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010VR\u0011\u0010\u0016\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b]\u0010HR\u0011\u0010`\u001a\u00028\u00018F¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0011\u0010b\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\ba\u0010H¨\u0006c"}, d2 = {"Li2/b;", "T", "Li2/s;", "V", "", "initialValue", "Li2/u2;", "typeConverter", "visibilityThreshold", "", "label", "<init>", "(Ljava/lang/Object;Li2/u2;Ljava/lang/Object;Ljava/lang/String;)V", "Li2/f;", "animation", "initialVelocity", "Lkotlin/Function1;", "Ll30/j0;", "block", "Li2/i;", "u", "(Li2/f;Ljava/lang/Object;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "j", "(Ljava/lang/Object;)Ljava/lang/Object;", "k", "()V", "lowerBound", "upperBound", "z", "(Ljava/lang/Object;Ljava/lang/Object;)V", "targetValue", "Li2/k;", "animationSpec", "g", "(Ljava/lang/Object;Li2/k;Ljava/lang/Object;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/a0;", "e", "(Ljava/lang/Object;Li2/a0;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz3/t5;", "i", "()Lz3/t5;", "a", "Li2/u2;", "o", "()Li2/u2;", "b", "Ljava/lang/Object;", "c", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Li2/m;", "d", "Li2/m;", "l", "()Li2/m;", "internalState", "", "<set-?>", "Lz3/i2;", "t", "()Z", "v", "(Z)V", "isRunning", "f", "n", "()Ljava/lang/Object;", "w", "(Ljava/lang/Object;)V", "m", "h", "p", "Li2/c1;", "Li2/c1;", "mutatorMutex", "Li2/m1;", "Li2/m1;", "getDefaultSpringSpec$animation_core", "()Li2/m1;", "defaultSpringSpec", "Li2/s;", "getNegativeInfinityBounds$annotations", "negativeInfinityBounds", "getPositiveInfinityBounds$annotations", "positiveInfinityBounds", "lowerBoundVector", "upperBoundVector", "q", "s", "()Li2/s;", "velocityVector", "r", "velocity", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b<T, V extends s> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f36017o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u2<T, V> typeConverter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final T visibilityThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AnimationState<T, V> internalState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isRunning;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 targetValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private T lowerBound;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private T upperBound;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final c1 mutatorMutex;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final m1<T> defaultSpringSpec;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final V negativeInfinityBounds;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final V positiveInfinityBounds;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private V lowerBoundVector;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private V upperBoundVector;

    /* JADX INFO: compiled from: Animatable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", l = {308}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Li2/s;", "V", "Li2/i;", "<anonymous>", "()Li2/i;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super AnimationResult<T, V>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b<T, V> f36035d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ T f36036e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f<T, V> f36037f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f36038g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l<b<T, V>, l30.j0> f36039h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(b<T, V> bVar, T t11, f<T, V> fVar, long j11, z30.l<? super b<T, V>, l30.j0> lVar, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f36035d = bVar;
            this.f36036e = t11;
            this.f36037f = fVar;
            this.f36038g = j11;
            this.f36039h = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final l30.j0 l(b bVar, AnimationState animationState, z30.l lVar, kotlin.jvm.internal.j0 j0Var, j jVar) {
            a2.F(jVar, bVar.l());
            Object objJ = bVar.j(jVar.e());
            if (!kotlin.jvm.internal.s.e(objJ, jVar.e())) {
                bVar.l().p(objJ);
                animationState.p(objJ);
                if (lVar != null) {
                    lVar.invoke(bVar);
                }
                jVar.a();
                j0Var.f45117a = true;
            } else if (lVar != null) {
                lVar.invoke(bVar);
            }
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new a(this.f36035d, this.f36036e, this.f36037f, this.f36038g, this.f36039h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            AnimationState animationState;
            kotlin.jvm.internal.j0 j0Var;
            Object objF = q30.b.f();
            int i11 = this.f36034c;
            try {
                if (i11 == 0) {
                    l30.v.b(obj);
                    this.f36035d.l().q(this.f36035d.o().a().invoke(this.f36036e));
                    this.f36035d.w(this.f36037f.g());
                    this.f36035d.v(true);
                    final AnimationState animationStateH = n.h(this.f36035d.l(), null, null, 0L, Long.MIN_VALUE, false, 23, null);
                    final kotlin.jvm.internal.j0 j0Var2 = new kotlin.jvm.internal.j0();
                    f<T, V> fVar = this.f36037f;
                    long j11 = this.f36038g;
                    final b<T, V> bVar = this.f36035d;
                    final z30.l<b<T, V>, l30.j0> lVar = this.f36039h;
                    z30.l lVar2 = new z30.l() { // from class: i2.a
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return b.a.l(bVar, animationStateH, lVar, j0Var2, (j) obj2);
                        }
                    };
                    this.f36032a = animationStateH;
                    this.f36033b = j0Var2;
                    this.f36034c = 1;
                    if (a2.k(animationStateH, fVar, j11, lVar2, this) == objF) {
                        return objF;
                    }
                    animationState = animationStateH;
                    j0Var = j0Var2;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j0Var = (kotlin.jvm.internal.j0) this.f36033b;
                    animationState = (AnimationState) this.f36032a;
                    l30.v.b(obj);
                }
                g gVar = j0Var.f45117a ? g.BoundReached : g.Finished;
                this.f36035d.k();
                return new AnimationResult(animationState, gVar);
            } catch (CancellationException e11) {
                this.f36035d.k();
                throw e11;
            }
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super AnimationResult<T, V>> continuation) {
            return ((a) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: i2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Animatable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.Animatable$snapTo$2", f = "Animatable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class C0503b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<T, V> f36041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f36042c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0503b(b<T, V> bVar, T t11, Continuation<? super C0503b> continuation) {
            super(1, continuation);
            this.f36041b = bVar;
            this.f36042c = t11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new C0503b(this.f36041b, this.f36042c, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f36040a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f36041b.k();
            Object objJ = this.f36041b.j(this.f36042c);
            this.f36041b.l().p(objJ);
            this.f36041b.w(objJ);
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((C0503b) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: Animatable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.Animatable$stop$2", f = "Animatable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<T, V> f36044b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<T, V> bVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f36044b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new c(this.f36044b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f36043a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f36044b.k();
            return l30.j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((c) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    public b(T t11, u2<T, V> u2Var, T t12, String str) {
        this.typeConverter = u2Var;
        this.visibilityThreshold = t12;
        this.label = str;
        this.internalState = new AnimationState<>(u2Var, t11, null, 0L, 0L, false, 60, null);
        this.isRunning = C3886n5.e(Boolean.FALSE, null, 2, null);
        this.targetValue = C3886n5.e(t11, null, 2, null);
        this.mutatorMutex = new c1();
        this.defaultSpringSpec = new m1<>(0.0f, 0.0f, t12, 3, null);
        s sVarS = s();
        V v11 = sVarS instanceof o ? i2.c.f36063e : sVarS instanceof p ? i2.c.f36064f : sVarS instanceof q ? i2.c.f36065g : i2.c.f36066h;
        kotlin.jvm.internal.s.g(v11, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.negativeInfinityBounds = v11;
        s sVarS2 = s();
        V v12 = sVarS2 instanceof o ? i2.c.f36059a : sVarS2 instanceof p ? i2.c.f36060b : sVarS2 instanceof q ? i2.c.f36061c : i2.c.f36062d;
        kotlin.jvm.internal.s.g(v12, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.positiveInfinityBounds = v12;
        this.lowerBoundVector = v11;
        this.upperBoundVector = v12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object f(b bVar, Object obj, a0 a0Var, z30.l lVar, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return bVar.e(obj, a0Var, lVar, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object h(b bVar, Object obj, k kVar, Object obj2, z30.l lVar, Continuation continuation, int i11, Object obj3) {
        if ((i11 & 2) != 0) {
            kVar = bVar.defaultSpringSpec;
        }
        k kVar2 = kVar;
        if ((i11 & 4) != 0) {
            obj2 = bVar.r();
        }
        Object obj4 = obj2;
        if ((i11 & 8) != 0) {
            lVar = null;
        }
        return bVar.g(obj, kVar2, obj4, lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T j(T value) {
        if (kotlin.jvm.internal.s.e(this.lowerBoundVector, this.negativeInfinityBounds) && kotlin.jvm.internal.s.e(this.upperBoundVector, this.positiveInfinityBounds)) {
            return value;
        }
        V vInvoke = this.typeConverter.a().invoke(value);
        int size = vInvoke.getSize();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            if (vInvoke.a(i11) < this.lowerBoundVector.a(i11) || vInvoke.a(i11) > this.upperBoundVector.a(i11)) {
                vInvoke.e(i11, f40.k.m(vInvoke.a(i11), this.lowerBoundVector.a(i11), this.upperBoundVector.a(i11)));
                z11 = true;
            }
        }
        return z11 ? this.typeConverter.b().invoke(vInvoke) : value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        AnimationState<T, V> animationState = this.internalState;
        animationState.j().d();
        animationState.n(Long.MIN_VALUE);
        v(false);
    }

    private final Object u(f<T, V> fVar, T t11, z30.l<? super b<T, V>, l30.j0> lVar, Continuation<? super AnimationResult<T, V>> continuation) {
        return c1.e(this.mutatorMutex, null, new a(this, t11, fVar, this.internalState.getLastFrameTimeNanos(), lVar, null), continuation, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(boolean z11) {
        this.isRunning.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(T t11) {
        this.targetValue.setValue(t11);
    }

    public final Object e(T t11, a0<T> a0Var, z30.l<? super b<T, V>, l30.j0> lVar, Continuation<? super AnimationResult<T, V>> continuation) {
        return u(new z(a0Var, this.typeConverter, q(), this.typeConverter.a().invoke(t11)), t11, lVar, continuation);
    }

    public final Object g(T t11, k<T> kVar, T t12, z30.l<? super b<T, V>, l30.j0> lVar, Continuation<? super AnimationResult<T, V>> continuation) {
        return u(h.a(kVar, this.typeConverter, q(), t11, t12), t12, lVar, continuation);
    }

    public final InterfaceC3928t5<T> i() {
        return this.internalState;
    }

    public final AnimationState<T, V> l() {
        return this.internalState;
    }

    public final T m() {
        return this.lowerBound;
    }

    public final T n() {
        return this.targetValue.getValue();
    }

    public final u2<T, V> o() {
        return this.typeConverter;
    }

    public final T p() {
        return this.upperBound;
    }

    public final T q() {
        return this.internalState.getValue();
    }

    public final T r() {
        return (T) this.typeConverter.b().invoke(s());
    }

    public final V s() {
        return (V) this.internalState.j();
    }

    public final boolean t() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    public final Object x(T t11, Continuation<? super l30.j0> continuation) {
        Object objE = c1.e(this.mutatorMutex, null, new C0503b(this, t11, null), continuation, 1, null);
        return objE == q30.b.f() ? objE : l30.j0.f45804a;
    }

    public final Object y(Continuation<? super l30.j0> continuation) {
        Object objE = c1.e(this.mutatorMutex, null, new c(this, null), continuation, 1, null);
        return objE == q30.b.f() ? objE : l30.j0.f45804a;
    }

    public final void z(T lowerBound, T upperBound) {
        V vInvoke;
        V vInvoke2;
        if (lowerBound == null || (vInvoke = this.typeConverter.a().invoke(lowerBound)) == null) {
            vInvoke = this.negativeInfinityBounds;
        }
        if (upperBound == null || (vInvoke2 = this.typeConverter.a().invoke(upperBound)) == null) {
            vInvoke2 = this.positiveInfinityBounds;
        }
        int size = vInvoke.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            if (!(vInvoke.a(i11) <= vInvoke2.a(i11))) {
                d1.b("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + vInvoke + " is greater than upper bound " + vInvoke2 + " on index " + i11);
            }
        }
        this.lowerBoundVector = vInvoke;
        this.upperBoundVector = vInvoke2;
        this.upperBound = upperBound;
        this.lowerBound = lowerBound;
        if (t()) {
            return;
        }
        T tJ = j(q());
        if (kotlin.jvm.internal.s.e(tJ, q())) {
            return;
        }
        this.internalState.p(tJ);
    }

    public /* synthetic */ b(Object obj, u2 u2Var, Object obj2, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, u2Var, (i11 & 4) != 0 ? null : obj2, (i11 & 8) != 0 ? "Animatable" : str);
    }
}
