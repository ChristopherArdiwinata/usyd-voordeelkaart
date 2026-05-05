package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.u;
import n5.f0;
import n5.f1;
import n5.t0;
import z30.l;

/* JADX INFO: renamed from: l5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApproachMeasureScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ]\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010!\u001a\u00020\u001d*\u00020 H\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\r*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\r*\u00020 H\u0097\u0001¢\u0006\u0004\b%\u0010&J\u0014\u0010'\u001a\u00020\u001c*\u00020\rH\u0097\u0001¢\u0006\u0004\b'\u0010(J\u0014\u0010)\u001a\u00020\u001c*\u00020\u001dH\u0097\u0001¢\u0006\u0004\b)\u0010\u001fJ\u0014\u0010*\u001a\u00020\u001c*\u00020 H\u0097\u0001¢\u0006\u0004\b*\u0010\"J\u0014\u0010+\u001a\u00020 *\u00020\u001dH\u0097\u0001¢\u0006\u0004\b+\u0010,J\u0014\u0010-\u001a\u00020 *\u00020\u001cH\u0097\u0001¢\u0006\u0004\b-\u0010,J\u0014\u00100\u001a\u00020/*\u00020.H\u0097\u0001¢\u0006\u0004\b0\u00101J\u0014\u00102\u001a\u00020.*\u00020/H\u0097\u0001¢\u0006\u0004\b2\u00101JH\u00103\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u0013H\u0096\u0001¢\u0006\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010F\u001a\u00020?8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010CR\u0014\u0010P\u001a\u00020M8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020\u001d8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020\u001d8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bT\u0010R¨\u0006V"}, d2 = {"Ll5/g;", "Ll5/f;", "Ll5/x0;", "Ll5/r0;", "Ln5/f0;", "coordinator", "Ll5/e;", "approachNode", "<init>", "(Ln5/f0;Ll5/e;)V", "Ll5/a0;", "d", "(Ll5/a0;)Ll5/a0;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "Ll30/j0;", "rulers", "Ll5/s1$a;", "placementBlock", "Ll5/w0;", "y0", "(IILjava/util/Map;Lz30/l;Lz30/l;)Ll5/w0;", "Ll6/i;", "", "O1", "(F)F", "Ll6/w;", "X0", "(J)F", "O0", "(F)I", "X1", "(J)I", "I1", "(I)F", "J1", "g0", "p0", "(F)J", "a0", "Ll6/l;", "Lu4/k;", "i2", "(J)J", "b0", "R0", "(IILjava/util/Map;Lz30/l;)Ll5/w0;", "a", "Ln5/f0;", "G", "()Ln5/f0;", "b", "Ll5/e;", "F", "()Ll5/e;", i.f21752m, "(Ll5/e;)V", "", "c", "Z", "C", "()Z", "M", "(Z)V", "approachMeasureRequired", "Ll6/s;", i.f21753n, "()J", "lookaheadSize", "C0", "isLookingAhead", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2394g implements InterfaceC2390f, InterfaceC2461x0, InterfaceC2439r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f0 coordinator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2386e approachNode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean approachMeasureRequired;

    /* JADX INFO: renamed from: l5.g$a */
    /* JADX INFO: compiled from: ApproachMeasureScope.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\tR,\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u0012\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"l5/g$a", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "a", "I", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "Ljava/util/Map;", "l", "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "d", "Lz30/l;", "n", "()Lz30/l;", "rulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2458w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<AbstractC2370a, Integer> alignmentLines;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final l<InterfaceC2381c2, j0> rulers;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<AbstractC2444s1.a, j0> f45946e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ C2394g f45947f;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i11, int i12, Map<AbstractC2370a, Integer> map, l<? super InterfaceC2381c2, j0> lVar, l<? super AbstractC2444s1.a, j0> lVar2, C2394g c2394g) {
            this.f45946e = lVar2;
            this.f45947f = c2394g;
            this.width = i11;
            this.height = i12;
            this.alignmentLines = map;
            this.rulers = lVar;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() {
            return this.height;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: c, reason: from getter */
        public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() {
            return this.width;
        }

        @Override // kotlin.InterfaceC2458w0
        public Map<AbstractC2370a, Integer> l() {
            return this.alignmentLines;
        }

        @Override // kotlin.InterfaceC2458w0
        public void m() {
            this.f45946e.invoke(this.f45947f.getCoordinator().getPlacementScope());
        }

        @Override // kotlin.InterfaceC2458w0
        public l<InterfaceC2381c2, j0> n() {
            return this.rulers;
        }
    }

    public C2394g(f0 f0Var, InterfaceC2386e interfaceC2386e) {
        this.coordinator = f0Var;
        this.approachNode = interfaceC2386e;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final boolean getApproachMeasureRequired() {
        return this.approachMeasureRequired;
    }

    @Override // kotlin.InterfaceC2457w
    public boolean C0() {
        return false;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final InterfaceC2386e getApproachNode() {
        return this.approachNode;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final f0 getCoordinator() {
        return this.coordinator;
    }

    public long H() {
        t0 lookaheadDelegate = this.coordinator.getLookaheadDelegate();
        s.f(lookaheadDelegate);
        InterfaceC2458w0 interfaceC2458w0X1 = lookaheadDelegate.x1();
        return l6.s.c((((long) interfaceC2458w0X1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) interfaceC2458w0X1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
    }

    @Override // l6.e
    public float I1(int i11) {
        return this.coordinator.I1(i11);
    }

    @Override // l6.e
    public float J1(float f11) {
        return this.coordinator.J1(f11);
    }

    public final void M(boolean z11) {
        this.approachMeasureRequired = z11;
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    @Override // l6.e
    public int O0(float f11) {
        return this.coordinator.O0(f11);
    }

    @Override // l6.e
    public float O1(float f11) {
        return this.coordinator.O1(f11);
    }

    public final void P(InterfaceC2386e interfaceC2386e) {
        this.approachNode = interfaceC2386e;
    }

    @Override // kotlin.InterfaceC2461x0
    public InterfaceC2458w0 R0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super AbstractC2444s1.a, j0> placementBlock) {
        return this.coordinator.R0(width, height, alignmentLines, placementBlock);
    }

    @Override // l6.e
    public float X0(long j11) {
        return this.coordinator.X0(j11);
    }

    @Override // l6.e
    public int X1(long j11) {
        return this.coordinator.X1(j11);
    }

    @Override // l6.m
    public long a0(float f11) {
        return this.coordinator.a0(f11);
    }

    @Override // l6.e
    public long b0(long j11) {
        return this.coordinator.b0(j11);
    }

    @Override // kotlin.InterfaceC2439r0
    public InterfaceC2371a0 d(InterfaceC2371a0 interfaceC2371a0) {
        C2431p0 lookaheadLayoutCoordinates;
        if (interfaceC2371a0 instanceof C2431p0) {
            return interfaceC2371a0;
        }
        if (interfaceC2371a0 instanceof f1) {
            t0 lookaheadDelegate = ((f1) interfaceC2371a0).getLookaheadDelegate();
            return (lookaheadDelegate == null || (lookaheadLayoutCoordinates = lookaheadDelegate.getLookaheadLayoutCoordinates()) == null) ? interfaceC2371a0 : lookaheadLayoutCoordinates;
        }
        k5.a.b("Unsupported LayoutCoordinates");
        throw new KotlinNothingValueException();
    }

    @Override // l6.m
    public float g0(long j11) {
        return this.coordinator.g0(j11);
    }

    @Override // l6.e
    public float getDensity() {
        return this.coordinator.getDensity();
    }

    @Override // kotlin.InterfaceC2457w
    public u getLayoutDirection() {
        return this.coordinator.getLayoutDirection();
    }

    @Override // l6.e
    public long i2(long j11) {
        return this.coordinator.i2(j11);
    }

    @Override // l6.e
    public long p0(float f11) {
        return this.coordinator.p0(f11);
    }

    @Override // kotlin.InterfaceC2461x0
    public InterfaceC2458w0 y0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super InterfaceC2381c2, j0> rulers, l<? super AbstractC2444s1.a, j0> placementBlock) {
        if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
            k5.a.c("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(width, height, alignmentLines, rulers, placementBlock, this);
    }
}
