package n5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import n5.j0;

/* JADX INFO: compiled from: LayoutNodeLayoutDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\bJ\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010 \u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\"\u0010,\u001a\u00020%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00100\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0012\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\"\u00104\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0012\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010\u001fR\"\u00107\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b5\u0010\u001d\"\u0004\b6\u0010\u001fR\"\u0010=\u001a\u0002088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0016\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010A\u001a\u0002088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0016\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R*\u0010E\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0012\u001a\u0004\b1\u0010\u001d\"\u0004\bD\u0010\u001fR*\u0010H\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0012\u001a\u0004\b-\u0010\u001d\"\u0004\bG\u0010\u001fR*\u0010J\u001a\u0002082\u0006\u0010B\u001a\u0002088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b!\u0010:\"\u0004\bI\u0010<R*\u0010N\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010\u0012\u001a\u0004\bL\u0010\u001d\"\u0004\bM\u0010\u001fR*\u0010Q\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0012\u001a\u0004\bO\u0010\u001d\"\u0004\bP\u0010\u001fR*\u0010T\u001a\u0002082\u0006\u0010B\u001a\u0002088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0016\u001a\u0004\b&\u0010:\"\u0004\bS\u0010<R\u001a\u0010Y\u001a\u00020U8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010V\u001a\u0004\bW\u0010XR(\u0010^\u001a\u0004\u0018\u00010Z2\b\u0010B\u001a\u0004\u0018\u00010Z8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bL\u0010[\u001a\u0004\b\\\u0010]R\u0011\u0010b\u001a\u00020_8F¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0013\u0010d\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bC\u0010cR\u0013\u0010e\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bF\u0010cR\u0014\u0010f\u001a\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010:R\u0014\u0010h\u001a\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010:R\u0014\u0010j\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bi\u0010\u001dR\u0014\u0010k\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u001dR\u0014\u0010n\u001a\u00020l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010mR\u0016\u0010o\u001a\u0004\u0018\u00010l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010m¨\u0006p"}, d2 = {"Ln5/o0;", "", "Ln5/j0;", "layoutNode", "<init>", "(Ln5/j0;)V", "Ll30/j0;", m20.a.f49006c, "()V", "G", "E", "F", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Ll6/c;", "constraints", "J", "(J)V", "a", "Z", "B", "K", "C", "I", "Ln5/j0;", "l", "()Ln5/j0;", "", "b", "g", "()Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Z)V", "detachedFromParentLookaheadPass", "c", "h", "Q", "detachedFromParentLookaheadPlacement", "Ln5/j0$e;", "d", "Ln5/j0$e;", "n", "()Ln5/j0$e;", "R", "(Ln5/j0$e;)V", "layoutState", "e", "t", "W", "lookaheadMeasurePending", "f", "r", "U", "lookaheadLayoutPending", "s", "V", "lookaheadLayoutPendingForAlignment", "", "x", "()I", "X", "(I)V", "nextChildLookaheadPlaceOrder", "i", "y", "Y", "nextChildPlaceOrder", "value", "j", "O", "coordinatesAccessedDuringPlacement", "k", "N", "coordinatesAccessedDuringModifierPlacement", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "childrenAccessingCoordinatesDuringPlacement", "m", "q", "T", "lookaheadCoordinatesAccessedDuringPlacement", "p", m20.a.f49005b, "lookaheadCoordinatesAccessedDuringModifierPlacement", "o", "M", "childrenAccessingLookaheadCoordinatesDuringPlacement", "Ln5/w0;", "Ln5/w0;", "v", "()Ln5/w0;", "measurePassDelegate", "Ln5/u0;", "Ln5/u0;", "u", "()Ln5/u0;", "lookaheadPassDelegate", "Ln5/f1;", "z", "()Ln5/f1;", "outerCoordinator", "()Ll6/c;", "lastConstraints", "lastLookaheadConstraints", OTUXParamsKeys.OT_UX_HEIGHT, "A", OTUXParamsKeys.OT_UX_WIDTH, "w", "measurePending", "layoutPending", "Ln5/b;", "()Ln5/b;", "alignmentLinesOwner", "lookaheadAlignmentLinesOwner", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0 layoutNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean detachedFromParentLookaheadPass;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean detachedFromParentLookaheadPlacement;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadMeasurePending;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadLayoutPending;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadLayoutPendingForAlignment;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int nextChildLookaheadPlaceOrder;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int nextChildPlaceOrder;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean coordinatesAccessedDuringPlacement;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean coordinatesAccessedDuringModifierPlacement;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int childrenAccessingCoordinatesDuringPlacement;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadCoordinatesAccessedDuringPlacement;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadCoordinatesAccessedDuringModifierPlacement;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int childrenAccessingLookaheadCoordinatesDuringPlacement;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private u0 lookaheadPassDelegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private j0.e layoutState = j0.e.Idle;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final w0 measurePassDelegate = new w0(this);

    public o0(j0 j0Var) {
        this.layoutNode = j0Var;
    }

    public final int A() {
        return this.measurePassDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    public final void B() {
        this.measurePassDelegate.P1();
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var != null) {
            u0Var.M1();
        }
    }

    public final void C() {
        this.measurePassDelegate.x2(true);
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var != null) {
            u0Var.v2(true);
        }
    }

    public final void D() {
        this.measurePassDelegate.Y1();
    }

    public final void E() {
        this.lookaheadLayoutPending = true;
        this.lookaheadLayoutPendingForAlignment = true;
    }

    public final void F() {
        this.lookaheadMeasurePending = true;
    }

    public final void G() {
        this.measurePassDelegate.d2();
    }

    public final void H() {
        j0.e eVarJ0 = this.layoutNode.j0();
        if (eVarJ0 == j0.e.LayingOut || eVarJ0 == j0.e.LookaheadLayingOut) {
            if (this.measurePassDelegate.getLayingOutChildren()) {
                O(true);
            } else {
                N(true);
            }
        }
        if (eVarJ0 == j0.e.LookaheadLayingOut) {
            u0 u0Var = this.lookaheadPassDelegate;
            if (u0Var == null || !u0Var.getLayingOutChildren()) {
                S(true);
            } else {
                T(true);
            }
        }
    }

    public final void I() {
        this.lookaheadPassDelegate = null;
        this.lookaheadLayoutPending = false;
        this.lookaheadMeasurePending = false;
    }

    public final void J(long constraints) {
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var != null) {
            u0Var.o2(constraints);
        }
    }

    public final void K() {
        a aVarL;
        this.measurePassDelegate.getAlignmentLines().p();
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var == null || (aVarL = u0Var.getAlignmentLines()) == null) {
            return;
        }
        aVarL.p();
    }

    public final void L(int i11) {
        int i12 = this.childrenAccessingCoordinatesDuringPlacement;
        this.childrenAccessingCoordinatesDuringPlacement = i11;
        if ((i12 == 0) != (i11 == 0)) {
            j0 j0VarC0 = this.layoutNode.C0();
            o0 layoutDelegate = j0VarC0 != null ? j0VarC0.getLayoutDelegate() : null;
            if (layoutDelegate != null) {
                if (i11 == 0) {
                    layoutDelegate.L(layoutDelegate.childrenAccessingCoordinatesDuringPlacement - 1);
                } else {
                    layoutDelegate.L(layoutDelegate.childrenAccessingCoordinatesDuringPlacement + 1);
                }
            }
        }
    }

    public final void M(int i11) {
        int i12 = this.childrenAccessingLookaheadCoordinatesDuringPlacement;
        this.childrenAccessingLookaheadCoordinatesDuringPlacement = i11;
        if ((i12 == 0) != (i11 == 0)) {
            j0 j0VarC0 = this.layoutNode.C0();
            o0 layoutDelegate = j0VarC0 != null ? j0VarC0.getLayoutDelegate() : null;
            if (layoutDelegate != null) {
                if (i11 == 0) {
                    layoutDelegate.M(layoutDelegate.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
                } else {
                    layoutDelegate.M(layoutDelegate.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
                }
            }
        }
    }

    public final void N(boolean z11) {
        if (this.coordinatesAccessedDuringModifierPlacement != z11) {
            this.coordinatesAccessedDuringModifierPlacement = z11;
            if (z11 && !this.coordinatesAccessedDuringPlacement) {
                L(this.childrenAccessingCoordinatesDuringPlacement + 1);
            } else {
                if (z11 || this.coordinatesAccessedDuringPlacement) {
                    return;
                }
                L(this.childrenAccessingCoordinatesDuringPlacement - 1);
            }
        }
    }

    public final void O(boolean z11) {
        if (this.coordinatesAccessedDuringPlacement != z11) {
            this.coordinatesAccessedDuringPlacement = z11;
            if (z11 && !this.coordinatesAccessedDuringModifierPlacement) {
                L(this.childrenAccessingCoordinatesDuringPlacement + 1);
            } else {
                if (z11 || this.coordinatesAccessedDuringModifierPlacement) {
                    return;
                }
                L(this.childrenAccessingCoordinatesDuringPlacement - 1);
            }
        }
    }

    public final void P(boolean z11) {
        this.detachedFromParentLookaheadPass = z11;
    }

    public final void Q(boolean z11) {
        this.detachedFromParentLookaheadPlacement = z11;
    }

    public final void R(j0.e eVar) {
        this.layoutState = eVar;
    }

    public final void S(boolean z11) {
        if (this.lookaheadCoordinatesAccessedDuringModifierPlacement != z11) {
            this.lookaheadCoordinatesAccessedDuringModifierPlacement = z11;
            if (z11 && !this.lookaheadCoordinatesAccessedDuringPlacement) {
                M(this.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
            } else {
                if (z11 || this.lookaheadCoordinatesAccessedDuringPlacement) {
                    return;
                }
                M(this.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
            }
        }
    }

    public final void T(boolean z11) {
        if (this.lookaheadCoordinatesAccessedDuringPlacement != z11) {
            this.lookaheadCoordinatesAccessedDuringPlacement = z11;
            if (z11 && !this.lookaheadCoordinatesAccessedDuringModifierPlacement) {
                M(this.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
            } else {
                if (z11 || this.lookaheadCoordinatesAccessedDuringModifierPlacement) {
                    return;
                }
                M(this.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
            }
        }
    }

    public final void U(boolean z11) {
        this.lookaheadLayoutPending = z11;
    }

    public final void V(boolean z11) {
        this.lookaheadLayoutPendingForAlignment = z11;
    }

    public final void W(boolean z11) {
        this.lookaheadMeasurePending = z11;
    }

    public final void X(int i11) {
        this.nextChildLookaheadPlaceOrder = i11;
    }

    public final void Y(int i11) {
        this.nextChildPlaceOrder = i11;
    }

    public final void Z() {
        j0 j0VarC0;
        if (this.measurePassDelegate.D2() && (j0VarC0 = this.layoutNode.C0()) != null) {
            j0.K1(j0VarC0, false, false, false, 7, null);
        }
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var == null || !u0Var.E2()) {
            return;
        }
        if (p0.a(this.layoutNode)) {
            j0 j0VarC02 = this.layoutNode.C0();
            if (j0VarC02 != null) {
                j0.K1(j0VarC02, false, false, false, 7, null);
                return;
            }
            return;
        }
        j0 j0VarC03 = this.layoutNode.C0();
        if (j0VarC03 != null) {
            j0.G1(j0VarC03, false, false, false, 7, null);
        }
    }

    public final void a() {
        if (this.lookaheadPassDelegate == null) {
            this.lookaheadPassDelegate = new u0(this);
        }
    }

    public final b b() {
        return this.measurePassDelegate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getChildrenAccessingCoordinatesDuringPlacement() {
        return this.childrenAccessingCoordinatesDuringPlacement;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getChildrenAccessingLookaheadCoordinatesDuringPlacement() {
        return this.childrenAccessingLookaheadCoordinatesDuringPlacement;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getCoordinatesAccessedDuringModifierPlacement() {
        return this.coordinatesAccessedDuringModifierPlacement;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getCoordinatesAccessedDuringPlacement() {
        return this.coordinatesAccessedDuringPlacement;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getDetachedFromParentLookaheadPass() {
        return this.detachedFromParentLookaheadPass;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getDetachedFromParentLookaheadPlacement() {
        return this.detachedFromParentLookaheadPlacement;
    }

    public final int i() {
        return this.measurePassDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
    }

    public final l6.c j() {
        return this.measurePassDelegate.x1();
    }

    public final l6.c k() {
        u0 u0Var = this.lookaheadPassDelegate;
        if (u0Var != null) {
            return u0Var.getLookaheadConstraints();
        }
        return null;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final j0 getLayoutNode() {
        return this.layoutNode;
    }

    public final boolean m() {
        return this.measurePassDelegate.getLayoutPending();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final j0.e getLayoutState() {
        return this.layoutState;
    }

    public final b o() {
        return this.lookaheadPassDelegate;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getLookaheadCoordinatesAccessedDuringModifierPlacement() {
        return this.lookaheadCoordinatesAccessedDuringModifierPlacement;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getLookaheadCoordinatesAccessedDuringPlacement() {
        return this.lookaheadCoordinatesAccessedDuringPlacement;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getLookaheadLayoutPending() {
        return this.lookaheadLayoutPending;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getLookaheadLayoutPendingForAlignment() {
        return this.lookaheadLayoutPendingForAlignment;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getLookaheadMeasurePending() {
        return this.lookaheadMeasurePending;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final u0 getLookaheadPassDelegate() {
        return this.lookaheadPassDelegate;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final w0 getMeasurePassDelegate() {
        return this.measurePassDelegate;
    }

    public final boolean w() {
        return this.measurePassDelegate.getMeasurePending();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getNextChildLookaheadPlaceOrder() {
        return this.nextChildLookaheadPlaceOrder;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final int getNextChildPlaceOrder() {
        return this.nextChildPlaceOrder;
    }

    public final f1 z() {
        return this.layoutNode.getNodes().getOuterCoordinator();
    }
}
