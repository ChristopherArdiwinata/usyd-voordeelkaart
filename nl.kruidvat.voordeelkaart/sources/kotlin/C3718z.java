package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f70.k;
import f70.o0;
import i2.b;
import i2.h0;
import i2.o3;
import i2.p;
import kotlin.C3718z;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import l6.o;
import m20.a;
import v4.a3;
import z30.l;

/* JADX INFO: renamed from: x2.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 F2\u00020\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R$\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u00109\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00101\"\u0004\b7\u00108R+\u0010=\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00101\"\u0004\b<\u00108R+\u0010A\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00105\u001a\u0004\b?\u00101\"\u0004\b@\u00108R+\u0010D\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u00105\u001a\u0004\bB\u00101\"\u0004\bC\u00108R\"\u0010I\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010E\u001a\u0004\bF\u0010G\"\u0004\bE\u0010HR\"\u0010L\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010E\u001a\u0004\bJ\u0010G\"\u0004\bK\u0010HR(\u0010Q\u001a\u0004\u0018\u00010M2\b\u0010-\u001a\u0004\u0018\u00010M8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010N\u001a\u0004\bO\u0010PR \u0010U\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010TR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020V0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010TR+\u0010[\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u00105\u001a\u0004\bY\u0010G\"\u0004\bZ\u0010HR\"\u0010]\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010E\u001a\u0004\bX\u0010G\"\u0004\b\\\u0010H¨\u0006^"}, d2 = {"Lx2/z;", "", "Lf70/o0;", "coroutineScope", "Lv4/a3;", "graphicsContext", "Lkotlin/Function0;", "Ll30/j0;", "onLayerPropertyChanged", "<init>", "(Lf70/o0;Lv4/a3;Lz30/a;)V", "n", "()V", "Ll6/o;", "delta", "", "isMovingAway", "m", "(JZ)V", "k", "l", "y", "a", "Lf70/o0;", "b", "Lv4/a3;", "c", "Lz30/a;", "Li2/h0;", "", "d", "Li2/h0;", "getFadeInSpec", "()Li2/h0;", "C", "(Li2/h0;)V", "fadeInSpec", "e", "getPlacementSpec", "I", "placementSpec", "f", "getFadeOutSpec", a.f49006c, "fadeOutSpec", "value", "g", "Z", "x", "()Z", "isRunningMovingAwayAnimation", "<set-?>", "h", "Lz3/i2;", "w", "G", "(Z)V", "isPlacementAnimationInProgress", "i", "t", "z", "isAppearanceAnimationInProgress", "j", "v", "B", "isDisappearanceAnimationInProgress", "u", "A", "isDisappearanceAnimationFinished", "J", "s", "()J", "(J)V", "rawOffset", "o", "E", "finalOffset", "Ly4/c;", "Ly4/c;", "p", "()Ly4/c;", "layer", "Li2/b;", "Li2/p;", "Li2/b;", "placementDeltaAnimation", "Li2/o;", "visibilityAnimation", "q", "r", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "placementDelta", "F", "lookaheadOffset", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3718z {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f85615t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f85616u;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a3 graphicsContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> onLayerPropertyChanged;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private h0<Float> fadeInSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private h0<o> placementSpec;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private h0<Float> fadeOutSpec;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isRunningMovingAwayAnimation;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isPlacementAnimationInProgress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isAppearanceAnimationInProgress;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isDisappearanceAnimationInProgress;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isDisappearanceAnimationFinished;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long rawOffset;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long finalOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private y4.c layer;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final i2.b<o, p> placementDeltaAnimation;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final i2.b<Float, i2.o> visibilityAnimation;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 placementDelta;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long lookaheadOffset;

    /* JADX INFO: renamed from: x2.z$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lx2/z$a;", "", "<init>", "()V", "Ll6/o;", "NotInitialized", "J", "a", "()J", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return C3718z.f85616u;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: x2.z$b */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", f = "LazyLayoutItemAnimation.kt", l = {171}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85635a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3718z.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f85635a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = C3718z.this.visibilityAnimation;
                Float fC = kotlin.coroutines.jvm.internal.b.c(1.0f);
                this.f85635a = 1;
                if (bVar.x(fC, this) == objF) {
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

    /* JADX INFO: renamed from: x2.z$c */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", f = "LazyLayoutItemAnimation.kt", l = {183, 185}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f85638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3718z f85639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h0<Float> f85640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y4.c f85641e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z11, C3718z c3718z, h0<Float> h0Var, y4.c cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f85638b = z11;
            this.f85639c = c3718z;
            this.f85640d = h0Var;
            this.f85641e = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(y4.c cVar, C3718z c3718z, i2.b bVar) {
            cVar.K(((Number) bVar.q()).floatValue());
            c3718z.onLayerPropertyChanged.invoke();
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f85638b, this.f85639c, this.f85640d, this.f85641e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
        
            if (r13 == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
            /*
                r12 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r12.f85637a
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                l30.v.b(r13)     // Catch: java.lang.Throwable -> L14
                r9 = r12
                goto L64
            L14:
                r0 = move-exception
                r13 = r0
                r9 = r12
                goto L74
            L18:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L20:
                l30.v.b(r13)     // Catch: java.lang.Throwable -> L14
                goto L40
            L24:
                l30.v.b(r13)
                boolean r13 = r12.f85638b     // Catch: java.lang.Throwable -> L71
                if (r13 == 0) goto L40
                x2.z r13 = r12.f85639c     // Catch: java.lang.Throwable -> L14
                i2.b r13 = kotlin.C3718z.d(r13)     // Catch: java.lang.Throwable -> L14
                r1 = 0
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.b.c(r1)     // Catch: java.lang.Throwable -> L14
                r12.f85637a = r4     // Catch: java.lang.Throwable -> L14
                java.lang.Object r13 = r13.x(r1, r12)     // Catch: java.lang.Throwable -> L14
                if (r13 != r0) goto L40
                r9 = r12
                goto L63
            L40:
                x2.z r13 = r12.f85639c     // Catch: java.lang.Throwable -> L71
                i2.b r4 = kotlin.C3718z.d(r13)     // Catch: java.lang.Throwable -> L71
                r13 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.b.c(r13)     // Catch: java.lang.Throwable -> L71
                i2.h0<java.lang.Float> r6 = r12.f85640d     // Catch: java.lang.Throwable -> L71
                y4.c r13 = r12.f85641e     // Catch: java.lang.Throwable -> L71
                x2.z r1 = r12.f85639c     // Catch: java.lang.Throwable -> L71
                x2.a0 r8 = new x2.a0     // Catch: java.lang.Throwable -> L71
                r8.<init>()     // Catch: java.lang.Throwable -> L71
                r12.f85637a = r3     // Catch: java.lang.Throwable -> L71
                r7 = 0
                r10 = 4
                r11 = 0
                r9 = r12
                java.lang.Object r13 = i2.b.h(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L6e
                if (r13 != r0) goto L64
            L63:
                return r0
            L64:
                i2.i r13 = (i2.AnimationResult) r13     // Catch: java.lang.Throwable -> L6e
                x2.z r13 = r9.f85639c
                kotlin.C3718z.e(r13, r2)
                l30.j0 r13 = l30.j0.f45804a
                return r13
            L6e:
                r0 = move-exception
            L6f:
                r13 = r0
                goto L74
            L71:
                r0 = move-exception
                r9 = r12
                goto L6f
            L74:
                x2.z r0 = r9.f85639c
                kotlin.C3718z.e(r0, r2)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3718z.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: x2.z$d */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", f = "LazyLayoutItemAnimation.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85642a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h0<Float> f85644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y4.c f85645d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(h0<Float> h0Var, y4.c cVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f85644c = h0Var;
            this.f85645d = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(y4.c cVar, C3718z c3718z, i2.b bVar) {
            cVar.K(((Number) bVar.q()).floatValue());
            c3718z.onLayerPropertyChanged.invoke();
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3718z.this.new d(this.f85644c, this.f85645d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            Throwable th2;
            Object objF = q30.b.f();
            int i11 = this.f85642a;
            if (i11 == 0) {
                v.b(obj);
                try {
                    i2.b bVar = C3718z.this.visibilityAnimation;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(0.0f);
                    h0<Float> h0Var = this.f85644c;
                    final y4.c cVar = this.f85645d;
                    final C3718z c3718z = C3718z.this;
                    l lVar = new l() { // from class: x2.b0
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return C3718z.d.l(cVar, c3718z, (b) obj2);
                        }
                    };
                    this.f85642a = 1;
                    dVar = this;
                    try {
                        if (i2.b.h(bVar, fC, h0Var, null, lVar, dVar, 4, null) == objF) {
                            return objF;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        C3718z.this.B(false);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    dVar = this;
                    th2 = th;
                    C3718z.this.B(false);
                    throw th2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    v.b(obj);
                    dVar = this;
                } catch (Throwable th5) {
                    th2 = th5;
                    dVar = this;
                    C3718z.this.B(false);
                    throw th2;
                }
            }
            C3718z.this.A(true);
            C3718z.this.B(false);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: x2.z$e */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", l = {141, 148}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f85646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f85647b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h0<o> f85649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f85650e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(h0<o> h0Var, long j11, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f85649d = h0Var;
            this.f85650e = j11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(C3718z c3718z, long j11, i2.b bVar) {
            c3718z.H(o.l(((o) bVar.q()).getPackedValue(), j11));
            c3718z.onLayerPropertyChanged.invoke();
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3718z.this.new e(this.f85649d, this.f85650e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(1:40)|(1:(1:(5:6|7|34|35|36)(2:9|10))(2:11|12))(7:14|15|(2:17|(1:19)(1:20))(1:22)|21|23|(2:25|(1:27))(4:29|30|38|31)|33)|28|29|30|38|31) */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ad, code lost:
        
            if (i2.b.h(r12, r4, r5, null, r7, r8, 4, null) != r0) goto L34;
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
                int r1 = r11.f85647b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                l30.v.b(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                r8 = r11
                goto Lb0
            L14:
                r8 = r11
                goto Lbb
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1f:
                java.lang.Object r1 = r11.f85646a
                i2.h0 r1 = (i2.h0) r1
                l30.v.b(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                goto L6c
            L27:
                l30.v.b(r12)
                x2.z r12 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> L14
                i2.b r12 = kotlin.C3718z.c(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                boolean r12 = r12.t()     // Catch: java.util.concurrent.CancellationException -> L14
                if (r12 == 0) goto L45
                i2.h0<l6.o> r12 = r11.f85649d     // Catch: java.util.concurrent.CancellationException -> L14
                boolean r1 = r12 instanceof i2.m1     // Catch: java.util.concurrent.CancellationException -> L14
                if (r1 == 0) goto L3f
                i2.m1 r12 = (i2.m1) r12     // Catch: java.util.concurrent.CancellationException -> L14
                goto L43
            L3f:
                i2.m1 r12 = kotlin.C3628d0.a()     // Catch: java.util.concurrent.CancellationException -> L14
            L43:
                r1 = r12
                goto L48
            L45:
                i2.h0<l6.o> r12 = r11.f85649d     // Catch: java.util.concurrent.CancellationException -> L14
                goto L43
            L48:
                x2.z r12 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> L14
                i2.b r12 = kotlin.C3718z.c(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                boolean r12 = r12.t()     // Catch: java.util.concurrent.CancellationException -> L14
                if (r12 != 0) goto L75
                x2.z r12 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> L14
                i2.b r12 = kotlin.C3718z.c(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                long r4 = r11.f85650e     // Catch: java.util.concurrent.CancellationException -> L14
                l6.o r4 = l6.o.c(r4)     // Catch: java.util.concurrent.CancellationException -> L14
                r11.f85646a = r1     // Catch: java.util.concurrent.CancellationException -> L14
                r11.f85647b = r3     // Catch: java.util.concurrent.CancellationException -> L14
                java.lang.Object r12 = r12.x(r4, r11)     // Catch: java.util.concurrent.CancellationException -> L14
                if (r12 != r0) goto L6c
                r8 = r11
                goto Laf
            L6c:
                x2.z r12 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> L14
                z30.a r12 = kotlin.C3718z.b(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                r12.invoke()     // Catch: java.util.concurrent.CancellationException -> L14
            L75:
                r5 = r1
                x2.z r12 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> L14
                i2.b r12 = kotlin.C3718z.c(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                java.lang.Object r12 = r12.q()     // Catch: java.util.concurrent.CancellationException -> L14
                l6.o r12 = (l6.o) r12     // Catch: java.util.concurrent.CancellationException -> L14
                long r3 = r12.getPackedValue()     // Catch: java.util.concurrent.CancellationException -> L14
                long r6 = r11.f85650e     // Catch: java.util.concurrent.CancellationException -> L14
                long r3 = l6.o.l(r3, r6)     // Catch: java.util.concurrent.CancellationException -> L14
                x2.z r12 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> L14
                i2.b r12 = kotlin.C3718z.c(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                r6 = r3
                l6.o r4 = l6.o.c(r6)     // Catch: java.util.concurrent.CancellationException -> L14
                x2.z r1 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> L14
                r8 = r6
                x2.c0 r7 = new x2.c0     // Catch: java.util.concurrent.CancellationException -> L14
                r7.<init>()     // Catch: java.util.concurrent.CancellationException -> L14
                r1 = 0
                r11.f85646a = r1     // Catch: java.util.concurrent.CancellationException -> L14
                r11.f85647b = r2     // Catch: java.util.concurrent.CancellationException -> L14
                r6 = 0
                r9 = 4
                r10 = 0
                r8 = r11
                r3 = r12
                java.lang.Object r12 = i2.b.h(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> Lbb
                if (r12 != r0) goto Lb0
            Laf:
                return r0
            Lb0:
                x2.z r12 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> Lbb
                r0 = 0
                kotlin.C3718z.h(r12, r0)     // Catch: java.util.concurrent.CancellationException -> Lbb
                x2.z r12 = kotlin.C3718z.this     // Catch: java.util.concurrent.CancellationException -> Lbb
                kotlin.C3718z.j(r12, r0)     // Catch: java.util.concurrent.CancellationException -> Lbb
            Lbb:
                l30.j0 r12 = l30.j0.f45804a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3718z.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: x2.z$f */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", f = "LazyLayoutItemAnimation.kt", l = {106}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85651a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3718z.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f85651a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = C3718z.this.placementDeltaAnimation;
                o oVarC = o.c(o.INSTANCE.b());
                this.f85651a = 1;
                if (bVar.x(oVarC, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            C3718z.this.H(o.INSTANCE.b());
            C3718z.this.G(false);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: x2.z$g */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1", f = "LazyLayoutItemAnimation.kt", l = {218}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85653a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3718z.this.new g(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f85653a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = C3718z.this.placementDeltaAnimation;
                this.f85653a = 1;
                if (bVar.y(this) == objF) {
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

    /* JADX INFO: renamed from: x2.z$h */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2", f = "LazyLayoutItemAnimation.kt", l = {222}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85655a;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3718z.this.new h(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f85655a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = C3718z.this.visibilityAnimation;
                this.f85655a = 1;
                if (bVar.y(this) == objF) {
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

    /* JADX INFO: renamed from: x2.z$i */
    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3", f = "LazyLayoutItemAnimation.kt", l = {226}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85657a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3718z.this.new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f85657a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = C3718z.this.visibilityAnimation;
                this.f85657a = 1;
                if (bVar.y(this) == objF) {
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

    static {
        long j11 = Integer.MAX_VALUE;
        f85616u = o.d((j11 & 4294967295L) | (j11 << 32));
    }

    public C3718z(o0 o0Var, a3 a3Var, z30.a<j0> aVar) {
        this.coroutineScope = o0Var;
        this.graphicsContext = a3Var;
        this.onLayerPropertyChanged = aVar;
        Boolean bool = Boolean.FALSE;
        this.isPlacementAnimationInProgress = C3886n5.e(bool, null, 2, null);
        this.isAppearanceAnimationInProgress = C3886n5.e(bool, null, 2, null);
        this.isDisappearanceAnimationInProgress = C3886n5.e(bool, null, 2, null);
        this.isDisappearanceAnimationFinished = C3886n5.e(bool, null, 2, null);
        long j11 = f85616u;
        this.rawOffset = j11;
        o.Companion companion = o.INSTANCE;
        this.finalOffset = companion.b();
        this.layer = a3Var != null ? a3Var.a() : null;
        String str = null;
        this.placementDeltaAnimation = new i2.b<>(o.c(companion.b()), o3.P(companion), null, str, 12, null);
        this.visibilityAnimation = new i2.b<>(Float.valueOf(1.0f), o3.L(kotlin.jvm.internal.l.f45120a), str, null, 12, null);
        this.placementDelta = C3886n5.e(o.c(companion.b()), null, 2, null);
        this.lookaheadOffset = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(boolean z11) {
        this.isDisappearanceAnimationFinished.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(boolean z11) {
        this.isDisappearanceAnimationInProgress.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(boolean z11) {
        this.isPlacementAnimationInProgress.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(long j11) {
        this.placementDelta.setValue(o.c(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(boolean z11) {
        this.isAppearanceAnimationInProgress.setValue(Boolean.valueOf(z11));
    }

    public final void C(h0<Float> h0Var) {
        this.fadeInSpec = h0Var;
    }

    public final void D(h0<Float> h0Var) {
        this.fadeOutSpec = h0Var;
    }

    public final void E(long j11) {
        this.finalOffset = j11;
    }

    public final void F(long j11) {
        this.lookaheadOffset = j11;
    }

    public final void I(h0<o> h0Var) {
        this.placementSpec = h0Var;
    }

    public final void J(long j11) {
        this.rawOffset = j11;
    }

    public final void k() {
        y4.c cVar = this.layer;
        h0<Float> h0Var = this.fadeInSpec;
        if (t() || h0Var == null || cVar == null) {
            if (v()) {
                if (cVar != null) {
                    cVar.K(1.0f);
                }
                k.d(this.coroutineScope, null, null, new b(null), 3, null);
                return;
            }
            return;
        }
        z(true);
        boolean zV = v();
        boolean z11 = !zV;
        if (!zV) {
            cVar.K(0.0f);
        }
        k.d(this.coroutineScope, null, null, new c(z11, this, h0Var, cVar, null), 3, null);
    }

    public final void l() {
        y4.c cVar = this.layer;
        h0<Float> h0Var = this.fadeOutSpec;
        if (cVar == null || v() || h0Var == null) {
            return;
        }
        B(true);
        k.d(this.coroutineScope, null, null, new d(h0Var, cVar, null), 3, null);
    }

    public final void m(long delta, boolean isMovingAway) {
        h0<o> h0Var = this.placementSpec;
        if (h0Var == null) {
            return;
        }
        long jL = o.l(r(), delta);
        H(jL);
        G(true);
        this.isRunningMovingAwayAnimation = isMovingAway;
        k.d(this.coroutineScope, null, null, new e(h0Var, jL, null), 3, null);
    }

    public final void n() {
        if (w()) {
            k.d(this.coroutineScope, null, null, new f(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getFinalOffset() {
        return this.finalOffset;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final y4.c getLayer() {
        return this.layer;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getLookaheadOffset() {
        return this.lookaheadOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long r() {
        return ((o) this.placementDelta.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getRawOffset() {
        return this.rawOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean t() {
        return ((Boolean) this.isAppearanceAnimationInProgress.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean u() {
        return ((Boolean) this.isDisappearanceAnimationFinished.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean v() {
        return ((Boolean) this.isDisappearanceAnimationInProgress.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w() {
        return ((Boolean) this.isPlacementAnimationInProgress.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getIsRunningMovingAwayAnimation() {
        return this.isRunningMovingAwayAnimation;
    }

    public final void y() {
        a3 a3Var;
        if (w()) {
            G(false);
            k.d(this.coroutineScope, null, null, new g(null), 3, null);
        }
        if (t()) {
            z(false);
            k.d(this.coroutineScope, null, null, new h(null), 3, null);
        }
        if (v()) {
            B(false);
            k.d(this.coroutineScope, null, null, new i(null), 3, null);
        }
        this.isRunningMovingAwayAnimation = false;
        H(o.INSTANCE.b());
        this.rawOffset = f85616u;
        y4.c cVar = this.layer;
        if (cVar != null && (a3Var = this.graphicsContext) != null) {
            a3Var.b(cVar);
        }
        this.layer = null;
        this.fadeInSpec = null;
        this.fadeOutSpec = null;
        this.placementSpec = null;
    }
}
