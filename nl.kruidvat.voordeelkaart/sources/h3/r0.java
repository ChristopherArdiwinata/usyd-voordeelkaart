package h3;

import com.adyen.threeds2.R;
import kotlin.C2396g1;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import n5.g;

/* JADX INFO: compiled from: PlatformDefaultTextContextMenuProviders.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "content", "m", "(Lo4/m;Lz30/p;Lz3/q;II)V", "f", "(Lo4/m;Lz30/p;Lz3/q;I)V", "Ll5/a0;", "layoutCoordinates", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 {
    private static final void f(final o4.m mVar, final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(790527681);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(790527681, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders (PlatformDefaultTextContextMenuProviders.android.kt:58)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3837g5.i(null, C3837g5.k());
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: h3.n0
                    @Override // z30.a
                    public final Object invoke() {
                        return r0.i(interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            final z30.a aVar = (z30.a) objE2;
            final j3.c cVarD = j0.D(interfaceC3901qJ, 0);
            C3881n0.d(new C3877m3[]{j3.n.f().d(t.p(aVar, null, interfaceC3901qJ, 6, 2)), j3.n.e().d(cVarD)}, h4.m.e(1070596993, true, new z30.p() { // from class: h3.o0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r0.j(mVar, interfaceC3848i2, pVar, cVarD, aVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h3.p0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r0.l(mVar, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final InterfaceC2371a0 g(InterfaceC3848i2<InterfaceC2371a0> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void h(InterfaceC3848i2<InterfaceC2371a0> interfaceC3848i2, InterfaceC2371a0 interfaceC2371a0) {
        interfaceC3848i2.setValue(interfaceC2371a0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2371a0 i(InterfaceC3848i2 interfaceC3848i2) {
        InterfaceC2371a0 interfaceC2371a0G = g(interfaceC3848i2);
        if (interfaceC2371a0G != null) {
            return interfaceC2371a0G;
        }
        s2.e.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, final InterfaceC3848i2 interfaceC3848i2, z30.p pVar, j3.c cVar, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1070596993, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders.<anonymous> (PlatformDefaultTextContextMenuProviders.android.kt:76)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: h3.q0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return r0.k(interfaceC3848i2, (InterfaceC2371a0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarA = C2396g1.a(mVar, (z30.l) objE);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), true);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarA);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            cVar.d(aVar, interfaceC3901q, 6);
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
    public static final l30.j0 k(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 interfaceC2371a0) {
        h(interfaceC3848i2, interfaceC2371a0);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        f(mVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void m(final o4.m mVar, final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(155925518);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(155925518, i13, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultPlatformTextContextMenuProviders (PlatformDefaultTextContextMenuProviders.android.kt:37)");
            }
            boolean z11 = interfaceC3901qJ.Q(j3.n.e()) != null;
            boolean z12 = interfaceC3901qJ.Q(j3.n.f()) != null;
            if (z11 && z12) {
                interfaceC3901qJ.Y(-1977187922);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), true);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar);
                g.Companion companion = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion.b();
                if (interfaceC3901qJ.l() == null) {
                    C3873m.d();
                }
                interfaceC3901qJ.J();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(aVarB);
                } else {
                    interfaceC3901qJ.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
                C3970z5.g(interfaceC3901qC, companion.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                t2.y yVar = t2.y.f70889a;
                pVar.invoke(interfaceC3901qJ, Integer.valueOf((i13 >> 3) & 14));
                interfaceC3901qJ.y();
                interfaceC3901qJ.R();
            } else if (z11) {
                interfaceC3901qJ.Y(-1976997706);
                t.h(mVar, pVar, interfaceC3901qJ, i13 & R.styleable.AppCompatTheme_windowNoTitle, 0);
                interfaceC3901qJ.R();
            } else if (z12) {
                interfaceC3901qJ.Y(-1976846922);
                j0.z(mVar, pVar, interfaceC3901qJ, i13 & R.styleable.AppCompatTheme_windowNoTitle);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-1976716505);
                f(mVar, pVar, interfaceC3901qJ, i13 & R.styleable.AppCompatTheme_windowNoTitle);
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h3.m0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r0.n(mVar, pVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(o4.m mVar, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        m(mVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
