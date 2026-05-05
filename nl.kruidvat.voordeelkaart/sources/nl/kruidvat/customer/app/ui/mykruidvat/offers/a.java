package nl.kruidvat.customer.app.ui.mykruidvat.offers;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.CartUpdate;
import da0.OrderWarning;
import da0.QuantityUpdate;
import ee0.l0;
import f70.o0;
import f70.y0;
import ie0.ProductUiState;
import j00.r;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import kotlin.C3156t4;
import kotlin.C3158t6;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jg;
import kotlin.jvm.internal.s;
import kotlin.pd;
import kotlin.yb;
import l30.j0;
import l30.v;
import l6.x;
import l9.w;
import n5.g;
import nl.kruidvat.customer.app.ui.gandalf.composable.x5;
import nl.kruidvat.customer.app.ui.mykruidvat.offers.b;
import nl.kruidvat.customer.model.PLPType;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import u5.g0;
import u5.i0;
import uc0.MyKvUserPersonalOffer;
import v2.c1;
import v2.r0;
import v2.z0;
import v4.r1;
import x5.TextStyle;
import xc0.f1;
import z30.r;

/* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u001aË\u0001\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u000f2,\u0010\u0018\u001a(\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\r0\u00142\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b \u0010!¨\u0006$²\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b$a;", "uiState", "", "Luc0/k1;", "offers", "", "isLoadingOffers", "Lm9/a;", "Lie0/e0;", "purchasedProductsPagingItems", "Lkotlin/Function0;", "Ll30/j0;", "onBackNavigation", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onOpenProduct", "Lda0/f;", "onProductQuantityUpdated", "Lkotlin/Function5;", "", "Lg80/c;", "Ljd0/g;", "onToggleWishlist", "", "onClickUrl", "onRefresh", "o", "(Lo4/m;Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b$a;Ljava/util/List;ZLm9/a;Lz30/a;Lz30/l;Lz30/l;Lz30/s;Lz30/l;Lz30/a;Lz3/q;III)V", OTUXParamsKeys.OT_UX_TITLE, "subTitle", "G", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "showConfettiAnimations", "isVisibleForTheFirstTime", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.mykruidvat.offers.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreenKt$MyKruidvatAllOffersScreen$1$1", f = "MyKruidvatAllOffersScreen.kt", l = {110}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0857a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b.UiState f54560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f54561c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0857a(b.UiState uiState, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super C0857a> continuation) {
            super(2, continuation);
            this.f54560b = uiState;
            this.f54561c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0857a(this.f54560b, this.f54561c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0857a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54559a;
            if (i11 == 0) {
                v.b(obj);
                if (this.f54560b.getIsOffersListChanged()) {
                    this.f54559a = 1;
                    if (y0.b(500L, this) == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            a.q(this.f54561c, true);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreenKt$MyKruidvatAllOffersScreen$3$1$1$1$1$2$1$1", f = "MyKruidvatAllOffersScreen.kt", l = {ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f54563b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z0 z0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f54563b = z0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f54563b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54562a;
            if (i11 == 0) {
                v.b(obj);
                z0 z0Var = this.f54563b;
                this.f54562a = 1;
                if (z0.r(z0Var, 0, 0, this, 2, null) == objF) {
                    return objF;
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

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreenKt$MyKruidvatAllOffersScreen$3$1$1$1$1$4$1$1", f = "MyKruidvatAllOffersScreen.kt", l = {171}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f54565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f54566c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z0 z0Var, int i11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f54565b = z0Var;
            this.f54566c = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f54565b, this.f54566c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54564a;
            if (i11 == 0) {
                v.b(obj);
                z0 z0Var = this.f54565b;
                int i12 = this.f54566c;
                this.f54564a = 1;
                if (z0.r(z0Var, i12, 0, this, 2, null) == objF) {
                    return objF;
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

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreenKt$MyKruidvatAllOffersScreen$3$1$1$4$2$1", f = "MyKruidvatAllOffersScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ProductUiState f54568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Product f54569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f54570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f54571e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ProductUiState productUiState, Product product, int i11, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f54568b = productUiState;
            this.f54569c = product;
            this.f54570d = i11;
            this.f54571e = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f54568b, this.f54569c, this.f54570d, this.f54571e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54567a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (a.D(this.f54571e)) {
                e90.a.f25306a.a(new v80.d(this.f54569c, kotlin.coroutines.jvm.internal.b.d(this.f54570d), d80.a.f23479a.g(PLPType.PURCHASED_PRODUCTS_IN_OFFER), kotlin.coroutines.jvm.internal.b.a(this.f54568b.getIsSponsored()), jd0.g.SINGLE));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<Boolean, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f54572a;

        e(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f54572a = interfaceC3848i2;
        }

        public final void a(boolean z11) {
            if (!a.D(this.f54572a) || z11) {
                return;
            }
            a.E(this.f54572a, false);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Product, j0> f54573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f54574b;

        /* JADX WARN: Multi-variable type inference failed */
        f(z30.l<? super Product, j0> lVar, Product product) {
            this.f54573a = lVar;
            this.f54574b = product;
        }

        public final void a() {
            this.f54573a.invoke(this.f54574b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<QuantityUpdate, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<CartUpdate, j0> f54575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f54576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f54577c;

        /* JADX WARN: Multi-variable type inference failed */
        g(z30.l<? super CartUpdate, j0> lVar, Product product, int i11) {
            this.f54575a = lVar;
            this.f54576b = product;
            this.f54577c = i11;
        }

        public final void a(QuantityUpdate it) {
            s.i(it, "it");
            this.f54575a.invoke(new CartUpdate(this.f54576b, Integer.valueOf(this.f54577c), d80.a.f23479a.g(PLPType.PURCHASED_PRODUCTS_IN_OFFER), it));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(QuantityUpdate quantityUpdate) {
            a(quantityUpdate);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.s<Product, Integer, g80.c, Boolean, jd0.g, j0> f54578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f54579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f54580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ProductUiState f54581d;

        /* JADX WARN: Multi-variable type inference failed */
        h(z30.s<? super Product, ? super Integer, ? super g80.c, ? super Boolean, ? super jd0.g, j0> sVar, Product product, int i11, ProductUiState productUiState) {
            this.f54578a = sVar;
            this.f54579b = product;
            this.f54580c = i11;
            this.f54581d = productUiState;
        }

        public final void a() {
            this.f54578a.y(this.f54579b, Integer.valueOf(this.f54580c), d80.a.f23479a.g(PLPType.PURCHASED_PRODUCTS_IN_OFFER), Boolean.valueOf(this.f54581d.getIsSponsored()), jd0.g.SINGLE);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<OrderWarning, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f54582a = new i();

        i() {
        }

        public final void a(OrderWarning it) {
            s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(OrderWarning orderWarning) {
            a(orderWarning);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements z30.a<InterfaceC3848i2<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f54585a = new l();

        l() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3848i2<Boolean> invoke() {
            return C3886n5.e(Boolean.TRUE, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f54586a;

        public m(List list) {
            this.f54586a = list;
        }

        public final Object a(int i11) {
            this.f54586a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f54587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m9.a f54588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z0 f54589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o4.m f54590d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f54591e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l f54592f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.s f54593g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l f54594h;

        public n(List list, m9.a aVar, z0 z0Var, o4.m mVar, z30.l lVar, z30.l lVar2, z30.s sVar, z30.l lVar3) {
            this.f54587a = list;
            this.f54588b = aVar;
            this.f54589c = z0Var;
            this.f54590d = mVar;
            this.f54591e = lVar;
            this.f54592f = lVar2;
            this.f54593g = sVar;
            this.f54594h = lVar3;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            Object dVar;
            int i14;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            int i15 = i13;
            boolean z11 = true;
            if (!interfaceC3901q.q((i15 & 147) != 146, i15 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i15, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            ProductUiState productUiState = (ProductUiState) this.f54587a.get(i11);
            interfaceC3901q.Y(2088138650);
            try {
                this.f54588b.f(i11 + 1);
            } catch (Throwable unused) {
            }
            Product product = productUiState.getProduct();
            Object[] objArr = {Integer.valueOf(i11)};
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = l.f54585a;
                interfaceC3901q.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) k4.d.f(objArr, (z30.a) objE, interfaceC3901q, 48);
            Boolean boolValueOf = Boolean.valueOf(a.D(interfaceC3848i2));
            Integer numValueOf = Integer.valueOf(i11);
            boolean zX = interfaceC3901q.X(interfaceC3848i2) | interfaceC3901q.G(productUiState) | interfaceC3901q.G(product);
            int i16 = i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            int i17 = i16 ^ 48;
            boolean z12 = zX | ((i17 > 32 && interfaceC3901q.d(i11)) || (i15 & 48) == 32);
            Object objE2 = interfaceC3901q.E();
            if (z12 || objE2 == companion.a()) {
                i14 = i16;
                dVar = new d(productUiState, product, i11, interfaceC3848i2, null);
                interfaceC3901q.w(dVar);
            } else {
                dVar = objE2;
                i14 = i16;
            }
            C3833g1.e(boolValueOf, numValueOf, (z30.p) dVar, interfaceC3901q, i14);
            boolean zB = this.f54589c.b();
            o4.m mVarG = C3158t6.G(this.f54590d, l6.i.j(1), ce0.a.x(), 0.0f, 4, null);
            boolean zX2 = interfaceC3901q.X(interfaceC3848i2);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == companion.a()) {
                objE3 = new e(interfaceC3848i2);
                interfaceC3901q.w(objE3);
            }
            o4.m mVarV = l0.v(mVarG, 50, null, (z30.l) objE3, 2, null);
            boolean zX3 = interfaceC3901q.X(this.f54591e) | interfaceC3901q.G(product);
            Object objE4 = interfaceC3901q.E();
            if (zX3 || objE4 == companion.a()) {
                objE4 = new f(this.f54591e, product);
                interfaceC3901q.w(objE4);
            }
            z30.a aVar = (z30.a) objE4;
            boolean zX4 = interfaceC3901q.X(this.f54592f) | interfaceC3901q.G(product) | ((i17 > 32 && interfaceC3901q.d(i11)) || (i15 & 48) == 32);
            Object objE5 = interfaceC3901q.E();
            if (zX4 || objE5 == companion.a()) {
                objE5 = new g(this.f54592f, product, i11);
                interfaceC3901q.w(objE5);
            }
            z30.l lVar = (z30.l) objE5;
            boolean zX5 = interfaceC3901q.X(this.f54593g) | interfaceC3901q.G(product);
            if ((i17 <= 32 || !interfaceC3901q.d(i11)) && (i15 & 48) != 32) {
                z11 = false;
            }
            boolean zG = zX5 | z11 | interfaceC3901q.G(productUiState);
            Object objE6 = interfaceC3901q.E();
            if (zG || objE6 == companion.a()) {
                objE6 = new h(this.f54593g, product, i11, productUiState);
                interfaceC3901q.w(objE6);
            }
            z30.a aVar2 = (z30.a) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion.a()) {
                objE7 = i.f54582a;
                interfaceC3901q.w(objE7);
            }
            z30.l lVar2 = (z30.l) objE7;
            Object objE8 = interfaceC3901q.E();
            if (objE8 == companion.a()) {
                objE8 = j.f54583a;
                interfaceC3901q.w(objE8);
            }
            z30.a aVar3 = (z30.a) objE8;
            Object objE9 = interfaceC3901q.E();
            if (objE9 == companion.a()) {
                objE9 = k.f54584a;
                interfaceC3901q.w(objE9);
            }
            yb.E(mVarV, productUiState, false, zB, aVar, lVar, aVar2, lVar2, aVar3, (z30.a) objE9, this.f54594h, interfaceC3901q, 918552576, 0, 4);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f54595a = new o();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(UserOffer.Category category) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f54596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f54597b;

        public p(z30.l lVar, List list) {
            this.f54596a = lVar;
            this.f54597b = list;
        }

        public final Object a(int i11) {
            return this.f54596a.invoke(this.f54597b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class q implements r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f54598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MyKvUserPersonalOffer f54599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l f54600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f54601d;

        public q(List list, MyKvUserPersonalOffer myKvUserPersonalOffer, z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
            this.f54598a = list;
            this.f54599b = myKvUserPersonalOffer;
            this.f54600c = lVar;
            this.f54601d = interfaceC3848i2;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) throws FileNotFoundException {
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
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            UserOffer.Category category = (UserOffer.Category) this.f54598a.get(i11);
            interfaceC3901q.Y(-391971784);
            f1.g(null, category, this.f54599b.getComponentTitle(), a.p(this.f54601d), this.f54600c, interfaceC3901q, 0, 1);
            C3156t4.b(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0L, 0.0f, false, interfaceC3901q, 6, 14);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) throws FileNotFoundException {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(o0 o0Var, z0 z0Var, int i11) {
        e90.a.f25306a.a(new n80.a("eerder gekocht, nu in de actie", null, null, 6, null));
        f70.k.d(o0Var, null, null, new c(z0Var, i11, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(b.UiState uiState, int i11, o4.m mVar, MyKvUserPersonalOffer myKvUserPersonalOffer, v2.f item, InterfaceC3901q interfaceC3901q, int i12) {
        s.i(item, "$this$item");
        if (interfaceC3901q.q((i12 & 17) != 16, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(438973331, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKruidvatAllOffersScreen.kt:189)");
            }
            if (uiState.getIsClub() && i11 == 0) {
                interfaceC3901q.Y(-720821481);
                G(e3.p(mVar, l6.i.j(16), 0.0f, 2, null), s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_club_title, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_club_subtitle, interfaceC3901q, 6), interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-720460331);
                G(e3.p(mVar, l6.i.j(16), 0.0f, 2, null), myKvUserPersonalOffer.getTitle(), myKvUserPersonalOffer.getSubTitle(), interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(o4.m mVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1122877518, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKruidvatAllOffersScreen.kt:255)");
            }
            o4.m mVarN = e3.n(x3.h(mVar, 0.0f, 1, null), l6.i.j(32));
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.g(), interfaceC3901q, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarN);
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
            m.Companion companion2 = o4.m.INSTANCE;
            C3559x2.e(s5.d.c(2131165531, interfaceC3901q, 6), "empty basket icon", x3.r(companion2, l6.i.j(170)), r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3504, 0);
            o4.m mVarP = e3.p(companion2, 0.0f, l6.i.j(24), 1, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_empty_description, interfaceC3901q, 6), mVarP, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(18), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, x.g(24), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(o4.m mVar, b.UiState uiState, List list, boolean z11, m9.a aVar, z30.a aVar2, z30.l lVar, z30.l lVar2, z30.s sVar, z30.l lVar3, z30.a aVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        o(mVar, uiState, list, z11, aVar, aVar2, lVar, lVar2, sVar, lVar3, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    private static final void G(o4.m mVar, final String str, final String str2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(584187915);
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(584187915, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.offers.PersonalOfferDescription (MyKruidvatAllOffersScreen.kt:363)");
            }
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVar5 = mVar4;
            String str3 = str == null ? "" : str;
            interfaceC3901q2 = interfaceC3901qJ;
            mVar3 = mVar5;
            C3423nc.o(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), ce0.b.d(), new FontWeight(700), null, null, ce0.c.b(), null, ce0.b.i(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.n(), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, 0, 0, 131070);
            String str4 = str2 == null ? "" : str2;
            C3423nc.o(str4, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), ce0.b.a(), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, ce0.b.f(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.k(), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, 0, 0, 131070);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ad0.x
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.H(mVar3, str, str2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(o4.m mVar, String str, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        G(mVar, str, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void o(o4.m mVar, final b.UiState uiState, final List<MyKvUserPersonalOffer> offers, final boolean z11, final m9.a<ProductUiState> purchasedProductsPagingItems, final z30.a<j0> onBackNavigation, final z30.l<? super Product, j0> onOpenProduct, final z30.l<? super CartUpdate, j0> onProductQuantityUpdated, final z30.s<? super Product, ? super Integer, ? super g80.c, ? super Boolean, ? super jd0.g, j0> onToggleWishlist, final z30.l<? super String, j0> onClickUrl, final z30.a<j0> onRefresh, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        int i15;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        s.i(uiState, "uiState");
        s.i(offers, "offers");
        s.i(purchasedProductsPagingItems, "purchasedProductsPagingItems");
        s.i(onBackNavigation, "onBackNavigation");
        s.i(onOpenProduct, "onOpenProduct");
        s.i(onProductQuantityUpdated, "onProductQuantityUpdated");
        s.i(onToggleWishlist, "onToggleWishlist");
        s.i(onClickUrl, "onClickUrl");
        s.i(onRefresh, "onRefresh");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1104983672);
        int i16 = i13 & 1;
        if (i16 != 0) {
            i14 = i11 | 6;
            mVar2 = mVar;
        } else {
            mVar2 = mVar;
            if ((i11 & 6) == 0) {
                i14 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
            } else {
                i14 = i11;
            }
        }
        if ((i11 & 48) == 0) {
            i14 |= interfaceC3901qJ.X(uiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(offers) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= interfaceC3901qJ.b(z11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i14 |= (32768 & i11) == 0 ? interfaceC3901qJ.X(purchasedProductsPagingItems) : interfaceC3901qJ.G(purchasedProductsPagingItems) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onBackNavigation) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenProduct) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onProductQuantityUpdated) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onToggleWishlist) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onClickUrl) ? 536870912 : 268435456;
        }
        int i17 = i14;
        if ((i12 & 6) == 0) {
            i15 = i12 | (interfaceC3901qJ.G(onRefresh) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if (interfaceC3901qJ.q(((i17 & 306783379) == 306783378 && (i15 & 3) == 2) ? false : true, i17 & 1)) {
            if (i16 != 0) {
                mVar2 = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(1104983672, i17, i15, "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreen (MyKruidvatAllOffersScreen.kt:96)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE);
            }
            final o0 o0Var = (o0) objE;
            final z0 z0VarC = c1.c(0, 0, interfaceC3901qJ, 0, 3);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
            boolean zX = interfaceC3901qJ.X(offers);
            Object objE3 = interfaceC3901qJ.E();
            if (zX || objE3 == companion.a()) {
                Iterator<T> it = offers.iterator();
                int size = 0;
                while (it.hasNext()) {
                    List<UserOffer.Category> listF = ((MyKvUserPersonalOffer) it.next()).f();
                    if (listF == null) {
                        listF = u.n();
                    }
                    size += listF.size();
                }
                objE3 = Integer.valueOf(1 + size);
                interfaceC3901qJ.w(objE3);
            }
            final int iIntValue = ((Number) objE3).intValue();
            boolean z12 = (i17 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE4 = interfaceC3901qJ.E();
            if (z12 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new C0857a(uiState, interfaceC3848i2, null);
                interfaceC3901qJ.w(objE4);
            }
            C3833g1.f(uiState, (z30.p) objE4, interfaceC3901qJ, (i17 >> 3) & 14);
            long jC = ce0.a.c();
            boolean z13 = z11 || s.e(purchasedProductsPagingItems.i().getRefresh(), w.Loading.f46993b);
            h4.f fVarE = h4.m.e(-791589015, true, new z30.p() { // from class: ad0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.r(onBackNavigation, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54);
            final o4.m mVar4 = mVar2;
            interfaceC3901q2 = interfaceC3901qJ;
            pd.k(mVar4, fVarE, null, null, null, 0, jC, 0L, null, z13, false, true, onRefresh, null, null, null, null, null, null, h4.m.e(664700848, true, new r() { // from class: ad0.p
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.t(z0VarC, uiState, o0Var, iIntValue, offers, mVar4, onClickUrl, purchasedProductsPagingItems, z11, onOpenProduct, onProductQuantityUpdated, onToggleWishlist, interfaceC3848i2, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (i17 & 14) | 1572912, ((i15 << 6) & 896) | 805306416, 517564);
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
            interfaceC3878m4M.a(new z30.p() { // from class: ad0.q
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.F(mVar3, uiState, offers, z11, purchasedProductsPagingItems, onBackNavigation, onOpenProduct, onProductQuantityUpdated, onToggleWishlist, onClickUrl, onRefresh, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-791589015, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreen.<anonymous> (MyKruidvatAllOffersScreen.kt:116)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ad0.r
                    @Override // z30.a
                    public final Object invoke() {
                        return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.s();
                    }
                };
                interfaceC3901q.w(objE);
            }
            jg.b(false, false, true, (z30.a) objE, null, aVar, interfaceC3901q, 3462, 18);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(final z0 z0Var, final b.UiState uiState, final o0 o0Var, final int i11, final List list, final o4.m mVar, final z30.l lVar, final m9.a aVar, final boolean z11, final z30.l lVar2, final z30.l lVar3, final z30.s sVar, final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, z30.l innerPadding, InterfaceC3901q interfaceC3901q, int i12) {
        s.i(KVScaffold, "$this$KVScaffold");
        s.i(innerPadding, "innerPadding");
        if (interfaceC3901q.q((i12 & 129) != 128, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(664700848, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreen.<anonymous> (MyKruidvatAllOffersScreen.kt:130)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(16));
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(uiState) | interfaceC3901q.G(o0Var) | interfaceC3901q.X(z0Var) | interfaceC3901q.d(i11) | interfaceC3901q.G(list) | interfaceC3901q.X(mVar) | interfaceC3901q.X(lVar) | interfaceC3901q.G(aVar) | interfaceC3901q.b(z11) | interfaceC3901q.X(lVar2) | interfaceC3901q.X(lVar3) | interfaceC3901q.X(sVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                z30.l lVar4 = new z30.l() { // from class: ad0.s
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.u(uiState, list, aVar, z11, o0Var, z0Var, i11, mVar, lVar, interfaceC3848i2, lVar2, lVar3, sVar, (r0) obj);
                    }
                };
                interfaceC3901q.w(lVar4);
                objE = lVar4;
            }
            v2.e.d(mVarF, z0Var, null, false, fVarR, null, null, false, null, (z30.l) objE, interfaceC3901q, 24582, 492);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(final b.UiState uiState, List list, m9.a aVar, boolean z11, final o0 o0Var, z0 z0Var, final int i11, final o4.m mVar, z30.l lVar, InterfaceC3848i2 interfaceC3848i2, z30.l lVar2, z30.l lVar3, z30.s sVar, r0 LazyColumn) {
        final z0 z0Var2;
        s.i(LazyColumn, "$this$LazyColumn");
        if (uiState.getIsClub()) {
            z0Var2 = z0Var;
            r0.e(LazyColumn, null, null, h4.m.c(924316396, true, new r() { // from class: ad0.t
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.v(o0Var, z0Var2, i11, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }), 3, null);
        } else {
            z0Var2 = z0Var;
        }
        int size = list.size();
        for (final int i12 = 0; i12 < size; i12++) {
            final MyKvUserPersonalOffer myKvUserPersonalOffer = (MyKvUserPersonalOffer) list.get(i12);
            r0.g(LazyColumn, null, null, h4.m.c(438973331, true, new z30.q() { // from class: ad0.u
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.B(uiState, i12, mVar, myKvUserPersonalOffer, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            List<UserOffer.Category> listF = myKvUserPersonalOffer.f();
            if (listF == null) {
                listF = u.n();
            }
            LazyColumn.c(listF.size(), null, new p(o.f54595a, listF), h4.m.c(802480018, true, new q(listF, myKvUserPersonalOffer, lVar, interfaceC3848i2)));
        }
        List listP0 = u.p0(u.k1(aVar.h()));
        if (uiState.getIsClub() && !z11) {
            r0.g(LazyColumn, null, null, ad0.b.f1589a.b(), 3, null);
            if (listP0.isEmpty()) {
                r0.g(LazyColumn, null, null, h4.m.c(-1122877518, true, new z30.q() { // from class: ad0.v
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.C(mVar, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, null);
            } else {
                LazyColumn.c(listP0.size(), null, new m(listP0), h4.m.c(2039820996, true, new n(listP0, aVar, z0Var2, mVar, lVar2, lVar3, sVar, lVar)));
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(final o0 o0Var, final z0 z0Var, final int i11, v2.f stickyHeader, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s.i(stickyHeader, "$this$stickyHeader");
        if (interfaceC3901q.q((i13 & 129) != 128, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(924316396, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKruidvatAllOffersScreen.kt:138)");
            }
            t2.j jVar = t2.j.f70622a;
            float f11 = 8;
            j00.q.q(e3.o(n2.j.d(x3.h(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.c(), null, 2, null), l6.i.j(16), l6.i.j(f11)), null, o4.e.INSTANCE.i(), jVar.r(l6.i.j(f11)), jVar.r(l6.i.j(f11)), null, h4.m.e(-358707777, true, new r() { // from class: ad0.w
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.w(o0Var, z0Var, i11, (j00.r) obj, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1600902, 34);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(final o0 o0Var, final z0 z0Var, final int i11, j00.r RowColumnAccessibility, boolean z11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        s.i(RowColumnAccessibility, "$this$RowColumnAccessibility");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(RowColumnAccessibility) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 131) != 130, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-358707777, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.offers.MyKruidvatAllOffersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKruidvatAllOffersScreen.kt:148)");
            }
            z4.c cVarC = s5.d.c(2131165746, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_quicklink_club, interfaceC3901q, 6);
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarA = r.a.a(RowColumnAccessibility, companion, 0.5f, false, 2, null);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new z30.l() { // from class: ad0.l
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.x((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = u5.w.d(mVarA, false, (z30.l) objE, 1, null);
            boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(z0Var);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == companion2.a()) {
                objE2 = new z30.a() { // from class: ad0.m
                    @Override // z30.a
                    public final Object invoke() {
                        return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.y(o0Var, z0Var);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            int i14 = z4.c.f91912g;
            x5.h(strB, mVarD, null, cVarC, null, 0.0f, (z30.a) objE2, interfaceC3901q, i14 << 9, 52);
            z4.c cVarC2 = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_quicklink_previous_orders, interfaceC3901q, 6);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_quicklink_purchased_products, interfaceC3901q, 6);
            o4.m mVarA2 = r.a.a(RowColumnAccessibility, companion, 0.5f, false, 2, null);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion2.a()) {
                objE3 = new z30.l() { // from class: ad0.n
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.z((i0) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            o4.m mVarD2 = u5.w.d(mVarA2, false, (z30.l) objE3, 1, null);
            boolean zG2 = interfaceC3901q.G(o0Var) | interfaceC3901q.X(z0Var) | interfaceC3901q.d(i11);
            Object objE4 = interfaceC3901q.E();
            if (zG2 || objE4 == companion2.a()) {
                objE4 = new z30.a() { // from class: ad0.o
                    @Override // z30.a
                    public final Object invoke() {
                        return nl.kruidvat.customer.app.ui.mykruidvat.offers.a.A(o0Var, z0Var, i11);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            x5.h(strB2, mVarD2, null, cVarC2, null, 0.0f, (z30.a) objE4, interfaceC3901q, i14 << 9, 52);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(o0 o0Var, z0 z0Var) {
        e90.a.f25306a.a(new n80.a("clubacties", null, null, 6, null));
        f70.k.d(o0Var, null, null, new b(z0Var, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f54583a = new j();

        j() {
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }

    /* JADX INFO: compiled from: MyKruidvatAllOffersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f54584a = new k();

        k() {
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }
}
