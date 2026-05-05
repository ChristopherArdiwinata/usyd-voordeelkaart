package g9;

import androidx.view.InterfaceC1410q;
import androidx.view.g1;
import androidx.view.v0;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import kotlin.C1815d0;
import kotlin.C3804c0;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavBackStackEntryProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\b\u001a\u00020\u0004*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Le9/d0;", "Lk4/g;", "saveableStateHolder", "Lkotlin/Function0;", "Ll30/j0;", "content", "d", "(Le9/d0;Lk4/g;Lz30/p;Lz3/q;I)V", "f", "(Lk4/g;Lz30/p;Lz3/q;I)V", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: compiled from: NavBackStackEntryProvider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k4.g f31652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f31653b;

        /* JADX WARN: Multi-variable type inference failed */
        a(k4.g gVar, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f31652a = gVar;
            this.f31653b = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1808964477, i11, -1, "androidx.navigation.compose.LocalOwnersProvider.<anonymous> (NavBackStackEntryProvider.kt:55)");
            }
            r.f(this.f31652a, this.f31653b, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    public static final void d(final C1815d0 c1815d0, final k4.g gVar, final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(233973821);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(c1815d0) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(gVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(233973821, i12, -1, "androidx.navigation.compose.LocalOwnersProvider (NavBackStackEntryProvider.kt:49)");
            }
            C3881n0.d(new C3877m3[]{z8.b.f92029a.d(c1815d0), v8.c.c().d(c1815d0), ca.b.c().d(c1815d0)}, h4.m.e(1808964477, true, new a(gVar, pVar), interfaceC3901qJ, 54), interfaceC3901qJ, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: g9.o
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r.e(c1815d0, gVar, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(C1815d0 c1815d0, k4.g gVar, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        d(c1815d0, gVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(final k4.g gVar, final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(832919318);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(gVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(832919318, i12, -1, "androidx.navigation.compose.SaveableStateProvider (NavBackStackEntryProvider.kt:60)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: g9.p
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return r.g((CreationExtras) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            z30.l lVar = (z30.l) objE;
            g1 g1VarC = z8.b.f92029a.c(interfaceC3901qJ, 6);
            if (g1VarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            g40.d dVarC = kotlin.jvm.internal.o0.c(g9.a.class);
            y8.b bVar = new y8.b();
            bVar.a(kotlin.jvm.internal.o0.c(g9.a.class), lVar);
            g9.a aVar = (g9.a) z8.d.b(dVarC, g1VarC, null, bVar.b(), g1VarC instanceof InterfaceC1410q ? ((InterfaceC1410q) g1VarC).getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c, interfaceC3901qJ, 0, 0);
            aVar.v(new h9.c<>(gVar));
            gVar.d(aVar.getId(), pVar, interfaceC3901qJ, ((i12 << 6) & 896) | (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: g9.q
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r.h(gVar, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g9.a g(CreationExtras creationExtras) {
        return new g9.a(v0.a(creationExtras));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(k4.g gVar, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        f(gVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
