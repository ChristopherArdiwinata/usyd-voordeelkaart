package kotlin;

import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import i2.c4;
import i2.h0;
import i2.l;
import i2.m1;
import i2.o3;
import i2.p;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C2201e1;
import kotlin.C3837g5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2439r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import l4.SnapshotStateList;
import l6.t;
import u4.e;
import u4.g;

/* JADX INFO: renamed from: h2.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\u001d\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020)008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0014068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0014068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R \u0010=\u001a\b\u0012\u0004\u0012\u00020\n008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u00102\u001a\u0004\b<\u00104R\u0014\u0010\u0015\u001a\u00020>8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00140A8F¢\u0006\u0006\u001a\u0004\b7\u0010BR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00140A8F¢\u0006\u0006\u001a\u0004\b-\u0010BR\u0011\u0010E\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b:\u0010\tR\u0011\u0010F\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b1\u0010\t¨\u0006G"}, d2 = {"Lh2/u0;", "", "key", "Lh2/a1;", "scope", "<init>", "(Ljava/lang/Object;Lh2/a1;)V", "", "o", "()Z", "Ll30/j0;", "t", "()V", "n", "Lu4/g;", "s", "()Lu4/g;", "q", "Ll5/s1$a;", "placementScope", "Lh2/v0;", "state", "p", "(Ll5/s1$a;Lh2/v0;)V", "sharedElementState", "d", "(Lh2/v0;)V", "r", "a", "Ljava/lang/Object;", "i", "()Ljava/lang/Object;", "b", "Lh2/a1;", "l", "()Lh2/a1;", "Lh2/e1;", "c", "Lh2/e1;", "stateMachine", "Li2/b;", "Lu4/e;", "Li2/p;", "Li2/b;", "momentumAnimation", "e", "Z", "animationSpecFinalized", "Lkotlin/Function0;", "f", "Lz30/a;", "j", "()Lz30/a;", "momentumAnimationOffset", "Ll4/u;", "g", "Ll4/u;", "_allEntries", "h", "_enabledEntries", "k", "observingVisibilityChange", "Lh2/e1$a;", "m", "()Lh2/e1$a;", "", "()Ljava/util/List;", "enabledEntries", "allEntries", "foundMatch", "boundsTransformIsActive", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2247u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C2189a1 scope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C2201e1 stateMachine = new C2201e1(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i2.b<e, p> momentumAnimation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean animationSpecFinalized;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z30.a<e> momentumAnimationOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<C2249v0> _allEntries;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<C2249v0> _enabledEntries;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> observingVisibilityChange;

    /* JADX INFO: renamed from: h2.u0$a */
    /* JADX INFO: compiled from: SharedElement.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lu4/e;", "a", "()J"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.a<e> {

        /* JADX INFO: renamed from: h2.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharedElement.kt */
        @f(c = "androidx.compose.animation.SharedElement$momentumAnimationOffset$1$2$1", f = "SharedElement.kt", l = {102}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0475a extends m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f33987a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2247u0 f33988b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m1<e> f33989c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0475a(C2247u0 c2247u0, m1<e> m1Var, Continuation<? super C0475a> continuation) {
                super(2, continuation);
                this.f33988b = c2247u0;
                this.f33989c = m1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0475a(this.f33988b, this.f33989c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0475a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f33987a;
                if (i11 == 0) {
                    v.b(obj);
                    i2.b bVar = this.f33988b.momentumAnimation;
                    e eVarD = e.d(e.INSTANCE.c());
                    m1<e> m1Var = this.f33989c;
                    this.f33987a = 1;
                    if (i2.b.h(bVar, eVarD, m1Var, null, null, this, 12, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        a() {
            super(0);
        }

        public final long a() {
            C2249v0 c2249v0;
            if (!C2247u0.this.animationSpecFinalized && C2247u0.this.getScope().e() && C2247u0.this.momentumAnimation.t()) {
                List<C2249v0> listG = C2247u0.this.g();
                int size = listG.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        c2249v0 = null;
                        break;
                    }
                    c2249v0 = listG.get(i11);
                    if (c2249v0.t()) {
                        break;
                    }
                    i11++;
                }
                C2249v0 c2249v02 = c2249v0;
                if (c2249v02 != null) {
                    C2247u0 c2247u0 = C2247u0.this;
                    h0<g> h0VarD = c2249v02.f().d();
                    if (h0VarD instanceof m1) {
                        m1 m1Var = (m1) h0VarD;
                        k.d(c2247u0.getScope().getCoroutineScope(), null, null, new C0475a(c2247u0, l.i(m1Var.getDampingRatio(), m1Var.getStiffness(), e.d(c4.e(e.INSTANCE))), null), 3, null);
                    }
                    c2247u0.animationSpecFinalized = true;
                }
            }
            return ((e) C2247u0.this.momentumAnimation.q()).getPackedValue();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ e invoke() {
            return e.d(a());
        }
    }

    /* JADX INFO: renamed from: h2.u0$b */
    /* JADX INFO: compiled from: SharedElement.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements z30.a<j0> {
        b() {
            super(0);
        }

        public final void a() {
            List<C2249v0> listE = C2247u0.this.e();
            int size = listE.size();
            for (int i11 = 0; i11 < size; i11++) {
                C2249v0 c2249v0 = listE.get(i11);
                if (c2249v0.t() && c2249v0.w()) {
                    return;
                }
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.u0$c */
    /* JADX INFO: compiled from: SharedElement.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh2/v0;", "it", "", "a", "(Lh2/v0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements z30.l<C2249v0, Boolean> {
        c() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C2249v0 c2249v0) {
            return Boolean.valueOf((C2247u0.this.e().contains(c2249v0) && c2249v0.w()) ? false : true);
        }
    }

    public C2247u0(Object obj, C2189a1 c2189a1) {
        this.key = obj;
        this.scope = c2189a1;
        e.Companion companion = e.INSTANCE;
        this.momentumAnimation = new i2.b<>(e.d(companion.c()), o3.R(companion), null, null, 12, null);
        this.momentumAnimationOffset = new a();
        this._allEntries = C3837g5.f();
        this._enabledEntries = C3837g5.f();
        this.observingVisibilityChange = new b();
    }

    public final void d(C2249v0 sharedElementState) {
        this._allEntries.add(sharedElementState);
        t();
    }

    public final List<C2249v0> e() {
        return this._allEntries;
    }

    public final boolean f() {
        return m().d();
    }

    public final List<C2249v0> g() {
        return this._enabledEntries;
    }

    public final boolean h() {
        return m().b() || m().d() || this.stateMachine.d();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Object getKey() {
        return this.key;
    }

    public final z30.a<e> j() {
        return this.momentumAnimationOffset;
    }

    public final z30.a<j0> k() {
        return this.observingVisibilityChange;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final C2189a1 getScope() {
        return this.scope;
    }

    public final C2201e1.a m() {
        return this.stateMachine.h();
    }

    public final void n() {
        this.stateMachine.j();
    }

    public final boolean o() {
        List<C2249v0> listG = g();
        int size = listG.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (listG.get(i11).f().j()) {
                return true;
            }
        }
        return false;
    }

    public final void p(AbstractC2444s1.a placementScope, C2249v0 state) {
        InterfaceC2371a0 interfaceC2371a0D;
        this.stateMachine.k();
        if (s.e(m(), C2227n0.f33925a) || !state.w()) {
            return;
        }
        C2201e1.a aVarM = m();
        if (state.f().g() && aVarM.b() && (interfaceC2371a0D = placementScope.D()) != null) {
            long jE = t.e(interfaceC2371a0D.b());
            long jV = InterfaceC2439r0.v(state.p().scope, state.p().scope.i(), interfaceC2371a0D, 0L, false, 6, null);
            C2189a1 c2189a1 = state.p().scope;
            this.stateMachine.b(jE, jV, InterfaceC2371a0.Q(state.p().scope.i(), interfaceC2371a0D, 0L, false, 2, null));
        }
    }

    public final void q() {
        if (g().size() <= 1 || !C2251w0.b(g())) {
            this.stateMachine.l();
        }
    }

    public final void r(C2249v0 sharedElementState) {
        this._allEntries.remove(sharedElementState);
        this._enabledEntries.remove(sharedElementState);
        t();
    }

    public final g s() {
        return this.stateMachine.p();
    }

    public final void t() {
        z30.a<j0> aVarN = this.scope.n();
        if (aVarN != null) {
            aVarN.invoke();
        }
        kotlin.collections.u.K(this._enabledEntries, new c());
        List<C2249v0> listE = e();
        int size = listE.size();
        for (int i11 = 0; i11 < size; i11++) {
            C2249v0 c2249v0 = listE.get(i11);
            if (c2249v0.w() && !g().contains(c2249v0)) {
                this._enabledEntries.add(c2249v0);
            }
        }
        this.stateMachine.a(C2251w0.b(this._enabledEntries));
    }
}
