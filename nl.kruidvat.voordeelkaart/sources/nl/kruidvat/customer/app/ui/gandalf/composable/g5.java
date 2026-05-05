package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.criteo.model.CriteoPlacementDetail;
import da0.CartUpdate;
import da0.QuantityUpdate;
import ie0.ProductUiState;
import java.util.List;
import kd0.CriteoBeacon;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ProductsCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a§\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2 \b\u0002\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00110\u000f2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u000f2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u000f2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\u001a\b\u0002\u0010!\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u001fH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006%²\u0006\u000e\u0010$\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "Lie0/e0;", "products", "", OTUXParamsKeys.OT_UX_TITLE, "buttonText", "", "showIndex", "showWishlist", "Ll6/i;", "titlePadding", "Lg80/c;", "listId", "Lkotlin/Function1;", "Lda0/f;", "Ll30/j0;", "onUpdateCart", "Lkotlin/Function3;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "", "onToggleWishlist", "onOpenProduct", "Lda0/k;", "onOrderWarning", "Lkotlin/Function0;", "onFastlaneInfoClick", "onAddNote", "onClickUrl", "onOpenMore", "Lkotlin/Function2;", "Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "onViewBeacon", "n", "(Lo4/m;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZFLg80/c;Lz30/l;Lz30/q;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/p;Lz3/q;III)V", "isVisible", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g5 {

    /* JADX INFO: compiled from: ProductsCarouselComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.ProductsCarouselComposableKt$ProductsCarouselComposable$6$2$1$1$1", f = "ProductsCarouselComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f53443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Product f53444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f53445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g80.c f53446e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ProductUiState f53447f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.p<CriteoPlacementDetail, String, l30.j0> f53448g;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.gandalf.composable.g5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProductsCarouselComposable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.ProductsCarouselComposableKt$ProductsCarouselComposable$6$2$1$1$1$1", f = "ProductsCarouselComposable.kt", l = {127}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0831a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f53449a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ProductUiState f53450b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.p<CriteoPlacementDetail, String, l30.j0> f53451c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0831a(ProductUiState productUiState, z30.p<? super CriteoPlacementDetail, ? super String, l30.j0> pVar, Continuation<? super C0831a> continuation) {
                super(2, continuation);
                this.f53450b = productUiState;
                this.f53451c = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C0831a(this.f53450b, this.f53451c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((C0831a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f53449a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    this.f53449a = 1;
                    if (f70.y0.b(1000L, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                CriteoBeacon criteoBeacon = this.f53450b.getCriteoBeacon();
                CriteoPlacementDetail placementDetail = criteoBeacon != null ? criteoBeacon.getPlacementDetail() : null;
                CriteoBeacon criteoBeacon2 = this.f53450b.getCriteoBeacon();
                l30.s sVarA = l30.z.a(placementDetail, criteoBeacon2 != null ? criteoBeacon2.getOnViewBeacon() : null);
                z30.p<CriteoPlacementDetail, String, l30.j0> pVar = this.f53451c;
                Object objC = sVarA.c();
                Object objD = sVarA.d();
                if (objC != null && objD != null) {
                    pVar.invoke((CriteoPlacementDetail) objC, (String) objD);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Product product, int i11, g80.c cVar, ProductUiState productUiState, z30.p<? super CriteoPlacementDetail, ? super String, l30.j0> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53444c = product;
            this.f53445d = i11;
            this.f53446e = cVar;
            this.f53447f = productUiState;
            this.f53448g = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f53444c, this.f53445d, this.f53446e, this.f53447f, this.f53448g, continuation);
            aVar.f53443b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            f70.o0 o0Var = (f70.o0) this.f53443b;
            q30.b.f();
            if (this.f53442a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e90.a.f25306a.a(new v80.d(this.f53444c, kotlin.coroutines.jvm.internal.b.d(this.f53445d), this.f53446e, null, null, 24, null));
            f70.k.d(o0Var, null, null, new C0831a(this.f53447f, this.f53448g, null), 3, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(z30.q qVar, Product product, int i11, g80.c cVar) {
        qVar.invoke(product, Integer.valueOf(i11), cVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(z30.l lVar, Product product) {
        lVar.invoke(product);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(o4.m mVar, List list, String str, String str2, boolean z11, boolean z12, float f11, g80.c cVar, z30.l lVar, z30.q qVar, z30.l lVar2, z30.l lVar3, z30.a aVar, z30.l lVar4, z30.l lVar5, z30.a aVar2, z30.p pVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        n(mVar, list, str, str2, z11, z12, f11, cVar, lVar, qVar, lVar2, lVar3, aVar, lVar4, lVar5, aVar2, pVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:362:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r98, final java.util.List<ie0.ProductUiState> r99, java.lang.String r100, java.lang.String r101, boolean r102, boolean r103, float r104, final g80.c r105, final z30.l<? super da0.CartUpdate, l30.j0> r106, z30.q<? super com.ovolab.asw.consumer2.network.model.product.Product, ? super java.lang.Integer, ? super g80.c, l30.j0> r107, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r108, final z30.l<? super da0.OrderWarning, l30.j0> r109, z30.a<l30.j0> r110, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r111, final z30.l<? super java.lang.String, l30.j0> r112, z30.a<l30.j0> r113, z30.p<? super com.ovolab.criteo.model.CriteoPlacementDetail, ? super java.lang.String, l30.j0> r114, kotlin.InterfaceC3901q r115, final int r116, final int r117, final int r118) {
        /*
            Method dump skipped, instruction units count: 2486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.g5.n(o4.m, java.util.List, java.lang.String, java.lang.String, boolean, boolean, float, g80.c, z30.l, z30.q, z30.l, z30.l, z30.a, z30.l, z30.l, z30.a, z30.p, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(Product product, int i11, g80.c cVar) {
        kotlin.jvm.internal.s.i(product, "<unused var>");
        kotlin.jvm.internal.s.i(cVar, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(CriteoPlacementDetail criteoPlacementDetail, String str) {
        kotlin.jvm.internal.s.i(criteoPlacementDetail, "<unused var>");
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(o4.m mVar, List list, String str, String str2, boolean z11, boolean z12, float f11, g80.c cVar, z30.l lVar, z30.q qVar, z30.l lVar2, z30.l lVar3, z30.a aVar, z30.l lVar4, z30.l lVar5, z30.a aVar2, z30.p pVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        n(mVar, list, str, str2, z11, z12, f11, cVar, lVar, qVar, lVar2, lVar3, aVar, lVar4, lVar5, aVar2, pVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    private static final boolean u(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void v(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        v(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(Product product, int i11, g80.c cVar, z30.l lVar) {
        d80.a.f23479a.d(new v80.c(product, Integer.valueOf(i11), cVar, null, null, null, 56, null));
        lVar.invoke(product);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(z30.l lVar, Product product, int i11, g80.c cVar, QuantityUpdate it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(new CartUpdate(product, Integer.valueOf(i11), cVar, it));
        return l30.j0.f45804a;
    }
}
