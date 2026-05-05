package kotlin;

import android.content.Context;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import ee0.l0;
import f70.o0;
import ib0.KVCartUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import kotlin.C2207g1;
import kotlin.C2375b0;
import kotlin.C2396g1;
import kotlin.C3286ea;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3301fa;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import n2.j;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import q3.a;
import sb0.MissingOffersUiState;
import t2.e3;
import t2.t3;
import t2.x3;
import t2.y;
import v2.z0;
import v4.r1;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: OnlineCartItemComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aó\u0002\u0010(\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00150\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u00142\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00142\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0017H\u0007¢\u0006\u0004\b(\u0010)¨\u0006.²\u0006\u000e\u0010*\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u00020,8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "", "productIndex", "", "isMissingOffersCart", "Lib0/j;", "entry", "Lfb0/y5;", "uiState", "Lsb0/c7;", "miniCartUiState", "Lv2/z0;", "lazyListState", "Lfb0/g5;", "cartType", "isOffline", "isInWishList", "isSwipeToDismissEnabled", "shouldCheckStockLevel", "Lkotlin/Function1;", "Ll30/j0;", "onDeleteOnlineEntry", "Lkotlin/Function2;", "onQuantitySelected", "", "onShowQuantityDialog", "Lib0/h;", "onCheck", "Lkotlin/Function0;", "onMarketplaceInfoClick", "onAddToWishlist", "onMissingPromotionClick", "missingPromotionEnabled", "onFastlaneInfoClick", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductClick", "onShowProductRemoveModal", "", "onDismissPosition", "n", "(Lo4/m;IZLib0/j;Lfb0/y5;Lsb0/c7;Lv2/z0;Lfb0/g5;ZZZZLz30/l;Lz30/p;Lz30/l;Lz30/p;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/p;Lz3/q;IIII)V", "isDeleted", "isDismissInProgress", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y7 {

    /* JADX INFO: compiled from: OnlineCartItemComposable.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.OnlineCartItemComposableKt$OnlineCartItemComposable$2$1", f = "OnlineCartItemComposable.kt", l = {104}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CartUiState f29578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3286ea f29579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f29580d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CartUiState cartUiState, C3286ea c3286ea, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29578b = cartUiState;
            this.f29579c = c3286ea;
            this.f29580d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29578b, this.f29579c, this.f29580d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f29577a;
            if (i11 == 0) {
                v.b(obj);
                if (!this.f29578b.getShowRestorePopup()) {
                    y7.r(this.f29580d, false);
                    C3286ea c3286ea = this.f29579c;
                    EnumC3301fa enumC3301fa = EnumC3301fa.Settled;
                    this.f29577a = 1;
                    if (c3286ea.k(enumC3301fa, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OnlineCartItemComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29581a;

        static {
            int[] iArr = new int[EnumC3301fa.values().length];
            try {
                iArr[EnumC3301fa.EndToStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f29581a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(l lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
        lVar.invoke(kVOnlineOrderEntryUiModel);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(l lVar, Context context, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.entry_max_quantity_constraint_violated, Integer.valueOf(kVOnlineOrderEntryUiModel.getMaxQuantity()));
        s.h(string, "getString(...)");
        lVar.invoke(string);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(l lVar, Context context) {
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.entry_points_constraint_violated);
        s.h(string, "getString(...)");
        lVar.invoke(string);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(l lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
        lVar.invoke(kVOnlineOrderEntryUiModel);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(p pVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, boolean z11) {
        pVar.invoke(Boolean.valueOf(z11), kVOnlineOrderEntryUiModel);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r39, int r40, boolean r41, final ib0.KVOnlineOrderEntryUiModel r42, final kotlin.CartUiState r43, sb0.MissingOffersUiState r44, final v2.z0 r45, final kotlin.EnumC2024g5 r46, boolean r47, boolean r48, boolean r49, boolean r50, final z30.l<? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r51, final z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r52, final z30.l<? super java.lang.String, l30.j0> r53, final z30.p<? super java.lang.Boolean, ? super ib0.h, l30.j0> r54, final z30.a<l30.j0> r55, final z30.a<l30.j0> r56, final z30.l<? super java.lang.String, l30.j0> r57, z30.l<? super ib0.KVOnlineOrderEntryUiModel, java.lang.Boolean> r58, final z30.a<l30.j0> r59, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r60, final z30.l<? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r61, final z30.p<? super java.lang.Float, ? super java.lang.String, l30.j0> r62, kotlin.InterfaceC3901q r63, final int r64, final int r65, final int r66, final int r67) {
        /*
            Method dump skipped, instruction units count: 1243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.y7.n(o4.m, int, boolean, ib0.j, fb0.y5, sb0.c7, v2.z0, fb0.g5, boolean, boolean, boolean, boolean, z30.l, z30.p, z30.l, z30.p, z30.a, z30.a, z30.l, z30.l, z30.a, z30.l, z30.l, z30.p, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(KVOnlineOrderEntryUiModel it) {
        s.i(it, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(o4.m mVar, int i11, boolean z11, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, CartUiState cartUiState, MissingOffersUiState missingOffersUiState, z0 z0Var, EnumC2024g5 enumC2024g5, boolean z12, boolean z13, boolean z14, boolean z15, l lVar, p pVar, l lVar2, p pVar2, z30.a aVar, z30.a aVar2, l lVar3, l lVar4, z30.a aVar3, l lVar5, l lVar6, p pVar3, int i12, int i13, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        n(mVar, i11, z11, kVOnlineOrderEntryUiModel, cartUiState, missingOffersUiState, z0Var, enumC2024g5, z12, z13, z14, z15, lVar, pVar, lVar2, pVar2, aVar, aVar2, lVar3, lVar4, aVar3, lVar5, lVar6, pVar3, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), C3905q3.a(i14), i15);
        return j0.f45804a;
    }

    private static final boolean q(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(l lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, InterfaceC3848i2 interfaceC3848i2, EnumC3301fa it) {
        s.i(it, "it");
        if (it != EnumC3301fa.EndToStart || q(interfaceC3848i2)) {
            return false;
        }
        r(interfaceC3848i2, true);
        lVar.invoke(kVOnlineOrderEntryUiModel);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(C3286ea c3286ea) {
        return c3286ea.d() != c3286ea.i();
    }

    private static final boolean u(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(C3286ea c3286ea, t3 SwipeToDismissBox, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(SwipeToDismissBox, "$this$SwipeToDismissBox");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2033689382, i11, -1, "nl.kruidvat.customer.app.ui.cart.OnlineCartItemComposable.<anonymous> (OnlineCartItemComposable.kt:112)");
            }
            InterfaceC3928t5<r1> interfaceC3928t5A = C2207g1.a(b.f29581a[c3286ea.e().ordinal()] == 1 ? ce0.a.k() : ce0.a.c(), null, "", null, interfaceC3901q, 384, 10);
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = e3.r(j.d(x3.f(companion, 0.0f, 1, null), w(interfaceC3928t5A), null, 2, null), 0.0f, 0.0f, i.j(16), 0.0f, 11, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.f(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarR);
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
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            C3559x2.d(s3.a.a(a.b.f62392a), "Delete", companion, ce0.a.C(), interfaceC3901q, 3504, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final long w(InterfaceC3928t5<r1> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(final p pVar, final KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, final l lVar, z0 z0Var, CartUiState cartUiState, MissingOffersUiState missingOffersUiState, EnumC2024g5 enumC2024g5, int i11, boolean z11, boolean z12, boolean z13, boolean z14, final l lVar2, final l lVar3, final Context context, final l lVar4, p pVar2, final p pVar3, z30.a aVar, z30.a aVar2, z30.a aVar3, l lVar5, l lVar6, InterfaceC3928t5 interfaceC3928t5, t3 SwipeToDismissBox, InterfaceC3901q interfaceC3901q, int i12) {
        User user;
        LoyaltyInformation loyaltyInformation;
        Integer numV;
        LoyaltyInformation loyaltyInformation2;
        String pointsBalance;
        s.i(SwipeToDismissBox, "$this$SwipeToDismissBox");
        if (interfaceC3901q.q((i12 & 17) != 16, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-606501280, i12, -1, "nl.kruidvat.customer.app.ui.cart.OnlineCartItemComposable.<anonymous> (OnlineCartItemComposable.kt:135)");
            }
            m.Companion companion = o4.m.INSTANCE;
            boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.G(kVOnlineOrderEntryUiModel);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: fb0.u7
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y7.y(pVar, kVOnlineOrderEntryUiModel, (InterfaceC2371a0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarA = C2396g1.a(companion, (l) objE);
            boolean zG = interfaceC3901q.G(kVOnlineOrderEntryUiModel) | interfaceC3901q.X(lVar);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fb0.v7
                    @Override // z30.a
                    public final Object invoke() {
                        return y7.z(kVOnlineOrderEntryUiModel, lVar);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            String pointsBalance2 = null;
            o4.m mVarH = x3.h(j.d(l0.l(mVarA, (z30.a) objE2), ce0.a.c(), null, 2, null), 0.0f, 1, null);
            boolean zU = u(interfaceC3928t5);
            boolean zB = z0Var.b();
            User user2 = cartUiState.getUser();
            if (user2 != null && (loyaltyInformation2 = user2.getLoyaltyInformation()) != null && (pointsBalance = loyaltyInformation2.getPointsBalance()) != null) {
                pointsBalance2 = pointsBalance;
            } else if (missingOffersUiState != null && (user = missingOffersUiState.getUser()) != null && (loyaltyInformation = user.getLoyaltyInformation()) != null) {
                pointsBalance2 = loyaltyInformation.getPointsBalance();
            }
            int iIntValue = (pointsBalance2 == null || (numV = r.v(pointsBalance2)) == null) ? 0 : numV.intValue();
            boolean z15 = enumC2024g5 == EnumC2024g5.OFFLINE || enumC2024g5 == EnumC2024g5.OFFLINE_MIXED;
            KVCartUiModel cartState = cartUiState.getCartState();
            boolean z16 = !(cartState == null || cartState.b()) || enumC2024g5 == EnumC2024g5.ONLINE;
            Integer numValueOf = Integer.valueOf(iIntValue);
            boolean zX2 = interfaceC3901q.X(lVar2) | interfaceC3901q.G(kVOnlineOrderEntryUiModel);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: fb0.w7
                    @Override // z30.a
                    public final Object invoke() {
                        return y7.A(lVar2, kVOnlineOrderEntryUiModel);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.a aVar4 = (z30.a) objE3;
            boolean zX3 = interfaceC3901q.X(lVar3) | interfaceC3901q.G(context) | interfaceC3901q.G(kVOnlineOrderEntryUiModel);
            Object objE4 = interfaceC3901q.E();
            if (zX3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.a() { // from class: fb0.x7
                    @Override // z30.a
                    public final Object invoke() {
                        return y7.B(lVar3, context, kVOnlineOrderEntryUiModel);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.a aVar5 = (z30.a) objE4;
            boolean zX4 = interfaceC3901q.X(lVar3) | interfaceC3901q.G(context);
            Object objE5 = interfaceC3901q.E();
            if (zX4 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new z30.a() { // from class: fb0.m7
                    @Override // z30.a
                    public final Object invoke() {
                        return y7.C(lVar3, context);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            z30.a aVar6 = (z30.a) objE5;
            boolean zX5 = interfaceC3901q.X(lVar4) | interfaceC3901q.G(kVOnlineOrderEntryUiModel);
            Object objE6 = interfaceC3901q.E();
            if (zX5 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                objE6 = new z30.a() { // from class: fb0.n7
                    @Override // z30.a
                    public final Object invoke() {
                        return y7.D(lVar4, kVOnlineOrderEntryUiModel);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            z30.a aVar7 = (z30.a) objE6;
            boolean zX6 = interfaceC3901q.X(pVar3) | interfaceC3901q.G(kVOnlineOrderEntryUiModel);
            Object objE7 = interfaceC3901q.E();
            if (zX6 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                objE7 = new l() { // from class: fb0.o7
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y7.E(pVar3, kVOnlineOrderEntryUiModel, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901q.w(objE7);
            }
            gb0.m.i(mVarH, i11, z11, kVOnlineOrderEntryUiModel, numValueOf, zU, zB, z15, z12, z13, z16, z14, aVar4, aVar5, aVar6, aVar7, pVar2, (l) objE7, aVar, aVar2, aVar3, lVar5, lVar6, interfaceC3901q, 0, 0, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(p pVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, InterfaceC2371a0 coordinates) {
        s.i(coordinates, "coordinates");
        pVar.invoke(Float.valueOf((-Float.intBitsToFloat((int) (C2375b0.h(coordinates) >> 32))) / ((int) (coordinates.b() >> 32))), kVOnlineOrderEntryUiModel.getProductCode());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, l lVar) {
        Product product;
        OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
        if (entry != null && (product = entry.getProduct()) != null) {
            lVar.invoke(product);
        }
        return j0.f45804a;
    }
}
