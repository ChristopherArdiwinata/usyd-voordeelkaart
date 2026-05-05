package gb0;

import android.view.View;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import ib0.KVOnlineOrderEntryUiModel;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.t3;

/* JADX INFO: compiled from: EntryQuantitySelectorComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0091\u0001\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0018²\u0006\u000e\u0010\u0013\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lib0/j;", "entry", "", "userPoints", "Lkotlin/Function1;", "Ll30/j0;", "onQuantityChange", "Lkotlin/Function0;", "onUserInteraction", "onRemoveProduct", "", "shouldCheckStockLevel", "onShowProductRemoveModal", "onMaxQuantityConstraintViolated", "onPointsConstraintViolated", "k", "(Lo4/m;Lib0/j;Ljava/lang/Integer;Lz30/l;Lz30/a;Lz30/a;ZLz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "quantity", "isMinusEnabled", "Lnl/kruidvat/customer/utils/p;", "quantityJob", "isPlusEnabled", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f1 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"gb0/f1$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f31780a;

        public a(InterfaceC3848i2 interfaceC3848i2) {
            this.f31780a = interfaceC3848i2;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            f1.B(this.f31780a).b();
        }
    }

    /* JADX INFO: compiled from: EntryQuantitySelectorComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31781a;

        static {
            int[] iArr = new int[ib0.d.values().length];
            try {
                iArr[ib0.d.REMOVE_PRODUCT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ib0.d.REMOVE_MODAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f31781a = iArr;
        }
    }

    private static final void A(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.utils.p B(InterfaceC3848i2<nl.kruidvat.customer.utils.p> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(o4.m r79, final ib0.KVOnlineOrderEntryUiModel r80, java.lang.Integer r81, final z30.l<? super java.lang.Integer, l30.j0> r82, final z30.a<l30.j0> r83, final z30.a<l30.j0> r84, boolean r85, final z30.a<l30.j0> r86, final z30.a<l30.j0> r87, final z30.a<l30.j0> r88, kotlin.InterfaceC3901q r89, final int r90, final int r91) {
        /*
            Method dump skipped, instruction units count: 1121
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb0.f1.k(o4.m, ib0.j, java.lang.Integer, z30.l, z30.a, z30.a, boolean, z30.a, z30.a, z30.a, z3.q, int, int):void");
    }

    private static final int l(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    private static final boolean m(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void n(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 o(InterfaceC3848i2 interfaceC3848i2, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        return new a(interfaceC3848i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(t3 t3Var, final View view, final KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, final z30.a aVar, final f70.o0 o0Var, final z30.a aVar2, final z30.a aVar3, final boolean z11, final z30.l lVar, final InterfaceC3834g2 interfaceC3834g2, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, boolean z12, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.b(z12) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1905669762, i12, -1, "nl.kruidvat.customer.app.ui.cart.entry.EntryQuantitySelectorComposable.<anonymous>.<anonymous> (EntryQuantitySelectorComposable.kt:93)");
            }
            if (z12) {
                interfaceC3901q.Y(930280504);
                o4.m mVarA = t3Var.a(s4.f.a(o4.m.INSTANCE, b3.g.f()), 1.0f, false);
                boolean zG = interfaceC3901q.G(view) | interfaceC3901q.G(kVOnlineOrderEntryUiModel) | interfaceC3901q.X(aVar) | interfaceC3901q.G(o0Var) | interfaceC3901q.X(aVar2) | interfaceC3901q.X(aVar3) | interfaceC3901q.b(z11) | interfaceC3901q.X(lVar);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: gb0.z0
                        @Override // z30.a
                        public final Object invoke() {
                            return f1.q(view, kVOnlineOrderEntryUiModel, aVar, o0Var, z11, interfaceC3834g2, interfaceC3848i2, aVar2, interfaceC3848i22, aVar3, interfaceC3848i23, lVar);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_quantity_minus, interfaceC3901q, 6), "quantity minus", ee0.l0.l(mVarA, (z30.a) objE), v4.r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(932237348);
                C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_quantity_minus_disabled, interfaceC3901q, 6), "quantity minus", t3Var.a(o4.m.INSTANCE, 1.0f, false), v4.r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 0);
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
    public static final l30.j0 q(View view, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, z30.a aVar, f70.o0 o0Var, boolean z11, final InterfaceC3834g2 interfaceC3834g2, InterfaceC3848i2 interfaceC3848i2, final z30.a aVar2, InterfaceC3848i2 interfaceC3848i22, final z30.a aVar3, InterfaceC3848i2 interfaceC3848i23, final z30.l lVar) {
        view.performHapticFeedback(3);
        ib0.d dVarZ = kVOnlineOrderEntryUiModel.z(l(interfaceC3834g2) - 1);
        int i11 = dVarZ == null ? -1 : b.f31781a[dVarZ.ordinal()];
        if (i11 == -1) {
            aVar.invoke();
            y(interfaceC3834g2, l(interfaceC3834g2) - 1);
            n(interfaceC3848i23, kVOnlineOrderEntryUiModel.b(z11, l(interfaceC3834g2)));
            B(interfaceC3848i2).c(o0Var, 3000L, new z30.a() { // from class: gb0.e1
                @Override // z30.a
                public final Object invoke() {
                    return f1.t(lVar, interfaceC3834g2);
                }
            });
        } else if (i11 == 1) {
            aVar.invoke();
            B(interfaceC3848i2).c(o0Var, 3000L, new z30.a() { // from class: gb0.c1
                @Override // z30.a
                public final Object invoke() {
                    return f1.r(aVar2);
                }
            });
            A(interfaceC3848i22, false);
        } else if (i11 == 2) {
            aVar.invoke();
            nl.kruidvat.customer.utils.p.d(B(interfaceC3848i2), o0Var, 0L, new z30.a() { // from class: gb0.d1
                @Override // z30.a
                public final Object invoke() {
                    return f1.s(aVar3);
                }
            }, 2, null);
            A(interfaceC3848i22, false);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.l lVar, InterfaceC3834g2 interfaceC3834g2) {
        lVar.invoke(Integer.valueOf(l(interfaceC3834g2)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(t3 t3Var, final View view, final KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, final z30.a aVar, final z30.a aVar2, final Integer num, final z30.a aVar3, final boolean z11, final f70.o0 o0Var, final z30.l lVar, final InterfaceC3834g2 interfaceC3834g2, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, boolean z12, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.b(z12) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1525013717, i12, -1, "nl.kruidvat.customer.app.ui.cart.entry.EntryQuantitySelectorComposable.<anonymous>.<anonymous> (EntryQuantitySelectorComposable.kt:177)");
            }
            if (z12) {
                interfaceC3901q.Y(480533634);
                o4.m mVarA = s4.f.a(t3Var.a(o4.m.INSTANCE, 1.0f, false), b3.g.f());
                boolean zG = interfaceC3901q.G(view) | interfaceC3901q.G(kVOnlineOrderEntryUiModel) | interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2) | interfaceC3901q.X(num) | interfaceC3901q.X(aVar3) | interfaceC3901q.b(z11) | interfaceC3901q.G(o0Var) | interfaceC3901q.X(lVar);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: gb0.a1
                        @Override // z30.a
                        public final Object invoke() {
                            return f1.v(view, kVOnlineOrderEntryUiModel, aVar, aVar2, num, aVar3, z11, o0Var, interfaceC3834g2, interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, lVar);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_quantity_add_enabled, interfaceC3901q, 6), "quantity plus", ee0.l0.l(mVarA, (z30.a) objE), v4.r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(482502878);
                C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_quantity_add_disabled, interfaceC3901q, 6), "quantity plus", t3Var.a(o4.m.INSTANCE, 1.0f, false), v4.r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 0);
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
    public static final l30.j0 v(View view, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, z30.a aVar, z30.a aVar2, Integer num, z30.a aVar3, boolean z11, f70.o0 o0Var, final InterfaceC3834g2 interfaceC3834g2, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23, final z30.l lVar) {
        Integer redeemLoyaltyPointsForProduct;
        view.performHapticFeedback(3);
        if (kVOnlineOrderEntryUiModel.R(l(interfaceC3834g2) + 1)) {
            OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
            if (kVOnlineOrderEntryUiModel.H((entry == null || (redeemLoyaltyPointsForProduct = entry.getRedeemLoyaltyPointsForProduct()) == null) ? 0 : redeemLoyaltyPointsForProduct.intValue(), num != null ? num.intValue() : 0, l(interfaceC3834g2))) {
                aVar.invoke();
                y(interfaceC3834g2, l(interfaceC3834g2) + 1);
                A(interfaceC3848i22, true);
                n(interfaceC3848i2, kVOnlineOrderEntryUiModel.b(z11, l(interfaceC3834g2)));
                B(interfaceC3848i23).c(o0Var, 3000L, new z30.a() { // from class: gb0.b1
                    @Override // z30.a
                    public final Object invoke() {
                        return f1.w(lVar, interfaceC3834g2);
                    }
                });
            } else {
                aVar.invoke();
                aVar3.invoke();
                n(interfaceC3848i2, false);
            }
        } else {
            aVar.invoke();
            aVar2.invoke();
            n(interfaceC3848i2, false);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(z30.l lVar, InterfaceC3834g2 interfaceC3834g2) {
        lVar.invoke(Integer.valueOf(l(interfaceC3834g2)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(o4.m mVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, Integer num, z30.l lVar, z30.a aVar, z30.a aVar2, boolean z11, z30.a aVar3, z30.a aVar4, z30.a aVar5, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, kVOnlineOrderEntryUiModel, num, lVar, aVar, aVar2, z11, aVar3, aVar4, aVar5, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void y(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    private static final boolean z(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }
}
