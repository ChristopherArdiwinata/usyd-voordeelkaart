package kc0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3232b1;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import o4.m;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: FieldErrorComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkc0/g;", "fieldErrorMessage", "Ll30/j0;", "d", "(Lo4/m;Lkc0/g;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final void d(o4.m mVar, final FieldErrorMessage fieldErrorMessage, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(fieldErrorMessage, "fieldErrorMessage");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1538017867);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(fieldErrorMessage) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1538017867, i13, -1, "nl.kruidvat.customer.app.ui.form.FieldErrorComposable (FieldErrorComposable.kt:28)");
            }
            mVar3 = mVar4;
            C3232b1.b(mVar3, b3.g.c(l6.i.j(16)), C3571y0.f79730a.b(ce0.a.l0(), 0L, 0L, 0L, interfaceC3901qJ, (C3571y0.f79731b << 12) | 6, 14), null, null, h4.m.e(714807427, true, new z30.q() { // from class: kc0.c
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f.e(fieldErrorMessage, (t2.i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, (i13 & 14) | 196608, 24);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kc0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.g(mVar3, fieldErrorMessage, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(FieldErrorMessage fieldErrorMessage, t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(714807427, i11, -1, "nl.kruidvat.customer.app.ui.form.FieldErrorComposable.<anonymous> (FieldErrorComposable.kt:34)");
            }
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarH = x3.h(t2.e3.q(companion, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11)), 0.0f, 1, null);
            e.Companion companion2 = o4.e.INSTANCE;
            e.c cVarI = companion2.i();
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), cVarI, interfaceC3901q, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            u3 u3Var = u3.f70811a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_warning, interfaceC3901q, 6), "warning icon", null, v4.r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 4);
            o4.m mVarA = u3Var.a(t2.e3.r(companion, l6.i.j(f11), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901q, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarA);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: kc0.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return f.f((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = u5.w.d(companion, false, (z30.l) objE, 1, null);
            C3423nc.o(fieldErrorMessage.getTitle(), mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            String subtitle = fieldErrorMessage.getSubtitle();
            if (subtitle == null) {
                interfaceC3901q.Y(58366467);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(58366468);
                C3423nc.o(subtitle, t2.e3.r(companion, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901q.R();
            }
            interfaceC3901q.y();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, FieldErrorMessage fieldErrorMessage, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, fieldErrorMessage, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
