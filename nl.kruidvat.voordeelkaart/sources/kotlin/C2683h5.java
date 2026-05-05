package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import h5.h0;
import h5.t0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n2.BorderStroke;
import n2.f0;
import n2.j;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s4.f;
import s4.x;
import t2.s;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import v4.e4;
import v4.r1;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p3.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a[\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u007f\u0010\u0015\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lo4/m;", "modifier", "Lv4/e4;", "shape", "Lv4/r1;", "color", "contentColor", "Ln2/x;", "border", "Ll6/i;", "elevation", "Lkotlin/Function0;", "Ll30/j0;", "content", "f", "(Lo4/m;Lv4/e4;JJLn2/x;FLz30/p;Lz3/q;II)V", "onClick", "", "enabled", "Lr2/m;", "interactionSource", "g", "(Lz30/a;Lo4/m;ZLv4/e4;JJLn2/x;FLr2/m;Lz30/p;Lz3/q;II)V", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "m", "(Lo4/m;Lv4/e4;JLn2/x;F)Lo4/m;", "Lp3/w1;", "elevationOverlay", "absoluteElevation", "n", "(JLp3/w1;FLz3/q;I)J", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2683h5 {

    /* JADX INFO: renamed from: p3.h5$a */
    /* JADX INFO: compiled from: Surface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f60394a = new a();

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r26, v4.e4 r27, long r28, long r30, n2.BorderStroke r32, float r33, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r34, kotlin.InterfaceC3901q r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2683h5.f(o4.m, v4.e4, long, long, n2.x, float, z30.p, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final z30.a<l30.j0> r27, o4.m r28, boolean r29, v4.e4 r30, long r31, long r33, n2.BorderStroke r35, float r36, r2.m r37, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r38, kotlin.InterfaceC3901q r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2683h5.g(z30.a, o4.m, boolean, v4.e4, long, long, n2.x, float, r2.m, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(m mVar, e4 e4Var, long j11, float f11, BorderStroke borderStroke, float f12, p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2004281689, i11, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:107)");
            }
            m mVarM = m(mVar, e4Var, n(j11, (InterfaceC2779w1) interfaceC3901q.Q(C2797z1.h()), f11, interfaceC3901q, 0), borderStroke, f12);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new l() { // from class: p3.g5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2683h5.i((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarC = w.c(mVarM, false, (l) objE);
            j0 j0Var = j0.f45804a;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = a.f60394a;
                interfaceC3901q.w(objE2);
            }
            m mVarC2 = t0.c(mVarC, j0Var, (PointerInputEventHandler) objE2);
            InterfaceC2455v0 interfaceC2455v0I = s.i(e.INSTANCE.o(), true);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarC2);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(i0 i0Var) {
        g0.Z(i0Var, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(m mVar, e4 e4Var, long j11, long j12, BorderStroke borderStroke, float f11, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, e4Var, j11, j12, borderStroke, f11, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(m mVar, e4 e4Var, long j11, float f11, BorderStroke borderStroke, float f12, r2.m mVar2, boolean z11, z30.a aVar, p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1766606150, i11, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:213)");
            }
            m mVarL = f0.l(m(C2743q2.e(mVar), e4Var, n(j11, (InterfaceC2779w1) interfaceC3901q.Q(C2797z1.h()), f11, interfaceC3901q, 0), borderStroke, f12), mVar2, C2646c3.h(false, 0.0f, 0L, 7, null), z11, null, null, aVar, 24, null);
            InterfaceC2455v0 interfaceC2455v0I = s.i(e.INSTANCE.o(), true);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarL);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            p<g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(z30.a aVar, m mVar, boolean z11, e4 e4Var, long j11, long j12, BorderStroke borderStroke, float f11, r2.m mVar2, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(aVar, mVar, z11, e4Var, j11, j12, borderStroke, f11, mVar2, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final m m(m mVar, e4 e4Var, long j11, BorderStroke borderStroke, float f11) {
        m mVarB = x.b(mVar, f11, e4Var, false, 0L, 0L, 24, null);
        m mVarG = m.INSTANCE;
        if (borderStroke != null) {
            mVarG = n2.p.g(mVarG, borderStroke, e4Var);
        }
        return f.a(j.c(mVarB.x(mVarG), j11, e4Var), e4Var);
    }

    private static final long n(long j11, InterfaceC2779w1 interfaceC2779w1, float f11, InterfaceC3901q interfaceC3901q, int i11) {
        long jA;
        if (C3804c0.m()) {
            C3804c0.q(1561611256, i11, -1, "androidx.compose.material.surfaceColorAtElevation (Surface.kt:479)");
        }
        if (!r1.p(j11, C2762t2.f60738a.a(interfaceC3901q, 6).l()) || interfaceC2779w1 == null) {
            interfaceC3901q.Y(-1124546347);
            interfaceC3901q.R();
            jA = j11;
        } else {
            interfaceC3901q.Y(-1124614454);
            jA = interfaceC2779w1.a(j11, f11, interfaceC3901q, (i11 & 14) | ((i11 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | ((i11 << 3) & 896));
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jA;
    }
}
