package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f2.p0;
import f2.t0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import m20.a;
import z30.p;

/* JADX INFO: renamed from: z3.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RecomposeScopeImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b.\b\u0001\u0018\u0000 92\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001eB\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\f\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\b2\u0018\u0010\n\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0007J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J)\u0010\u001e\u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0018J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00102\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b*\u0010&J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010\u0018J#\u0010.\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0010\u0018\u00010,2\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b.\u0010/R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0007R\u0016\u00106\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R$\u0010=\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010>R\u0016\u0010?\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00105R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010AR*\u0010E\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010J\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010M\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8@@BX\u0080\u000e¢\u0006\f\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\u0011\u0010O\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bN\u0010GR\u0011\u0010Q\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bP\u0010GR$\u0010T\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010G\"\u0004\bS\u0010IR$\u0010W\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010G\"\u0004\bV\u0010IR$\u0010Z\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010G\"\u0004\bY\u0010IR$\u0010]\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010G\"\u0004\b\\\u0010IR$\u0010`\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010G\"\u0004\b_\u0010IR$\u0010c\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010G\"\u0004\bb\u0010IR$\u0010f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010G\"\u0004\be\u0010IR$\u0010h\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010G\"\u0004\b5\u0010IR$\u0010k\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010G\"\u0004\bj\u0010IR\u0011\u0010m\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bl\u0010G¨\u0006n"}, d2 = {"Lz3/p3;", "Lz3/m4;", "Lz3/n3;", "", "Lz3/r3;", "owner", "<init>", "(Lz3/r3;)V", "Lz3/z0;", "Lf2/t0;", "dependencies", "", "d", "(Lz3/z0;Lf2/t0;)Z", "Lz3/q;", "composer", "Ll30/j0;", "e", "(Lz3/q;)V", "value", "Lz3/q1;", "v", "(Ljava/lang/Object;)Lz3/q1;", "A", "()V", "c", "invalidate", "Lkotlin/Function2;", "", "block", "a", "(Lz30/p;)V", "token", i.f21752m, "(I)V", "C", "instance", "z", "(Ljava/lang/Object;)Z", "y", "(Lz3/z0;Ljava/lang/Object;)V", "instances", "x", "B", "Lkotlin/Function1;", "Lz3/d0;", "f", "(I)Lz30/l;", "Lz3/r3;", "getOwner$runtime", "()Lz3/r3;", "setOwner$runtime", "b", "I", "flags", "Lz3/b;", "Lz3/b;", "h", "()Lz3/b;", a.f49006c, "(Lz3/b;)V", "anchor", "Lz30/p;", "currentToken", "Lf2/p0;", "Lf2/p0;", "trackedInstances", "g", "Lf2/t0;", "trackedDependencies", "o", "()Z", "J", "(Z)V", "rereading", "s", "N", "skipped", "u", "valid", "i", "canRecompose", "t", "O", "used", "r", "M", "reusing", "p", "K", "resetReusing", "m", i.f21753n, "paused", "q", i.f21760u, "resuming", "j", "E", "defaultsInScope", "k", "F", "defaultsInvalid", "n", "requiresRecompose", "l", "G", "forcedRecompose", "w", "isConditional", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3898p3 implements InterfaceC3878m4, InterfaceC3884n3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f91655i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3912r3 owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int flags;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C3796b anchor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p<? super InterfaceC3901q, ? super Integer, j0> block;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int currentToken;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private p0<Object> trackedInstances;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private t0<InterfaceC3965z0<?>, Object> trackedDependencies;

    /* JADX INFO: renamed from: z3.p3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RecomposeScopeImpl.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lz3/p3$a;", "", "<init>", "()V", "Lz3/t4;", "slots", "", "Lz3/b;", "anchors", "Lz3/r3;", "newOwner", "Ll30/j0;", "a", "(Lz3/t4;Ljava/util/List;Lz3/r3;)V", "Lz3/q4;", "", "b", "(Lz3/q4;Ljava/util/List;)Z", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(SlotWriter slots, List<C3796b> anchors, InterfaceC3912r3 newOwner) {
            if (anchors.isEmpty()) {
                return;
            }
            int size = anchors.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object objF1 = slots.f1(anchors.get(i11), 0);
                C3898p3 c3898p3 = objF1 instanceof C3898p3 ? (C3898p3) objF1 : null;
                if (c3898p3 != null) {
                    c3898p3.c(newOwner);
                }
            }
        }

        public final boolean b(C3906q4 slots, List<C3796b> anchors) {
            if (!anchors.isEmpty()) {
                int size = anchors.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C3796b c3796b = anchors.get(i11);
                    if (slots.B(c3796b) && (slots.D(slots.c(c3796b), 0) instanceof C3898p3)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    public C3898p3(InterfaceC3912r3 interfaceC3912r3) {
        this.owner = interfaceC3912r3;
    }

    private final void J(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 32 : i11 & (-33);
    }

    private final void N(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 16 : i11 & (-17);
    }

    private final boolean d(InterfaceC3965z0<?> interfaceC3965z0, t0<InterfaceC3965z0<?>, Object> t0Var) {
        s.g(interfaceC3965z0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        InterfaceC3830f5<?> interfaceC3830f5F = interfaceC3965z0.f();
        if (interfaceC3830f5F == null) {
            interfaceC3830f5F = C3837g5.r();
        }
        return !interfaceC3830f5F.b(interfaceC3965z0.a0().a(), t0Var.e(interfaceC3965z0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 g(kotlin.C3898p3 r18, int r19, f2.p0 r20, kotlin.InterfaceC3811d0 r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            int r4 = r0.currentToken
            if (r4 != r1) goto L8a
            f2.p0<java.lang.Object> r4 = r0.trackedInstances
            boolean r4 = kotlin.jvm.internal.s.e(r2, r4)
            if (r4 == 0) goto L8a
            boolean r4 = r3 instanceof kotlin.C3839h0
            if (r4 == 0) goto L8a
            long[] r4 = r2.metadata
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L8a
            r7 = 0
        L20:
            r8 = r4[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L85
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L3a:
            if (r12 >= r10) goto L82
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L79
            int r13 = r7 << 3
            int r13 = r13 + r12
            java.lang.Object[] r14 = r2.keys
            r14 = r14[r13]
            int[] r15 = r2.values
            r15 = r15[r13]
            if (r15 == r1) goto L54
            r15 = 1
            goto L55
        L54:
            r15 = 0
        L55:
            if (r15 == 0) goto L71
            r6 = r3
            z3.h0 r6 = (kotlin.C3839h0) r6
            r6.X(r14, r0)
            r17 = r11
            boolean r11 = r14 instanceof kotlin.InterfaceC3965z0
            if (r11 == 0) goto L73
            r11 = r14
            z3.z0 r11 = (kotlin.InterfaceC3965z0) r11
            r6.W(r11)
            f2.t0<z3.z0<?>, java.lang.Object> r6 = r0.trackedDependencies
            if (r6 == 0) goto L73
            r6.u(r14)
            goto L73
        L71:
            r17 = r11
        L73:
            if (r15 == 0) goto L7b
            r2.s(r13)
            goto L7b
        L79:
            r17 = r11
        L7b:
            long r8 = r8 >> r17
            int r12 = r12 + 1
            r11 = r17
            goto L3a
        L82:
            r6 = r11
            if (r10 != r6) goto L8a
        L85:
            if (r7 == r5) goto L8a
            int r7 = r7 + 1
            goto L20
        L8a:
            l30.j0 r0 = l30.j0.f45804a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3898p3.g(z3.p3, int, f2.p0, z3.d0):l30.j0");
    }

    private final boolean o() {
        return (this.flags & 32) != 0;
    }

    public final void A() {
        InterfaceC3912r3 interfaceC3912r3 = this.owner;
        if (interfaceC3912r3 != null) {
            interfaceC3912r3.f(this);
        }
        this.owner = null;
        this.trackedInstances = null;
        this.trackedDependencies = null;
        this.block = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B() {
        /*
            r17 = this;
            r1 = r17
            z3.r3 r0 = r1.owner
            if (r0 == 0) goto L60
            f2.p0<java.lang.Object> r2 = r1.trackedInstances
            if (r2 == 0) goto L60
            r3 = 1
            r1.J(r3)
            r3 = 0
            java.lang.Object[] r4 = r2.keys     // Catch: java.lang.Throwable -> L4b
            int[] r5 = r2.values     // Catch: java.lang.Throwable -> L4b
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L4b
            int r6 = r2.length     // Catch: java.lang.Throwable -> L4b
            int r6 = r6 + (-2)
            if (r6 < 0) goto L58
            r7 = r3
        L1b:
            r8 = r2[r7]     // Catch: java.lang.Throwable -> L4b
            long r10 = ~r8     // Catch: java.lang.Throwable -> L4b
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L53
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Throwable -> L4b
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r3
        L35:
            if (r12 >= r10) goto L51
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4d
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r4[r13]     // Catch: java.lang.Throwable -> L4b
            r13 = r5[r13]     // Catch: java.lang.Throwable -> L4b
            r0.a(r14)     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r0 = move-exception
            goto L5c
        L4d:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L35
        L51:
            if (r10 != r11) goto L58
        L53:
            if (r7 == r6) goto L58
            int r7 = r7 + 1
            goto L1b
        L58:
            r1.J(r3)
            return
        L5c:
            r1.J(r3)
            throw r0
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3898p3.B():void");
    }

    public final void C() {
        if (r()) {
            return;
        }
        N(true);
    }

    public final void D(C3796b c3796b) {
        this.anchor = c3796b;
    }

    public final void E(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 2 : i11 & (-3);
    }

    public final void F(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 4 : i11 & (-5);
    }

    public final void G(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 64 : i11 & (-65);
    }

    public final void H(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 256 : i11 & (-257);
    }

    public final void I(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 8 : i11 & (-9);
    }

    public final void K(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | WXMediaMessage.DESCRIPTION_LENGTH_LIMIT : i11 & (-1025);
    }

    public final void L(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 512 : i11 & (-513);
    }

    public final void M(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 128 : i11 & (-129);
    }

    public final void O(boolean z11) {
        int i11 = this.flags;
        this.flags = z11 ? i11 | 1 : i11 & (-2);
    }

    public final void P(int token) {
        this.currentToken = token;
        N(false);
    }

    @Override // kotlin.InterfaceC3878m4
    public void a(p<? super InterfaceC3901q, ? super Integer, j0> block) {
        this.block = block;
    }

    public final void c(InterfaceC3912r3 owner) {
        this.owner = owner;
    }

    public final void e(InterfaceC3901q composer) {
        p<? super InterfaceC3901q, ? super Integer, j0> pVar = this.block;
        if (pVar == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
        pVar.invoke(composer, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z30.l<kotlin.InterfaceC3811d0, l30.j0> f(final int r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            f2.p0<java.lang.Object> r2 = r0.trackedInstances
            r3 = 0
            if (r2 == 0) goto L5b
            boolean r4 = r0.s()
            if (r4 != 0) goto L5b
            java.lang.Object[] r4 = r2.keys
            int[] r5 = r2.values
            long[] r6 = r2.metadata
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L5b
            r8 = 0
            r9 = r8
        L1c:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L56
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L36:
            if (r14 >= r12) goto L54
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L50
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r4[r15]
            r15 = r5[r15]
            if (r15 == r1) goto L50
            z3.o3 r3 = new z3.o3
            r3.<init>()
            return r3
        L50:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L36
        L54:
            if (r12 != r13) goto L5b
        L56:
            if (r9 == r7) goto L5b
            int r9 = r9 + 1
            goto L1c
        L5b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3898p3.f(int):z30.l");
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final C3796b getAnchor() {
        return this.anchor;
    }

    public final boolean i() {
        return this.block != null;
    }

    @Override // kotlin.InterfaceC3884n3
    public void invalidate() {
        InterfaceC3912r3 interfaceC3912r3 = this.owner;
        if (interfaceC3912r3 != null) {
            interfaceC3912r3.e(this, null);
        }
    }

    public final boolean j() {
        return (this.flags & 2) != 0;
    }

    public final boolean k() {
        return (this.flags & 4) != 0;
    }

    public final boolean l() {
        return (this.flags & 64) != 0;
    }

    public final boolean m() {
        return (this.flags & 256) != 0;
    }

    public final boolean n() {
        return (this.flags & 8) != 0;
    }

    public final boolean p() {
        return (this.flags & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0;
    }

    public final boolean q() {
        return (this.flags & 512) != 0;
    }

    public final boolean r() {
        return (this.flags & 128) != 0;
    }

    public final boolean s() {
        return (this.flags & 16) != 0;
    }

    public final boolean t() {
        return (this.flags & 1) != 0;
    }

    public final boolean u() {
        if (this.owner != null) {
            C3796b c3796b = this.anchor;
            if (c3796b != null ? c3796b.b() : false) {
                return true;
            }
        }
        return false;
    }

    public final EnumC3903q1 v(Object value) {
        EnumC3903q1 enumC3903q1E;
        InterfaceC3912r3 interfaceC3912r3 = this.owner;
        return (interfaceC3912r3 == null || (enumC3903q1E = interfaceC3912r3.e(this, value)) == null) ? EnumC3903q1.IGNORED : enumC3903q1E;
    }

    public final boolean w() {
        return this.trackedDependencies != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean x(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != 0) goto L8
            return r2
        L8:
            f2.t0<z3.z0<?>, java.lang.Object> r3 = r0.trackedDependencies
            if (r3 != 0) goto Ld
            return r2
        Ld:
            boolean r4 = r1 instanceof kotlin.InterfaceC3965z0
            if (r4 == 0) goto L18
            z3.z0 r1 = (kotlin.InterfaceC3965z0) r1
            boolean r1 = r0.d(r1, r3)
            return r1
        L18:
            boolean r4 = r1 instanceof f2.h1
            if (r4 == 0) goto L72
            f2.h1 r1 = (f2.h1) r1
            boolean r4 = r1.e()
            r5 = 0
            if (r4 == 0) goto L71
            java.lang.Object[] r4 = r1.elements
            long[] r1 = r1.metadata
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L71
            r7 = r5
        L2f:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L6c
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L49:
            if (r12 >= r10) goto L6a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L66
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            boolean r14 = r13 instanceof kotlin.InterfaceC3965z0
            if (r14 == 0) goto L65
            z3.z0 r13 = (kotlin.InterfaceC3965z0) r13
            boolean r13 = r0.d(r13, r3)
            if (r13 == 0) goto L66
        L65:
            return r2
        L66:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L49
        L6a:
            if (r10 != r11) goto L71
        L6c:
            if (r7 == r6) goto L71
            int r7 = r7 + 1
            goto L2f
        L71:
            return r5
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3898p3.x(java.lang.Object):boolean");
    }

    public final void y(InterfaceC3965z0<?> instance, Object value) {
        t0<InterfaceC3965z0<?>, Object> t0Var = this.trackedDependencies;
        if (t0Var == null) {
            t0Var = new t0<>(0, 1, null);
            this.trackedDependencies = t0Var;
        }
        t0Var.x(instance, value);
    }

    public final boolean z(Object instance) {
        int i11 = 0;
        if (o()) {
            return false;
        }
        p0<Object> p0Var = this.trackedInstances;
        int i12 = 1;
        if (p0Var == null) {
            p0Var = new p0<>(i11, i12, null);
            this.trackedInstances = p0Var;
        }
        return p0Var.q(instance, this.currentToken, -1) == this.currentToken;
    }
}
