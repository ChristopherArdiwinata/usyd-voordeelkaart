package n5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.HashSet;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2392f1;
import kotlin.InterfaceC2407j0;
import kotlin.InterfaceC2408j1;
import kotlin.InterfaceC2412k1;
import kotlin.InterfaceC2432p1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2465y1;
import kotlin.Metadata;
import n5.q1;
import o4.m;

/* JADX INFO: compiled from: BackwardsCompatNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000fB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u001b\u0010\u001d\u001a\u00020\u00142\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\"\u0010\u0016J\r\u0010#\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u0016J#\u0010*\u001a\u00020)*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J#\u00100\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J#\u00103\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u00102\u001a\u00020.H\u0016¢\u0006\u0004\b3\u00101J#\u00104\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b4\u00101J#\u00105\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u00102\u001a\u00020.H\u0016¢\u0006\u0004\b5\u00101J\u0013\u00107\u001a\u00020\u0014*\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0013\u0010:\u001a\u00020\u0014*\u000209H\u0016¢\u0006\u0004\b:\u0010;J'\u0010B\u001a\u00020\u00142\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0014H\u0016¢\u0006\u0004\bD\u0010\u0016J\u000f\u0010E\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010\u0016J\u000f\u0010F\u001a\u00020\u0017H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0017H\u0016¢\u0006\u0004\bH\u0010GJ\u001f\u0010L\u001a\u0004\u0018\u00010J*\u00020I2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00142\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00142\u0006\u0010R\u001a\u00020@H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00142\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bU\u0010QJ\u0017\u0010X\u001a\u00020\u00142\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\u00142\u0006\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b_\u0010`R*\u0010\u0011\u001a\u00020\u00102\u0006\u0010a\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010\u0013R\u0016\u0010i\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR:\u0010w\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030o0nj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030o`p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0018\u0010z\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010}\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010R\u001a\u00030\u0082\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010\u008a\u0001\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010G¨\u0006\u008b\u0001"}, d2 = {"Ln5/c;", "Ln5/e0;", "Ln5/t;", "Ln5/a2;", "Ln5/w1;", "Lm5/h;", "Lm5/k;", "Ln5/t1;", "Ln5/d0;", "Ln5/v;", "Lt4/j;", "Lt4/z;", "Lt4/h0;", "Ln5/r1;", "Ls4/b;", "Lo4/m$c;", "Lo4/m$b;", "element", "<init>", "(Lo4/m$b;)V", "Ll30/j0;", "f3", "()V", "", "duringAttach", "c3", "(Z)V", "g3", "Lm5/j;", "i3", "(Lm5/j;)V", "I2", "J2", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "d3", "h3", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Ll5/w;Ll5/v;I)I", OTUXParamsKeys.OT_UX_WIDTH, "G", "M", "C", "Lx4/c;", "l", "(Lx4/c;)V", "Lu5/i0;", "s2", "(Lu5/i0;)V", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "E1", "f2", "()Z", "s0", "Ll6/e;", "", "parentData", "u", "(Ll6/e;Ljava/lang/Object;)Ljava/lang/Object;", "Ll5/a0;", "coordinates", "s", "(Ll5/a0;)V", "size", "h", "(J)V", "o", "Lt4/k0;", "focusState", "F", "(Lt4/k0;)V", "Lt4/v;", "focusProperties", "j2", "(Lt4/v;)V", "", "toString", "()Ljava/lang/String;", "value", "p", "Lo4/m$b;", "a3", "()Lo4/m$b;", "e3", "q", "Z", "invalidateCache", "Lm5/a;", "r", "Lm5/a;", "_providedValues", "Ljava/util/HashSet;", "Lm5/c;", "Lkotlin/collections/HashSet;", "x", "Ljava/util/HashSet;", "b3", "()Ljava/util/HashSet;", "setReadValues", "(Ljava/util/HashSet;)V", "readValues", "y", "Ll5/a0;", "lastOnPlacedCoordinates", "getDensity", "()Ll6/e;", "density", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "Lu4/k;", "a", "()J", "Lm5/g;", "A0", "()Lm5/g;", "providedValues", "m1", "isValidOwnerScope", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends m.c implements e0, t, a2, w1, m5.h, m5.k, t1, d0, v, t4.j, t4.z, t4.h0, r1, s4.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private m.b element;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean invalidateCache;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private m5.a _providedValues;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private HashSet<m5.c<?>> readValues;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2371a0 lastOnPlacedCoordinates;

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        a() {
            super(0);
        }

        public final void a() {
            c.this.h3();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"n5/c$b", "Ln5/q1$b;", "Ll30/j0;", "m", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements q1.b {
        b() {
        }

        @Override // n5.q1.b
        public void m() {
            if (c.this.lastOnPlacedCoordinates == null) {
                c cVar = c.this;
                cVar.o(k.l(cVar, h1.a(4194304)));
            }
        }
    }

    /* JADX INFO: renamed from: n5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class C0773c extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m.b f51117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f51118c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0773c(m.b bVar, c cVar) {
            super(0);
            this.f51117b = bVar;
            this.f51118c = cVar;
        }

        public final void a() {
            ((s4.i) this.f51117b).r(this.f51118c);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        d() {
            super(0);
        }

        public final void a() {
            m.b element = c.this.getElement();
            kotlin.jvm.internal.s.g(element, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((m5.d) element).B(c.this);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    public c(m.b bVar) {
        T2(i1.f(bVar));
        this.element = bVar;
        this.invalidateCache = true;
        this.readValues = new HashSet<>();
    }

    private final void c3(boolean duringAttach) {
        if (!getIsAttached()) {
            k5.a.c("initializeModifier called on unattached node");
        }
        m.b bVar = this.element;
        if ((h1.a(32) & getKindSet()) != 0) {
            if (bVar instanceof m5.d) {
                X2(new a());
            }
            if (bVar instanceof m5.j) {
                i3((m5.j) bVar);
            }
        }
        if ((h1.a(4) & getKindSet()) != 0) {
            if (bVar instanceof s4.i) {
                this.invalidateCache = true;
            }
            if (!duringAttach) {
                h0.a(this);
            }
        }
        if ((h1.a(2) & getKindSet()) != 0) {
            if (n5.d.e(this)) {
                f1 coordinator = getCoordinator();
                kotlin.jvm.internal.s.f(coordinator);
                ((f0) coordinator).e4(this);
                coordinator.p3();
            }
            if (!duringAttach) {
                h0.a(this);
                k.q(this).S0();
            }
        }
        if (bVar instanceof InterfaceC2465y1) {
            ((InterfaceC2465y1) bVar).j(k.q(this));
        }
        if ((h1.a(128) & getKindSet()) != 0 && (bVar instanceof InterfaceC2412k1) && n5.d.e(this)) {
            k.q(this).S0();
        }
        if ((h1.a(4194304) & getKindSet()) != 0 && (bVar instanceof InterfaceC2408j1)) {
            this.lastOnPlacedCoordinates = null;
            if (n5.d.e(this)) {
                k.r(this).B(new b());
            }
        }
        if ((h1.a(256) & getKindSet()) != 0 && (bVar instanceof InterfaceC2392f1) && n5.d.e(this)) {
            k.q(this).S0();
        }
        if (bVar instanceof t4.f0) {
            ((t4.f0) bVar).k().e().b(this);
        }
        if ((h1.a(16) & getKindSet()) != 0 && (bVar instanceof h5.g0)) {
            ((h5.g0) bVar).getPointerInputFilter().f(getCoordinator());
        }
        if ((h1.a(8) & getKindSet()) != 0) {
            k.r(this).G();
        }
    }

    private final void f3() {
        if (!getIsAttached()) {
            k5.a.c("unInitializeModifier called on unattached node");
        }
        m.b bVar = this.element;
        if ((h1.a(32) & getKindSet()) != 0) {
            if (bVar instanceof m5.j) {
                k.r(this).getModifierLocalManager().d(this, ((m5.j) bVar).getKey());
            }
            if (bVar instanceof m5.d) {
                ((m5.d) bVar).B(n5.d.f51129a);
            }
        }
        if ((h1.a(8) & getKindSet()) != 0) {
            k.r(this).G();
        }
        if (bVar instanceof t4.f0) {
            ((t4.f0) bVar).k().e().p(this);
        }
    }

    private final void g3() {
        m.b bVar = this.element;
        if (bVar instanceof s4.i) {
            s1 snapshotObserver = k.r(this).getSnapshotObserver();
            snapshotObserver.observer.k(this, n5.d.f51130b, new C0773c(bVar, this));
        }
        this.invalidateCache = false;
    }

    private final void i3(m5.j<?> element) {
        m5.a aVar = this._providedValues;
        if (aVar != null && aVar.a(element.getKey())) {
            aVar.d(element);
            k.r(this).getModifierLocalManager().f(this, element.getKey());
        } else {
            this._providedValues = new m5.a(element);
            if (n5.d.e(this)) {
                k.r(this).getModifierLocalManager().a(this, element.getKey());
            }
        }
    }

    @Override // m5.h
    /* JADX INFO: renamed from: A0 */
    public m5.g getProvidedValues() {
        m5.a aVar = this._providedValues;
        return aVar != null ? aVar : m5.i.a();
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC2407j0) bVar).C(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // n5.w1
    public void E1() {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((h5.g0) bVar).getPointerInputFilter().d();
    }

    @Override // t4.j
    public void F(t4.k0 focusState) {
        m.b bVar = this.element;
        if (!(bVar instanceof t4.i)) {
            k5.a.c("onFocusEvent called on wrong node");
        }
        ((t4.i) bVar).F(focusState);
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC2407j0) bVar).G(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // n5.j, n5.w1
    public void H() {
        if (this.element instanceof h5.g0) {
            E1();
        }
    }

    @Override // n5.t
    public void H1() {
        this.invalidateCache = true;
        u.a(this);
    }

    @Override // o4.m.c
    public void I2() {
        c3(true);
    }

    @Override // o4.m.c
    public void J2() {
        f3();
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC2407j0) bVar).M(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // s4.b
    public long a() {
        return l6.t.e(k.l(this, h1.a(128)).b());
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final m.b getElement() {
        return this.element;
    }

    public final HashSet<m5.c<?>> b3() {
        return this.readValues;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC2407j0) bVar).d(interfaceC2461x0, interfaceC2451u0, j11);
    }

    public final void d3() {
        this.invalidateCache = true;
        u.a(this);
    }

    public final void e3(m.b bVar) {
        if (getIsAttached()) {
            f3();
        }
        this.element = bVar;
        T2(i1.f(bVar));
        if (getIsAttached()) {
            c3(false);
        }
    }

    @Override // n5.w1
    public boolean f2() {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((h5.g0) bVar).getPointerInputFilter().c();
    }

    @Override // s4.b
    public l6.e getDensity() {
        return k.q(this).getDensity();
    }

    @Override // s4.b
    public l6.u getLayoutDirection() {
        return k.q(this).getLayoutDirection();
    }

    @Override // n5.d0
    public void h(long size) {
        m.b bVar = this.element;
        if (bVar instanceof InterfaceC2412k1) {
            ((InterfaceC2412k1) bVar).h(size);
        }
    }

    @Override // n5.w1
    public void h0(h5.n pointerEvent, h5.p pass, long bounds) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((h5.g0) bVar).getPointerInputFilter().e(pointerEvent, pass, bounds);
    }

    public final void h3() {
        if (getIsAttached()) {
            this.readValues.clear();
            s1 snapshotObserver = k.r(this).getSnapshotObserver();
            snapshotObserver.observer.k(this, n5.d.f51131c, new d());
        }
    }

    @Override // t4.z
    public void j2(t4.v focusProperties) {
        m.b bVar = this.element;
        if (!(bVar instanceof t4.r)) {
            k5.a.c("applyFocusProperties called on wrong node");
        }
        ((t4.r) bVar).A(new t4.q(focusProperties));
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        s4.j jVar = (s4.j) bVar;
        if (this.invalidateCache && (bVar instanceof s4.i)) {
            g3();
        }
        jVar.l(cVar);
    }

    @Override // n5.r1
    public boolean m1() {
        return getIsAttached();
    }

    @Override // n5.d0
    public void o(InterfaceC2371a0 coordinates) {
        this.lastOnPlacedCoordinates = coordinates;
        m.b bVar = this.element;
        if (bVar instanceof InterfaceC2408j1) {
            ((InterfaceC2408j1) bVar).o(coordinates);
        }
    }

    @Override // n5.v
    public void s(InterfaceC2371a0 coordinates) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((InterfaceC2392f1) bVar).s(coordinates);
    }

    @Override // n5.w1
    public boolean s0() {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((h5.g0) bVar).getPointerInputFilter().a();
    }

    @Override // n5.a2
    public void s2(u5.i0 i0Var) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        u5.q qVarI = ((u5.v) bVar).i();
        kotlin.jvm.internal.s.g(i0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((u5.q) i0Var).c(qVarI);
    }

    public String toString() {
        return this.element.toString();
    }

    @Override // n5.t1
    public Object u(l6.e eVar, Object obj) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((InterfaceC2432p1) bVar).u(eVar, obj);
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        m.b bVar = this.element;
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC2407j0) bVar).v(interfaceC2457w, interfaceC2454v, i11);
    }
}
