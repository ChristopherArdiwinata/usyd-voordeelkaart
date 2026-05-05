package kotlin;

import com.adyen.threeds2.R;
import i2.c4;
import i2.h0;
import kotlin.AbstractC2444s1;
import kotlin.C2201e1;
import kotlin.C2375b0;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2386e;
import kotlin.InterfaceC2390f;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.z;
import l6.o;
import l6.p;
import l6.s;
import m5.h;
import m5.i;
import n5.k;
import n5.k1;
import n5.l1;
import n5.t;
import o4.m;
import u4.e;
import u4.g;
import x4.f;
import z30.l;

/* JADX INFO: renamed from: h2.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedContentNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0016\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0010J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u0010J#\u0010&\u001a\u00020\u0019*\u00020\u00182\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J+\u0010*\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b/\u00100J#\u00102\u001a\u00020\u0019*\u0002012\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b2\u00103J\u0013\u00105\u001a\u00020\u000e*\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000eH\u0016¢\u0006\u0004\b7\u0010\u0010R\u0018\u0010:\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R*\u0010D\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00078\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\nR(\u0010J\u001a\u0004\u0018\u00010E2\b\u0010>\u001a\u0004\u0018\u00010E8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010P\u001a\u00020K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\rR\u0014\u0010T\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\rR\u0014\u0010X\u001a\u00020U8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0016\u0010_\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lh2/r0;", "Ll5/e;", "Lo4/m$c;", "Ln5/t;", "Lm5/h;", "Ln5/k1;", "Lh2/r;", "Lh2/v0;", "state", "<init>", "(Lh2/v0;)V", "Ll5/a0;", "n3", "()Ll5/a0;", "Ll30/j0;", "q3", "()V", "Ll5/s1$a;", "Ll5/s1;", "placeable", "Lu4/g;", "currentBounds", "f3", "(Ll5/s1$a;Ll5/s1;Lu4/g;)V", "Ll5/x0;", "Ll5/w0;", "e3", "(Ll5/x0;Ll5/s1;)Ll5/w0;", "targetBoundsBeforeDisposed", "p2", "(Lu4/g;)Lu4/g;", "I2", "J2", "K2", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Lh2/q1;", "targetData", "g3", "(Ll5/s1$a;Ll5/s1;Lh2/q1;Lu4/g;)V", "Ll6/s;", "lookaheadSize", "", "e1", "(J)Z", "Ll5/f;", "j0", "(Ll5/f;Ll5/u0;J)Ll5/w0;", "Lx4/c;", "l", "(Lx4/c;)V", "M0", "p", "Lu4/g;", "boundsBeforeDetached", "q", "Z", "isPlaced", "value", "r", "Lh2/v0;", "m3", "()Lh2/v0;", "p3", "sharedElementEntry", "Ly4/c;", "x", "Ly4/c;", "o3", "(Ly4/c;)V", "layer", "Lm5/g;", "y", "Lm5/g;", "A0", "()Lm5/g;", "providedValues", "i3", "approachCoordinates", "k3", "rootCoords", "Lh2/p;", "j3", "()Lh2/p;", "boundsAnimation", "Lh2/u0;", "l3", "()Lh2/u0;", "sharedElement", "L1", "()Lu4/g;", "lastBoundsInSharedTransitionScope", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2239r0 extends m.c implements InterfaceC2386e, t, h, k1, InterfaceC2238r {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private g boundsBeforeDetached;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isPlaced;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private C2249v0 sharedElementEntry;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private y4.c layer;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final m5.g providedValues;

    /* JADX INFO: renamed from: h2.r0$a */
    /* JADX INFO: compiled from: SharedContentNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f33954c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC2444s1 abstractC2444s1) {
            super(1);
            this.f33954c = abstractC2444s1;
        }

        public final void a(AbstractC2444s1.a aVar) {
            C2239r0.this.isPlaced = true;
            C2239r0.this.boundsBeforeDetached = null;
            C2201e1.a aVarM = C2239r0.this.l3().m();
            if (!C2239r0.this.getSharedElementEntry().w()) {
                AbstractC2444s1.a.C(aVar, this.f33954c, 0, 0, 0.0f, 4, null);
                return;
            }
            if (!aVarM.d()) {
                AbstractC2444s1.a.C(aVar, this.f33954c, 0, 0, 0.0f, 4, null);
                return;
            }
            C2237q1 targetData = aVarM.getTargetData();
            if (targetData == null) {
                throw new IllegalArgumentException(("Match State is configured, but target data is null. State = " + aVarM).toString());
            }
            g gVarC = aVarM.c();
            if (gVarC == null) {
                throw new IllegalArgumentException(("Match State is configured, but current bounds is null. State = " + aVarM).toString());
            }
            if (C2239r0.this.l3().getScope().e()) {
                C2239r0.this.g3(aVar, this.f33954c, targetData, gVarC);
            } else {
                C2239r0.this.f3(aVar, this.f33954c, gVarC);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.r0$b */
    /* JADX INFO: compiled from: SharedContentNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements l<f, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f33955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2239r0 f33956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ x4.c f33957d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar, C2239r0 c2239r0, x4.c cVar) {
            super(1);
            this.f33955b = gVar;
            this.f33956c = c2239r0;
            this.f33957d = cVar;
        }

        public final void a(f fVar) {
            this.f33957d.q2();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(f fVar) {
            a(fVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.r0$c */
    /* JADX INFO: compiled from: SharedContentNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f33958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2239r0 f33959c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AbstractC2444s1 abstractC2444s1, C2239r0 c2239r0) {
            super(1);
            this.f33958b = abstractC2444s1;
            this.f33959c = c2239r0;
        }

        public final void a(AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.C(aVar, this.f33958b, 0, 0, 0.0f, 4, null);
            this.f33959c.l3().p(aVar, this.f33959c.getSharedElementEntry());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    public C2239r0(C2249v0 c2249v0) {
        this.sharedElementEntry = c2249v0;
        this.layer = c2249v0.j();
        this.providedValues = i.b(z.a(C2245t0.a(), c2249v0));
    }

    private final InterfaceC2458w0 e3(InterfaceC2461x0 interfaceC2461x0, AbstractC2444s1 abstractC2444s1) {
        long jC;
        if (l3().m().d()) {
            jC = this.sharedElementEntry.m().a(n3().b(), s.c((((long) abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L) | (((long) abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32)));
        } else {
            jC = s.c((((long) abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
        }
        return InterfaceC2461x0.U1(interfaceC2461x0, (int) (jC >> 32), (int) (jC & 4294967295L), null, new a(abstractC2444s1), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f3(AbstractC2444s1.a aVar, AbstractC2444s1 abstractC2444s1, g gVar) {
        long jB;
        if (j3().g()) {
            AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
            return;
        }
        InterfaceC2371a0 interfaceC2371a0D = aVar.D();
        if (interfaceC2371a0D != null) {
            jB = p.d(e.p(gVar.l(), k3().Z(interfaceC2371a0D, e.INSTANCE.c())));
        } else {
            jB = o.INSTANCE.b();
        }
        AbstractC2444s1.a.C(aVar, abstractC2444s1, o.i(jB), o.j(jB), 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h0 h3(g gVar, g gVar2) {
        return i2.l.j(0.0f, 0.0f, c4.g(g.INSTANCE), 3, null);
    }

    private final InterfaceC2371a0 i3() {
        return k.o(this);
    }

    private final C2232p j3() {
        return this.sharedElementEntry.f();
    }

    private final InterfaceC2371a0 k3() {
        return l3().getScope().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2247u0 l3() {
        return this.sharedElementEntry.p();
    }

    private final InterfaceC2371a0 n3() {
        return this.sharedElementEntry.p().getScope().d(k.o(this));
    }

    private final void o3(y4.c cVar) {
        if (cVar == null) {
            y4.c cVar2 = this.layer;
            if (cVar2 != null) {
                k.n(this).b(cVar2);
            }
        } else {
            this.sharedElementEntry.B(cVar);
        }
        this.layer = cVar;
    }

    private final void q3() {
        x1(C2245t0.a(), this.sharedElementEntry);
        this.sharedElementEntry.D((C2249v0) B1(C2245t0.a()));
        o3(k.n(this).a());
        this.isPlaced = false;
        this.sharedElementEntry.z(this);
    }

    @Override // m5.h
    /* JADX INFO: renamed from: A0, reason: from getter */
    public m5.g getProvidedValues() {
        return this.providedValues;
    }

    @Override // o4.m.c
    public void I2() {
        super.I2();
        l1.a(this, l3().k());
        q3();
        this.sharedElementEntry.x(true);
    }

    @Override // o4.m.c
    public void J2() {
        super.J2();
        InterfaceC2371a0 nullableRoot = l3().getScope().getNullableRoot();
        if (nullableRoot != null) {
            this.boundsBeforeDetached = (nullableRoot.d() && this.isPlaced) ? u4.h.c(e.p(C2375b0.h(i3()), C2375b0.h(nullableRoot)), l6.t.e(i3().b())) : null;
        }
        o3(null);
        this.sharedElementEntry.D(null);
        this.sharedElementEntry.z(null);
        this.sharedElementEntry.x(false);
        this.isPlaced = false;
    }

    @Override // o4.m.c
    public void K2() {
        super.K2();
        this.boundsBeforeDetached = null;
        y4.c cVar = this.layer;
        if (cVar != null) {
            k.n(this).b(cVar);
        }
        o3(k.n(this).a());
    }

    @Override // kotlin.InterfaceC2238r
    public g L1() {
        if (getIsAttached()) {
            return !this.isPlaced ? this.boundsBeforeDetached : u4.h.c(InterfaceC2371a0.Q(k3(), i3(), 0L, false, 6, null), l6.t.e(i3().b()));
        }
        return null;
    }

    @Override // n5.k1
    public void M0() {
        l3().t();
        l1.a(this, l3().k());
    }

    @Override // kotlin.InterfaceC2386e, n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new c(abstractC2444s1N0, this), 4, null);
    }

    @Override // kotlin.InterfaceC2386e
    public boolean e1(long lookaheadSize) {
        return this.sharedElementEntry.w() && l3().h() && l3().getScope().e();
    }

    public final void g3(AbstractC2444s1.a aVar, AbstractC2444s1 abstractC2444s1, C2237q1 c2237q1, g gVar) {
        long packedValue;
        InterfaceC2371a0 interfaceC2371a0D = aVar.D();
        if (interfaceC2371a0D == null) {
            AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
            return;
        }
        boolean zB = l3().m().b();
        long jZ = k3().Z(interfaceC2371a0D, e.INSTANCE.c());
        if (zB) {
            C2232p.b(j3(), gVar, C2204f1.d(c2237q1), null, 4, null);
        } else {
            j3().a(gVar, C2204f1.d(c2237q1), new InterfaceC2241s() { // from class: h2.q0
                @Override // kotlin.InterfaceC2241s
                public final h0 a(g gVar2, g gVar3) {
                    return C2239r0.h3(gVar2, gVar3);
                }
            });
        }
        g gVarI = j3().i();
        e eVarD = gVarI != null ? e.d(C2204f1.c(c2237q1, gVarI)) : null;
        if (j3().g() || !zB) {
            long packedValue2 = eVarD != null ? eVarD.getPackedValue() : jZ;
            l3().m().i(eVarD == null ? u4.h.c(jZ, l6.t.e(interfaceC2371a0D.b())) : u4.h.c(eVarD.getPackedValue(), gVarI.j()));
            packedValue = packedValue2;
        } else {
            packedValue = eVarD != null ? eVarD.getPackedValue() : gVar.l();
        }
        long jP = e.p(packedValue, jZ);
        AbstractC2444s1.a.C(aVar, abstractC2444s1, Math.round(Float.intBitsToFloat((int) (jP >> 32))), Math.round(Float.intBitsToFloat((int) (jP & 4294967295L))), 0.0f, 4, null);
    }

    @Override // kotlin.InterfaceC2386e
    public InterfaceC2458w0 j0(InterfaceC2390f interfaceC2390f, InterfaceC2451u0 interfaceC2451u0, long j11) {
        g gVarI = j3().i();
        if (gVarI == null) {
            gVarI = l3().s();
        }
        if (gVarI != null) {
            long jC = l6.t.c(gVarI.j());
            int i11 = (int) (jC >> 32);
            int i12 = (int) (jC & 4294967295L);
            if (i11 == Integer.MAX_VALUE || i12 == Integer.MAX_VALUE) {
                throw new IllegalArgumentException(("Error: Infinite width/height is invalid. animated bounds: " + j3().i() + ", current bounds: " + l3().m().c()).toString());
            }
            j11 = l6.c.INSTANCE.c(f40.k.f(i11, 0), f40.k.f(i12, 0));
        }
        return e3(interfaceC2390f, interfaceC2451u0.n0(j11));
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        g gVarC = l3().m().c();
        C2249v0 c2249v0 = this.sharedElementEntry;
        c2249v0.A((!c2249v0.r() || gVarC == null) ? null : this.sharedElementEntry.k().a(this.sharedElementEntry.u(), gVarC, cVar.getLayoutDirection(), k.m(this)));
        y4.c cVarJ = this.sharedElementEntry.j();
        if (cVarJ != null) {
            f.P0(cVar, cVarJ, 0L, new b(gVarC, this, cVar), 1, null);
            if (this.sharedElementEntry.s()) {
                y4.e.a(cVar, cVarJ);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Error: Layer is null when accessed for shared bounds/element : " + l3().getKey() + ",target: " + this.sharedElementEntry.f().g() + ", is attached: " + getIsAttached()).toString());
    }

    /* JADX INFO: renamed from: m3, reason: from getter */
    public final C2249v0 getSharedElementEntry() {
        return this.sharedElementEntry;
    }

    @Override // kotlin.InterfaceC2238r
    public g p2(g targetBoundsBeforeDisposed) {
        return this.sharedElementEntry.e(targetBoundsBeforeDisposed);
    }

    public final void p3(C2249v0 c2249v0) {
        if (kotlin.jvm.internal.s.e(c2249v0, this.sharedElementEntry)) {
            return;
        }
        this.sharedElementEntry.x(false);
        this.sharedElementEntry = c2249v0;
        c2249v0.x(getIsAttached());
        if (getIsAttached()) {
            q3();
        }
    }
}
