package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.C3835g3;
import kotlin.C3886n5;
import kotlin.InterfaceC2257z0;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3836g4;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import l6.t;
import m20.a;
import u4.g;
import v4.q1;
import v4.q3;
import x4.d;
import x4.f;
import y4.c;
import y4.e;

/* JADX INFO: renamed from: h2.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedElementEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010\u001eR+\u0010(\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00108V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010)\u001a\u0004\b\"\u0010*\"\u0004\b+\u0010,R+\u0010\r\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010#\u001a\u0004\b-\u0010%\"\u0004\b.\u0010'R+\u0010\u0004\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010#\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010#\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010\b\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010#\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R+\u0010\n\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010#\u001a\u0004\b<\u0010%\"\u0004\b=\u0010'R+\u0010\f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010#\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010M\u001a\u0004\u0018\u00010G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bB\u0010J\"\u0004\bK\u0010LR$\u0010S\u001a\u0004\u0018\u00010\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010Y\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010U\u001a\u0004\b;\u0010V\"\u0004\bW\u0010XR/\u0010^\u001a\u0004\u0018\u00010Z2\b\u0010!\u001a\u0004\u0018\u00010Z8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010#\u001a\u0004\bH\u0010[\"\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b_\u0010%R\u0011\u0010b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\ba\u0010%R\u0011\u0010d\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bc\u0010%R\u0014\u0010f\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\be\u0010%R\u0011\u0010h\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bg\u0010%¨\u0006i"}, d2 = {"Lh2/v0;", "Lh2/k0;", "Lz3/g4;", "Lh2/u0;", "sharedElement", "Lh2/p;", "boundsAnimation", "Lh2/z0$b;", "placeholderSize", "", "renderOnlyWhenVisible", "Lh2/z0$a;", "overlayClip", "renderInOverlayDuringTransition", "Lh2/z0$d;", "userState", "", "zIndex", "<init>", "(Lh2/u0;Lh2/p;Lh2/z0$b;ZLh2/z0$a;ZLh2/z0$d;F)V", "Lu4/g;", "previousTargetBoundsBeforeLosingTarget", "e", "(Lu4/g;)Lu4/g;", "Lx4/f;", "drawScope", "Ll30/j0;", "b", "(Lx4/f;)V", "c", "()V", "h", "d", "<set-?>", "a", "Lz3/i2;", "v", "()Z", "x", "(Z)V", "isAttached", "Lz3/f2;", "()F", "J", "(F)V", "n", "F", "p", "()Lh2/u0;", i.f21753n, "(Lh2/u0;)V", "f", "()Lh2/p;", "y", "(Lh2/p;)V", "m", "()Lh2/z0$b;", "E", "(Lh2/z0$b;)V", "g", "o", "G", "k", "()Lh2/z0$a;", "C", "(Lh2/z0$a;)V", "i", "u", "()Lh2/z0$d;", "I", "(Lh2/z0$d;)V", "Lv4/q3;", "j", "Lv4/q3;", "()Lv4/q3;", "A", "(Lv4/q3;)V", "clipPathInOverlay", "Lh2/v0;", "l", "()Lh2/v0;", a.f49006c, "(Lh2/v0;)V", "parentState", "Lh2/r;", "Lh2/r;", "()Lh2/r;", "z", "(Lh2/r;)V", "boundsProvider", "Ly4/c;", "()Ly4/c;", "B", "(Ly4/c;)V", "layer", "q", "shouldRenderAtAll", "w", "isEnabled", "t", "target", "r", "shouldRenderInOverlay", "s", "shouldRenderInPlace", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2249v0 implements InterfaceC2218k0, InterfaceC3836g4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 zIndex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 renderInOverlayDuringTransition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 sharedElement;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 boundsAnimation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 placeholderSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 renderOnlyWhenVisible;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 overlayClip;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 userState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private q3 clipPathInOverlay;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private C2249v0 parentState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2238r boundsProvider;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isAttached = C3886n5.e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 layer = C3886n5.e(null, null, 2, null);

    public C2249v0(C2247u0 c2247u0, C2232p c2232p, InterfaceC2257z0.b bVar, boolean z11, InterfaceC2257z0.a aVar, boolean z12, InterfaceC2257z0.d dVar, float f11) {
        this.zIndex = C3835g3.a(f11);
        this.renderInOverlayDuringTransition = C3886n5.e(Boolean.valueOf(z12), null, 2, null);
        this.sharedElement = C3886n5.e(c2247u0, null, 2, null);
        this.boundsAnimation = C3886n5.e(c2232p, null, 2, null);
        this.placeholderSize = C3886n5.e(bVar, null, 2, null);
        this.renderOnlyWhenVisible = C3886n5.e(Boolean.valueOf(z11), null, 2, null);
        this.overlayClip = C3886n5.e(aVar, null, 2, null);
        this.userState = C3886n5.e(dVar, null, 2, null);
    }

    private final boolean q() {
        if (f().g()) {
            return true;
        }
        return (p().m().d() && !p().m().b()) || !o();
    }

    public final void A(q3 q3Var) {
        this.clipPathInOverlay = q3Var;
    }

    public final void B(c cVar) {
        this.layer.setValue(cVar);
    }

    public final void C(InterfaceC2257z0.a aVar) {
        this.overlayClip.setValue(aVar);
    }

    public void D(C2249v0 c2249v0) {
        this.parentState = c2249v0;
    }

    public final void E(InterfaceC2257z0.b bVar) {
        this.placeholderSize.setValue(bVar);
    }

    public final void F(boolean z11) {
        this.renderInOverlayDuringTransition.setValue(Boolean.valueOf(z11));
    }

    public final void G(boolean z11) {
        this.renderOnlyWhenVisible.setValue(Boolean.valueOf(z11));
    }

    public final void H(C2247u0 c2247u0) {
        this.sharedElement.setValue(c2247u0);
    }

    public final void I(InterfaceC2257z0.d dVar) {
        this.userState.setValue(dVar);
    }

    public void J(float f11) {
        this.zIndex.J(f11);
    }

    @Override // kotlin.InterfaceC2218k0
    public float a() {
        return this.zIndex.a();
    }

    @Override // kotlin.InterfaceC2218k0
    public void b(f drawScope) {
        g gVarC;
        c cVarJ = j();
        if (cVarJ == null || (gVarC = p().m().c()) == null || !r()) {
            return;
        }
        long jL = gVarC.l();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jL >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jL & 4294967295L));
        q3 q3Var = this.clipPathInOverlay;
        if (q3Var == null) {
            drawScope.getDrawContext().getTransform().d(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                e.a(drawScope, cVarJ);
                return;
            } finally {
            }
        }
        int iB = q1.INSTANCE.b();
        d drawContext = drawScope.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().e(q3Var, iB);
            drawScope.getDrawContext().getTransform().d(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                e.a(drawScope, cVarJ);
            } finally {
            }
        } finally {
            drawContext.e().n();
            drawContext.g(jA);
        }
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
        p().getScope().p(this);
        p().n();
    }

    public final g e(g previousTargetBoundsBeforeLosingTarget) {
        return u().b().a(u(), previousTargetBoundsBeforeLosingTarget, t.e(p().getScope().i().b()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2232p f() {
        return (C2232p) this.boundsAnimation.getValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final InterfaceC2238r getBoundsProvider() {
        return this.boundsProvider;
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
        p().getScope().q(this);
        p().n();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final q3 getClipPathInOverlay() {
        return this.clipPathInOverlay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c j() {
        return (c) this.layer.getValue();
    }

    public final InterfaceC2257z0.a k() {
        return (InterfaceC2257z0.a) this.overlayClip.getValue();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public C2249v0 getParentState() {
        return this.parentState;
    }

    public final InterfaceC2257z0.b m() {
        return (InterfaceC2257z0.b) this.placeholderSize.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n() {
        return ((Boolean) this.renderInOverlayDuringTransition.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o() {
        return ((Boolean) this.renderOnlyWhenVisible.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2247u0 p() {
        return (C2247u0) this.sharedElement.getValue();
    }

    public final boolean r() {
        return q() && p().f() && w() && n() && p().getScope().e();
    }

    public final boolean s() {
        if (p().f()) {
            return !r() && q();
        }
        return true;
    }

    public final boolean t() {
        return f().g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC2257z0.d u() {
        return (InterfaceC2257z0.d) this.userState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean v() {
        return ((Boolean) this.isAttached.getValue()).booleanValue();
    }

    public final boolean w() {
        return v() && u().h();
    }

    public final void x(boolean z11) {
        this.isAttached.setValue(Boolean.valueOf(z11));
    }

    public final void y(C2232p c2232p) {
        this.boundsAnimation.setValue(c2232p);
    }

    public final void z(InterfaceC2238r interfaceC2238r) {
        this.boundsProvider = interfaceC2238r;
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
    }
}
