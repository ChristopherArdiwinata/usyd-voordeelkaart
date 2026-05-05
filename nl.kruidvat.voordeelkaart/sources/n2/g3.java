package n2;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import kotlin.C2526c2;
import kotlin.C2615w2;
import kotlin.C3837g5;
import kotlin.C3941v4;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Scroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r*\u00014\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00022\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018R+\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0005R+\u0010\"\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u0005R+\u0010&\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u0005R\u001a\u0010+\u001a\u00020'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001bR\u0016\u00100\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010/R\u0014\u00103\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b-\u0010;R\u001b\u0010>\u001a\u0002088VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b#\u0010;R$\u0010B\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u00028F@@X\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010\u001d\"\u0004\bA\u0010\u0005R\u0014\u0010C\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010;¨\u0006E"}, d2 = {"Ln2/g3;", "Lp2/u2;", "", "initial", "<init>", "(I)V", "Ln2/b2;", "scrollPriority", "Lkotlin/Function2;", "Lp2/f2;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "d", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "f", "(F)F", "value", "Li2/k;", "animationSpec", "o", "(ILi2/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "a", "Lz3/g2;", "u", "()I", "y", "b", "getViewportSize", "z", "viewportSize", "c", "getContentSize$foundation", "w", "contentSize", "Lr2/m;", "Lr2/m;", "s", "()Lr2/m;", "internalInteractionSource", "Lz3/g2;", "e", "_maxValueState", "F", "accumulator", "g", "Lp2/u2;", "scrollableState", "n2/g3$b", "h", "Ln2/g3$b;", "_scrollIndicatorState", "", "i", "Lz3/t5;", "()Z", "canScrollForward", "j", "canScrollBackward", "newMax", "t", "x", "maxValue", "isScrollInProgress", "k", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g3 implements InterfaceC2607u2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final k4.v<g3, ?> f50621l = k4.y.e(new z30.p() { // from class: n2.e3
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return g3.l((k4.z) obj, (g3) obj2);
        }
    }, new z30.l() { // from class: n2.f3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return g3.m(((Integer) obj).intValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 value;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float accumulator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 viewportSize = C3941v4.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 contentSize = C3941v4.a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final r2.m internalInteractionSource = r2.l.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3834g2 _maxValueState = C3941v4.a(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2607u2 scrollableState = C2615w2.b(new z30.l() { // from class: n2.b3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Float.valueOf(g3.v(this.f50454a, ((Float) obj).floatValue()));
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b _scrollIndicatorState = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 canScrollForward = C3837g5.e(new z30.a() { // from class: n2.c3
        @Override // z30.a
        public final Object invoke() {
            return Boolean.valueOf(g3.r(this.f50488a));
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 canScrollBackward = C3837g5.e(new z30.a() { // from class: n2.d3
        @Override // z30.a
        public final Object invoke() {
            return Boolean.valueOf(g3.q(this.f50555a));
        }
    });

    /* JADX INFO: renamed from: n2.g3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Scroll.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ln2/g3$a;", "", "<init>", "()V", "Lk4/v;", "Ln2/g3;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k4.v<g3, ?> a() {
            return g3.f50621l;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Scroll.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"n2/g3$b", "", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        b() {
        }
    }

    public g3(int i11) {
        this.value = C3941v4.a(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer l(k4.z zVar, g3 g3Var) {
        return Integer.valueOf(g3Var.u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g3 m(int i11) {
        return new g3(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object p(g3 g3Var, int i11, i2.k kVar, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            kVar = new i2.m1(0.0f, 0.0f, null, 7, null);
        }
        return g3Var.o(i11, kVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(g3 g3Var) {
        return g3Var.u() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(g3 g3Var) {
        return g3Var.u() < g3Var.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float v(g3 g3Var, float f11) {
        float fU = g3Var.u() + f11 + g3Var.accumulator;
        float fM = f40.k.m(fU, 0.0f, g3Var.t());
        boolean z11 = fU == fM;
        float fU2 = fM - g3Var.u();
        int iRound = Math.round(fU2);
        g3Var.y(g3Var.u() + iRound);
        g3Var.accumulator = fU2 - iRound;
        return !z11 ? fU2 : f11;
    }

    private final void y(int i11) {
        this.value.k(i11);
    }

    @Override // kotlin.InterfaceC2607u2
    public boolean b() {
        return this.scrollableState.b();
    }

    @Override // kotlin.InterfaceC2607u2
    public boolean c() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    @Override // kotlin.InterfaceC2607u2
    public Object d(b2 b2Var, z30.p<? super InterfaceC2541f2, ? super Continuation<? super l30.j0>, ? extends Object> pVar, Continuation<? super l30.j0> continuation) {
        Object objD = this.scrollableState.d(b2Var, pVar, continuation);
        return objD == q30.b.f() ? objD : l30.j0.f45804a;
    }

    @Override // kotlin.InterfaceC2607u2
    public boolean e() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // kotlin.InterfaceC2607u2
    public float f(float delta) {
        return this.scrollableState.f(delta);
    }

    public final Object o(int i11, i2.k<Float> kVar, Continuation<? super l30.j0> continuation) {
        Object objA = C2526c2.a(this, i11 - u(), kVar, continuation);
        return objA == q30.b.f() ? objA : l30.j0.f45804a;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final r2.m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public final int t() {
        return this._maxValueState.g();
    }

    public final int u() {
        return this.value.g();
    }

    public final void w(int i11) {
        this.contentSize.k(i11);
    }

    public final void x(int i11) {
        this._maxValueState.k(i11);
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            if (u() > i11) {
                y(i11);
            }
            l30.j0 j0Var = l30.j0.f45804a;
            companion.l(gVarD, gVarE, lVarG);
        } catch (Throwable th2) {
            companion.l(gVarD, gVarE, lVarG);
            throw th2;
        }
    }

    public final void z(int i11) {
        this.viewportSize.k(i11);
    }
}
