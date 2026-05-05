package lm;

import com.adyen.threeds2.R;
import f70.b2;
import f70.d2;
import f70.m2;
import f70.o0;
import i2.n0;
import kotlin.C3791a2;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import n2.c2;

/* JADX INFO: compiled from: LottieAnimatable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\r*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J2\u0010\u0018\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019Jl\u0010$\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b$\u0010%R+\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R+\u0010\u0016\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R+\u0010\u001a\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010(\u001a\u0004\b6\u0010*\"\u0004\b7\u0010,R/\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u001c8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010(\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R+\u0010\u001b\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010(\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u0015R+\u0010#\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010(\u001a\u0004\bB\u0010*\"\u0004\bC\u0010,R\u001b\u0010G\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010?R/\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u000e8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010(\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR+\u0010P\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010(\u001a\u0004\bN\u0010?\"\u0004\bO\u0010\u0015R+\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010(\u001a\u0004\bR\u0010?\"\u0004\bS\u0010\u0015R+\u0010Y\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010(\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001b\u0010\\\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010E\u001a\u0004\b[\u0010?R\u001b\u0010^\u001a\u00020\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b]\u0010E\u001a\u0004\b^\u0010*R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010e\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006f"}, d2 = {"Llm/c;", "Llm/b;", "<init>", "()V", "", "iterations", "", "v", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "frameNanos", "F", "(IJ)Z", "", "Lhm/f;", "composition", "G", "(FLhm/f;)F", "progress", "Ll30/j0;", "b0", "(F)V", "iteration", "resetLastFrameNanos", "E", "(Lhm/f;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reverseOnRepeat", "speed", "Llm/k;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Llm/j;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "useCompositionFrameRate", "s", "(Lhm/f;IIZFLlm/k;FZLlm/j;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "a", "Lz3/i2;", "isPlaying", "()Z", "T", "(Z)V", "b", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()I", "O", "(I)V", "c", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "d", m20.a.f49006c, "W", "e", m20.a.f49005b, "()Llm/k;", "M", "(Llm/k;)V", "f", "I", "()F", "X", "g", "C", "Z", "h", "Lz3/t5;", "x", "frameSpeed", "i", "R", "()Lhm/f;", "N", "(Lhm/f;)V", "j", "B", "V", "progressRaw", "k", "K", "U", "l", "z", "()J", "Q", "(J)V", "lastFrameNanos", "m", "w", "endProgress", "n", "isAtEnd", "Ln2/c2;", "o", "Ln2/c2;", "mutex", "getValue", "()Ljava/lang/Float;", "value", "lottie-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class c implements lm.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isPlaying;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 iteration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 iterations;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 reverseOnRepeat;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 clipSpec;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 speed;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 useCompositionFrameRate;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 frameSpeed;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 composition;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 progressRaw;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 progress;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 lastFrameNanos;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 endProgress;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 isAtEnd;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final c2 mutex;

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2", f = "LottieAnimatable.kt", l = {269}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48556a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f48558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f48559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f48560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f48561f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ k f48562g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ hm.f f48563h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f48564i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f48565j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f48566k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j f48567l;

        /* JADX INFO: renamed from: lm.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LottieAnimatable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1", f = "LottieAnimatable.kt", l = {277}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
        static final class C0710a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f48568a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f48569b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b2 f48570c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f48571d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f48572e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ c f48573f;

            /* JADX INFO: renamed from: lm.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LottieAnimatable.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public /* synthetic */ class C0711a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f48574a;

                static {
                    int[] iArr = new int[j.values().length];
                    try {
                        iArr[j.OnIterationFinish.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f48574a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0710a(j jVar, b2 b2Var, int i11, int i12, c cVar, Continuation<? super C0710a> continuation) {
                super(2, continuation);
                this.f48569b = jVar;
                this.f48570c = b2Var;
                this.f48571d = i11;
                this.f48572e = i12;
                this.f48573f = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0710a(this.f48569b, this.f48570c, this.f48571d, this.f48572e, this.f48573f, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0710a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003e -> B:19:0x0041). Please report as a decompilation issue!!! */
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
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r3.f48568a
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    l30.v.b(r4)
                    goto L41
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L17:
                    l30.v.b(r4)
                L1a:
                    lm.j r4 = r3.f48569b
                    int[] r1 = lm.c.a.C0710a.C0711a.f48574a
                    int r4 = r4.ordinal()
                    r4 = r1[r4]
                    if (r4 != r2) goto L34
                    f70.b2 r4 = r3.f48570c
                    boolean r4 = r4.e()
                    if (r4 == 0) goto L31
                    int r4 = r3.f48571d
                    goto L36
                L31:
                    int r4 = r3.f48572e
                    goto L36
                L34:
                    int r4 = r3.f48571d
                L36:
                    lm.c r1 = r3.f48573f
                    r3.f48568a = r2
                    java.lang.Object r4 = lm.c.b(r1, r4, r3)
                    if (r4 != r0) goto L41
                    return r0
                L41:
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    boolean r4 = r4.booleanValue()
                    if (r4 != 0) goto L1a
                    l30.j0 r4 = l30.j0.f45804a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: lm.c.a.C0710a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: LottieAnimatable.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48575a;

            static {
                int[] iArr = new int[j.values().length];
                try {
                    iArr[j.OnIterationFinish.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[j.Immediately.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f48575a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, int i12, boolean z11, float f11, k kVar, hm.f fVar, float f12, boolean z12, boolean z13, j jVar, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f48558c = i11;
            this.f48559d = i12;
            this.f48560e = z11;
            this.f48561f = f11;
            this.f48562g = kVar;
            this.f48563h = fVar;
            this.f48564i = f12;
            this.f48565j = z12;
            this.f48566k = z13;
            this.f48567l = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return c.this.new a(this.f48558c, this.f48559d, this.f48560e, this.f48561f, this.f48562g, this.f48563h, this.f48564i, this.f48565j, this.f48566k, this.f48567l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p30.h hVar;
            Object objF = q30.b.f();
            int i11 = this.f48556a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    c.this.O(this.f48558c);
                    c.this.P(this.f48559d);
                    c.this.W(this.f48560e);
                    c.this.X(this.f48561f);
                    c.this.M(this.f48562g);
                    c.this.N(this.f48563h);
                    c.this.b0(this.f48564i);
                    c.this.Z(this.f48565j);
                    if (!this.f48566k) {
                        c.this.Q(Long.MIN_VALUE);
                    }
                    if (this.f48563h == null) {
                        c.this.T(false);
                        return j0.f45804a;
                    }
                    if (Float.isInfinite(this.f48561f)) {
                        c cVar = c.this;
                        cVar.b0(cVar.w());
                        c.this.T(false);
                        c.this.O(this.f48559d);
                        return j0.f45804a;
                    }
                    c.this.T(true);
                    int i12 = b.f48575a[this.f48567l.ordinal()];
                    if (i12 == 1) {
                        hVar = m2.f27541a;
                    } else {
                        if (i12 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        hVar = p30.i.f60821a;
                    }
                    C0710a c0710a = new C0710a(this.f48567l, d2.k(getContext()), this.f48559d, this.f48558c, c.this, null);
                    this.f48556a = 1;
                    if (f70.i.g(hVar, c0710a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                d2.j(getContext());
                c.this.T(false);
                return j0.f45804a;
            } catch (Throwable th2) {
                c.this.T(false);
                throw th2;
            }
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((a) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "frameNanos", "", "a", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<Long, Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f48577c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i11) {
            super(1);
            this.f48577c = i11;
        }

        public final Boolean a(long j11) {
            return Boolean.valueOf(c.this.F(this.f48577c, j11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(Long l11) {
            return a(l11.longValue());
        }
    }

    /* JADX INFO: renamed from: lm.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "frameNanos", "", "a", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class C0712c extends u implements z30.l<Long, Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f48579c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0712c(int i11) {
            super(1);
            this.f48579c = i11;
        }

        public final Boolean a(long j11) {
            return Boolean.valueOf(c.this.F(this.f48579c, j11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(Long l11) {
            return a(l11.longValue());
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Float;"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.a<Float> {
        d() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            hm.f fVarR = c.this.R();
            float fA = 0.0f;
            if (fVarR != null) {
                if (c.this.I() < 0.0f) {
                    k kVarS = c.this.S();
                    if (kVarS != null) {
                        fA = kVarS.b(fVarR);
                    }
                } else {
                    k kVarS2 = c.this.S();
                    fA = kVarS2 != null ? kVarS2.a(fVarR) : 1.0f;
                }
            }
            return Float.valueOf(fA);
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Float;"}, k = 3, mv = {1, 9, 0})
    static final class e extends u implements z30.a<Float> {
        e() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            return Float.valueOf((c.this.D() && c.this.L() % 2 == 0) ? -c.this.I() : c.this.I());
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class f extends u implements z30.a<Boolean> {
        f() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(c.this.L() == c.this.H() && c.this.K() == c.this.w());
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$snapTo$2", f = "LottieAnimatable.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {1, 9, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48583a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ hm.f f48585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f48586d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f48587e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f48588f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(hm.f fVar, float f11, int i11, boolean z11, Continuation<? super g> continuation) {
            super(1, continuation);
            this.f48585c = fVar;
            this.f48586d = f11;
            this.f48587e = i11;
            this.f48588f = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return c.this.new g(this.f48585c, this.f48586d, this.f48587e, this.f48588f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f48583a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            c.this.N(this.f48585c);
            c.this.b0(this.f48586d);
            c.this.O(this.f48587e);
            c.this.T(false);
            if (this.f48588f) {
                c.this.Q(Long.MIN_VALUE);
            }
            return j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((g) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public c() {
        Boolean bool = Boolean.FALSE;
        this.isPlaying = C3886n5.e(bool, null, 2, null);
        this.iteration = C3886n5.e(1, null, 2, null);
        this.iterations = C3886n5.e(1, null, 2, null);
        this.reverseOnRepeat = C3886n5.e(bool, null, 2, null);
        this.clipSpec = C3886n5.e(null, null, 2, null);
        this.speed = C3886n5.e(Float.valueOf(1.0f), null, 2, null);
        this.useCompositionFrameRate = C3886n5.e(bool, null, 2, null);
        this.frameSpeed = C3837g5.e(new e());
        this.composition = C3886n5.e(null, null, 2, null);
        Float fValueOf = Float.valueOf(0.0f);
        this.progressRaw = C3886n5.e(fValueOf, null, 2, null);
        this.progress = C3886n5.e(fValueOf, null, 2, null);
        this.lastFrameNanos = C3886n5.e(Long.MIN_VALUE, null, 2, null);
        this.endProgress = C3837g5.e(new d());
        this.isAtEnd = C3837g5.e(new f());
        this.mutex = new c2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float B() {
        return ((Number) this.progressRaw.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean F(int iterations, long frameNanos) {
        hm.f fVarR = R();
        if (fVarR == null) {
            return true;
        }
        long jZ = z() == Long.MIN_VALUE ? 0L : frameNanos - z();
        Q(frameNanos);
        k kVarS = S();
        float fB = kVarS != null ? kVarS.b(fVarR) : 0.0f;
        k kVarS2 = S();
        float fA = kVarS2 != null ? kVarS2.a(fVarR) : 1.0f;
        float fD = ((jZ / ((long) 1000000)) / fVarR.d()) * x();
        float fB2 = x() < 0.0f ? fB - (B() + fD) : (B() + fD) - fA;
        if (fB == fA) {
            b0(fB);
            return false;
        }
        if (fB2 < 0.0f) {
            b0(f40.k.m(B(), fB, fA) + fD);
        } else {
            float f11 = fA - fB;
            int i11 = (int) (fB2 / f11);
            int i12 = i11 + 1;
            if (L() + i12 > iterations) {
                b0(w());
                O(iterations);
                return false;
            }
            O(L() + i12);
            float f12 = fB2 - (i11 * f11);
            b0(x() < 0.0f ? fA - f12 : fB + f12);
        }
        return true;
    }

    private final float G(float f11, hm.f fVar) {
        if (fVar == null) {
            return f11;
        }
        return f11 - (f11 % (1 / fVar.i()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(k kVar) {
        this.clipSpec.setValue(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(hm.f fVar) {
        this.composition.setValue(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(int i11) {
        this.iteration.setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(int i11) {
        this.iterations.setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(long j11) {
        this.lastFrameNanos.setValue(Long.valueOf(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(boolean z11) {
        this.isPlaying.setValue(Boolean.valueOf(z11));
    }

    private void U(float f11) {
        this.progress.setValue(Float.valueOf(f11));
    }

    private final void V(float f11) {
        this.progressRaw.setValue(Float.valueOf(f11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(boolean z11) {
        this.reverseOnRepeat.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(float f11) {
        this.speed.setValue(Float.valueOf(f11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(boolean z11) {
        this.useCompositionFrameRate.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(float progress) {
        V(progress);
        if (C()) {
            progress = G(progress, R());
        }
        U(progress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v(int i11, Continuation<? super Boolean> continuation) {
        return i11 == Integer.MAX_VALUE ? n0.a(new b(i11), continuation) : C3791a2.c(new C0712c(i11), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float w() {
        return ((Number) this.endProgress.getValue()).floatValue();
    }

    private final float x() {
        return ((Number) this.frameSpeed.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean C() {
        return ((Boolean) this.useCompositionFrameRate.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lm.i
    public boolean D() {
        return ((Boolean) this.reverseOnRepeat.getValue()).booleanValue();
    }

    @Override // lm.b
    public Object E(hm.f fVar, float f11, int i11, boolean z11, Continuation<? super j0> continuation) {
        Object objE = c2.e(this.mutex, null, new g(fVar, f11, i11, z11, null), continuation, 1, null);
        return objE == q30.b.f() ? objE : j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lm.i
    public int H() {
        return ((Number) this.iterations.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lm.i
    public float I() {
        return ((Number) this.speed.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lm.i
    public float K() {
        return ((Number) this.progress.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lm.i
    public int L() {
        return ((Number) this.iteration.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lm.i
    public hm.f R() {
        return (hm.f) this.composition.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lm.i
    public k S() {
        return (k) this.clipSpec.getValue();
    }

    @Override // lm.b
    public Object s(hm.f fVar, int i11, int i12, boolean z11, float f11, k kVar, float f12, boolean z12, j jVar, boolean z13, boolean z14, Continuation<? super j0> continuation) {
        Object objE = c2.e(this.mutex, null, new a(i11, i12, z11, f11, kVar, fVar, f12, z14, z12, jVar, null), continuation, 1, null);
        return objE == q30.b.f() ? objE : j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long z() {
        return ((Number) this.lastFrameNanos.getValue()).longValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.InterfaceC3928t5
    public Float getValue() {
        return Float.valueOf(K());
    }
}
