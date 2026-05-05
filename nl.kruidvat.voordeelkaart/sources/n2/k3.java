package n2;

import com.adyen.threeds2.R;
import kotlin.C2556i2;
import kotlin.C2603t2;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2555i1;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC2616x;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScrollableArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J]\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0016¢\u0006\u0004\b#\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00106\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b5\u0010\"R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010)¨\u0006G"}, d2 = {"Ln2/k3;", "Ln5/m;", "Ln5/h;", "Ln5/k1;", "Lp2/u2;", "state", "Lp2/y1;", "orientation", "", "enabled", "reverseScrolling", "Lp2/i1;", "flingBehavior", "Lr2/m;", "interactionSource", "Lp2/x;", "bringIntoViewSpec", "useLocalOverscrollFactory", "Ln2/h2;", "userProvidedOverscrollEffect", "<init>", "(Lp2/u2;Lp2/y1;ZZLp2/i1;Lr2/m;Lp2/x;ZLn2/h2;)V", "Ll30/j0;", "g3", "()V", "i3", "()Ln2/h2;", "I2", "J2", "v0", "overscrollEffect", "k3", "(Lp2/u2;Lp2/y1;ZLn2/h2;ZZLp2/i1;Lr2/m;Lp2/x;)V", "j3", "()Z", "M0", "r", "Lp2/u2;", "x", "Lp2/y1;", "y", "Z", "A", "B", "Lp2/i1;", "C", "Lr2/m;", m20.a.f49006c, "Lp2/x;", "E", "F", "Ln2/h2;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "D2", "shouldAutoInvalidate", "Lp2/t2;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lp2/t2;", "scrollableNode", "Ln5/j;", "M", "Ln5/j;", "overscrollNode", "Ln2/i2;", "N", "Ln2/i2;", "localOverscrollFactory", "Q", "localOverscrollFactoryCreatedOverscrollEffect", "X", "shouldReverseDirection", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class k3 extends n5.m implements n5.h, n5.k1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean reverseScrolling;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private InterfaceC2555i1 flingBehavior;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private r2.m interactionSource;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private InterfaceC2616x bringIntoViewSpec;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean useLocalOverscrollFactory;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private h2 userProvidedOverscrollEffect;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private C2603t2 scrollableNode;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private n5.j overscrollNode;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private i2 localOverscrollFactory;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private h2 localOverscrollFactoryCreatedOverscrollEffect;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private boolean shouldReverseDirection;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2607u2 state;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    public k3(InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar, InterfaceC2616x interfaceC2616x, boolean z13, h2 h2Var) {
        this.state = interfaceC2607u2;
        this.orientation = enumC2622y1;
        this.enabled = z11;
        this.reverseScrolling = z12;
        this.flingBehavior = interfaceC2555i1;
        this.interactionSource = mVar;
        this.bringIntoViewSpec = interfaceC2616x;
        this.useLocalOverscrollFactory = z13;
        this.userProvidedOverscrollEffect = h2Var;
    }

    private final void g3() {
        n5.j jVar = this.overscrollNode;
        if (jVar != null) {
            if (jVar == null || jVar.getNode().getIsAttached()) {
                return;
            }
            Z2(jVar);
            return;
        }
        if (this.useLocalOverscrollFactory) {
            n5.l1.a(this, new z30.a() { // from class: n2.j3
                @Override // z30.a
                public final Object invoke() {
                    return k3.h3(this.f50672a);
                }
            });
        }
        h2 h2VarI3 = i3();
        if (h2VarI3 != null) {
            n5.j jVarE = h2VarI3.getNode();
            if (jVarE.getNode().getIsAttached()) {
                return;
            }
            this.overscrollNode = Z2(jVarE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h3(k3 k3Var) {
        i2 i2Var = (i2) n5.i.a(k3Var, k2.c());
        k3Var.localOverscrollFactory = i2Var;
        k3Var.localOverscrollFactoryCreatedOverscrollEffect = i2Var != null ? i2Var.a() : null;
        return l30.j0.f45804a;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // o4.m.c
    public void I2() {
        this.shouldReverseDirection = j3();
        g3();
        if (this.scrollableNode == null) {
            this.scrollableNode = (C2603t2) Z2(new C2603t2(this.state, i3(), this.flingBehavior, this.orientation, this.enabled, this.shouldReverseDirection, this.interactionSource, this.bringIntoViewSpec));
        }
    }

    @Override // o4.m.c
    public void J2() {
        n5.j jVar = this.overscrollNode;
        if (jVar != null) {
            c3(jVar);
        }
    }

    @Override // n5.k1
    public void M0() {
        i2 i2Var = (i2) n5.i.a(this, k2.c());
        if (kotlin.jvm.internal.s.e(i2Var, this.localOverscrollFactory)) {
            return;
        }
        this.localOverscrollFactory = i2Var;
        this.localOverscrollFactoryCreatedOverscrollEffect = null;
        n5.j jVar = this.overscrollNode;
        if (jVar != null) {
            c3(jVar);
        }
        this.overscrollNode = null;
        g3();
        C2603t2 c2603t2 = this.scrollableNode;
        if (c2603t2 != null) {
            c2603t2.q4(this.state, this.orientation, i3(), this.enabled, this.shouldReverseDirection, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
        }
    }

    public final h2 i3() {
        return this.useLocalOverscrollFactory ? this.localOverscrollFactoryCreatedOverscrollEffect : this.userProvidedOverscrollEffect;
    }

    public final boolean j3() {
        l6.u uVarP = l6.u.Ltr;
        if (getIsAttached()) {
            uVarP = n5.k.p(this);
        }
        return C2556i2.f59682a.b(uVarP, this.orientation, this.reverseScrolling);
    }

    public final void k3(InterfaceC2607u2 state, EnumC2622y1 orientation, boolean useLocalOverscrollFactory, h2 overscrollEffect, boolean enabled, boolean reverseScrolling, InterfaceC2555i1 flingBehavior, r2.m interactionSource, InterfaceC2616x bringIntoViewSpec) {
        boolean z11;
        this.state = state;
        this.orientation = orientation;
        boolean z12 = true;
        if (this.useLocalOverscrollFactory != useLocalOverscrollFactory) {
            this.useLocalOverscrollFactory = useLocalOverscrollFactory;
            z11 = true;
        } else {
            z11 = false;
        }
        if (kotlin.jvm.internal.s.e(this.userProvidedOverscrollEffect, overscrollEffect)) {
            z12 = false;
        } else {
            this.userProvidedOverscrollEffect = overscrollEffect;
        }
        if (z11 || (z12 && !useLocalOverscrollFactory)) {
            n5.j jVar = this.overscrollNode;
            if (jVar != null) {
                c3(jVar);
            }
            this.overscrollNode = null;
            g3();
        }
        this.enabled = enabled;
        this.reverseScrolling = reverseScrolling;
        this.flingBehavior = flingBehavior;
        this.interactionSource = interactionSource;
        this.bringIntoViewSpec = bringIntoViewSpec;
        this.shouldReverseDirection = j3();
        C2603t2 c2603t2 = this.scrollableNode;
        if (c2603t2 != null) {
            c2603t2.q4(state, orientation, i3(), enabled, this.shouldReverseDirection, flingBehavior, interactionSource, bringIntoViewSpec);
        }
    }

    @Override // n5.j
    public void v0() {
        boolean zJ3 = j3();
        if (this.shouldReverseDirection != zJ3) {
            this.shouldReverseDirection = zJ3;
            k3(this.state, this.orientation, this.useLocalOverscrollFactory, i3(), this.enabled, this.reverseScrolling, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
        }
    }
}
