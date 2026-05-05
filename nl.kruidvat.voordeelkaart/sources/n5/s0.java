package n5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2373a2;
import kotlin.AbstractC2444s1;
import kotlin.C2375b0;
import kotlin.C2429o2;
import kotlin.C2448t1;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2381c2;
import kotlin.InterfaceC2458w0;
import kotlin.Metadata;
import n5.j0;

/* JADX INFO: compiled from: LookaheadDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b!\u0018\u0000 \u0081\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0082\u0001\u0083\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\n2\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0018\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0086\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\nH ¢\u0006\u0004\b(\u0010\u0005J\u0013\u0010*\u001a\u00020\n*\u00020)H\u0004¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020,2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b0\u00101J]\u0010<\u001a\u00020;2\u0006\u00102\u001a\u00020$2\u0006\u00103\u001a\u00020$2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020$042\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\n\u0018\u0001062\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\n06H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010;H\u0000¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010A\u001a\u00020,¢\u0006\u0004\bB\u0010CR\u001c\u0010G\u001a\b\u0018\u00010DR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010J\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\n\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010S\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010!R\"\u0010W\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010O\u001a\u0004\bU\u0010Q\"\u0004\bV\u0010!R\"\u0010[\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010O\u001a\u0004\bY\u0010Q\"\u0004\bZ\u0010!R\u0017\u0010`\u001a\u0002098\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR0\u0010h\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0019\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010k\u001a\u00060DR\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0016\u0010q\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0016\u0010s\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\br\u0010pR\u0014\u0010u\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0014\u0010{\u001a\u00020x8&X¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0014\u0010~\u001a\u00020;8 X \u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010Q¨\u0006\u0084\u0001"}, d2 = {"Ln5/s0;", "Ll5/s1;", "Ln5/x0;", "Ln5/a1;", "<init>", "()V", "Ln5/j0;", "layoutNode", "Ll5/a2;", "ruler", "Ll30/j0;", "j1", "(Ln5/j0;Ll5/a2;)V", "r1", "(Ll5/a2;)Ln5/s0;", "Ln5/v1;", "placeableResult", "Ll6/o;", "positionOnScreen", "Ll6/s;", "size", "l1", "(Ln5/v1;JJ)V", "o1", "(Ln5/v1;)V", "Lf2/u0;", "Ln5/m2;", "layoutNodes", "M1", "(Lf2/u0;)V", "", "newMFR", "M", "(Z)V", "Ll5/a;", "alignmentLine", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ll5/a;)I", "k1", "R1", "Ln5/f1;", "D1", "(Ln5/f1;)V", "", "defaultValue", "u1", "(Ll5/a2;F)F", "E1", "(Ll5/a2;)V", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "rulers", "Ll5/s1$a;", "placementBlock", "Ll5/w0;", "y0", "(IILjava/util/Map;Lz30/l;Lz30/l;)Ll5/w0;", "result", "p1", "(Ll5/w0;)V", "value", "P1", "(Ll5/a2;F)V", "Ln5/s0$c;", "f", "Ln5/s0$c;", "_rulerScope", "g", "Lz30/l;", "rulersLambda", "h", "Ln5/v1;", "cachedRulerPlaceableResult", "i", "Z", "G1", "()Z", "T1", "isPlacedUnderMotionFrameOfReference", "j", "L1", "Y1", "isShallowPlacing", "k", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "W1", "isPlacingForAlignment", "l", "Ll5/s1$a;", "A1", "()Ll5/s1$a;", "placementScope", "Ln5/z1;", "m", "Ln5/z1;", "rulerValues", "Lf2/t0;", "n", "Lf2/t0;", "rulerReaders", "C1", "()Ln5/s0$c;", "rulerScope", "B1", "()J", "position", "v1", "()Ln5/s0;", "child", "y1", "parent", "w1", "hasMeasureResult", "h2", "()Ln5/j0;", "Ll5/a0;", m20.a.f49006c, "()Ll5/a0;", "coordinates", "x1", "()Ll5/w0;", "measureResult", "C0", "isLookingAhead", "o", "c", "b", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class s0 extends AbstractC2444s1 implements x0, a1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final z30.l<v1, l30.j0> f51332p = a.f51342b;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private c _rulerScope;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super InterfaceC2381c2, l30.j0> rulersLambda;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private v1 cachedRulerPlaceableResult;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isPlacedUnderMotionFrameOfReference;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isShallowPlacing;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isPlacingForAlignment;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final AbstractC2444s1.a placementScope = C2448t1.a(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private z1 rulerValues;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private f2.t0<AbstractC2373a2, f2.u0<m2<j0>>> rulerReaders;

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/v1;", "result", "Ll30/j0;", "a", "(Ln5/v1;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<v1, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f51342b = new a();

        a() {
            super(1);
        }

        public final void a(v1 v1Var) {
            if (v1Var.m1()) {
                v1Var.getPlaceable().o1(v1Var);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(v1 v1Var) {
            a(v1Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0004¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006'"}, d2 = {"Ln5/s0$c;", "Ll5/c2;", "<init>", "(Ln5/s0;)V", "Ll5/a2;", "", "value", "Ll30/j0;", "h1", "(Ll5/a2;F)V", "", "a", "Z", "d", "()Z", "h", "(Z)V", "coordinatesAccessed", "Ll6/o;", "b", "J", "e", "()J", "l", "(J)V", "positionOnScreen", "Ll6/s;", "c", "o", "size", "Ll5/a0;", m20.a.f49006c, "()Ll5/a0;", "coordinates", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class c implements InterfaceC2381c2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean coordinatesAccessed;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long positionOnScreen = l6.o.INSTANCE.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private long size = l6.s.INSTANCE.a();

        public c() {
        }

        @Override // kotlin.InterfaceC2381c2
        public InterfaceC2371a0 D() {
            this.coordinatesAccessed = true;
            InterfaceC2371a0 interfaceC2371a0D = s0.this.D();
            if (l6.o.h(this.positionOnScreen, l6.o.INSTANCE.a())) {
                this.positionOnScreen = l6.p.d(C2375b0.j(interfaceC2371a0D));
                this.size = interfaceC2371a0D.b();
            }
            s0.this.getLayoutNode().getLayoutDelegate().H();
            return interfaceC2371a0D;
        }

        @Override // l6.m
        /* JADX INFO: renamed from: N1 */
        public float getFontScale() {
            return s0.this.getFontScale();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getCoordinatesAccessed() {
            return this.coordinatesAccessed;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getPositionOnScreen() {
            return this.positionOnScreen;
        }

        @Override // l6.e
        public float getDensity() {
            return s0.this.getDensity();
        }

        public final void h(boolean z11) {
            this.coordinatesAccessed = z11;
        }

        @Override // kotlin.InterfaceC2381c2
        public void h1(AbstractC2373a2 abstractC2373a2, float f11) {
            s0.this.P1(abstractC2373a2, f11);
        }

        public final void l(long j11) {
            this.positionOnScreen = j11;
        }

        public final void o(long j11) {
            this.size = j11;
        }
    }

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f51348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f51349d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v1 f51350e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j11, long j12, v1 v1Var) {
            super(0);
            this.f51348c = j11;
            this.f51349d = j12;
            this.f51350e = v1Var;
        }

        public final void a() {
            s0.this.C1().h(false);
            s0.this.C1().l(this.f51348c);
            s0.this.C1().o(this.f51349d);
            z30.l<InterfaceC2381c2, l30.j0> lVarN = this.f51350e.getResult().n();
            if (lVarN != null) {
                lVarN.invoke(s0.this.C1());
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"n5/s0$e", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "l", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "n", "()Lz30/l;", "rulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements InterfaceC2458w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f51351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f51352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<AbstractC2370a, Integer> f51353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<InterfaceC2381c2, l30.j0> f51354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<AbstractC2444s1.a, l30.j0> f51355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ s0 f51356f;

        /* JADX WARN: Multi-variable type inference failed */
        e(int i11, int i12, Map<AbstractC2370a, Integer> map, z30.l<? super InterfaceC2381c2, l30.j0> lVar, z30.l<? super AbstractC2444s1.a, l30.j0> lVar2, s0 s0Var) {
            this.f51351a = i11;
            this.f51352b = i12;
            this.f51353c = map;
            this.f51354d = lVar;
            this.f51355e = lVar2;
            this.f51356f = s0Var;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getHeight() {
            return this.f51352b;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: c, reason: from getter */
        public int getWidth() {
            return this.f51351a;
        }

        @Override // kotlin.InterfaceC2458w0
        public Map<AbstractC2370a, Integer> l() {
            return this.f51353c;
        }

        @Override // kotlin.InterfaceC2458w0
        public void m() {
            this.f51355e.invoke(this.f51356f.getPlacementScope());
        }

        @Override // kotlin.InterfaceC2458w0
        public z30.l<InterfaceC2381c2, l30.j0> n() {
            return this.f51354d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c C1() {
        c cVar = this._rulerScope;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this._rulerScope = cVar2;
        return cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void M1(f2.u0<m2<j0>> layoutNodes) {
        j0 j0Var;
        Object[] objArr = layoutNodes.elements;
        long[] jArr = layoutNodes.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128 && (j0Var = (j0) ((m2) objArr[(i11 << 3) + i13]).get()) != null) {
                        if (C0()) {
                            j0Var.D1(false);
                        } else {
                            j0Var.H1(false);
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x009f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void j1(n5.j0 r32, kotlin.AbstractC2373a2 r33) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.s0.j1(n5.j0, l5.a2):void");
    }

    private final void l1(v1 placeableResult, long positionOnScreen, long size) {
        s1 snapshotObserver;
        f2.t0<AbstractC2373a2, f2.u0<m2<j0>>> t0Var = this.rulerReaders;
        z1 z1Var = this.rulerValues;
        if (z1Var == null) {
            z1Var = new z1();
            this.rulerValues = z1Var;
        }
        q1 owner = getLayoutNode().getOwner();
        if (owner != null && (snapshotObserver = owner.getSnapshotObserver()) != null) {
            snapshotObserver.observer.k(placeableResult, f51332p, new d(positionOnScreen, size, placeableResult));
        }
        z1Var.d(C0(), this, t0Var);
    }

    static /* synthetic */ void n1(s0 s0Var, v1 v1Var, long j11, long j12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureRulers-OSxE8f4");
        }
        if ((i11 & 2) != 0) {
            j11 = l6.o.INSTANCE.a();
        }
        long j13 = j11;
        if ((i11 & 4) != 0) {
            j12 = l6.s.INSTANCE.a();
        }
        s0Var.l1(v1Var, j13, j12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o1(n5.v1 r15) {
        /*
            r14 = this;
            boolean r0 = r14.isPlacingForAlignment
            if (r0 == 0) goto L5
            goto L5b
        L5:
            l5.w0 r0 = r15.getResult()
            z30.l r0 = r0.n()
            f2.t0<l5.a2, f2.u0<n5.m2<n5.j0>>> r1 = r14.rulerReaders
            if (r0 != 0) goto L5c
            if (r1 == 0) goto L5b
            java.lang.Object[] r15 = r1.values
            long[] r0 = r1.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L58
            r3 = 0
            r4 = r3
        L1e:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L53
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L38:
            if (r9 >= r7) goto L51
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4d
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r15[r10]
            f2.u0 r10 = (f2.u0) r10
            r14.M1(r10)
        L4d:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L38
        L51:
            if (r7 != r8) goto L58
        L53:
            if (r4 == r2) goto L58
            int r4 = r4 + 1
            goto L1e
        L58:
            r1.k()
        L5b:
            return
        L5c:
            r11 = 6
            r12 = 0
            r7 = 0
            r9 = 0
            r5 = r14
            r6 = r15
            n1(r5, r6, r7, r9, r11, r12)
            r5.rulersLambda = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.s0.o1(n5.v1):void");
    }

    private final s0 r1(AbstractC2373a2 ruler) {
        s0 s0Var = this;
        while (true) {
            z1 z1Var = s0Var.rulerValues;
            if (z1Var != null && z1Var.b(ruler)) {
                return s0Var;
            }
            s0 s0VarY1 = s0Var.y1();
            if (s0VarY1 == null) {
                return s0Var;
            }
            s0Var = s0VarY1;
        }
    }

    /* JADX INFO: renamed from: A1, reason: from getter */
    public final AbstractC2444s1.a getPlacementScope() {
        return this.placementScope;
    }

    /* JADX INFO: renamed from: B1 */
    public abstract long getPosition();

    @Override // kotlin.InterfaceC2457w
    public boolean C0() {
        return false;
    }

    public abstract InterfaceC2371a0 D();

    protected final void D1(f1 f1Var) {
        n5.a aVarL;
        f1 wrapped = f1Var.getWrapped();
        if (!kotlin.jvm.internal.s.e(wrapped != null ? wrapped.getLayoutNode() : null, f1Var.getLayoutNode())) {
            f1Var.L2().l().m();
            return;
        }
        b bVarF = f1Var.L2().F();
        if (bVarF == null || (aVarL = bVarF.l()) == null) {
            return;
        }
        aVarL.m();
    }

    public final void E1(AbstractC2373a2 ruler) {
        f2.t0<AbstractC2373a2, f2.u0<m2<j0>>> t0Var = r1(ruler).rulerReaders;
        f2.u0<m2<j0>> u0VarU = t0Var != null ? t0Var.u(ruler) : null;
        if (u0VarU != null) {
            M1(u0VarU);
        }
    }

    /* JADX INFO: renamed from: G1, reason: from getter */
    public boolean getIsPlacedUnderMotionFrameOfReference() {
        return this.isPlacedUnderMotionFrameOfReference;
    }

    /* JADX INFO: renamed from: H1, reason: from getter */
    public final boolean getIsPlacingForAlignment() {
        return this.isPlacingForAlignment;
    }

    /* JADX INFO: renamed from: L1, reason: from getter */
    public final boolean getIsShallowPlacing() {
        return this.isShallowPlacing;
    }

    @Override // n5.a1
    public void M(boolean newMFR) {
        s0 s0VarY1 = y1();
        j0 layoutNode = s0VarY1 != null ? s0VarY1.getLayoutNode() : null;
        if (kotlin.jvm.internal.s.e(layoutNode, getLayoutNode())) {
            T1(newMFR);
            return;
        }
        if ((layoutNode != null ? layoutNode.j0() : null) != j0.e.LayingOut) {
            if ((layoutNode != null ? layoutNode.j0() : null) != j0.e.LookaheadLayingOut) {
                return;
            }
        }
        T1(newMFR);
    }

    @Override // kotlin.InterfaceC2464y0
    public final int P(AbstractC2370a alignmentLine) {
        int iK1;
        if (w1() && (iK1 = k1(alignmentLine)) != Integer.MIN_VALUE) {
            return iK1 + (alignmentLine instanceof C2429o2 ? l6.o.i(getApparentToRealOffset()) : l6.o.j(getApparentToRealOffset()));
        }
        return Integer.MIN_VALUE;
    }

    public final void P1(AbstractC2373a2 ruler, float value) {
        z1 z1Var = this.rulerValues;
        if (z1Var == null) {
            z1Var = new z1();
            this.rulerValues = z1Var;
        }
        z1Var.e(ruler, value);
    }

    public abstract void R1();

    public void T1(boolean z11) {
        this.isPlacedUnderMotionFrameOfReference = z11;
    }

    public final void W1(boolean z11) {
        this.isPlacingForAlignment = z11;
    }

    public final void Y1(boolean z11) {
        this.isShallowPlacing = z11;
    }

    /* JADX INFO: renamed from: h2 */
    public abstract j0 getLayoutNode();

    public abstract int k1(AbstractC2370a alignmentLine);

    /* JADX WARN: Removed duplicated region for block: B:66:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p1(kotlin.InterfaceC2458w0 r24) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.s0.p1(l5.w0):void");
    }

    public final float u1(AbstractC2373a2 ruler, float defaultValue) {
        if (this.isPlacingForAlignment) {
            return defaultValue;
        }
        s0 s0Var = this;
        while (true) {
            z1 z1Var = s0Var.rulerValues;
            float fC = z1Var != null ? z1Var.c(ruler, Float.NaN) : Float.NaN;
            if (!Float.isNaN(fC)) {
                s0Var.j1(getLayoutNode(), ruler);
                return ruler.a(fC, s0Var.D(), D());
            }
            s0 s0VarY1 = s0Var.y1();
            if (s0VarY1 == null) {
                s0Var.j1(getLayoutNode(), ruler);
                return defaultValue;
            }
            s0Var = s0VarY1;
        }
    }

    public abstract s0 v1();

    public abstract boolean w1();

    public abstract InterfaceC2458w0 x1();

    @Override // kotlin.InterfaceC2461x0
    public InterfaceC2458w0 y0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, z30.l<? super InterfaceC2381c2, l30.j0> rulers, z30.l<? super AbstractC2444s1.a, l30.j0> placementBlock) {
        if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
            k5.a.c("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new e(width, height, alignmentLines, rulers, placementBlock, this);
    }

    public abstract s0 y1();
}
