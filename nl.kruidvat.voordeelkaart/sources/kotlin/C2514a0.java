package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f70.b2;
import f70.d2;
import f70.e2;
import f70.n;
import f70.o0;
import java.util.concurrent.CancellationException;
import kotlin.C2514a0;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import l30.j0;
import l30.u;
import l30.v;
import l6.o;
import l6.s;
import l6.t;
import n2.q0;
import n5.d0;
import n5.h;
import n5.k;
import o4.m;
import u4.e;
import u4.g;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p2.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentInViewNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001^B9\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b!\u0010\u001aJ\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\u00020\t*\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010%\u001a\u00020\u001bH\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020)2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u001bH\u0002¢\u0006\u0004\b*\u0010+J\u001c\u0010.\u001a\u00020-*\u00020\u00142\u0006\u0010,\u001a\u00020\u0014H\u0082\u0002¢\u0006\u0004\b.\u0010/J\u001c\u00101\u001a\u00020-*\u0002002\u0006\u0010,\u001a\u000200H\u0082\u0002¢\u0006\u0004\b1\u0010/J\u0017\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u0010$J \u00104\u001a\u00020\u00162\u000e\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0096@¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00162\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b:\u0010\u0018J'\u0010;\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b;\u0010<R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\bG\u0010B\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010BR\u0016\u0010U\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010BR$\u0010[\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u00148\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010B¨\u0006_"}, d2 = {"Lp2/a0;", "Lo4/m$c;", "Lz2/i;", "Ln5/h;", "Ln5/d0;", "Lp2/y1;", "orientation", "Lp2/z2;", "scrollingLogic", "", "reverseDirection", "Lp2/x;", "bringIntoViewSpec", "Lkotlin/Function0;", "Lu4/g;", "getFocusedRect", "<init>", "(Lp2/y1;Lp2/z2;ZLp2/x;Lz30/a;)V", "w3", "()Lp2/x;", "Ll6/s;", "size", "Ll30/j0;", "u3", "(J)V", "n3", "()Lu4/g;", "Ll6/o;", "viewportAdjustmentForReverseScroll", "r3", "", "i3", "(Lp2/x;J)F", "m3", "childBounds", "l3", "(Lu4/g;)Lu4/g;", "containerOffset", "p3", "(Lu4/g;JJ)Z", "containerSize", "Lu4/e;", "v3", "(Lu4/g;JJ)J", "other", "", "j3", "(JJ)I", "Lu4/k;", "k3", "localRect", "d2", "u1", "(Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll5/a0;", "newBounds", "t3", "(Ll5/a0;)V", "h", "x3", "(Lp2/y1;ZLp2/x;)V", "p", "Lp2/y1;", "q", "Lp2/z2;", "r", "Z", "x", "Lp2/x;", "y", "Lz30/a;", "A", "D2", "()Z", "shouldAutoInvalidate", "Lp2/w;", "B", "Lp2/w;", "bringIntoViewRequests", "C", "Ll5/a0;", "focusedChild", m20.a.f49006c, "trackingFocusedChild", "E", "childWasMaxVisibleBeforeViewportShrunk", "value", "F", "J", "o3", "()J", "viewportSize", i.f21753n, "isAnimationRunning", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2514a0 extends m.c implements z2.i, h, d0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private InterfaceC2371a0 focusedChild;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean trackingFocusedChild;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean childWasMaxVisibleBeforeViewportShrunk;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isAnimationRunning;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final C2627z2 scrollingLogic;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean reverseDirection;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2616x bringIntoViewSpec;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private z30.a<g> getFocusedRect;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final C2612w bringIntoViewRequests = new C2612w();

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private long viewportSize = s.INSTANCE.a();

    /* JADX INFO: renamed from: p2.a0$a */
    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, d2 = {"Lp2/a0$a;", "", "Lkotlin/Function0;", "Lu4/g;", "currentBounds", "Lf70/n;", "Ll30/j0;", "continuation", "<init>", "(Lz30/a;Lf70/n;)V", "", "toString", "()Ljava/lang/String;", "a", "Lz30/a;", "b", "()Lz30/a;", "Lf70/n;", "()Lf70/n;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final z30.a<g> currentBounds;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final n<j0> continuation;

        /* JADX WARN: Multi-variable type inference failed */
        public a(z30.a<g> aVar, n<? super j0> nVar) {
            this.currentBounds = aVar;
            this.continuation = nVar;
        }

        public final n<j0> a() {
            return this.continuation;
        }

        public final z30.a<g> b() {
            return this.currentBounds;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r4 = this;
                f70.n<l30.j0> r0 = r4.continuation
                p30.h r0 = r0.getContext()
                f70.n0$a r1 = f70.CoroutineName.INSTANCE
                p30.h$b r0 = r0.get(r1)
                f70.n0 r0 = (f70.CoroutineName) r0
                if (r0 == 0) goto L15
                java.lang.String r0 = r0.getName()
                goto L16
            L15:
                r0 = 0
            L16:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Request@"
                r1.append(r2)
                int r2 = r4.hashCode()
                r3 = 16
                int r3 = x60.a.a(r3)
                java.lang.String r2 = java.lang.Integer.toString(r2, r3)
                java.lang.String r3 = "toString(...)"
                kotlin.jvm.internal.s.h(r2, r3)
                r1.append(r2)
                if (r0 == 0) goto L50
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r3 = 91
                r2.append(r3)
                r2.append(r0)
                java.lang.String r0 = "]("
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                if (r0 != 0) goto L52
            L50:
                java.lang.String r0 = "("
            L52:
                r1.append(r0)
                java.lang.String r0 = "currentBounds()="
                r1.append(r0)
                z30.a<u4.g> r0 = r4.currentBounds
                java.lang.Object r0 = r0.invoke()
                r1.append(r0)
                java.lang.String r0 = ", continuation="
                r1.append(r0)
                f70.n<l30.j0> r0 = r4.continuation
                r1.append(r0)
                r0 = 41
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2514a0.a.toString():java.lang.String");
        }
    }

    /* JADX INFO: renamed from: p2.a0$b */
    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59378a;

        static {
            int[] iArr = new int[EnumC2622y1.values().length];
            try {
                iArr[EnumC2622y1.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2622y1.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f59378a = iArr;
        }
    }

    /* JADX INFO: renamed from: p2.a0$c */
    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @f(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", l = {282}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59380b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2562j3 f59382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC2616x f59383e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f59384f;

        /* JADX INFO: renamed from: p2.a0$c$a */
        /* JADX INFO: compiled from: ContentInViewNode.kt */
        @f(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", l = {289}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/v1;", "Ll30/j0;", "<anonymous>", "(Lp2/v1;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<InterfaceC2610v1, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59385a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f59386b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C2562j3 f59387c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2514a0 f59388d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InterfaceC2616x f59389e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long f59390f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ b2 f59391g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2562j3 c2562j3, C2514a0 c2514a0, InterfaceC2616x interfaceC2616x, long j11, b2 b2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59387c = c2562j3;
                this.f59388d = c2514a0;
                this.f59389e = interfaceC2616x;
                this.f59390f = j11;
                this.f59391g = b2Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final j0 n(C2514a0 c2514a0, C2562j3 c2562j3, b2 b2Var, InterfaceC2610v1 interfaceC2610v1, float f11) {
                float f12 = c2514a0.reverseDirection ? 1.0f : -1.0f;
                C2627z2 c2627z2 = c2514a0.scrollingLogic;
                float fG = f12 * c2627z2.G(c2627z2.A(interfaceC2610v1.b(c2627z2.A(c2627z2.H(f12 * f11)), g5.g.INSTANCE.b())));
                if (Math.abs(fG) < Math.abs(f11)) {
                    e2.e(b2Var, "Scroll animation cancelled because scroll was not consumed (" + fG + " < " + f11 + ')', null, 2, null);
                }
                return j0.f45804a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final j0 o(C2514a0 c2514a0, C2562j3 c2562j3, InterfaceC2616x interfaceC2616x) {
                C2514a0 c2514a02;
                boolean zQ3;
                C2612w c2612w = c2514a0.bringIntoViewRequests;
                while (true) {
                    if (c2612w.requests.getSize() == 0) {
                        c2514a02 = c2514a0;
                        break;
                    }
                    g gVarInvoke = ((a) c2612w.requests.n()).b().invoke();
                    if (gVarInvoke == null) {
                        c2514a02 = c2514a0;
                        zQ3 = true;
                    } else {
                        c2514a02 = c2514a0;
                        zQ3 = C2514a0.q3(c2514a02, gVarInvoke, 0L, 0L, 3, null);
                    }
                    if (!zQ3) {
                        break;
                    }
                    ((a) c2612w.requests.r(c2612w.requests.getSize() - 1)).a().resumeWith(u.b(j0.f45804a));
                    c2514a0 = c2514a02;
                }
                if (c2514a02.trackingFocusedChild) {
                    g gVarN3 = c2514a02.n3();
                    if (gVarN3 != null && C2514a0.q3(c2514a02, gVarN3, 0L, 0L, 3, null)) {
                        c2514a02.trackingFocusedChild = false;
                    }
                }
                c2562j3.f(c2514a02.i3(interfaceC2616x, o.INSTANCE.b()));
                return j0.f45804a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f59387c, this.f59388d, this.f59389e, this.f59390f, this.f59391g, continuation);
                aVar.f59386b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f59385a;
                if (i11 == 0) {
                    v.b(obj);
                    final InterfaceC2610v1 interfaceC2610v1 = (InterfaceC2610v1) this.f59386b;
                    this.f59387c.f(this.f59388d.i3(this.f59389e, this.f59390f));
                    final C2562j3 c2562j3 = this.f59387c;
                    final C2514a0 c2514a0 = this.f59388d;
                    final b2 b2Var = this.f59391g;
                    l<? super Float, j0> lVar = new l() { // from class: p2.b0
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return C2514a0.c.a.n(c2514a0, c2562j3, b2Var, interfaceC2610v1, ((Float) obj2).floatValue());
                        }
                    };
                    final C2514a0 c2514a02 = this.f59388d;
                    final C2562j3 c2562j32 = this.f59387c;
                    final InterfaceC2616x interfaceC2616x = this.f59389e;
                    z30.a<j0> aVar = new z30.a() { // from class: p2.c0
                        @Override // z30.a
                        public final Object invoke() {
                            return C2514a0.c.a.o(c2514a02, c2562j32, interfaceC2616x);
                        }
                    };
                    this.f59385a = 1;
                    if (c2562j3.c(lVar, aVar, this) == objF) {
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
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2610v1 interfaceC2610v1, Continuation<? super j0> continuation) {
                return ((a) create(interfaceC2610v1, continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C2562j3 c2562j3, InterfaceC2616x interfaceC2616x, long j11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f59382d = c2562j3;
            this.f59383e = interfaceC2616x;
            this.f59384f = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = C2514a0.this.new c(this.f59382d, this.f59383e, this.f59384f, continuation);
            cVar.f59380b = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59379a;
            try {
                try {
                    if (i11 == 0) {
                        v.b(obj);
                        b2 b2VarK = d2.k(((o0) this.f59380b).getCoroutineContext());
                        C2514a0.this.isAnimationRunning = true;
                        C2627z2 c2627z2 = C2514a0.this.scrollingLogic;
                        n2.b2 b2Var = n2.b2.Default;
                        a aVar = new a(this.f59382d, C2514a0.this, this.f59383e, this.f59384f, b2VarK, null);
                        this.f59379a = 1;
                        if (c2627z2.B(b2Var, aVar, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v.b(obj);
                    }
                    C2514a0.this.bringIntoViewRequests.f();
                    C2514a0.this.isAnimationRunning = false;
                    C2514a0.this.bringIntoViewRequests.c(null);
                    C2514a0.this.trackingFocusedChild = false;
                    return j0.f45804a;
                } catch (CancellationException e11) {
                    throw e11;
                }
            } catch (Throwable th2) {
                C2514a0.this.isAnimationRunning = false;
                C2514a0.this.bringIntoViewRequests.c(null);
                C2514a0.this.trackingFocusedChild = false;
                throw th2;
            }
        }
    }

    public C2514a0(EnumC2622y1 enumC2622y1, C2627z2 c2627z2, boolean z11, InterfaceC2616x interfaceC2616x, z30.a<g> aVar) {
        this.orientation = enumC2622y1;
        this.scrollingLogic = c2627z2;
        this.reverseDirection = z11;
        this.bringIntoViewSpec = interfaceC2616x;
        this.getFocusedRect = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float i3(InterfaceC2616x bringIntoViewSpec, long viewportAdjustmentForReverseScroll) {
        if (s.e(this.viewportSize, s.INSTANCE.a())) {
            return 0.0f;
        }
        g gVarM3 = m3();
        if (gVarM3 == null) {
            gVarM3 = this.trackingFocusedChild ? n3() : null;
            if (gVarM3 == null) {
                return 0.0f;
            }
        }
        long jE = t.e(this.viewportSize);
        int i11 = b.f59378a[this.orientation.ordinal()];
        if (i11 == 1) {
            return bringIntoViewSpec.a(gVarM3.getTop() - o.j(viewportAdjustmentForReverseScroll), gVarM3.getBottom() - gVarM3.getTop(), Float.intBitsToFloat((int) (jE & 4294967295L)));
        }
        if (i11 == 2) {
            return bringIntoViewSpec.a(gVarM3.getLeft() - o.i(viewportAdjustmentForReverseScroll), gVarM3.getRight() - gVarM3.getLeft(), Float.intBitsToFloat((int) (jE >> 32)));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int j3(long j11, long j12) {
        int i11 = b.f59378a[this.orientation.ordinal()];
        if (i11 == 1) {
            return kotlin.jvm.internal.s.k((int) (j11 & 4294967295L), (int) (j12 & 4294967295L));
        }
        if (i11 == 2) {
            return kotlin.jvm.internal.s.k((int) (j11 >> 32), (int) (j12 >> 32));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int k3(long j11, long j12) {
        int i11 = b.f59378a[this.orientation.ordinal()];
        if (i11 == 1) {
            return Float.compare(Float.intBitsToFloat((int) (j11 & 4294967295L)), Float.intBitsToFloat((int) (j12 & 4294967295L)));
        }
        if (i11 == 2) {
            return Float.compare(Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j12 >> 32)));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final g l3(g childBounds) {
        return childBounds.r(e.e(v3(childBounds, this.viewportSize, o.INSTANCE.b()) ^ (-9223372034707292160L)));
    }

    private final g m3() {
        b4.c cVar = this.bringIntoViewRequests.requests;
        int size = cVar.getSize() - 1;
        Object[] objArr = cVar.content;
        g gVar = null;
        if (size < objArr.length) {
            while (size >= 0) {
                g gVarInvoke = ((a) objArr[size]).b().invoke();
                if (gVarInvoke != null) {
                    if (k3(gVarInvoke.j(), t.e(this.viewportSize)) > 0) {
                        return gVar == null ? gVarInvoke : gVar;
                    }
                    gVar = gVarInvoke;
                }
                size--;
            }
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g n3() {
        if (q0.isKeepInViewFocusObservationChangeEnabled) {
            return this.getFocusedRect.invoke();
        }
        if (!getIsAttached()) {
            return null;
        }
        InterfaceC2371a0 interfaceC2371a0O = k.o(this);
        InterfaceC2371a0 interfaceC2371a0 = this.focusedChild;
        if (interfaceC2371a0 != null) {
            if (!interfaceC2371a0.d()) {
                interfaceC2371a0 = null;
            }
            if (interfaceC2371a0 != null) {
                return interfaceC2371a0O.T(interfaceC2371a0, false);
            }
        }
        return null;
    }

    private final boolean p3(g gVar, long j11, long j12) {
        long jV3 = v3(gVar, j11, j12);
        return Math.abs(Float.intBitsToFloat((int) (jV3 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jV3 & 4294967295L))) <= 0.5f;
    }

    static /* synthetic */ boolean q3(C2514a0 c2514a0, g gVar, long j11, long j12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = c2514a0.viewportSize;
        }
        long j13 = j11;
        if ((i11 & 2) != 0) {
            j12 = o.INSTANCE.b();
        }
        return c2514a0.p3(gVar, j13, j12);
    }

    private final void r3(long viewportAdjustmentForReverseScroll) {
        InterfaceC2616x interfaceC2616xW3 = w3();
        if (this.isAnimationRunning) {
            s2.e.c("launchAnimation called when previous animation was running");
        }
        f70.k.d(y2(), null, f70.q0.UNDISPATCHED, new c(new C2562j3(w3().b()), interfaceC2616xW3, viewportAdjustmentForReverseScroll, null), 1, null);
    }

    static /* synthetic */ void s3(C2514a0 c2514a0, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = o.INSTANCE.b();
        }
        c2514a0.r3(j11);
    }

    private final void u3(long size) {
        g gVarN3;
        long j11 = this.viewportSize;
        this.viewportSize = size;
        if (j3(size, j11) >= 0 || this.isAnimationRunning || this.trackingFocusedChild || (gVarN3 = n3()) == null) {
            return;
        }
        if (q3(this, gVarN3, j11, 0L, 2, null)) {
            this.childWasMaxVisibleBeforeViewportShrunk = true;
        }
    }

    private final long v3(g childBounds, long containerSize, long containerOffset) {
        long jE = t.e(containerSize);
        int i11 = b.f59378a[this.orientation.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return e.e((((long) Float.floatToRawIntBits(w3().a(childBounds.getLeft() - o.i(containerOffset), childBounds.getRight() - childBounds.getLeft(), Float.intBitsToFloat((int) (jE >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        return e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(w3().a(childBounds.getTop() - o.j(containerOffset), childBounds.getBottom() - childBounds.getTop(), Float.intBitsToFloat((int) (jE & 4294967295L))))) & 4294967295L));
    }

    private final InterfaceC2616x w3() {
        InterfaceC2616x interfaceC2616x = this.bringIntoViewSpec;
        return interfaceC2616x == null ? (InterfaceC2616x) n5.i.a(this, C2624z.c()) : interfaceC2616x;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // z2.i
    public g d2(g localRect) {
        if (s.e(this.viewportSize, s.INSTANCE.a())) {
            s2.e.c("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return l3(localRect);
    }

    @Override // n5.d0
    public void h(long size) {
        long jB;
        if (!q0.isKeepInViewFocusObservationChangeEnabled) {
            u3(size);
            return;
        }
        long j11 = this.viewportSize;
        this.viewportSize = size;
        if (j3(size, j11) < 0) {
            if (this.reverseDirection) {
                jB = o.INSTANCE.b();
            } else if (this.orientation == EnumC2622y1.Vertical) {
                jB = o.d((((long) 0) << 32) | (((long) (((int) (j11 & 4294967295L)) - ((int) (size & 4294967295L)))) & 4294967295L));
            } else {
                jB = o.d((((long) (((int) (j11 >> 32)) - ((int) (size >> 32)))) << 32) | (((long) 0) & 4294967295L));
            }
            long j12 = jB;
            g gVarInvoke = this.getFocusedRect.invoke();
            if (gVarInvoke != null && !this.isAnimationRunning && !this.trackingFocusedChild && q3(this, gVarInvoke, j11, 0L, 2, null)) {
                if (q3(this, gVarInvoke, 0L, j12, 1, null)) {
                    return;
                }
                this.trackingFocusedChild = true;
                r3(j12);
            }
        }
    }

    /* JADX INFO: renamed from: o3, reason: from getter */
    public final long getViewportSize() {
        return this.viewportSize;
    }

    public final void t3(InterfaceC2371a0 newBounds) {
        C2514a0 c2514a0;
        g gVarN3;
        this.focusedChild = newBounds;
        if (!this.childWasMaxVisibleBeforeViewportShrunk || (gVarN3 = n3()) == null) {
            c2514a0 = this;
        } else {
            c2514a0 = this;
            if (!q3(c2514a0, gVarN3, this.viewportSize, 0L, 2, null)) {
                c2514a0.trackingFocusedChild = true;
                s3(this, 0L, 1, null);
            }
        }
        c2514a0.childWasMaxVisibleBeforeViewportShrunk = false;
    }

    @Override // z2.i
    public Object u1(z30.a<g> aVar, Continuation<? super j0> continuation) {
        g gVarInvoke = aVar.invoke();
        if (gVarInvoke != null && !q3(this, gVarInvoke, 0L, 0L, 3, null)) {
            f70.p pVar = new f70.p(q30.b.c(continuation), 1);
            pVar.B();
            if (this.bringIntoViewRequests.d(new a(aVar, pVar)) && !this.isAnimationRunning) {
                s3(this, 0L, 1, null);
            }
            Object objU = pVar.u();
            if (objU == q30.b.f()) {
                kotlin.coroutines.jvm.internal.h.c(continuation);
            }
            return objU == q30.b.f() ? objU : j0.f45804a;
        }
        return j0.f45804a;
    }

    public final void x3(EnumC2622y1 orientation, boolean reverseDirection, InterfaceC2616x bringIntoViewSpec) {
        this.orientation = orientation;
        this.reverseDirection = reverseDirection;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }
}
