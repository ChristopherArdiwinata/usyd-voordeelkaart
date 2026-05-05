package kotlin;

import com.adyen.threeds2.R;
import f2.t0;
import f70.o0;
import i2.c4;
import i2.l;
import i2.m1;
import kotlin.C2447t0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2257z0;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2439r0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import l6.u;
import n5.g;
import o4.k;
import o4.m;
import p30.i;
import t2.s;
import t2.y;
import u4.g;
import v4.q3;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: renamed from: h2.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\u00020\u00042\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\bH\u0007¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010\",\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function1;", "Lh2/z0;", "Ll30/j0;", "content", "a", "(Lo4/m;Lz30/q;Lz3/q;II)V", "Lkotlin/Function2;", "b", "(Lz30/r;Lz3/q;I)V", "Li2/m1;", "Lu4/g;", "Li2/m1;", "DefaultSpring", "Lh2/z0$a;", "Lh2/z0$a;", "ParentClip", "Lf2/t0;", "Ll5/l;", "Lo4/e;", "", "c", "Lf2/t0;", "cachedScaleToBoundsImplMap", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2192b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m1<g> f33690a = l.j(0.0f, 400.0f, c4.g(g.INSTANCE), 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC2257z0.a f33691b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t0<InterfaceC2414l, t0<o4.e, Object>> f33692c = new t0<>(0, 1, null);

    /* JADX INFO: renamed from: h2.b1$a */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"h2/b1$a", "Lh2/z0$a;", "Lh2/z0$d;", "sharedContentState", "Lu4/g;", "bounds", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lv4/q3;", "a", "(Lh2/z0$d;Lu4/g;Ll6/u;Ll6/e;)Lv4/q3;", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2257z0.a {
        a() {
        }

        @Override // kotlin.InterfaceC2257z0.a
        public q3 a(InterfaceC2257z0.d sharedContentState, g bounds, u layoutDirection, l6.e density) {
            InterfaceC2257z0.d dVarF = sharedContentState.f();
            if (dVarF != null) {
                return dVarF.a();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: h2.b1$b */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lh2/z0;", "Lo4/m;", "sharedTransitionModifier", "Ll30/j0;", "a", "(Lh2/z0;Lo4/m;Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements r<InterfaceC2257z0, m, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2257z0, InterfaceC3901q, Integer, j0> f33694c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(m mVar, q<? super InterfaceC2257z0, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            super(4);
            this.f33693b = mVar;
            this.f33694c = qVar;
        }

        public final void a(InterfaceC2257z0 interfaceC2257z0, m mVar, InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (interfaceC3901q.X(interfaceC2257z0) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= interfaceC3901q.X(mVar) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1948801580, i12, -1, "androidx.compose.animation.SharedTransitionLayout.<anonymous> (SharedTransitionScope.kt:124)");
            }
            m mVarX = this.f33693b.x(mVar);
            q<InterfaceC2257z0, InterfaceC3901q, Integer, j0> qVar = this.f33694c;
            InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarX);
            g.Companion aVar = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = aVar.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.h()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, aVar.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, aVar.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), aVar.c());
            C3970z5.g(interfaceC3901qC, aVar.a());
            C3970z5.i(interfaceC3901qC, mVarE, aVar.e());
            y yVar = y.f70889a;
            qVar.invoke(interfaceC2257z0, interfaceC3901q, Integer.valueOf(i12 & 14));
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(InterfaceC2257z0 interfaceC2257z0, m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC2257z0, mVar, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.b1$c */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.jvm.internal.u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2257z0, InterfaceC3901q, Integer, j0> f33696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f33697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f33698e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(m mVar, q<? super InterfaceC2257z0, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11, int i12) {
            super(2);
            this.f33695b = mVar;
            this.f33696c = qVar;
            this.f33697d = i11;
            this.f33698e = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2192b1.a(this.f33695b, this.f33696c, interfaceC3901q, C3905q3.a(this.f33697d | 1), this.f33698e);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.b1$d */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/r0;", "Ll30/j0;", "a", "(Ll5/r0;Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements q<InterfaceC2439r0, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r<InterfaceC2257z0, m, InterfaceC3901q, Integer, j0> f33699b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(r<? super InterfaceC2257z0, ? super m, ? super InterfaceC3901q, ? super Integer, j0> rVar) {
            super(3);
            this.f33699b = rVar;
        }

        public final void a(InterfaceC2439r0 interfaceC2439r0, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(2062852661, i11, -1, "androidx.compose.animation.SharedTransitionScope.<anonymous> (SharedTransitionScope.kt:144)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3833g1.j(i.f60821a, interfaceC3901q);
                interfaceC3901q.w(objE);
            }
            o0 o0Var = (o0) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new C2189a1(interfaceC2439r0, o0Var);
                interfaceC3901q.w(objE2);
            }
            C2189a1 c2189a1 = (C2189a1) objE2;
            this.f33699b.f(c2189a1, new SharedTransitionScopeRootModifierElement(c2189a1), interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC2439r0 interfaceC2439r0, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC2439r0, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.b1$e */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.jvm.internal.u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r<InterfaceC2257z0, m, InterfaceC3901q, Integer, j0> f33700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f33701c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(r<? super InterfaceC2257z0, ? super m, ? super InterfaceC3901q, ? super Integer, j0> rVar, int i11) {
            super(2);
            this.f33700b = rVar;
            this.f33701c = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2192b1.b(this.f33700b, interfaceC3901q, C3905q3.a(this.f33701c | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final void a(m mVar, q<? super InterfaceC2257z0, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(646379026);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(qVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                mVar = m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(646379026, i13, -1, "androidx.compose.animation.SharedTransitionLayout (SharedTransitionScope.kt:120)");
            }
            b(h4.m.e(1948801580, true, new b(mVar, qVar), interfaceC3901qJ, 54), interfaceC3901qJ, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new c(mVar, qVar, i11, i12));
        }
    }

    public static final void b(r<? super InterfaceC2257z0, ? super m, ? super InterfaceC3901q, ? super Integer, j0> rVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1908320054);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(rVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1908320054, i12, -1, "androidx.compose.animation.SharedTransitionScope (SharedTransitionScope.kt:142)");
            }
            C2447t0.a(h4.m.e(2062852661, true, new d(rVar), interfaceC3901qJ, 54), interfaceC3901qJ, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new e(rVar, i11));
        }
    }
}
