package ed0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import java.text.ParseException;
import java.util.List;
import kotlin.C3042h7;
import kotlin.C3169u9;
import kotlin.C3238b7;
import kotlin.C3317gb;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3525ua;
import kotlin.C3581ya;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3941v4;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.TabPosition;
import kotlin.coroutines.Continuation;
import kotlin.ug;
import l9.w;
import n5.g;
import o4.e;
import o4.m;
import x5.TextStyle;

/* JADX INFO: compiled from: OrdersHistoryScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u001aA\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aK\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function2;", "", "", "Ll30/j0;", "onOrderSelected", "Lkotlin/Function0;", "onBack", "q", "(Lo4/m;Lz30/p;Lz30/a;Lz3/q;II)V", "Lm9/a;", "Led0/b5;", "pagerData", "isOnline", m20.a.f49006c, "(Lo4/m;Lm9/a;ZLz30/p;Lz3/q;II)V", "", "selectedTabIndex", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t5 {

    /* JADX INFO: compiled from: OrdersHistoryScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreenKt$OrdersHistoryScreen$1$1", f = "OrdersHistoryScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25975a;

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
            if (this.f25975a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.OrderHistoryPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(t2.h3 h3Var, m9.a aVar, m9.a aVar2, z30.p pVar, InterfaceC3834g2 interfaceC3834g2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2132133862, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreen.<anonymous>.<anonymous> (OrdersHistoryScreen.kt:133)");
            }
            D(t2.x3.f(t2.e3.l(o4.m.INSTANCE, h3Var), 0.0f, 1, null), s(interfaceC3834g2) == 0 ? aVar : aVar2, s(interfaceC3834g2) == 0, pVar, interfaceC3901q, m9.a.f49656f << 3, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(t2.h3 h3Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1735563705, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreen.<anonymous>.<anonymous> (OrdersHistoryScreen.kt:142)");
            }
            cd0.k.k(t2.x3.f(t2.e3.l(o4.m.INSTANCE, h3Var), 0.0f, 1, null), null, null, null, interfaceC3901q, 48, 12);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(o4.m mVar, z30.p pVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, pVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void D(final o4.m mVar, final m9.a<OrderUiModel> pagerData, final boolean z11, final z30.p<? super String, ? super Boolean, l30.j0> onOrderSelected, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        kotlin.jvm.internal.s.i(pagerData, "pagerData");
        kotlin.jvm.internal.s.i(onOrderSelected, "onOrderSelected");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-777898887);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(pagerData) : interfaceC3901qJ.G(pagerData) ? 32 : 16;
        }
        int i15 = i12 & 4;
        if (i15 != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onOrderSelected) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (i15 != 0) {
                z11 = false;
            }
            if (C3804c0.m()) {
                C3804c0.q(-777898887, i13, -1, "nl.kruidvat.customer.app.ui.orders.OrdersPaginatedListComposable (OrdersHistoryScreen.kt:160)");
            }
            C3881n0.c(n2.g2.c().d(null), h4.m.e(-834779207, true, new z30.p() { // from class: ed0.n5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t5.E(pagerData, z11, mVar, onOrderSelected, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final o4.m mVar2 = mVar;
        final boolean z12 = z11;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ed0.o5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t5.J(mVar2, pagerData, z12, onOrderSelected, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(final m9.a aVar, final boolean z11, o4.m mVar, final z30.p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-834779207, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrdersPaginatedListComposable.<anonymous> (OrdersHistoryScreen.kt:165)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarD = n2.j.d(t2.x3.f(companion, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.y yVar = t2.y.f70889a;
            l9.w refresh = aVar.i().getRefresh();
            if (refresh instanceof w.Error) {
                interfaceC3901q.Y(1732153912);
                if (z11) {
                    interfaceC3901q.Y(1732179890);
                    s.i(yVar.j(t2.x3.f(companion, 0.0f, 1, null), companion2.e()), interfaceC3901q, 0, 0);
                    interfaceC3901q.R();
                } else {
                    interfaceC3901q.Y(1732436849);
                    s.f(yVar.j(t2.x3.f(companion, 0.0f, 1, null), companion2.e()), interfaceC3901q, 0, 0);
                    interfaceC3901q.R();
                }
                interfaceC3901q.R();
            } else if (refresh instanceof w.Loading) {
                interfaceC3901q.Y(1732748213);
                C3042h7.b(yVar.j(t2.x3.f(companion, 0.0f, 1, null), companion2.e()), 0L, l6.i.j(48), 0.0f, interfaceC3901q, 384, 10);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1733076937);
                boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.G(aVar) | interfaceC3901q.X(pVar);
                Object objE = interfaceC3901q.E();
                if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: ed0.r5
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return t5.F(z11, aVar, pVar, (v2.r0) obj);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                v2.e.d(mVar, null, null, false, null, null, null, false, null, (z30.l) objE, interfaceC3901q, 0, 510);
                interfaceC3901q.R();
            }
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
    public static final l30.j0 F(final boolean z11, final m9.a aVar, final z30.p pVar, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        if (!z11) {
            v2.r0.g(LazyColumn, null, null, h.f25669a.d(), 3, null);
        }
        v2.r0.i(LazyColumn, aVar.g(), null, null, h4.m.c(186609012, true, new z30.r() { // from class: ed0.s5
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return t5.G(aVar, z11, pVar, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(m9.a aVar, boolean z11, final z30.p pVar, v2.f items, int i11, InterfaceC3901q interfaceC3901q, int i12) throws ParseException {
        kotlin.jvm.internal.s.i(items, "$this$items");
        if ((i12 & 48) == 0) {
            i12 |= interfaceC3901q.d(i11) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(186609012, i12, -1, "nl.kruidvat.customer.app.ui.orders.OrdersPaginatedListComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrdersHistoryScreen.kt:217)");
            }
            final OrderUiModel orderUiModel = (OrderUiModel) aVar.f(i11);
            if (orderUiModel == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                return l30.j0.f45804a;
            }
            if (z11) {
                interfaceC3901q.Y(1581536892);
                m.Companion companion = o4.m.INSTANCE;
                boolean zG = interfaceC3901q.G(orderUiModel) | interfaceC3901q.X(pVar);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: ed0.e5
                        @Override // z30.a
                        public final Object invoke() {
                            return t5.H(orderUiModel, pVar);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                v5.b(ee0.l0.l(companion, (z30.a) objE), orderUiModel, interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1582005116);
                m.Companion companion2 = o4.m.INSTANCE;
                boolean zG2 = interfaceC3901q.G(orderUiModel) | interfaceC3901q.X(pVar);
                Object objE2 = interfaceC3901q.E();
                if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: ed0.f5
                        @Override // z30.a
                        public final Object invoke() {
                            return t5.I(orderUiModel, pVar);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                x5.b(ee0.l0.l(companion2, (z30.a) objE2), orderUiModel, interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(OrderUiModel orderUiModel, z30.p pVar) {
        String orderNumber = orderUiModel.getOrderNumber();
        if (orderNumber != null) {
            pVar.invoke(orderNumber, Boolean.TRUE);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(OrderUiModel orderUiModel, z30.p pVar) {
        String orderNumber = orderUiModel.getOrderNumber();
        if (orderNumber != null) {
            pVar.invoke(orderNumber, Boolean.FALSE);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(o4.m mVar, m9.a aVar, boolean z11, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        D(mVar, aVar, z11, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void q(o4.m mVar, final z30.p<? super String, ? super Boolean, l30.j0> onOrderSelected, final z30.a<l30.j0> onBack, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onOrderSelected, "onOrderSelected");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1658754035);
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
            i13 |= interfaceC3901qJ.G(onOrderSelected) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onBack) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1658754035, i13, -1, "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreen (OrdersHistoryScreen.kt:55)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new a(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            Object[] objArr = new Object[0];
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: ed0.g5
                    @Override // z30.a
                    public final Object invoke() {
                        return t5.r();
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3834g2 interfaceC3834g2 = (InterfaceC3834g2) k4.d.f(objArr, (z30.a) objE2, interfaceC3901qJ, 48);
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI);
            Object objE3 = interfaceC3901qJ.E();
            if (zX || objE3 == companion.a()) {
                objE3 = xj0.a.c(aVarI, kotlin.jvm.internal.o0.c(h4.class), null, null, 4, null);
                interfaceC3901qJ.w(objE3);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            h4 h4Var = (h4) objE3;
            final m9.a aVarB = m9.b.b(h4Var.D(), null, interfaceC3901qJ, 0, 1);
            final m9.a aVarB2 = m9.b.b(h4Var.C(), null, interfaceC3901qJ, 0, 1);
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(mVar4, h4.m.e(-1564594999, true, new z30.p() { // from class: ed0.h5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t5.u(onBack, interfaceC3834g2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(-198182114, true, new z30.q() { // from class: ed0.i5
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return t5.z(aVarB, aVarB2, onOrderSelected, interfaceC3834g2, (t2.h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (i13 & 14) | 805306416, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ed0.j5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t5.C(mVar3, onOrderSelected, onBack, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3834g2 r() {
        return C3941v4.a(0);
    }

    private static final int s(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    private static final void t(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(z30.a aVar, final InterfaceC3834g2 interfaceC3834g2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1564594999, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreen.<anonymous> (OrdersHistoryScreen.kt:74)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarH = t2.x3.h(companion, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            ug.c(n2.j.d(t2.x3.h(companion, 0.0f, 1, null), ce0.a.c(), null, 2, null), s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_history_title, interfaceC3901q, 6), null, null, null, null, false, 0L, 0L, 0.0f, 0.0f, null, false, null, ce0.a.u0(), null, false, aVar, null, interfaceC3901q, 6, 24960, 372732);
            C3317gb.o(s(interfaceC3834g2), t2.x3.h(companion, 0.0f, 1, null), ce0.a.c(), 0L, h4.m.e(1572691579, true, new z30.q() { // from class: ed0.d5
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return t5.v(interfaceC3834g2, (List) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), h.f25669a.c(), h4.m.e(944335995, true, new z30.p() { // from class: ed0.k5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t5.w(interfaceC3834g2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1794480, 8);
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
    public static final l30.j0 v(InterfaceC3834g2 interfaceC3834g2, List tabPositions, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(tabPositions, "tabPositions");
        if (C3804c0.m()) {
            C3804c0.q(1572691579, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreen.<anonymous>.<anonymous>.<anonymous> (OrdersHistoryScreen.kt:93)");
        }
        if (tabPositions.isEmpty()) {
            interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.Y(-1747214329);
        } else {
            interfaceC3901q.Y(-1743317164);
            interfaceC3901q2 = interfaceC3901q;
            C3353j2.h(C3581ya.f79765a.j(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), (TabPosition) tabPositions.get(s(interfaceC3834g2))), l6.i.j(2), ce0.a.Q(), interfaceC3901q2, 432, 0);
        }
        interfaceC3901q2.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(final InterfaceC3834g2 interfaceC3834g2, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        boolean z11 = true;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(944335995, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreen.<anonymous>.<anonymous>.<anonymous> (OrdersHistoryScreen.kt:105)");
            }
            final int i12 = 0;
            for (a4 a4Var : a4.b()) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    kotlin.collections.u.x();
                }
                final a4 a4Var2 = a4Var;
                boolean z12 = s(interfaceC3834g2) == i12 ? z11 : false;
                boolean zX = interfaceC3901q2.X(interfaceC3834g2) | interfaceC3901q2.d(i12);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: ed0.p5
                        @Override // z30.a
                        public final Object invoke() {
                            return t5.x(i12, interfaceC3834g2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3525ua.f(z12, (z30.a) objE, null, false, h4.m.e(211223817, z11, new z30.p() { // from class: ed0.q5
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return t5.y(a4Var2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q2, 54), null, 0L, 0L, null, interfaceC3901q2, 24576, 492);
                interfaceC3901q2 = interfaceC3901q;
                i12 = i13;
                z11 = z11;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(int i11, InterfaceC3834g2 interfaceC3834g2) {
        t(interfaceC3834g2, i11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(a4 a4Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(211223817, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrdersHistoryScreen.kt:112)");
            }
            String strB = s5.f.b(a4Var.getTitle(), interfaceC3901q, 0);
            int iB = i6.v.INSTANCE.b();
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, iB, false, 1, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 24960, 110590);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(final m9.a aVar, final m9.a aVar2, final z30.p pVar, final InterfaceC3834g2 interfaceC3834g2, final t2.h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(innerPadding) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-198182114, i12, -1, "nl.kruidvat.customer.app.ui.orders.OrdersHistoryScreen.<anonymous> (OrdersHistoryScreen.kt:132)");
            }
            C3169u9.i(h4.m.e(-2132133862, true, new z30.p() { // from class: ed0.l5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t5.A(innerPadding, aVar, aVar2, pVar, interfaceC3834g2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), h4.m.e(1735563705, true, new z30.p() { // from class: ed0.m5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t5.B(innerPadding, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, null, null, null, interfaceC3901q, 54, 60);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }
}
