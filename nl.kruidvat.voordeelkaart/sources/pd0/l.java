package pd0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.Product;
import da0.CartUpdate;
import da0.QuantityUpdate;
import f70.o0;
import java.util.List;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: PromotedProductsCarouselComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aã\u0001\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u001e\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "Lie0/e0;", "products", "", OTUXParamsKeys.OT_UX_TITLE, "", "showWishlist", "Lg80/c;", "listId", "Lkotlin/Function1;", "Lda0/f;", "Ll30/j0;", "onUpdateCart", "Lkotlin/Function3;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "", "onToggleWishlist", "onOpenProduct", "Lda0/k;", "onOrderWarning", "Lkotlin/Function0;", "onFastlaneInfoClick", "onAddNote", "onAllPromotionsClick", "onClickUrl", "g", "(Lo4/m;Ljava/util/List;Ljava/lang/String;ZLg80/c;Lz30/l;Lz30/q;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz3/q;III)V", "isVisible", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: PromotedProductsCarouselComponent.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.composable.PromotedProductsCarouselComponentKt$PromotedProductsCarouselComponent$1$1$1$1$1", f = "PromotedProductsCarouselComponent.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f61399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f61400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g80.c f61401d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Product product, int i11, g80.c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f61399b = product;
            this.f61400c = i11;
            this.f61401d = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f61399b, this.f61400c, this.f61401d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f61398a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            e90.a.f25306a.a(new v80.d(this.f61399b, kotlin.coroutines.jvm.internal.b.d(this.f61400c), this.f61401d, null, null, 24, null));
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(o4.m r54, final java.util.List<ie0.ProductUiState> r55, final java.lang.String r56, boolean r57, final g80.c r58, final z30.l<? super da0.CartUpdate, l30.j0> r59, final z30.q<? super com.ovolab.asw.consumer2.network.model.product.Product, ? super java.lang.Integer, ? super g80.c, l30.j0> r60, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r61, final z30.l<? super da0.OrderWarning, l30.j0> r62, final z30.a<l30.j0> r63, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r64, final z30.a<l30.j0> r65, final z30.l<? super java.lang.String, l30.j0> r66, kotlin.InterfaceC3901q r67, final int r68, final int r69, final int r70) {
        /*
            Method dump skipped, instruction units count: 1956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pd0.l.g(o4.m, java.util.List, java.lang.String, boolean, g80.c, z30.l, z30.q, z30.l, z30.l, z30.a, z30.l, z30.a, z30.l, z3.q, int, int, int):void");
    }

    private static final boolean h(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void i(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        i(interfaceC3848i2, z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(Product product, int i11, g80.c cVar, z30.l lVar) {
        d80.a.f23479a.d(new v80.c(product, Integer.valueOf(i11), cVar, null, null, null, 56, null));
        lVar.invoke(product);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(z30.l lVar, Product product, int i11, g80.c cVar, QuantityUpdate it) {
        s.i(it, "it");
        lVar.invoke(new CartUpdate(product, Integer.valueOf(i11), cVar, it));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(q qVar, Product product, int i11, g80.c cVar) {
        qVar.invoke(product, Integer.valueOf(i11), cVar);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(z30.l lVar, Product product) {
        lVar.invoke(product);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(o4.m mVar, List list, String str, boolean z11, g80.c cVar, z30.l lVar, q qVar, z30.l lVar2, z30.l lVar3, z30.a aVar, z30.l lVar4, z30.a aVar2, z30.l lVar5, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        g(mVar, list, str, z11, cVar, lVar, qVar, lVar2, lVar3, aVar, lVar4, aVar2, lVar5, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }
}
