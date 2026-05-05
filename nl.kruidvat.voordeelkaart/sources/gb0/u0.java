package gb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import f70.b2;
import f70.e2;
import ib0.KVOnlineOrderEntryUiModel;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import t2.x3;
import u5.CustomAccessibilityAction;
import u5.ProgressBarRangeInfo;
import v4.c3;
import v4.d3;

/* JADX INFO: compiled from: EntryQuantityControlComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¹\u0001\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001c²\u0006\u000e\u0010\u0018\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lib0/j;", "orderEntry", "Ll6/i;", "quantitySelectorHeight", "", "userPoints", "", "isDismissInProgress", "isScrolling", "isOffline", "isQuantityEditable", "shouldCheckStockLevel", "Lkotlin/Function0;", "Ll30/j0;", "onRemoveProduct", "onMaxQuantityConstraintViolated", "onPointsConstraintViolated", "onShowProductRemoveModal", "Lkotlin/Function2;", "onQuantitySelected", "p", "(Lo4/m;Lib0/j;FLjava/lang/Integer;ZZZZZLz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/p;Lz3/q;III)V", "showQuantitySelector", "Lf70/a0;", "job", "isTalkBackEnabled", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 {

    /* JADX INFO: compiled from: EntryQuantityControlComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.entry.EntryQuantityControlComposableKt$EntryQuantityControlComposable$1$1$1", f = "EntryQuantityControlComposable.kt", l = {R.styleable.AppCompatTheme_radioButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f32008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f32009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<f70.a0> f32010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f32011d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3848i2<f70.a0> interfaceC3848i2, InterfaceC3848i2<Boolean> interfaceC3848i22, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f32010c = interfaceC3848i2;
            this.f32011d = interfaceC3848i22;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f32010c, this.f32011d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            f70.a0 a0Var;
            Object objF = q30.b.f();
            int i11 = this.f32009b;
            if (i11 == 0) {
                l30.v.b(obj);
                b2.a.a(u0.D(this.f32010c), null, 1, null);
                u0.E(this.f32010c, e2.b(null, 1, null));
                f70.a0 a0VarD = u0.D(this.f32010c);
                this.f32008a = a0VarD;
                this.f32009b = 1;
                if (f70.y0.b(3000L, this) == objF) {
                    return objF;
                }
                a0Var = a0VarD;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                a0Var = (f70.a0) this.f32008a;
                l30.v.b(obj);
            }
            if (u0.D(this.f32010c) == a0Var && a0Var.e()) {
                u0.C(this.f32011d, false);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: EntryQuantityControlComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32012a;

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
            f32012a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(InterfaceC3848i2 interfaceC3848i2) {
        b2.a.a(D(interfaceC3848i2), null, 1, null);
        E(interfaceC3848i2, e2.b(null, 1, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(o4.m mVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, float f11, Integer num, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.p pVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        p(mVar, kVOnlineOrderEntryUiModel, f11, num, z11, z12, z13, z14, z15, aVar, aVar2, aVar3, aVar4, pVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f70.a0 D(InterfaceC3848i2<f70.a0> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(InterfaceC3848i2<f70.a0> interfaceC3848i2, f70.a0 a0Var) {
        interfaceC3848i2.setValue(a0Var);
    }

    private static final boolean F(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(f70.o0 o0Var, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        if (s(interfaceC3848i2)) {
            f70.k.d(o0Var, null, null, new a(interfaceC3848i22, interfaceC3848i2, null), 3, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(int i11, String str, String str2, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.v0(semantics, i11 + "," + str + ", " + str2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(final int i11, int i12, int i13, String str, String str2, final KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, final z30.a aVar, final Integer num, final z30.a aVar2, final boolean z11, final z30.p pVar, final z30.a aVar3, final z30.a aVar4, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.i());
        u5.g0.o0(semantics, new ProgressBarRangeInfo(i11, f40.k.c(i12, i13), Math.max(0, (i13 - i12) - 1)));
        u5.g0.n0(semantics, null, new z30.l() { // from class: gb0.i0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(u0.J(i11, kVOnlineOrderEntryUiModel, aVar, num, aVar2, z11, pVar, aVar3, aVar4, ((Float) obj).floatValue()));
            }
        }, 1, null);
        u5.g0.d0(semantics, kotlin.collections.u.q(new CustomAccessibilityAction(str, new z30.a() { // from class: gb0.j0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(u0.K(kVOnlineOrderEntryUiModel, i11, aVar, num, aVar2, z11, pVar));
            }
        }), new CustomAccessibilityAction(str2, new z30.a() { // from class: gb0.k0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(u0.L(kVOnlineOrderEntryUiModel, i11, aVar3, aVar4, pVar));
            }
        })));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(int i11, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, z30.a aVar, Integer num, z30.a aVar2, boolean z11, z30.p pVar, z30.a aVar3, z30.a aVar4, float f11) {
        int i12 = (int) f11;
        if (i12 > i11) {
            return r(kVOnlineOrderEntryUiModel, i11, aVar, num, aVar2, z11, pVar);
        }
        if (i12 < i11) {
            return q(kVOnlineOrderEntryUiModel, i11, aVar3, aVar4, pVar);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11, z30.a aVar, Integer num, z30.a aVar2, boolean z11, z30.p pVar) {
        return r(kVOnlineOrderEntryUiModel, i11, aVar, num, aVar2, z11, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11, z30.a aVar, z30.a aVar2, z30.p pVar) {
        return q(kVOnlineOrderEntryUiModel, i11, aVar, aVar2, pVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(o4.m r82, final ib0.KVOnlineOrderEntryUiModel r83, final float r84, java.lang.Integer r85, boolean r86, boolean r87, boolean r88, boolean r89, boolean r90, final z30.a<l30.j0> r91, final z30.a<l30.j0> r92, final z30.a<l30.j0> r93, final z30.a<l30.j0> r94, final z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r95, kotlin.InterfaceC3901q r96, final int r97, final int r98, final int r99) {
        /*
            Method dump skipped, instruction units count: 1917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb0.u0.p(o4.m, ib0.j, float, java.lang.Integer, boolean, boolean, boolean, boolean, boolean, z30.a, z30.a, z30.a, z30.a, z30.p, z3.q, int, int, int):void");
    }

    private static final boolean q(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11, z30.a<l30.j0> aVar, z30.a<l30.j0> aVar2, z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, l30.j0> pVar) {
        int i12 = i11 - 1;
        ib0.d dVarZ = kVOnlineOrderEntryUiModel.z(i12);
        int i13 = dVarZ == null ? -1 : b.f32012a[dVarZ.ordinal()];
        if (i13 == -1) {
            pVar.invoke(kVOnlineOrderEntryUiModel, Integer.valueOf(i12));
            return true;
        }
        if (i13 == 1) {
            aVar.invoke();
            return true;
        }
        if (i13 != 2) {
            return false;
        }
        aVar2.invoke();
        return true;
    }

    private static final boolean r(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11, z30.a<l30.j0> aVar, Integer num, z30.a<l30.j0> aVar2, boolean z11, z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, l30.j0> pVar) {
        Integer redeemLoyaltyPointsForProduct;
        OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
        int iIntValue = (entry == null || (redeemLoyaltyPointsForProduct = entry.getRedeemLoyaltyPointsForProduct()) == null) ? 0 : redeemLoyaltyPointsForProduct.intValue();
        int i12 = i11 + 1;
        if (!kVOnlineOrderEntryUiModel.R(i12)) {
            aVar.invoke();
            return false;
        }
        if (!kVOnlineOrderEntryUiModel.H(iIntValue, num != null ? num.intValue() : 0, i11)) {
            aVar2.invoke();
            return false;
        }
        if (kVOnlineOrderEntryUiModel.b(z11, i11)) {
            pVar.invoke(kVOnlineOrderEntryUiModel, Integer.valueOf(i12));
            return true;
        }
        aVar.invoke();
        return false;
    }

    private static final boolean s(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(boolean z11, boolean z12, boolean z13, boolean z14, InterfaceC3848i2 interfaceC3848i2) {
        if (!z11 && !z12 && z13 && !z14) {
            C(interfaceC3848i2, true);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(final InterfaceC3848i2 interfaceC3848i2, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(941837769, i11, -1, "nl.kruidvat.customer.app.ui.cart.entry.EntryQuantityControlComposable.<anonymous>.<anonymous>.<anonymous> (EntryQuantityControlComposable.kt:243)");
        }
        o4.m mVarD = n2.j.d(x3.d(o4.m.INSTANCE, 0.0f, 1, null), v4.r1.INSTANCE.g(), null, 2, null);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: gb0.s0
                @Override // z30.a
                public final Object invoke() {
                    return u0.w(interfaceC3848i2);
                }
            };
            interfaceC3901q.w(objE);
        }
        t2.s.b(n2.f0.p(mVarD, false, null, null, null, (z30.a) objE, 15, null), interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(InterfaceC3848i2 interfaceC3848i2) {
        C(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(final KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, Integer num, final z30.p pVar, z30.a aVar, boolean z11, z30.a aVar2, z30.a aVar3, z30.a aVar4, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(1964142528, i11, -1, "nl.kruidvat.customer.app.ui.cart.entry.EntryQuantityControlComposable.<anonymous>.<anonymous>.<anonymous> (EntryQuantityControlComposable.kt:257)");
        }
        o4.m mVarD = x3.d(o4.m.INSTANCE, 0.0f, 1, null);
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new z30.l() { // from class: gb0.t0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return u0.y((d3) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        o4.m mVarC = c3.c(mVarD, (z30.l) objE);
        boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.G(kVOnlineOrderEntryUiModel);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == companion.a()) {
            objE2 = new z30.l() { // from class: gb0.g0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return u0.z(pVar, kVOnlineOrderEntryUiModel, interfaceC3848i2, ((Integer) obj).intValue());
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.l lVar = (z30.l) objE2;
        Object objE3 = interfaceC3901q.E();
        if (objE3 == companion.a()) {
            objE3 = new z30.a() { // from class: gb0.h0
                @Override // z30.a
                public final Object invoke() {
                    return u0.A(interfaceC3848i22);
                }
            };
            interfaceC3901q.w(objE3);
        }
        f1.k(mVarC, kVOnlineOrderEntryUiModel, num, lVar, (z30.a) objE3, aVar, z11, aVar2, aVar3, aVar4, interfaceC3901q, 24582, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(d3 graphicsLayer) {
        kotlin.jvm.internal.s.i(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.z(graphicsLayer.O1(l6.i.j(8)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(z30.p pVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, InterfaceC3848i2 interfaceC3848i2, int i11) {
        pVar.invoke(kVOnlineOrderEntryUiModel, Integer.valueOf(i11));
        C(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }
}
