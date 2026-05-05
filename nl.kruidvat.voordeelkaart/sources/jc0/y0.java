package jc0;

import android.net.Uri;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfQuickLinksComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import id0.ProductListParams;
import java.util.List;
import kotlin.C1434o;
import kotlin.C1851m0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.rg;
import lb0.KVConsignmentUiModel;
import lc0.LoadingState;
import lc0.b3;
import lc0.z2;
import n5.g;
import na0.GandalfUIState;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.gandalf.composable.x5;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.model.PLPType;
import t2.e3;
import t2.x3;

/* JADX INFO: compiled from: FoldersScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ac\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0018²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00168\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lnl/kruidvat/customer/app/ui/main/MainTabActivity;", "activity", "Le9/m0;", "navController", "Ljc0/b1;", "foldersViewModel", "Lpc0/z0;", "mainViewModel", "Lkotlin/Function1;", "", "Ll30/j0;", "onClickUrl", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "onComponentButtonClick", "o", "(Lo4/m;Lnl/kruidvat/customer/app/ui/main/MainTabActivity;Le9/m0;Ljc0/b1;Lpc0/z0;Lz30/l;Lz30/l;Lz3/q;II)V", "Llc0/k3;", "uiState", "Lna0/q;", "gandalfState", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: FoldersScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.folders.FoldersScreenKt$FoldersScreen$1$1", f = "FoldersScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41834a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f41834a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.FoldersPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FoldersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<Boolean, l30.j0> {
        b(Object obj) {
            super(1, obj, b1.class, "updateLoading", "updateLoading(Z)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            m(bool.booleanValue());
            return l30.j0.f45804a;
        }

        public final void m(boolean z11) {
            ((b1) this.receiver).D(z11);
        }
    }

    private static final User A(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(C1851m0 c1851m0) {
        C1434o.c(c1851m0, nl.kruidvat.voordeelkaart.R.id.accountFragment, null, null, false, 14, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(z30.l lVar, Uri uri, String str) {
        lVar.invoke(String.valueOf(uri));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(MainTabActivity mainTabActivity, Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        if (mainTabActivity != null) {
            mainTabActivity.t1(product);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(MainTabActivity mainTabActivity, Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        if (mainTabActivity != null) {
            mainTabActivity.t1(product);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.I1();
        }
        return l30.j0.f45804a;
    }

    public static final void o(o4.m mVar, final MainTabActivity mainTabActivity, final C1851m0 navController, final b1 foldersViewModel, final pc0.z0 mainViewModel, final z30.l<? super String, l30.j0> onClickUrl, final z30.l<? super GandalfComponent, l30.j0> onComponentButtonClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(navController, "navController");
        kotlin.jvm.internal.s.i(foldersViewModel, "foldersViewModel");
        kotlin.jvm.internal.s.i(mainViewModel, "mainViewModel");
        kotlin.jvm.internal.s.i(onClickUrl, "onClickUrl");
        kotlin.jvm.internal.s.i(onComponentButtonClick, "onComponentButtonClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1739168551);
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
            i13 |= interfaceC3901qJ.G(mainTabActivity) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(navController) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(foldersViewModel) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onClickUrl) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onComponentButtonClick) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((590995 & i13) != 590994, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1739168551, i13, -1, "nl.kruidvat.customer.app.ui.folders.FoldersScreen (FoldersScreen.kt:45)");
            }
            final o4.m mVar5 = mVar4;
            int i15 = i13;
            InterfaceC3928t5 interfaceC3928t5B = v8.a.b(foldersViewModel.B(), new LoadingState(false, 1, null), null, null, null, interfaceC3901qJ, 0, 14);
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(foldersViewModel.A(), null, null, null, interfaceC3901qJ, 0, 7);
            InterfaceC3928t5 interfaceC3928t5B2 = v8.a.b(C1408o.a(KVApp.INSTANCE.get().getUser()), null, null, null, null, interfaceC3901qJ, 48, 14);
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new a(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            LoadingState loadingStateP = p(interfaceC3928t5B);
            User userA = A(interfaceC3928t5B2);
            GandalfUIState gandalfUIStateQ = q(interfaceC3928t5C);
            b3 b3VarZ = foldersViewModel.z();
            interfaceC3901qJ.Y(-598669790);
            List listC = kotlin.collections.u.c();
            boolean zG = interfaceC3901qJ.G(navController);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: jc0.k0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.B(navController);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            listC.add(rg.q(false, (z30.a) objE2, interfaceC3901qJ, 6));
            List listA = kotlin.collections.u.a(listC);
            interfaceC3901qJ.R();
            boolean zG2 = interfaceC3901qJ.G(foldersViewModel);
            Object objE3 = interfaceC3901qJ.E();
            if (zG2 || objE3 == companion.a()) {
                objE3 = new b(foldersViewModel);
                interfaceC3901qJ.w(objE3);
            }
            g40.g gVar = (g40.g) objE3;
            boolean z11 = (i15 & 458752) == 131072;
            Object objE4 = interfaceC3901qJ.E();
            if (z11 || objE4 == companion.a()) {
                objE4 = new z30.p() { // from class: jc0.s0
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return y0.C(onClickUrl, (Uri) obj, (String) obj2);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            z30.p pVar = (z30.p) objE4;
            boolean zG3 = interfaceC3901qJ.G(mainTabActivity);
            Object objE5 = interfaceC3901qJ.E();
            if (zG3 || objE5 == companion.a()) {
                objE5 = new z30.l() { // from class: jc0.t0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.D(mainTabActivity, (Product) obj);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            z30.l lVar = (z30.l) objE5;
            boolean zG4 = interfaceC3901qJ.G(mainTabActivity);
            Object objE6 = interfaceC3901qJ.E();
            if (zG4 || objE6 == companion.a()) {
                objE6 = new z30.l() { // from class: jc0.u0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.E(mainTabActivity, (Product) obj);
                    }
                };
                interfaceC3901qJ.w(objE6);
            }
            z30.l lVar2 = (z30.l) objE6;
            z30.l lVar3 = (z30.l) gVar;
            boolean zG5 = interfaceC3901qJ.G(mainTabActivity);
            Object objE7 = interfaceC3901qJ.E();
            if (zG5 || objE7 == companion.a()) {
                objE7 = new z30.a() { // from class: jc0.v0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.F(mainTabActivity);
                    }
                };
                interfaceC3901qJ.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG6 = interfaceC3901qJ.G(mainTabActivity);
            Object objE8 = interfaceC3901qJ.E();
            if (zG6 || objE8 == companion.a()) {
                objE8 = new z30.a() { // from class: jc0.w0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.r(mainTabActivity);
                    }
                };
                interfaceC3901qJ.w(objE8);
            }
            z30.a aVar2 = (z30.a) objE8;
            boolean zG7 = interfaceC3901qJ.G(mainTabActivity);
            Object objE9 = interfaceC3901qJ.E();
            if (zG7 || objE9 == companion.a()) {
                objE9 = new z30.a() { // from class: jc0.x0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.s(mainTabActivity);
                    }
                };
                interfaceC3901qJ.w(objE9);
            }
            z30.a aVar3 = (z30.a) objE9;
            boolean zG8 = interfaceC3901qJ.G(navController);
            Object objE10 = interfaceC3901qJ.E();
            if (zG8 || objE10 == companion.a()) {
                objE10 = new z30.p() { // from class: jc0.l0
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return y0.t(navController, (String) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3901qJ.w(objE10);
            }
            z30.p pVar2 = (z30.p) objE10;
            h4.f fVarE = h4.m.e(1301834642, true, new z30.p() { // from class: jc0.m0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.u(mVar5, interfaceC3928t5C, onClickUrl, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54);
            Object objE11 = interfaceC3901qJ.E();
            if (objE11 == companion.a()) {
                objE11 = new z30.l() { // from class: jc0.n0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.w((String) obj);
                    }
                };
                interfaceC3901qJ.w(objE11);
            }
            z30.l lVar4 = (z30.l) objE11;
            boolean zG9 = interfaceC3901qJ.G(mainTabActivity);
            Object objE12 = interfaceC3901qJ.E();
            if (zG9 || objE12 == companion.a()) {
                objE12 = new z30.l() { // from class: jc0.p0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.x(mainTabActivity, (String) obj);
                    }
                };
                interfaceC3901qJ.w(objE12);
            }
            z30.l lVar5 = (z30.l) objE12;
            Object objE13 = interfaceC3901qJ.E();
            if (objE13 == companion.a()) {
                objE13 = new z30.l() { // from class: jc0.q0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.y((KVConsignmentUiModel) obj);
                    }
                };
                interfaceC3901qJ.w(objE13);
            }
            mVar3 = mVar5;
            z2.X(null, loadingStateP, gandalfUIStateQ, b3VarZ, userA, null, null, null, 0L, 0L, 0L, listA, true, false, true, null, null, null, pVar, lVar, lVar2, null, lVar3, aVar, aVar2, null, null, null, null, null, null, null, null, null, null, null, null, aVar3, onComponentButtonClick, pVar2, fVarE, null, lVar4, lVar5, (z30.l) objE13, null, null, null, null, null, interfaceC3901qJ, 0, 28032, 0, (i15 << 6) & 234881024, 24966, 2116257761, 508991);
            interfaceC3901qJ = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: jc0.r0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.z(mVar3, mainTabActivity, navController, foldersViewModel, mainViewModel, onClickUrl, onComponentButtonClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final LoadingState p(InterfaceC3928t5<LoadingState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final GandalfUIState q(InterfaceC3928t5<GandalfUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.m1();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.w1(new ProductListParams(PLPType.PURCHASED_PRODUCTS_IN_OFFER, null, null, null, null, null, false, false, null, 510, null));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(C1851m0 c1851m0, String cmsId, boolean z11) {
        kotlin.jvm.internal.s.i(cmsId, "cmsId");
        c1851m0.O(b80.a.INSTANCE.a(cmsId, z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(o4.m mVar, InterfaceC3928t5 interfaceC3928t5, z30.l lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1301834642, i11, -1, "nl.kruidvat.customer.app.ui.folders.FoldersScreen.<anonymous> (FoldersScreen.kt:96)");
            }
            float f11 = 16;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.r(l6.i.j(f11)), o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVar);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            interfaceC3901q.Y(1294616214);
            for (GandalfComponent gandalfComponent : q(interfaceC3928t5).c()) {
                if (gandalfComponent instanceof GandalfQuickLinksComponent) {
                    interfaceC3901q.Y(34726460);
                    x5.l(null, (GandalfQuickLinksComponent) gandalfComponent, null, lVar, interfaceC3901q, 0, 5);
                } else {
                    interfaceC3901q.Y(30577079);
                }
                interfaceC3901q.R();
            }
            interfaceC3901q.R();
            o4.m mVarF = x3.f(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: jc0.o0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.v();
                    }
                };
                interfaceC3901q.w(objE);
            }
            cd0.k.k(mVarF, null, (z30.a) objE, null, interfaceC3901q, 390, 10);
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
    public static final l30.j0 v() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(MainTabActivity mainTabActivity, String str) {
        if (mainTabActivity != null) {
            mainTabActivity.e1(str);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(KVConsignmentUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(o4.m mVar, MainTabActivity mainTabActivity, C1851m0 c1851m0, b1 b1Var, pc0.z0 z0Var, z30.l lVar, z30.l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(mVar, mainTabActivity, c1851m0, b1Var, z0Var, lVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
