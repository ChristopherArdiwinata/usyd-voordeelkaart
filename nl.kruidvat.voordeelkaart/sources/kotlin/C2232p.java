package kotlin;

import com.adyen.threeds2.R;
import i2.g2;
import i2.h0;
import i2.r;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import u4.e;
import u4.g;
import z30.l;

/* JADX INFO: renamed from: h2.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BoundsAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0013\u001a\u00020\u00122\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$RW\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042\u001c\u0010%\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b!\u0010(\"\u0004\b)\u0010*R+\u0010\f\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00105\u001a\b\u0012\u0004\u0012\u00020\b008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u00101\u001a\u0004\b&\u00102\"\u0004\b3\u00104R;\u0010;\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u0001062\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u0001068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010'\u001a\u0004\b+\u00108\"\u0004\b9\u0010:R\u0011\u0010>\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0013\u0010A\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0011\u0010B\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010=¨\u0006\n"}, d2 = {"Lh2/p;", "", "Lh2/z0;", "transitionScope", "Li2/g2;", "", "transition", "Li2/g2$a;", "Lu4/g;", "Li2/r;", "animation", "Lh2/s;", "boundsTransform", "Lkotlin/Function0;", "Lu4/e;", "momentumOffset", "<init>", "(Lh2/z0;Li2/g2;Li2/g2$a;Lh2/s;Lz30/a;)V", "Ll30/j0;", "n", "(Li2/g2$a;Lh2/s;)V", "currentBounds", "targetBounds", "forcedBoundsTransform", "a", "(Lu4/g;Lu4/g;Lh2/s;)V", "Lh2/z0;", "getTransitionScope", "()Lh2/z0;", "b", "Li2/g2;", "h", "()Li2/g2;", "c", "Lz30/a;", "getMomentumOffset", "()Lz30/a;", "<set-?>", "d", "Lz3/i2;", "()Li2/g2$a;", "k", "(Li2/g2$a;)V", "e", "f", "()Lh2/s;", "m", "(Lh2/s;)V", "Li2/h0;", "Li2/h0;", "()Li2/h0;", "setAnimationSpec", "(Li2/h0;)V", "animationSpec", "Lz3/t5;", "g", "()Lz3/t5;", "l", "(Lz3/t5;)V", "animationState", "j", "()Z", "isRunning", "i", "()Lu4/g;", "value", "target"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2232p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2257z0 transitionScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final g2<Boolean> transition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.a<e> momentumOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 animation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 boundsTransform;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private h0<g> animationSpec = C2235q.f33943a;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 animationState = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: h2.p$a */
    /* JADX INFO: compiled from: BoundsAnimation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li2/g2$b;", "", "Li2/h0;", "Lu4/g;", "a", "(Li2/g2$b;)Li2/h0;"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements l<g2.b<Boolean>, h0<g>> {
        a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<g> invoke(g2.b<Boolean> bVar) {
            return C2232p.this.d();
        }
    }

    /* JADX INFO: renamed from: h2.p$b */
    /* JADX INFO: compiled from: BoundsAnimation.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lu4/g;", "a", "(Z)Lu4/g;"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements l<Boolean, g> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f33938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g f33939d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar, g gVar2) {
            super(1);
            this.f33938c = gVar;
            this.f33939d = gVar2;
        }

        public final g a(boolean z11) {
            return z11 == C2232p.this.h().x().booleanValue() ? this.f33938c : this.f33939d;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ g invoke(Boolean bool) {
            return a(bool.booleanValue());
        }
    }

    public C2232p(InterfaceC2257z0 interfaceC2257z0, g2<Boolean> g2Var, g2<Boolean>.a<g, r> aVar, InterfaceC2241s interfaceC2241s, z30.a<e> aVar2) {
        this.transitionScope = interfaceC2257z0;
        this.transition = g2Var;
        this.momentumOffset = aVar2;
        this.animation = C3886n5.e(aVar, null, 2, null);
        this.boundsTransform = C3886n5.e(interfaceC2241s, null, 2, null);
    }

    public static /* synthetic */ void b(C2232p c2232p, g gVar, g gVar2, InterfaceC2241s interfaceC2241s, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            interfaceC2241s = null;
        }
        c2232p.a(gVar, gVar2, interfaceC2241s);
    }

    private final InterfaceC2241s f() {
        return (InterfaceC2241s) this.boundsTransform.getValue();
    }

    private final void k(g2<Boolean>.a<g, r> aVar) {
        this.animation.setValue(aVar);
    }

    private final void m(InterfaceC2241s interfaceC2241s) {
        this.boundsTransform.setValue(interfaceC2241s);
    }

    public final void a(g currentBounds, g targetBounds, InterfaceC2241s forcedBoundsTransform) {
        if (this.transitionScope.e()) {
            if (e() == null) {
                if (forcedBoundsTransform == null) {
                    forcedBoundsTransform = f();
                }
                this.animationSpec = forcedBoundsTransform.a(currentBounds, targetBounds);
            }
            l(c().a(new a(), new b(targetBounds, currentBounds)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g2<Boolean>.a<g, r> c() {
        return (g2.a) this.animation.getValue();
    }

    public final h0<g> d() {
        return this.animationSpec;
    }

    public final InterfaceC3928t5<g> e() {
        return (InterfaceC3928t5) this.animationState.getValue();
    }

    public final boolean g() {
        return this.transition.x().booleanValue();
    }

    public final g2<Boolean> h() {
        return this.transition;
    }

    public final g i() {
        InterfaceC3928t5<g> interfaceC3928t5E;
        g value;
        if (!this.transitionScope.e() || (interfaceC3928t5E = e()) == null || (value = interfaceC3928t5E.getValue()) == null) {
            return null;
        }
        long packedValue = this.momentumOffset.invoke().getPackedValue();
        return !e.j(packedValue, e.INSTANCE.c()) ? value.r(packedValue) : value;
    }

    public final boolean j() {
        g2 g2VarT = this.transition;
        while (g2VarT.t() != null) {
            g2VarT = g2VarT.t();
            s.f(g2VarT);
        }
        return !s.e(g2VarT.p(), g2VarT.x());
    }

    public final void l(InterfaceC3928t5<g> interfaceC3928t5) {
        this.animationState.setValue(interfaceC3928t5);
    }

    public final void n(g2<Boolean>.a<g, r> animation, InterfaceC2241s boundsTransform) {
        if (!s.e(c(), animation)) {
            k(animation);
            l(null);
            this.animationSpec = C2235q.f33943a;
        }
        m(boundsTransform);
    }
}
