package n5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.C2431p0;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import v4.d3;

/* JADX INFO: compiled from: LookaheadDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0018\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\u000bJ\u000f\u0010\u001b\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001b\u0010\u0012J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\u000bR$\u00104\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R(\u0010A\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010;8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b=\u0010>\"\u0004\b?\u0010@R \u0010G\u001a\b\u0012\u0004\u0012\u00020\f0B8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010J\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010M\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020;8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010LR\u0014\u0010V\u001a\u00020S8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010[\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0016\u0010]\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010IR\u0014\u0010a\u001a\u00020^8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010/R\u0014\u0010k\u001a\u00020i8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bj\u0010/R\u0014\u0010o\u001a\u00020l8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0016\u0010s\u001a\u0004\u0018\u00010p8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006t"}, d2 = {"Ln5/t0;", "Ll5/u0;", "Ln5/s0;", "Ln5/f1;", "coordinator", "<init>", "(Ln5/f1;)V", "Ll6/o;", "position", "Ll30/j0;", "v2", "(J)V", "Ll5/a;", "alignmentLine", "", "k2", "(Ll5/a;)I", "R1", "()V", "", "zIndex", "Lkotlin/Function1;", "Lv4/d3;", "layerBlock", "c1", "(JFLz30/l;)V", "w2", "u2", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", "m0", OTUXParamsKeys.OT_UX_WIDTH, "W", "s", "ancestor", "", "excludingAgnosticOffset", "x2", "(Ln5/t0;Z)J", "q", "Ln5/f1;", "o2", "()Ln5/f1;", "r", "J", "B1", "()J", "y2", "", "x", "Ljava/util/Map;", "oldAlignmentLines", "Ll5/p0;", "y", "Ll5/p0;", "p2", "()Ll5/p0;", "lookaheadLayoutCoordinates", "Ll5/w0;", "result", "A", "Ll5/w0;", "z2", "(Ll5/w0;)V", "_measureResult", "Lf2/p0;", "B", "Lf2/p0;", "m2", "()Lf2/p0;", "cachedAlignmentLinesMap", "v1", "()Ln5/s0;", "child", "w1", "()Z", "hasMeasureResult", "x1", "()Ll5/w0;", "measureResult", "C0", "isLookingAhead", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "getDensity", "()F", "density", "N1", "fontScale", "y1", "parent", "Ln5/j0;", "h2", "()Ln5/j0;", "layoutNode", "Ll5/a0;", m20.a.f49006c, "()Ll5/a0;", "coordinates", "Ll6/s;", "s2", "size", "Ll6/c;", "n2", "constraints", "Ln5/b;", "j2", "()Ln5/b;", "alignmentLinesOwner", "", "e", "()Ljava/lang/Object;", "parentData", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class t0 extends s0 implements InterfaceC2451u0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private InterfaceC2458w0 _measureResult;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f1 coordinator;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Map<AbstractC2370a, Integer> oldAlignmentLines;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long position = l6.o.INSTANCE.b();

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final C2431p0 lookaheadLayoutCoordinates = new C2431p0(this);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final f2.p0<AbstractC2370a> cachedAlignmentLinesMap = f2.z0.b();

    public t0(f1 f1Var) {
        this.coordinator = f1Var;
    }

    private final void v2(long position) {
        if (!l6.o.h(getPosition(), position)) {
            y2(position);
            u0 lookaheadPassDelegate = getLayoutNode().getLayoutDelegate().getLookaheadPassDelegate();
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.Y1();
            }
            D1(this.coordinator);
        }
        if (getIsPlacingForAlignment()) {
            return;
        }
        p1(x1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z2(InterfaceC2458w0 interfaceC2458w0) {
        Map<AbstractC2370a, Integer> map;
        if (interfaceC2458w0 != null) {
            d1(l6.s.c((((long) interfaceC2458w0.getF46170b()) & 4294967295L) | (((long) interfaceC2458w0.getF46169a()) << 32)));
        } else {
            d1(l6.s.INSTANCE.a());
        }
        if (!kotlin.jvm.internal.s.e(this._measureResult, interfaceC2458w0) && interfaceC2458w0 != null && ((((map = this.oldAlignmentLines) != null && !map.isEmpty()) || !interfaceC2458w0.l().isEmpty()) && !kotlin.jvm.internal.s.e(interfaceC2458w0.l(), this.oldAlignmentLines))) {
            j2().getAlignmentLines().m();
            Map linkedHashMap = this.oldAlignmentLines;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.oldAlignmentLines = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(interfaceC2458w0.l());
        }
        this._measureResult = interfaceC2458w0;
    }

    @Override // n5.s0
    /* JADX INFO: renamed from: B1, reason: from getter */
    public long getPosition() {
        return this.position;
    }

    @Override // n5.s0, kotlin.InterfaceC2457w
    public boolean C0() {
        return true;
    }

    @Override // n5.s0
    public InterfaceC2371a0 D() {
        return this.lookaheadLayoutCoordinates;
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    @Override // n5.s0
    public void R1() {
        c1(getPosition(), 0.0f, null);
    }

    public abstract int W(int width);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1
    public final void c1(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock) {
        v2(position);
        if (getIsShallowPlacing()) {
            return;
        }
        u2();
    }

    @Override // kotlin.InterfaceC2464y0, kotlin.InterfaceC2454v
    /* JADX INFO: renamed from: e */
    public Object getParentData() {
        return this.coordinator.getParentData();
    }

    @Override // l6.e
    public float getDensity() {
        return this.coordinator.getDensity();
    }

    @Override // kotlin.InterfaceC2457w
    public l6.u getLayoutDirection() {
        return this.coordinator.getLayoutDirection();
    }

    @Override // n5.s0, n5.x0
    /* JADX INFO: renamed from: h2 */
    public j0 getLayoutNode() {
        return this.coordinator.getLayoutNode();
    }

    public abstract int j0(int height);

    public b j2() {
        b bVarO = this.coordinator.getLayoutNode().getLayoutDelegate().o();
        kotlin.jvm.internal.s.f(bVarO);
        return bVarO;
    }

    public final int k2(AbstractC2370a alignmentLine) {
        return this.cachedAlignmentLinesMap.e(alignmentLine, Integer.MIN_VALUE);
    }

    public abstract int m0(int height);

    protected final f2.p0<AbstractC2370a> m2() {
        return this.cachedAlignmentLinesMap;
    }

    public final long n2() {
        return getMeasurementConstraints();
    }

    /* JADX INFO: renamed from: o2, reason: from getter */
    public final f1 getCoordinator() {
        return this.coordinator;
    }

    /* JADX INFO: renamed from: p2, reason: from getter */
    public final C2431p0 getLookaheadLayoutCoordinates() {
        return this.lookaheadLayoutCoordinates;
    }

    public abstract int s(int width);

    public final long s2() {
        return l6.s.c((((long) getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L) | (((long) getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32));
    }

    protected void u2() {
        x1().m();
    }

    @Override // n5.s0
    public s0 v1() {
        f1 wrapped = this.coordinator.getWrapped();
        if (wrapped != null) {
            return wrapped.getLookaheadDelegate();
        }
        return null;
    }

    @Override // n5.s0
    public boolean w1() {
        return this._measureResult != null;
    }

    public final void w2(long position) {
        v2(l6.o.m(position, getApparentToRealOffset()));
    }

    @Override // n5.s0
    public InterfaceC2458w0 x1() {
        InterfaceC2458w0 interfaceC2458w0 = this._measureResult;
        if (interfaceC2458w0 != null) {
            return interfaceC2458w0;
        }
        k5.a.d("LookaheadDelegate has not been measured yet when measureResult is requested.");
        throw new KotlinNothingValueException();
    }

    public final long x2(t0 ancestor, boolean excludingAgnosticOffset) {
        long jB = l6.o.INSTANCE.b();
        t0 lookaheadDelegate = this;
        while (!kotlin.jvm.internal.s.e(lookaheadDelegate, ancestor)) {
            if (!lookaheadDelegate.getIsPlacedUnderMotionFrameOfReference() || !excludingAgnosticOffset) {
                jB = l6.o.m(jB, lookaheadDelegate.getPosition());
            }
            f1 wrappedBy = lookaheadDelegate.coordinator.getWrappedBy();
            kotlin.jvm.internal.s.f(wrappedBy);
            lookaheadDelegate = wrappedBy.getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
        }
        return jB;
    }

    @Override // n5.s0
    public s0 y1() {
        f1 wrappedBy = this.coordinator.getWrappedBy();
        if (wrappedBy != null) {
            return wrappedBy.getLookaheadDelegate();
        }
        return null;
    }

    public void y2(long j11) {
        this.position = j11;
    }
}
