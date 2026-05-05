package i2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: InfiniteTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R+\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R+\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!¨\u0006*"}, d2 = {"Li2/q0;", "", "", "label", "<init>", "(Ljava/lang/String;)V", "", "playTimeNanos", "Ll30/j0;", "j", "(J)V", "Li2/q0$a;", "animation", "g", "(Li2/q0$a;)V", "k", "l", "(Lz3/q;I)V", "a", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lb4/c;", "b", "Lb4/c;", "_animations", "", "<set-?>", "c", "Lz3/i2;", "h", "()Z", "n", "(Z)V", "refreshChildNeeded", "d", "J", "startTimeNanos", "e", "i", "o", "isRunning", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36306f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b4.c<a<?, ?>> _animations = new b4.c<>(new a[16], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 refreshChildNeeded = C3886n5.e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long startTimeNanos = Long.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isRunning = C3886n5.e(Boolean.TRUE, null, 2, null);

    /* JADX INFO: compiled from: InfiniteTransition.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004BC\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0005\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R+\u0010-\u001a\u00028\u00002\u0006\u0010(\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001eR0\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101RB\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001022\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010?\u001a\u00020:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010;\u001a\u0004\b$\u0010<\"\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010;R\u0016\u0010C\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010B¨\u0006D"}, d2 = {"Li2/q0$a;", "T", "Li2/s;", "V", "Lz3/t5;", "initialValue", "targetValue", "Li2/u2;", "typeConverter", "Li2/k;", "animationSpec", "", "label", "<init>", "(Li2/q0;Ljava/lang/Object;Ljava/lang/Object;Li2/u2;Li2/k;Ljava/lang/String;)V", "Ll30/j0;", "n", "(Ljava/lang/Object;Ljava/lang/Object;Li2/k;)V", "", "playTimeNanos", "h", "(J)V", "m", "()V", "j", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "setInitialValue$animation_core", "(Ljava/lang/Object;)V", "c", "setTargetValue$animation_core", "Li2/u2;", "getTypeConverter", "()Li2/u2;", "d", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "<set-?>", "e", "Lz3/i2;", "getValue", "l", "value", "f", "Li2/k;", "getAnimationSpec", "()Li2/k;", "Li2/b2;", "g", "Li2/b2;", "getAnimation", "()Li2/b2;", "setAnimation$animation_core", "(Li2/b2;)V", "animation", "", "Z", "()Z", "setFinished$animation_core", "(Z)V", "isFinished", "i", "startOnTheNextFrame", "J", "playTimeNanosOffset", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class a<T, V extends s> implements InterfaceC3928t5<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private T initialValue;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private T targetValue;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final u2<T, V> typeConverter;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final String label;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 value;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private k<T> animationSpec;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private b2<T, V> animation;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean isFinished;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean startOnTheNextFrame;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private long playTimeNanosOffset;

        public a(T t11, T t12, u2<T, V> u2Var, k<T> kVar, String str) {
            this.initialValue = t11;
            this.targetValue = t12;
            this.typeConverter = u2Var;
            this.label = str;
            this.value = C3886n5.e(t11, null, 2, null);
            this.animationSpec = kVar;
            this.animation = new b2<>(this.animationSpec, u2Var, this.initialValue, this.targetValue, null, 16, null);
        }

        public final T b() {
            return this.initialValue;
        }

        public final T c() {
            return this.targetValue;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsFinished() {
            return this.isFinished;
        }

        @Override // kotlin.InterfaceC3928t5
        public T getValue() {
            return this.value.getValue();
        }

        public final void h(long playTimeNanos) {
            q0.this.n(false);
            if (this.startOnTheNextFrame) {
                this.startOnTheNextFrame = false;
                this.playTimeNanosOffset = playTimeNanos;
            }
            long j11 = playTimeNanos - this.playTimeNanosOffset;
            l(this.animation.f(j11));
            this.isFinished = this.animation.c(j11);
        }

        public final void j() {
            this.startOnTheNextFrame = true;
        }

        public void l(T t11) {
            this.value.setValue(t11);
        }

        public final void m() {
            l(this.animation.g());
            this.startOnTheNextFrame = true;
        }

        public final void n(T initialValue, T targetValue, k<T> animationSpec) {
            this.initialValue = initialValue;
            this.targetValue = targetValue;
            this.animationSpec = animationSpec;
            this.animation = new b2<>(animationSpec, this.typeConverter, initialValue, targetValue, null, 16, null);
            q0.this.n(true);
            this.isFinished = false;
            this.startOnTheNextFrame = true;
        }
    }

    /* JADX INFO: compiled from: InfiniteTransition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", f = "InfiniteTransition.kt", l = {172, 193}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f36325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<InterfaceC3928t5<Long>> f36326d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q0 f36327e;

        /* JADX INFO: compiled from: InfiniteTransition.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", f = "InfiniteTransition.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<Float, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f36328a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ float f36329b;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            public final Object c(float f11, Continuation<? super Boolean> continuation) {
                return ((a) create(Float.valueOf(f11), continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f36329b = ((Number) obj).floatValue();
                return aVar;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(Float f11, Continuation<? super Boolean> continuation) {
                return c(f11.floatValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f36328a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(this.f36329b > 0.0f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC3848i2<InterfaceC3928t5<Long>> interfaceC3848i2, q0 q0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f36326d = interfaceC3848i2;
            this.f36327e = q0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(InterfaceC3848i2 interfaceC3848i2, q0 q0Var, kotlin.jvm.internal.k0 k0Var, f70.o0 o0Var, long j11) {
            InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) interfaceC3848i2.getValue();
            long jLongValue = interfaceC3928t5 != null ? ((Number) interfaceC3928t5.getValue()).longValue() : j11;
            if (q0Var.startTimeNanos == Long.MIN_VALUE || k0Var.f45119a != a2.E(o0Var.getCoroutineContext())) {
                q0Var.startTimeNanos = j11;
                b4.c cVar = q0Var._animations;
                Object[] objArr = cVar.content;
                int size = cVar.getSize();
                for (int i11 = 0; i11 < size; i11++) {
                    ((a) objArr[i11]).j();
                }
                k0Var.f45119a = a2.E(o0Var.getCoroutineContext());
            }
            if (k0Var.f45119a == 0.0f) {
                b4.c cVar2 = q0Var._animations;
                Object[] objArr2 = cVar2.content;
                int size2 = cVar2.getSize();
                for (int i12 = 0; i12 < size2; i12++) {
                    ((a) objArr2[i12]).m();
                }
            } else {
                q0Var.j((long) ((jLongValue - q0Var.startTimeNanos) / k0Var.f45119a));
            }
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float n(f70.o0 o0Var) {
            return a2.E(o0Var.getCoroutineContext());
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f36326d, this.f36327e, continuation);
            bVar.f36325c = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Path cross not found for [B:11:0x0040, B:16:0x005d], limit reached: 18 */
        /* JADX WARN: Path cross not found for [B:16:0x005d, B:11:0x0040], limit reached: 18 */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0056 A[PHI: r1 r8
          0x0056: PHI (r1v2 kotlin.jvm.internal.k0) = (r1v3 kotlin.jvm.internal.k0), (r1v5 kotlin.jvm.internal.k0) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x0056: PHI (r8v3 f70.o0) = (r8v4 f70.o0), (r8v5 f70.o0) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005b -> B:11:0x0040). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:11:0x0040). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r7.f36324b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L30
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r7.f36323a
                kotlin.jvm.internal.k0 r1 = (kotlin.jvm.internal.k0) r1
                java.lang.Object r4 = r7.f36325c
                f70.o0 r4 = (f70.o0) r4
                l30.v.b(r8)
                r8 = r4
                goto L40
            L1b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L23:
                java.lang.Object r1 = r7.f36323a
                kotlin.jvm.internal.k0 r1 = (kotlin.jvm.internal.k0) r1
                java.lang.Object r4 = r7.f36325c
                f70.o0 r4 = (f70.o0) r4
                l30.v.b(r8)
                r8 = r4
                goto L56
            L30:
                l30.v.b(r8)
                java.lang.Object r8 = r7.f36325c
                f70.o0 r8 = (f70.o0) r8
                kotlin.jvm.internal.k0 r1 = new kotlin.jvm.internal.k0
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.f45119a = r4
            L40:
                z3.i2<z3.t5<java.lang.Long>> r4 = r7.f36326d
                i2.q0 r5 = r7.f36327e
                i2.r0 r6 = new i2.r0
                r6.<init>()
                r7.f36325c = r8
                r7.f36323a = r1
                r7.f36324b = r3
                java.lang.Object r4 = i2.n0.a(r6, r7)
                if (r4 != r0) goto L56
                goto L78
            L56:
                float r4 = r1.f45119a
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L40
                i2.s0 r4 = new i2.s0
                r4.<init>()
                i70.g r4 = kotlin.C3837g5.q(r4)
                i2.q0$b$a r5 = new i2.q0$b$a
                r6 = 0
                r5.<init>(r6)
                r7.f36325c = r8
                r7.f36323a = r1
                r7.f36324b = r2
                java.lang.Object r4 = i70.i.C(r4, r5, r7)
                if (r4 != r0) goto L40
            L78:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: i2.q0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public q0(String str) {
        this.label = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean h() {
        return ((Boolean) this.refreshChildNeeded.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean i() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(long playTimeNanos) {
        b4.c<a<?, ?>> cVar = this._animations;
        a<?, ?>[] aVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z11 = true;
        for (int i11 = 0; i11 < size; i11++) {
            a<?, ?> aVar = aVarArr[i11];
            if (!aVar.getIsFinished()) {
                aVar.h(playTimeNanos);
            }
            if (!aVar.getIsFinished()) {
                z11 = false;
            }
        }
        o(!z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(q0 q0Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        q0Var.l(interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(boolean z11) {
        this.refreshChildNeeded.setValue(Boolean.valueOf(z11));
    }

    private final void o(boolean z11) {
        this.isRunning.setValue(Boolean.valueOf(z11));
    }

    public final void g(a<?, ?> animation) {
        this._animations.b(animation);
        n(true);
    }

    public final void k(a<?, ?> animation) {
        this._animations.p(animation);
    }

    public final void l(InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-318043801);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(this) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-318043801, i12, -1, "androidx.compose.animation.core.InfiniteTransition.run (InfiniteTransition.kt:164)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            if (i() || h()) {
                interfaceC3901qJ.Y(-144841960);
                boolean zG = interfaceC3901qJ.G(this);
                Object objE2 = interfaceC3901qJ.E();
                if (zG || objE2 == companion.a()) {
                    objE2 = new b(interfaceC3848i2, this, null);
                    interfaceC3901qJ.w(objE2);
                }
                C3833g1.f(this, (z30.p) objE2, interfaceC3901qJ, i12 & 14);
            } else {
                interfaceC3901qJ.Y(-151918981);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: i2.p0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q0.m(this.f36298a, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
