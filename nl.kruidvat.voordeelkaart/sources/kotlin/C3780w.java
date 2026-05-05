package kotlin;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import g5.a;
import i2.a0;
import i2.c4;
import i2.k;
import i2.l;
import kotlin.C2231o1;
import kotlin.C3804c0;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2527c3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.r;
import l6.u;
import q2.g;
import q2.m;
import s2.e;
import z30.q;

/* JADX INFO: renamed from: y2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0003\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ly2/w;", "", "<init>", "()V", "Ly2/h1;", "state", "Ly2/a1;", "pagerSnapDistance", "Li2/a0;", "", "decayAnimationSpec", "Li2/k;", "snapAnimationSpec", "snapPositionalThreshold", "Lp2/c3;", "b", "(Ly2/h1;Ly2/a1;Li2/a0;Li2/k;FLz3/q;II)Lp2/c3;", "Lp2/y1;", "orientation", "Lg5/a;", "d", "(Ly2/h1;Lp2/y1;Lz3/q;I)Lg5/a;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3780w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3780w f88845a = new C3780w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f88846b = 0;

    private C3780w() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(AbstractC3745h1 abstractC3745h1, u uVar, float f11, float f12, float f13, float f14) {
        return g.c(abstractC3745h1, uVar, f11, f12, f13, f14);
    }

    public final InterfaceC2527c3 b(final AbstractC3745h1 abstractC3745h1, InterfaceC3724a1 interfaceC3724a1, a0<Float> a0Var, k<Float> kVar, final float f11, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        boolean z11 = true;
        if ((i12 & 2) != 0) {
            interfaceC3724a1 = InterfaceC3724a1.INSTANCE.a(1);
        }
        if ((i12 & 4) != 0) {
            a0Var = C2231o1.b(interfaceC3901q, 0);
        }
        if ((i12 & 8) != 0) {
            kVar = l.j(0.0f, 400.0f, Float.valueOf(c4.b(r.f45127a)), 1, null);
        }
        if ((i12 & 16) != 0) {
            f11 = 0.5f;
        }
        if (C3804c0.m()) {
            C3804c0.q(1559769181, i11, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:384)");
        }
        if (!(0.0f <= f11 && f11 <= 1.0f)) {
            e.a("snapPositionalThreshold should be a number between 0 and 1. You've specified " + f11);
        }
        l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
        final u uVar = (u) interfaceC3901q.Q(c1.n());
        boolean zX = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(abstractC3745h1)) || (i11 & 6) == 4) | interfaceC3901q.X(a0Var) | interfaceC3901q.X(kVar);
        if ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) <= 32 || !interfaceC3901q.X(interfaceC3724a1)) && (i11 & 48) != 32) {
            z11 = false;
        }
        boolean zX2 = zX | z11 | interfaceC3901q.X(eVar) | interfaceC3901q.d(uVar.ordinal());
        Object objE = interfaceC3901q.E();
        if (zX2 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = m.n(g.a(abstractC3745h1, interfaceC3724a1, new q() { // from class: y2.v
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return Float.valueOf(C3780w.c(abstractC3745h1, uVar, f11, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue()));
                }
            }), a0Var, kVar);
            interfaceC3901q.w(objE);
        }
        InterfaceC2527c3 interfaceC2527c3 = (InterfaceC2527c3) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC2527c3;
    }

    public final a d(AbstractC3745h1 abstractC3745h1, EnumC2622y1 enumC2622y1, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(877583120, i11, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:433)");
        }
        boolean z11 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(abstractC3745h1)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.d(enumC2622y1.ordinal())) || (i11 & 48) == 32);
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3722a(abstractC3745h1, enumC2622y1);
            interfaceC3901q.w(objE);
        }
        C3722a c3722a = (C3722a) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3722a;
    }
}
