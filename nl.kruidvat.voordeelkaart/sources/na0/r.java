package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.OffersSummary;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.MarketShopDetail;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.MarketplaceController;
import f70.e1;
import f70.o0;
import f70.w2;
import i70.p0;
import i70.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MarketplaceRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"Lna0/r;", "", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiManager", "<init>", "(Lcom/ovolab/asw/consumer2/network/network/ApiManager;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Ll30/j0;", "e", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "", "shopId", "f", "(Ljava/lang/String;)V", "a", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "Lf70/o0;", "b", "Lf70/o0;", "coroutineScope", "Li70/b0;", "Lna0/s;", "c", "Li70/b0;", "_marketplaceState", "Li70/p0;", "d", "Li70/p0;", "()Li70/p0;", "marketplaceState", "Lcom/ovolab/asw/consumer2/network/network/controller/MarketplaceController;", "()Lcom/ovolab/asw/consumer2/network/network/controller/MarketplaceController;", "marketplaceController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ApiManager apiManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<MarketplaceState> _marketplaceState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p0<MarketplaceState> marketplaceState;

    /* JADX INFO: compiled from: MarketplaceRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.MarketplaceRepository$getShopInfo$2", f = "MarketplaceRepository.kt", l = {35}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52040a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f52042c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52042c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return r.this.new a(this.f52042c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            MarketShopDetail marketShopDetail;
            Object value;
            MarketplaceState marketplaceStateA;
            Object objF = q30.b.f();
            int i11 = this.f52040a;
            if (i11 == 0) {
                l30.v.b(obj);
                MarketplaceController marketplaceControllerC = r.this.c();
                String str = this.f52042c;
                this.f52040a = 1;
                aVar = this;
                obj = MarketplaceController.getShopDetail$default(marketplaceControllerC, str, null, aVar, 2, null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                aVar = this;
            }
            ResponseApi responseApi = (ResponseApi) obj;
            if (responseApi.isSuccessful() && (marketShopDetail = (MarketShopDetail) responseApi.getBody()) != null) {
                i70.b0 b0Var = r.this._marketplaceState;
                do {
                    value = b0Var.getValue();
                    marketplaceStateA = (MarketplaceState) value;
                    List<MarketShopDetail> listB = marketplaceStateA.b();
                    if (!listB.contains(marketShopDetail)) {
                        List<MarketShopDetail> listN1 = kotlin.collections.u.n1(listB);
                        listN1.add(marketShopDetail);
                        marketplaceStateA = marketplaceStateA.a(listN1);
                    }
                } while (!b0Var.d(value, marketplaceStateA));
            }
            return l30.j0.f45804a;
        }
    }

    public r(ApiManager apiManager) {
        kotlin.jvm.internal.s.i(apiManager, "apiManager");
        this.apiManager = apiManager;
        this.coroutineScope = f70.p0.a(e1.b().plus(w2.b(null, 1, null)));
        i70.b0<MarketplaceState> b0VarA = r0.a(new MarketplaceState(null, 1, null));
        this._marketplaceState = b0VarA;
        this.marketplaceState = i70.i.b(b0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MarketplaceController c() {
        return this.apiManager.getMarketplaceController();
    }

    public final p0<MarketplaceState> d() {
        return this.marketplaceState;
    }

    public final void e(Product product) {
        OffersSummary offersSummary;
        OffersSummary.BestOffer bestOffer;
        String shopId;
        if (!(product != null ? kotlin.jvm.internal.s.e(product.getMarketplaceProduct(), Boolean.TRUE) : false) || (offersSummary = product.getOffersSummary()) == null || (bestOffer = offersSummary.getBestOffer()) == null || (shopId = bestOffer.getShopId()) == null) {
            return;
        }
        f(shopId);
    }

    public final void f(String shopId) {
        kotlin.jvm.internal.s.i(shopId, "shopId");
        f70.k.d(this.coroutineScope, e1.b(), null, new a(shopId, null), 2, null);
    }
}
