package kotlin;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import f70.y0;
import g80.c;
import he0.WishListUiState;
import ib0.CartSuperDealProduct;
import ib0.KVCartUiModel;
import ib0.KVOfflineOrderEntryUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import sb0.MissingOffersUiState;
import t2.e3;
import t2.x3;
import v2.f;
import v2.z0;

/* JADX INFO: renamed from: fb0.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartListComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a©\u0003\u0010*\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00142\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00120\u00142\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u00102\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u00102\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u00142\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\"2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00120\u00102\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00020\u00102\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u0010H\u0007¢\u0006\u0004\b*\u0010+¨\u0006.²\u0006\u0010\u0010,\u001a\u0004\u0018\u00010\u001a8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010-\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "isMissingOffersCart", "Lv2/z0;", "lazyListState", "Lfb0/y5;", "uiState", "Lsb0/c7;", "miniCartUiState", "Lhe0/c;", "wishListUiState", "Lfb0/g5;", "cartType", "shouldCheckStockLevel", "isOffline", "Lkotlin/Function1;", "Lib0/i;", "Ll30/j0;", "onDeleteOfflineEntry", "Lkotlin/Function2;", "Lib0/j;", "", "onDeleteOnlineEntry", "Lkotlin/Function3;", "onQuantitySelected", "", "onShowQuantityDialog", "Lib0/h;", "onCheck", "onMarketplaceInfoClick", "onAddToWishlist", "onAddSuperDealProductToCart", "onMissingPromotionClick", "Lkotlin/Function0;", "onGoToCheckout", "onFastlaneInfoClick", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductClick", "missingPromotionEnabled", "onShowProductRemoveModal", "onSearch", "o", "(Lo4/m;ZLv2/z0;Lfb0/y5;Lsb0/c7;Lhe0/c;Lfb0/g5;ZZLz30/l;Lz30/p;Lz30/q;Lz30/l;Lz30/p;Lz30/l;Lz30/l;Lz30/p;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/p;Lz30/l;Lz3/q;IIII)V", "currentlyDismissEntry", "announcementText", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1990c3 {

    /* JADX INFO: renamed from: fb0.c3$a */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<KVOnlineOrderEntryUiModel, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> f28506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28508c;

        /* JADX WARN: Multi-variable type inference failed */
        a(z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, l30.j0> pVar, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28506a = pVar;
            this.f28507b = i11;
            this.f28508c = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            C1990c3.s(this.f28508c, null);
            this.f28506a.invoke(entry, Integer.valueOf(this.f28507b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            a(kVOnlineOrderEntryUiModel);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$a0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f28509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f28510b;

        public a0(z30.p pVar, List list) {
            this.f28509a = pVar;
            this.f28510b = list;
        }

        public final Object a(int i11) {
            return this.f28509a.invoke(Integer.valueOf(i11), this.f28510b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$b */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.q<KVOnlineOrderEntryUiModel, Integer, Integer, l30.j0> f28511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28514d;

        /* JADX WARN: Multi-variable type inference failed */
        b(z30.q<? super KVOnlineOrderEntryUiModel, ? super Integer, ? super Integer, l30.j0> qVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28511a = qVar;
            this.f28512b = kVOnlineOrderEntryUiModel;
            this.f28513c = i11;
            this.f28514d = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11) {
            kotlin.jvm.internal.s.i(kVOnlineOrderEntryUiModel, "<unused var>");
            C1990c3.s(this.f28514d, null);
            this.f28511a.invoke(this.f28512b, Integer.valueOf(i11), Integer.valueOf(this.f28513c));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, Integer num) {
            a(kVOnlineOrderEntryUiModel, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$b0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28515a;

        public b0(List list) {
            this.f28515a = list;
        }

        public final Object a(int i11) {
            this.f28515a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$c */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.p<Boolean, ib0.h, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, ib0.h, Object> f28516a;

        /* JADX WARN: Multi-variable type inference failed */
        c(z30.p<? super Boolean, ? super ib0.h, ? extends Object> pVar) {
            this.f28516a = pVar;
        }

        public final void a(boolean z11, ib0.h entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            this.f28516a.invoke(Boolean.valueOf(z11), entry);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool, ib0.h hVar) {
            a(bool.booleanValue(), hVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$c0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c0 implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {
        final /* synthetic */ InterfaceC3848i2 A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f28518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CartUiState f28520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f28521e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ MissingOffersUiState f28522f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z0 f28523g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28524h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f28525i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z30.p f28526j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.q f28527k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.l f28528l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z30.p f28529m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ z30.l f28530n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z30.l f28531o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z30.l f28532p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.l f28533q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z30.a f28534r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.l f28535x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ z30.p f28536y;

        public c0(List list, kotlin.jvm.internal.l0 l0Var, boolean z11, CartUiState cartUiState, boolean z12, MissingOffersUiState missingOffersUiState, z0 z0Var, EnumC2024g5 enumC2024g5, boolean z13, z30.p pVar, z30.q qVar, z30.l lVar, z30.p pVar2, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.a aVar, z30.l lVar6, z30.p pVar3, InterfaceC3848i2 interfaceC3848i2) {
            this.f28517a = list;
            this.f28518b = l0Var;
            this.f28519c = z11;
            this.f28520d = cartUiState;
            this.f28521e = z12;
            this.f28522f = missingOffersUiState;
            this.f28523g = z0Var;
            this.f28524h = enumC2024g5;
            this.f28525i = z13;
            this.f28526j = pVar;
            this.f28527k = qVar;
            this.f28528l = lVar;
            this.f28529m = pVar2;
            this.f28530n = lVar2;
            this.f28531o = lVar3;
            this.f28532p = lVar4;
            this.f28533q = lVar5;
            this.f28534r = aVar;
            this.f28535x = lVar6;
            this.f28536y = pVar3;
            this.A = interfaceC3848i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x01df  */
        /* JADX WARN: Removed duplicated region for block: B:104:0x01f9  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0201  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x024b  */
        /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x013d  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0165  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x018d  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x01c3  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x01d3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(v2.f r32, int r33, kotlin.InterfaceC3901q r34, int r35) {
            /*
                Method dump skipped, instruction units count: 595
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C1990c3.c0.a(v2.f, int, z3.q, int):void");
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$d */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOnlineOrderEntryUiModel, l30.j0> f28537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28538b;

        /* JADX WARN: Multi-variable type inference failed */
        d(z30.l<? super KVOnlineOrderEntryUiModel, l30.j0> lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            this.f28537a = lVar;
            this.f28538b = kVOnlineOrderEntryUiModel;
        }

        public final void a() {
            this.f28537a.invoke(this.f28538b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$d0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f28539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f28540b;

        public d0(z30.p pVar, List list) {
            this.f28539a = pVar;
            this.f28540b = list;
        }

        public final Object a(int i11) {
            return this.f28539a.invoke(Integer.valueOf(i11), this.f28540b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$e */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOnlineOrderEntryUiModel, l30.j0> f28541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28542b;

        /* JADX WARN: Multi-variable type inference failed */
        e(z30.l<? super KVOnlineOrderEntryUiModel, l30.j0> lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            this.f28541a = lVar;
            this.f28542b = kVOnlineOrderEntryUiModel;
        }

        public final void a() {
            this.f28541a.invoke(this.f28542b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$e0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28543a;

        public e0(List list) {
            this.f28543a = list;
        }

        public final Object a(int i11) {
            this.f28543a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$f */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<KVOnlineOrderEntryUiModel, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> f28544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28546c;

        /* JADX WARN: Multi-variable type inference failed */
        f(z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, l30.j0> pVar, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28544a = pVar;
            this.f28545b = i11;
            this.f28546c = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            C1990c3.s(this.f28546c, null);
            this.f28544a.invoke(entry, Integer.valueOf(this.f28545b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            a(kVOnlineOrderEntryUiModel);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$f0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f0 implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CartUiState f28548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l f28550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p f28551e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l f28552f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f28553g;

        public f0(List list, CartUiState cartUiState, EnumC2024g5 enumC2024g5, z30.l lVar, z30.p pVar, z30.l lVar2, kotlin.jvm.internal.l0 l0Var) {
            this.f28547a = list;
            this.f28548b = cartUiState;
            this.f28549c = enumC2024g5;
            this.f28550d = lVar;
            this.f28551e = pVar;
            this.f28552f = lVar2;
            this.f28553g = l0Var;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel = (KVOfflineOrderEntryUiModel) this.f28547a.get(i11);
            interfaceC3901q.Y(896118155);
            String id2 = kVOfflineOrderEntryUiModel.getId();
            KVCartUiModel cartState = this.f28548b.getCartState();
            String str = i11 + id2 + (cartState != null ? Integer.valueOf(cartState.getEntriesNumber()) : null);
            EnumC2024g5 enumC2024g5 = this.f28549c;
            z30.l lVar = this.f28550d;
            boolean zX = interfaceC3901q.X(this.f28551e);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new h(this.f28551e);
                interfaceC3901q.w(objE);
            }
            k7.f(null, str, kVOfflineOrderEntryUiModel, enumC2024g5, lVar, (z30.p) objE, this.f28552f, interfaceC3901q, 0, 1);
            this.f28553g.f45121a++;
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$g */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.p<Float, String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28555b;

        g(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28554a = kVOnlineOrderEntryUiModel;
            this.f28555b = interfaceC3848i2;
        }

        public final void a(float f11, String productCode) {
            kotlin.jvm.internal.s.i(productCode, "productCode");
            if (f11 == 1.0f) {
                C1990c3.s(this.f28555b, null);
                return;
            }
            if (0.01f <= f11 && f11 <= 0.99f && C1990c3.r(this.f28555b) == null) {
                C1990c3.s(this.f28555b, productCode);
            } else {
                if (f11 >= 0.01f || !kotlin.jvm.internal.s.e(C1990c3.r(this.f28555b), this.f28554a.getProductCode())) {
                    return;
                }
                C1990c3.s(this.f28555b, null);
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Float f11, String str) {
            a(f11.floatValue(), str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$g0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f28556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f28557b;

        public g0(z30.p pVar, List list) {
            this.f28556a = pVar;
            this.f28557b = list;
        }

        public final Object a(int i11) {
            return this.f28556a.invoke(Integer.valueOf(i11), this.f28557b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$h */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.p<Boolean, ib0.h, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, ib0.h, Object> f28558a;

        /* JADX WARN: Multi-variable type inference failed */
        h(z30.p<? super Boolean, ? super ib0.h, ? extends Object> pVar) {
            this.f28558a = pVar;
        }

        public final void a(boolean z11, ib0.h entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            this.f28558a.invoke(Boolean.valueOf(z11), entry);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool, ib0.h hVar) {
            a(bool.booleanValue(), hVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$h0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28559a;

        public h0(List list) {
            this.f28559a = list;
        }

        public final Object a(int i11) {
            this.f28559a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$i */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<KVOnlineOrderEntryUiModel, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> f28560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28562c;

        /* JADX WARN: Multi-variable type inference failed */
        i(z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, l30.j0> pVar, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28560a = pVar;
            this.f28561b = i11;
            this.f28562c = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            C1990c3.s(this.f28562c, null);
            this.f28560a.invoke(entry, Integer.valueOf(this.f28561b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            a(kVOnlineOrderEntryUiModel);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$i0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i0 implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {
        final /* synthetic */ InterfaceC3848i2 A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f28564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CartUiState f28566d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f28567e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ MissingOffersUiState f28568f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z0 f28569g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28570h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f28571i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z30.p f28572j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.q f28573k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.l f28574l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z30.p f28575m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ z30.l f28576n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z30.l f28577o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z30.l f28578p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.l f28579q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z30.a f28580r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.l f28581x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ z30.p f28582y;

        public i0(List list, kotlin.jvm.internal.l0 l0Var, boolean z11, CartUiState cartUiState, boolean z12, MissingOffersUiState missingOffersUiState, z0 z0Var, EnumC2024g5 enumC2024g5, boolean z13, z30.p pVar, z30.q qVar, z30.l lVar, z30.p pVar2, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.a aVar, z30.l lVar6, z30.p pVar3, InterfaceC3848i2 interfaceC3848i2) {
            this.f28563a = list;
            this.f28564b = l0Var;
            this.f28565c = z11;
            this.f28566d = cartUiState;
            this.f28567e = z12;
            this.f28568f = missingOffersUiState;
            this.f28569g = z0Var;
            this.f28570h = enumC2024g5;
            this.f28571i = z13;
            this.f28572j = pVar;
            this.f28573k = qVar;
            this.f28574l = lVar;
            this.f28575m = pVar2;
            this.f28576n = lVar2;
            this.f28577o = lVar3;
            this.f28578p = lVar4;
            this.f28579q = lVar5;
            this.f28580r = aVar;
            this.f28581x = lVar6;
            this.f28582y = pVar3;
            this.A = interfaceC3848i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x01df  */
        /* JADX WARN: Removed duplicated region for block: B:104:0x01f9  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0201  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x024b  */
        /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x013d  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0165  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x018d  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x01c3  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x01d3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(v2.f r32, int r33, kotlin.InterfaceC3901q r34, int r35) {
            /*
                Method dump skipped, instruction units count: 595
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C1990c3.i0.a(v2.f, int, z3.q, int):void");
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$j */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.q<KVOnlineOrderEntryUiModel, Integer, Integer, l30.j0> f28583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28586d;

        /* JADX WARN: Multi-variable type inference failed */
        j(z30.q<? super KVOnlineOrderEntryUiModel, ? super Integer, ? super Integer, l30.j0> qVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28583a = qVar;
            this.f28584b = kVOnlineOrderEntryUiModel;
            this.f28585c = i11;
            this.f28586d = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11) {
            kotlin.jvm.internal.s.i(kVOnlineOrderEntryUiModel, "<unused var>");
            C1990c3.s(this.f28586d, null);
            this.f28583a.invoke(this.f28584b, Integer.valueOf(i11), Integer.valueOf(this.f28585c));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, Integer num) {
            a(kVOnlineOrderEntryUiModel, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$j0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f28587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f28588b;

        public j0(z30.p pVar, List list) {
            this.f28587a = pVar;
            this.f28588b = list;
        }

        public final Object a(int i11) {
            return this.f28587a.invoke(Integer.valueOf(i11), this.f28588b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$k */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.p<Boolean, ib0.h, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, ib0.h, Object> f28589a;

        /* JADX WARN: Multi-variable type inference failed */
        k(z30.p<? super Boolean, ? super ib0.h, ? extends Object> pVar) {
            this.f28589a = pVar;
        }

        public final void a(boolean z11, ib0.h entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            this.f28589a.invoke(Boolean.valueOf(z11), entry);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool, ib0.h hVar) {
            a(bool.booleanValue(), hVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$k0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28590a;

        public k0(List list) {
            this.f28590a = list;
        }

        public final Object a(int i11) {
            this.f28590a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$l */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOnlineOrderEntryUiModel, l30.j0> f28591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28592b;

        /* JADX WARN: Multi-variable type inference failed */
        l(z30.l<? super KVOnlineOrderEntryUiModel, l30.j0> lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            this.f28591a = lVar;
            this.f28592b = kVOnlineOrderEntryUiModel;
        }

        public final void a() {
            this.f28591a.invoke(this.f28592b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$l0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l0 implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CartUiState f28594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l f28596d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p f28597e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l f28598f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f28599g;

        public l0(List list, CartUiState cartUiState, EnumC2024g5 enumC2024g5, z30.l lVar, z30.p pVar, z30.l lVar2, kotlin.jvm.internal.l0 l0Var) {
            this.f28593a = list;
            this.f28594b = cartUiState;
            this.f28595c = enumC2024g5;
            this.f28596d = lVar;
            this.f28597e = pVar;
            this.f28598f = lVar2;
            this.f28599g = l0Var;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel = (KVOfflineOrderEntryUiModel) this.f28593a.get(i11);
            interfaceC3901q.Y(815843402);
            String id2 = kVOfflineOrderEntryUiModel.getId();
            KVCartUiModel cartState = this.f28594b.getCartState();
            String str = i11 + id2 + (cartState != null ? Integer.valueOf(cartState.getEntriesNumber()) : null);
            EnumC2024g5 enumC2024g5 = this.f28595c;
            z30.l lVar = this.f28596d;
            boolean zX = interfaceC3901q.X(this.f28597e);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new p(this.f28597e);
                interfaceC3901q.w(objE);
            }
            k7.f(null, str, kVOfflineOrderEntryUiModel, enumC2024g5, lVar, (z30.p) objE, this.f28598f, interfaceC3901q, 0, 1);
            this.f28599g.f45121a++;
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$m */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOnlineOrderEntryUiModel, l30.j0> f28600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28601b;

        /* JADX WARN: Multi-variable type inference failed */
        m(z30.l<? super KVOnlineOrderEntryUiModel, l30.j0> lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            this.f28600a = lVar;
            this.f28601b = kVOnlineOrderEntryUiModel;
        }

        public final void a() {
            this.f28600a.invoke(this.f28601b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$m0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f28602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f28603b;

        public m0(z30.p pVar, List list) {
            this.f28602a = pVar;
            this.f28603b = list;
        }

        public final Object a(int i11) {
            return this.f28602a.invoke(Integer.valueOf(i11), this.f28603b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$n */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n implements z30.l<KVOnlineOrderEntryUiModel, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> f28604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28606c;

        /* JADX WARN: Multi-variable type inference failed */
        n(z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, l30.j0> pVar, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28604a = pVar;
            this.f28605b = i11;
            this.f28606c = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            C1990c3.s(this.f28606c, null);
            this.f28604a.invoke(entry, Integer.valueOf(this.f28605b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            a(kVOnlineOrderEntryUiModel);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$n0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28607a;

        public n0(List list) {
            this.f28607a = list;
        }

        public final Object a(int i11) {
            this.f28607a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$o */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class o implements z30.p<Float, String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28609b;

        o(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28608a = kVOnlineOrderEntryUiModel;
            this.f28609b = interfaceC3848i2;
        }

        public final void a(float f11, String productCode) {
            kotlin.jvm.internal.s.i(productCode, "productCode");
            if (f11 == 1.0f) {
                C1990c3.s(this.f28609b, null);
                return;
            }
            if (0.01f <= f11 && f11 <= 0.99f && C1990c3.r(this.f28609b) == null) {
                C1990c3.s(this.f28609b, productCode);
            } else {
                if (f11 >= 0.01f || !kotlin.jvm.internal.s.e(C1990c3.r(this.f28609b), this.f28608a.getProductCode())) {
                    return;
                }
                C1990c3.s(this.f28609b, null);
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Float f11, String str) {
            a(f11.floatValue(), str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$o0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o0 implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {
        final /* synthetic */ z30.p A;
        final /* synthetic */ InterfaceC3848i2 B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f28611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CartUiState f28613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ WishListUiState f28614e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f28615f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ MissingOffersUiState f28616g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z0 f28617h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28618i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f28619j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.p f28620k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.q f28621l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z30.l f28622m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ z30.p f28623n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z30.l f28624o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z30.l f28625p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.l f28626q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z30.l f28627r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.a f28628x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ z30.l f28629y;

        public o0(List list, kotlin.jvm.internal.l0 l0Var, boolean z11, CartUiState cartUiState, WishListUiState wishListUiState, boolean z12, MissingOffersUiState missingOffersUiState, z0 z0Var, EnumC2024g5 enumC2024g5, boolean z13, z30.p pVar, z30.q qVar, z30.l lVar, z30.p pVar2, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.a aVar, z30.l lVar6, z30.p pVar3, InterfaceC3848i2 interfaceC3848i2) {
            this.f28610a = list;
            this.f28611b = l0Var;
            this.f28612c = z11;
            this.f28613d = cartUiState;
            this.f28614e = wishListUiState;
            this.f28615f = z12;
            this.f28616g = missingOffersUiState;
            this.f28617h = z0Var;
            this.f28618i = enumC2024g5;
            this.f28619j = z13;
            this.f28620k = pVar;
            this.f28621l = qVar;
            this.f28622m = lVar;
            this.f28623n = pVar2;
            this.f28624o = lVar2;
            this.f28625p = lVar3;
            this.f28626q = lVar4;
            this.f28627r = lVar5;
            this.f28628x = aVar;
            this.f28629y = lVar6;
            this.A = pVar3;
            this.B = interfaceC3848i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x01d1  */
        /* JADX WARN: Removed duplicated region for block: B:103:0x01ed  */
        /* JADX WARN: Removed duplicated region for block: B:107:0x01f7  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x0200  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x020e  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0216  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x022e  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0234  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0244  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0264  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x026c  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x02bd  */
        /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x013a  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0143  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x014c  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0158  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0181  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x01c9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(v2.f r33, int r34, kotlin.InterfaceC3901q r35, int r36) {
            /*
                Method dump skipped, instruction units count: 709
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C1990c3.o0.a(v2.f, int, z3.q, int):void");
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$p */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class p implements z30.p<Boolean, ib0.h, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, ib0.h, Object> f28630a;

        /* JADX WARN: Multi-variable type inference failed */
        p(z30.p<? super Boolean, ? super ib0.h, ? extends Object> pVar) {
            this.f28630a = pVar;
        }

        public final void a(boolean z11, ib0.h entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            this.f28630a.invoke(Boolean.valueOf(z11), entry);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool, ib0.h hVar) {
            a(bool.booleanValue(), hVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$p0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f28631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f28632b;

        public p0(z30.p pVar, List list) {
            this.f28631a = pVar;
            this.f28632b = list;
        }

        public final Object a(int i11) {
            return this.f28631a.invoke(Integer.valueOf(i11), this.f28632b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$q */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class q implements z30.l<KVOnlineOrderEntryUiModel, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> f28633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28635c;

        /* JADX WARN: Multi-variable type inference failed */
        q(z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, l30.j0> pVar, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28633a = pVar;
            this.f28634b = i11;
            this.f28635c = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            C1990c3.s(this.f28635c, null);
            this.f28633a.invoke(entry, Integer.valueOf(this.f28634b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            a(kVOnlineOrderEntryUiModel);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$q0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class q0 implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28636a;

        public q0(List list) {
            this.f28636a = list;
        }

        public final Object a(int i11) {
            this.f28636a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.c3$r */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class r implements z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.q<KVOnlineOrderEntryUiModel, Integer, Integer, l30.j0> f28637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28640d;

        /* JADX WARN: Multi-variable type inference failed */
        r(z30.q<? super KVOnlineOrderEntryUiModel, ? super Integer, ? super Integer, l30.j0> qVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28637a = qVar;
            this.f28638b = kVOnlineOrderEntryUiModel;
            this.f28639c = i11;
            this.f28640d = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11) {
            kotlin.jvm.internal.s.i(kVOnlineOrderEntryUiModel, "<unused var>");
            C1990c3.s(this.f28640d, null);
            this.f28637a.invoke(this.f28638b, Integer.valueOf(i11), Integer.valueOf(this.f28639c));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, Integer num) {
            a(kVOnlineOrderEntryUiModel, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$r0 */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class r0 implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f28641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CartUiState f28642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l f28644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p f28645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l f28646f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f28647g;

        public r0(List list, CartUiState cartUiState, EnumC2024g5 enumC2024g5, z30.l lVar, z30.p pVar, z30.l lVar2, kotlin.jvm.internal.l0 l0Var) {
            this.f28641a = list;
            this.f28642b = cartUiState;
            this.f28643c = enumC2024g5;
            this.f28644d = lVar;
            this.f28645e = pVar;
            this.f28646f = lVar2;
            this.f28647g = l0Var;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel = (KVOfflineOrderEntryUiModel) this.f28641a.get(i11);
            interfaceC3901q.Y(78622355);
            String id2 = kVOfflineOrderEntryUiModel.getId();
            KVCartUiModel cartState = this.f28642b.getCartState();
            String str = i11 + id2 + (cartState != null ? Integer.valueOf(cartState.getEntriesNumber()) : null);
            EnumC2024g5 enumC2024g5 = this.f28643c;
            z30.l lVar = this.f28644d;
            boolean zX = interfaceC3901q.X(this.f28645e);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new y(this.f28645e);
                interfaceC3901q.w(objE);
            }
            k7.f(null, str, kVOfflineOrderEntryUiModel, enumC2024g5, lVar, (z30.p) objE, this.f28646f, interfaceC3901q, 0, 1);
            this.f28647g.f45121a++;
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$s */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class s implements z30.p<Boolean, ib0.h, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, ib0.h, Object> f28648a;

        /* JADX WARN: Multi-variable type inference failed */
        s(z30.p<? super Boolean, ? super ib0.h, ? extends Object> pVar) {
            this.f28648a = pVar;
        }

        public final void a(boolean z11, ib0.h entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            this.f28648a.invoke(Boolean.valueOf(z11), entry);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool, ib0.h hVar) {
            a(bool.booleanValue(), hVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$s0 */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class s0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28649a;

        static {
            int[] iArr = new int[EnumC2024g5.values().length];
            try {
                iArr[EnumC2024g5.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2024g5.OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28649a = iArr;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$t */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class t implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOnlineOrderEntryUiModel, l30.j0> f28650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28651b;

        /* JADX WARN: Multi-variable type inference failed */
        t(z30.l<? super KVOnlineOrderEntryUiModel, l30.j0> lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            this.f28650a = lVar;
            this.f28651b = kVOnlineOrderEntryUiModel;
        }

        public final void a() {
            this.f28650a.invoke(this.f28651b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$u */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOnlineOrderEntryUiModel, l30.j0> f28652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28653b;

        /* JADX WARN: Multi-variable type inference failed */
        u(z30.l<? super KVOnlineOrderEntryUiModel, l30.j0> lVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            this.f28652a = lVar;
            this.f28653b = kVOnlineOrderEntryUiModel;
        }

        public final void a() {
            this.f28652a.invoke(this.f28653b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$v */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class v implements z30.l<Product, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f28654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Product, l30.j0> f28655b;

        /* JADX WARN: Multi-variable type inference failed */
        v(int i11, z30.l<? super Product, l30.j0> lVar) {
            this.f28654a = i11;
            this.f28655b = lVar;
        }

        public final void a(Product it) {
            kotlin.jvm.internal.s.i(it, "it");
            d80.a.f23479a.d(new v80.c(it, Integer.valueOf(this.f28654a), c.b.f31496b, null, null, null, 56, null));
            this.f28655b.invoke(it);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            a(product);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$w */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class w implements z30.l<KVOnlineOrderEntryUiModel, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, l30.j0> f28656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28658c;

        /* JADX WARN: Multi-variable type inference failed */
        w(z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, l30.j0> pVar, int i11, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28656a = pVar;
            this.f28657b = i11;
            this.f28658c = interfaceC3848i2;
        }

        public final void a(KVOnlineOrderEntryUiModel entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            C1990c3.s(this.f28658c, null);
            this.f28656a.invoke(entry, Integer.valueOf(this.f28657b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            a(kVOnlineOrderEntryUiModel);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$x */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class x implements z30.p<Float, String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f28660b;

        x(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, InterfaceC3848i2<String> interfaceC3848i2) {
            this.f28659a = kVOnlineOrderEntryUiModel;
            this.f28660b = interfaceC3848i2;
        }

        public final void a(float f11, String productCode) {
            kotlin.jvm.internal.s.i(productCode, "productCode");
            if (f11 == 1.0f) {
                C1990c3.s(this.f28660b, null);
                return;
            }
            if (0.01f <= f11 && f11 <= 0.99f && C1990c3.r(this.f28660b) == null) {
                C1990c3.s(this.f28660b, productCode);
            } else {
                if (f11 >= 0.01f || !kotlin.jvm.internal.s.e(C1990c3.r(this.f28660b), this.f28659a.getProductCode())) {
                    return;
                }
                C1990c3.s(this.f28660b, null);
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Float f11, String str) {
            a(f11.floatValue(), str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$y */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class y implements z30.p<Boolean, ib0.h, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, ib0.h, Object> f28661a;

        /* JADX WARN: Multi-variable type inference failed */
        y(z30.p<? super Boolean, ? super ib0.h, ? extends Object> pVar) {
            this.f28661a = pVar;
        }

        public final void a(boolean z11, ib0.h entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            this.f28661a.invoke(Boolean.valueOf(z11), entry);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool, ib0.h hVar) {
            a(bool.booleanValue(), hVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c3$z */
    /* JADX INFO: compiled from: CartListComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartListComposableKt$CartListComposable$handleCheckChange$1$1$1", f = "CartListComposable.kt", l = {R.styleable.AppCompatTheme_toolbarNavigationButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class z extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, ib0.h, l30.j0> f28663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ib0.h f28665d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        z(z30.p<? super Boolean, ? super ib0.h, l30.j0> pVar, boolean z11, ib0.h hVar, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f28663b = pVar;
            this.f28664c = z11;
            this.f28665d = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new z(this.f28663b, this.f28664c, this.f28665d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((z) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28662a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f28662a = 1;
                if (y0.b(1000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            this.f28663b.invoke(kotlin.coroutines.jvm.internal.b.a(this.f28664c), this.f28665d);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object A(int i11, KVOnlineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        return entry.getProductCode() + " " + entry.getQuantity() + " " + entry.getNumber() + " " + entry.getIsShop4NopEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(Product product, final z30.p pVar, final CartUiState cartUiState, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1546918236, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartListComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CartListComposable.kt:400)");
            }
            float f11 = 16;
            o4.m mVarH = x3.h(e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.G(cartUiState);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fb0.a3
                    @Override // z30.a
                    public final Object invoke() {
                        return C1990c3.C(pVar, cartUiState);
                    }
                };
                interfaceC3901q.w(objE);
            }
            p8.d(mVarH, product, (z30.a) objE, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(z30.p pVar, CartUiState cartUiState) {
        String product = cartUiState.getSuperDealProduct().getComponent().getProduct();
        if (product == null) {
            product = "";
        }
        String quantity = cartUiState.getSuperDealProduct().getComponent().getQuantity();
        pVar.invoke(product, quantity != null ? quantity : "");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 D(kotlin.CartUiState r36, boolean r37, z30.a r38, v2.f r39, kotlin.InterfaceC3901q r40, int r41) {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1990c3.D(fb0.y5, boolean, z30.a, v2.f, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object E(int i11, KVOnlineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        return i11 + "_" + entry.getProductCode() + " " + entry.getQuantity() + " " + entry.getNumber() + "_" + entry.getIsShop4NopEntry() + "_" + entry.getIsDigitalSavingsPromoEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object F(CartUiState cartUiState, int i11, KVOfflineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        String id2 = entry.getId();
        KVCartUiModel cartState = cartUiState.getCartState();
        List<KVOfflineOrderEntryUiModel> listP = cartState != null ? cartState.p() : null;
        if (listP == null) {
            listP = kotlin.collections.u.n();
        }
        return i11 + id2 + listP.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object G(int i11, KVOnlineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        return entry.getProductCode() + " " + entry.getQuantity() + " " + entry.getNumber() + " " + entry.getIsShop4NopEntry();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:346:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(o4.m r39, boolean r40, final v2.z0 r41, final kotlin.CartUiState r42, sb0.MissingOffersUiState r43, final he0.WishListUiState r44, final kotlin.EnumC2024g5 r45, boolean r46, boolean r47, final z30.l<? super ib0.KVOfflineOrderEntryUiModel, l30.j0> r48, final z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r49, final z30.q<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, ? super java.lang.Integer, l30.j0> r50, final z30.l<? super java.lang.String, l30.j0> r51, final z30.p<? super java.lang.Boolean, ? super ib0.h, l30.j0> r52, final z30.l<? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r53, final z30.l<? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r54, final z30.p<? super java.lang.String, ? super java.lang.String, l30.j0> r55, final z30.l<? super java.lang.String, l30.j0> r56, final z30.a<l30.j0> r57, final z30.a<l30.j0> r58, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r59, z30.l<? super ib0.KVOnlineOrderEntryUiModel, java.lang.Boolean> r60, final z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r61, final z30.l<? super java.lang.String, l30.j0> r62, kotlin.InterfaceC3901q r63, final int r64, final int r65, final int r66, final int r67) {
        /*
            Method dump skipped, instruction units count: 1426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1990c3.o(o4.m, boolean, v2.z0, fb0.y5, sb0.c7, he0.c, fb0.g5, boolean, boolean, z30.l, z30.p, z30.q, z30.l, z30.p, z30.l, z30.l, z30.p, z30.l, z30.a, z30.a, z30.l, z30.l, z30.p, z30.l, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(KVOnlineOrderEntryUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(o4.m mVar, boolean z11, z0 z0Var, CartUiState cartUiState, MissingOffersUiState missingOffersUiState, WishListUiState wishListUiState, EnumC2024g5 enumC2024g5, boolean z12, boolean z13, z30.l lVar, z30.p pVar, z30.q qVar, z30.l lVar2, z30.p pVar2, z30.l lVar3, z30.l lVar4, z30.p pVar3, z30.l lVar5, z30.a aVar, z30.a aVar2, z30.l lVar6, z30.l lVar7, z30.p pVar4, z30.l lVar8, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        o(mVar, z11, z0Var, cartUiState, missingOffersUiState, wishListUiState, enumC2024g5, z12, z13, lVar, pVar, qVar, lVar2, pVar2, lVar3, lVar4, pVar3, lVar5, aVar, aVar2, lVar6, lVar7, pVar4, lVar8, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), i14);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    private static final String t(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void u(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object v(Context context, boolean z11, f70.o0 o0Var, z30.p pVar, InterfaceC3848i2 interfaceC3848i2, boolean z12, ib0.h entry) {
        String string;
        kotlin.jvm.internal.s.i(entry, "entry");
        if (entry instanceof KVOnlineOrderEntryUiModel) {
            ((KVOnlineOrderEntryUiModel) entry).getProductName();
        } else if (entry instanceof KVOfflineOrderEntryUiModel) {
            ((KVOfflineOrderEntryUiModel) entry).getSearchText();
        }
        if (z12) {
            string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_item_moved_to_incompleted);
            kotlin.jvm.internal.s.f(string);
        } else {
            string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_item_moved_to_completed);
            kotlin.jvm.internal.s.f(string);
        }
        u(interfaceC3848i2, string);
        nl.kruidvat.customer.utils.o.a(context, t(interfaceC3848i2));
        lk0.a.INSTANCE.a("announcementText after: " + t(interfaceC3848i2), new Object[0]);
        if (z11) {
            return f70.k.d(o0Var, null, null, new z(pVar, z12, entry, null), 3, null);
        }
        pVar.invoke(Boolean.valueOf(z12), entry);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.F0(semantics, 1.0f);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(EnumC2024g5 enumC2024g5, final CartUiState cartUiState, MissingOffersUiState missingOffersUiState, boolean z11, z30.l lVar, z30.p pVar, z30.l lVar2, boolean z12, WishListUiState wishListUiState, z0 z0Var, boolean z13, z30.p pVar2, z30.q qVar, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.l lVar6, z30.l lVar7, z30.a aVar, z30.l lVar8, z30.p pVar3, InterfaceC3848i2 interfaceC3848i2, final z30.p pVar4, final z30.a aVar2, v2.r0 LazyColumn) {
        List<KVOnlineOrderEntryUiModel> list;
        KVCartUiModel cartState;
        final boolean z14;
        final CartUiState cartUiState2;
        boolean z15;
        v2.r0 r0Var;
        final Product product;
        v2.r0 r0Var2;
        List listN;
        List<KVOnlineOrderEntryUiModel> listQ;
        KVCartUiModel cartState2;
        v2.r0 r0Var3;
        List listN2;
        KVCartUiModel cartState3;
        List<KVOnlineOrderEntryUiModel> listQ2;
        List<KVOfflineOrderEntryUiModel> listP;
        List<KVOfflineOrderEntryUiModel> listP2;
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        C2152w6 c2152w6 = C2152w6.f29528a;
        v2.r0.g(LazyColumn, null, null, c2152w6.f(), 3, null);
        int i11 = s0.f28649a[enumC2024g5.ordinal()];
        List<KVOnlineOrderEntryUiModel> listQ3 = null;
        if (i11 == 1 || i11 == 2) {
            kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
            KVCartUiModel cartState4 = cartUiState.getCartState();
            List<KVOfflineOrderEntryUiModel> listP3 = cartState4 != null ? cartState4.p() : null;
            if (listP3 == null) {
                listP3 = kotlin.collections.u.n();
            }
            List<KVOfflineOrderEntryUiModel> list2 = listP3;
            LazyColumn.c(list2.size(), new j0(new z30.p() { // from class: fb0.o2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C1990c3.y(cartUiState, ((Integer) obj).intValue(), (KVOfflineOrderEntryUiModel) obj2);
                }
            }, list2), new k0(list2), h4.m.c(2039820996, true, new l0(list2, cartUiState, enumC2024g5, lVar, pVar, lVar2, l0Var)));
            KVCartUiModel cartState5 = cartUiState.getCartState();
            if (cartState5 == null || (listN = cartState5.q()) == null) {
                if (missingOffersUiState != null && (cartState = missingOffersUiState.getCartState()) != null) {
                    listQ3 = cartState.q();
                }
                if (listQ3 == null) {
                    List<KVOnlineOrderEntryUiModel> listN3 = kotlin.collections.u.n();
                    list = listN3;
                    z14 = z12;
                    cartUiState2 = cartUiState;
                    z15 = true;
                    r0Var = LazyColumn;
                    r0Var.c(list.size(), new m0(new z30.p() { // from class: fb0.t2
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return C1990c3.E(((Integer) obj).intValue(), (KVOnlineOrderEntryUiModel) obj2);
                        }
                    }, list), new n0(list), h4.m.c(2039820996, true, new o0(list, l0Var, z14, cartUiState, wishListUiState, z11, missingOffersUiState, z0Var, enumC2024g5, z13, pVar2, qVar, lVar3, pVar, lVar4, lVar5, lVar6, lVar7, aVar, lVar8, pVar3, interfaceC3848i2)));
                } else {
                    list = listQ3;
                    z14 = z12;
                    cartUiState2 = cartUiState;
                    z15 = true;
                    r0Var = LazyColumn;
                    r0Var.c(list.size(), new m0(new z30.p() { // from class: fb0.t2
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return C1990c3.E(((Integer) obj).intValue(), (KVOnlineOrderEntryUiModel) obj2);
                        }
                    }, list), new n0(list), h4.m.c(2039820996, true, new o0(list, l0Var, z14, cartUiState, wishListUiState, z11, missingOffersUiState, z0Var, enumC2024g5, z13, pVar2, qVar, lVar3, pVar, lVar4, lVar5, lVar6, lVar7, aVar, lVar8, pVar3, interfaceC3848i2)));
                }
            } else {
                list = listN3;
                z14 = z12;
                cartUiState2 = cartUiState;
                z15 = true;
                r0Var = LazyColumn;
                r0Var.c(list.size(), new m0(new z30.p() { // from class: fb0.t2
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C1990c3.E(((Integer) obj).intValue(), (KVOnlineOrderEntryUiModel) obj2);
                    }
                }, list), new n0(list), h4.m.c(2039820996, true, new o0(list, l0Var, z14, cartUiState, wishListUiState, z11, missingOffersUiState, z0Var, enumC2024g5, z13, pVar2, qVar, lVar3, pVar, lVar4, lVar5, lVar6, lVar7, aVar, lVar8, pVar3, interfaceC3848i2)));
            }
        } else {
            kotlin.jvm.internal.l0 l0Var2 = new kotlin.jvm.internal.l0();
            KVCartUiModel cartState6 = cartUiState.getCartState();
            if (cartState6 != null && cartState6.c() && cartUiState.getCartState().b()) {
                v2.r0.g(LazyColumn, null, null, c2152w6.g(), 3, null);
                r0Var2 = LazyColumn;
            } else {
                r0Var2 = LazyColumn;
            }
            KVCartUiModel cartState7 = cartUiState.getCartState();
            if (cartState7 == null || (listP2 = cartState7.p()) == null) {
                listN = null;
            } else {
                listN = new ArrayList();
                for (Object obj : listP2) {
                    if (!((KVOfflineOrderEntryUiModel) obj).getIsSelected()) {
                        listN.add(obj);
                    }
                }
            }
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            r0Var2.c(listN.size(), new p0(new z30.p() { // from class: fb0.u2
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return C1990c3.F(cartUiState, ((Integer) obj2).intValue(), (KVOfflineOrderEntryUiModel) obj3);
                }
            }, listN), new q0(listN), h4.m.c(2039820996, true, new r0(listN, cartUiState, enumC2024g5, lVar, pVar, lVar2, l0Var2)));
            KVCartUiModel cartState8 = cartUiState.getCartState();
            if (cartState8 == null || (listQ = cartState8.q()) == null) {
                listQ = (missingOffersUiState == null || (cartState2 = missingOffersUiState.getCartState()) == null) ? null : cartState2.q();
            }
            if (listQ == null) {
                listQ = kotlin.collections.u.n();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listQ) {
                if (!((KVOnlineOrderEntryUiModel) obj2).getIsSelected()) {
                    arrayList.add(obj2);
                }
            }
            LazyColumn.c(arrayList.size(), new a0(new z30.p() { // from class: fb0.v2
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return C1990c3.G(((Integer) obj3).intValue(), (KVOnlineOrderEntryUiModel) obj4);
                }
            }, arrayList), new b0(arrayList), h4.m.c(2039820996, true, new c0(arrayList, l0Var2, z12, cartUiState, z11, missingOffersUiState, z0Var, enumC2024g5, z13, pVar2, qVar, lVar3, pVar, lVar4, lVar5, lVar6, lVar7, aVar, lVar8, pVar3, interfaceC3848i2)));
            KVCartUiModel cartState9 = cartUiState.getCartState();
            if (cartState9 == null || !cartState9.b()) {
                r0Var3 = LazyColumn;
            } else {
                v2.r0.g(LazyColumn, null, null, C2152w6.f29528a.h(), 3, null);
                r0Var3 = LazyColumn;
            }
            KVCartUiModel cartState10 = cartUiState.getCartState();
            if (cartState10 == null || (listP = cartState10.p()) == null) {
                listN2 = null;
            } else {
                listN2 = new ArrayList();
                for (Object obj3 : listP) {
                    if (((KVOfflineOrderEntryUiModel) obj3).getIsSelected()) {
                        listN2.add(obj3);
                    }
                }
            }
            if (listN2 == null) {
                listN2 = kotlin.collections.u.n();
            }
            r0Var3.c(listN2.size(), new d0(new z30.p() { // from class: fb0.w2
                @Override // z30.p
                public final Object invoke(Object obj4, Object obj5) {
                    return C1990c3.z(cartUiState, ((Integer) obj4).intValue(), (KVOfflineOrderEntryUiModel) obj5);
                }
            }, listN2), new e0(listN2), h4.m.c(2039820996, true, new f0(listN2, cartUiState, enumC2024g5, lVar, pVar, lVar2, l0Var2)));
            KVCartUiModel cartState11 = cartUiState.getCartState();
            if (cartState11 != null && (listQ2 = cartState11.q()) != null) {
                listQ3 = listQ2;
            } else if (missingOffersUiState != null && (cartState3 = missingOffersUiState.getCartState()) != null) {
                listQ3 = cartState3.q();
            }
            if (listQ3 == null) {
                listQ3 = kotlin.collections.u.n();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : listQ3) {
                if (((KVOnlineOrderEntryUiModel) obj4).getIsSelected()) {
                    arrayList2.add(obj4);
                }
            }
            cartUiState2 = cartUiState;
            z15 = true;
            r0Var = LazyColumn;
            r0Var.c(arrayList2.size(), new g0(new z30.p() { // from class: fb0.x2
                @Override // z30.p
                public final Object invoke(Object obj5, Object obj6) {
                    return C1990c3.A(((Integer) obj5).intValue(), (KVOnlineOrderEntryUiModel) obj6);
                }
            }, arrayList2), new h0(arrayList2), h4.m.c(2039820996, true, new i0(arrayList2, l0Var2, z12, cartUiState, z11, missingOffersUiState, z0Var, enumC2024g5, z13, pVar2, qVar, lVar3, pVar, lVar4, lVar5, lVar6, lVar7, aVar, lVar8, pVar3, interfaceC3848i2)));
            z14 = z12;
        }
        if (enumC2024g5 == EnumC2024g5.ONLINE) {
            CartSuperDealProduct superDealProduct = cartUiState2.getSuperDealProduct();
            if (superDealProduct != null && (product = superDealProduct.getProduct()) != null && !z11 && !z14) {
                v2.r0.g(r0Var, null, null, h4.m.c(-1546918236, z15, new z30.q() { // from class: fb0.y2
                    @Override // z30.q
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        return C1990c3.B(product, pVar4, cartUiState2, (f) obj5, (InterfaceC3901q) obj6, ((Integer) obj7).intValue());
                    }
                }), 3, null);
            }
            if (!z11) {
                v2.r0.g(LazyColumn, null, null, h4.m.c(-513364562, z15, new z30.q() { // from class: fb0.z2
                    @Override // z30.q
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        return C1990c3.D(cartUiState2, z14, aVar2, (f) obj5, (InterfaceC3901q) obj6, ((Integer) obj7).intValue());
                    }
                }), 3, null);
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object y(CartUiState cartUiState, int i11, KVOfflineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        String id2 = entry.getId();
        KVCartUiModel cartState = cartUiState.getCartState();
        List<KVOfflineOrderEntryUiModel> listP = cartState != null ? cartState.p() : null;
        if (listP == null) {
            listP = kotlin.collections.u.n();
        }
        return i11 + id2 + listP.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object z(CartUiState cartUiState, int i11, KVOfflineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        String id2 = entry.getId();
        KVCartUiModel cartState = cartUiState.getCartState();
        List<KVOfflineOrderEntryUiModel> listP = cartState != null ? cartState.p() : null;
        if (listP == null) {
            listP = kotlin.collections.u.n();
        }
        return i11 + id2 + listP.size();
    }
}
