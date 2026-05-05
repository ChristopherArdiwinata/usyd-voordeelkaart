package n2;

import com.adyen.threeds2.R;
import kotlin.C2440r1;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2436q1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Focusable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001PB3\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u001b\u0010!\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020\r*\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010\u001aJ\u000f\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010\u001aJ\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00107\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010$R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u0004\u0018\u00010G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Ln2/z0;", "Ln5/m;", "Ln5/a2;", "Ln5/v;", "Ln5/h;", "Ln5/k1;", "Ln5/i2;", "Lr2/m;", "interactionSource", "Lt4/s0;", "focusability", "Lkotlin/Function1;", "", "Ll30/j0;", "onFocusChange", "<init>", "(Lr2/m;ILz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lt4/k0;", "previousState", "currentState", "o3", "(Lt4/k0;Lt4/k0;)V", "Ll5/q1;", "q3", "()Ll5/q1;", "n3", "()V", "isFocused", "j3", "(Z)V", "i3", "Lr2/j;", "interaction", "k3", "(Lr2/m;Lr2/j;)V", "p3", "()Z", "s3", "(Lr2/m;)V", "Lu5/i0;", "s2", "(Lu5/i0;)V", "K2", "M0", "Ll5/a0;", "coordinates", "s", "(Ll5/a0;)V", "r", "Lr2/m;", "x", "Lz30/l;", "y", "Z", "D2", "shouldAutoInvalidate", "Lr2/e;", "A", "Lr2/e;", "focusedInteraction", "Ll5/q1$a;", "B", "Ll5/q1$a;", "pinnedHandle", "C", "Ll5/a0;", "globalLayoutCoordinates", "Lt4/m0;", m20.a.f49006c, "Lt4/m0;", "focusTargetNode", "Ln2/a1;", "m3", "()Ln2/a1;", "focusedBoundsObserver", "", "U", "()Ljava/lang/Object;", "traverseKey", "E", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 extends n5.m implements n5.a2, n5.v, n5.h, n5.k1, n5.i2 {
    private static final a E = new a(null);
    public static final int F = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private r2.e focusedInteraction;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private InterfaceC2436q1.a pinnedHandle;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private InterfaceC2371a0 globalLayoutCoordinates;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final t4.m0 focusTargetNode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private r2.m interactionSource;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Boolean, l30.j0> onFocusChange;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: compiled from: Focusable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ln2/z0$a;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: Focusable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<Boolean> {
        b(Object obj) {
            super(0, obj, z0.class, "requestFocus", "requestFocus()Z", 0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((z0) this.receiver).p3());
        }
    }

    /* JADX INFO: compiled from: Focusable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.FocusableNode$emitWithFallback$1", f = "Focusable.kt", l = {322}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2.m f50852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2.j f50853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f70.g1 f50854d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(r2.m mVar, r2.j jVar, f70.g1 g1Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f50852b = mVar;
            this.f50853c = jVar;
            this.f50854d = g1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f50852b, this.f50853c, this.f50854d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50851a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = this.f50852b;
                r2.j jVar = this.f50853c;
                this.f50851a = 1;
                if (mVar.a(jVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            f70.g1 g1Var = this.f50854d;
            if (g1Var != null) {
                g1Var.d();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Focusable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.p<t4.k0, t4.k0, l30.j0> {
        d(Object obj) {
            super(2, obj, z0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(t4.k0 k0Var, t4.k0 k0Var2) {
            m(k0Var, k0Var2);
            return l30.j0.f45804a;
        }

        public final void m(t4.k0 k0Var, t4.k0 k0Var2) {
            ((z0) this.receiver).o3(k0Var, k0Var2);
        }
    }

    /* JADX INFO: compiled from: Focusable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.FocusableNode$onFocusStateChange$1", f = "Focusable.kt", l = {225}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50855a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return z0.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50855a;
            if (i11 == 0) {
                l30.v.b(obj);
                z0 z0Var = z0.this;
                this.f50855a = 1;
                if (r5.b.b(z0Var, null, this, 1, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    public /* synthetic */ z0(r2.m mVar, int i11, z30.l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, i11, lVar);
    }

    private final void i3() {
        r2.e eVar;
        r2.m mVar = this.interactionSource;
        if (mVar != null && (eVar = this.focusedInteraction) != null) {
            mVar.b(new r2.f(eVar));
        }
        this.focusedInteraction = null;
    }

    private final void j3(boolean isFocused) {
        r2.m mVar = this.interactionSource;
        if (mVar != null) {
            if (!isFocused) {
                r2.e eVar = this.focusedInteraction;
                if (eVar != null) {
                    k3(mVar, new r2.f(eVar));
                    this.focusedInteraction = null;
                    return;
                }
                return;
            }
            r2.e eVar2 = this.focusedInteraction;
            if (eVar2 != null) {
                k3(mVar, new r2.f(eVar2));
                this.focusedInteraction = null;
            }
            r2.e eVar3 = new r2.e();
            k3(mVar, eVar3);
            this.focusedInteraction = eVar3;
        }
    }

    private final void k3(final r2.m mVar, final r2.j jVar) {
        if (!getIsAttached()) {
            mVar.b(jVar);
        } else {
            f70.b2 b2Var = (f70.b2) y2().getCoroutineContext().get(f70.b2.INSTANCE);
            f70.k.d(y2(), null, null, new c(mVar, jVar, b2Var != null ? b2Var.W0(new z30.l() { // from class: n2.x0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return z0.l3(mVar, jVar, (Throwable) obj);
                }
            }) : null, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l3(r2.m mVar, r2.j jVar, Throwable th2) {
        mVar.b(jVar);
        return l30.j0.f45804a;
    }

    private final a1 m3() {
        if (getIsAttached()) {
            n5.i2 i2VarA = n5.j2.a(this, a1.INSTANCE);
            if (i2VarA instanceof a1) {
                return (a1) i2VarA;
            }
        }
        return null;
    }

    private final void n3() {
        a1 a1VarM3;
        InterfaceC2371a0 interfaceC2371a0 = this.globalLayoutCoordinates;
        if (interfaceC2371a0 != null) {
            kotlin.jvm.internal.s.f(interfaceC2371a0);
            if (!interfaceC2371a0.d() || (a1VarM3 = m3()) == null) {
                return;
            }
            a1VarM3.Z2(this.globalLayoutCoordinates);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o3(t4.k0 previousState, t4.k0 currentState) {
        boolean zA;
        if (getIsAttached() && (zA = currentState.a()) != previousState.a()) {
            z30.l<Boolean, l30.j0> lVar = this.onFocusChange;
            if (lVar != null) {
                lVar.invoke(Boolean.valueOf(zA));
            }
            if (zA) {
                f70.k.d(y2(), null, null, new e(null), 3, null);
                InterfaceC2436q1 interfaceC2436q1Q3 = q3();
                this.pinnedHandle = interfaceC2436q1Q3 != null ? interfaceC2436q1Q3.b() : null;
                n3();
            } else {
                InterfaceC2436q1.a aVar = this.pinnedHandle;
                if (aVar != null) {
                    aVar.a();
                }
                this.pinnedHandle = null;
                a1 a1VarM3 = m3();
                if (a1VarM3 != null) {
                    a1VarM3.Z2(null);
                }
            }
            n5.b2.b(this);
            j3(zA);
        }
    }

    private final InterfaceC2436q1 q3() {
        final kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        n5.l1.a(this, new z30.a() { // from class: n2.y0
            @Override // z30.a
            public final Object invoke() {
                return z0.r3(n0Var, this);
            }
        });
        return (InterfaceC2436q1) n0Var.f45123a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    public static final l30.j0 r3(kotlin.jvm.internal.n0 n0Var, z0 z0Var) {
        n0Var.f45123a = n5.i.a(z0Var, C2440r1.a());
        return l30.j0.f45804a;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // o4.m.c
    public void K2() {
        InterfaceC2436q1.a aVar = this.pinnedHandle;
        if (aVar != null) {
            aVar.a();
        }
        this.pinnedHandle = null;
    }

    @Override // n5.k1
    public void M0() {
        InterfaceC2436q1 interfaceC2436q1Q3 = q3();
        if (this.focusTargetNode.d0().a()) {
            InterfaceC2436q1.a aVar = this.pinnedHandle;
            if (aVar != null) {
                aVar.a();
            }
            this.pinnedHandle = interfaceC2436q1Q3 != null ? interfaceC2436q1Q3.b() : null;
        }
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: U */
    public Object getTraverseKey() {
        return E;
    }

    public final boolean p3() {
        return t4.m0.o1(this.focusTargetNode, 0, 1, null);
    }

    @Override // n5.v
    public void s(InterfaceC2371a0 coordinates) {
        this.globalLayoutCoordinates = coordinates;
        if (this.focusTargetNode.d0().a()) {
            if (coordinates.d()) {
                n3();
                return;
            }
            a1 a1VarM3 = m3();
            if (a1VarM3 != null) {
                a1VarM3.Z2(null);
            }
        }
    }

    @Override // n5.a2
    public void s2(u5.i0 i0Var) {
        u5.g0.h0(i0Var, this.focusTargetNode.d0().a());
        u5.g0.R(i0Var, null, new b(this), 1, null);
    }

    public final void s3(r2.m interactionSource) {
        if (kotlin.jvm.internal.s.e(this.interactionSource, interactionSource)) {
            return;
        }
        i3();
        this.interactionSource = interactionSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private z0(r2.m mVar, int i11, z30.l<? super Boolean, l30.j0> lVar) {
        this.interactionSource = mVar;
        this.onFocusChange = lVar;
        this.focusTargetNode = (t4.m0) Z2(t4.n0.a(i11, new d(this)));
    }

    public /* synthetic */ z0(r2.m mVar, int i11, z30.l lVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, (i12 & 2) != 0 ? t4.s0.INSTANCE.a() : i11, (i12 & 4) != 0 ? null : lVar, null);
    }
}
