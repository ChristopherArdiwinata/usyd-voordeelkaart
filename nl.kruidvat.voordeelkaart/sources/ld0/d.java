package ld0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.extension.ValueExtKt;
import com.ovolab.asw.consumer2.network.model.product.Facet;
import com.ovolab.asw.consumer2.network.model.product.ProductSearch;
import com.ovolab.asw.consumer2.network.model.product.Value;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.k;
import f70.o0;
import i70.b0;
import i70.g;
import i70.i;
import i70.p0;
import i70.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.v;
import na0.SearchParams;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.model.PLPType;
import u80.FilterItemListEvent;
import z30.p;

/* JADX INFO: compiled from: ProductFiltersUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001'B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u0016J\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001cJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020&0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010(R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\u001f028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R#\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u0001068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0014\u0010A\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lld0/d;", "", "Lf70/o0;", "coroutineScope", "Lnl/kruidvat/customer/model/PLPType;", "plpType", "<init>", "(Lf70/o0;Lnl/kruidvat/customer/model/PLPType;)V", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "searchResults", "Ll30/j0;", "r", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;)V", "Lna0/d0;", "searchParams", "g", "(Lna0/d0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/Value;", "facetValue", "Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "facet", "q", "(Lcom/ovolab/asw/consumer2/network/model/product/Value;Lcom/ovolab/asw/consumer2/network/model/product/Facet;)V", "k", "()Lna0/d0;", "o", "(Lna0/d0;)V", "n", "(Lcom/ovolab/asw/consumer2/network/model/product/Facet;)V", "p", "m", "", "brandFacet", "l", "(Ljava/lang/String;)V", "a", "Lnl/kruidvat/customer/model/PLPType;", "Li70/b0;", "Lld0/b;", "b", "Li70/b0;", "_productFiltersUiState", "Li70/p0;", "c", "Li70/p0;", "i", "()Li70/p0;", "productFiltersUiState", "d", "_currentSearchParams", "", "e", "Ljava/util/List;", "hiddenFacetCodes", "", "f", "Ll30/m;", "()Ljava/util/List;", "facetsWithDetails", "Lu80/a;", "Lu80/a;", "lastFilterItemListEvent", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "h", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "productController", "Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "j", "()Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "purchasedController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f48057i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final PLPType plpType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b0<ProductFiltersUiState> _productFiltersUiState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0<ProductFiltersUiState> productFiltersUiState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b0<SearchParams> _currentSearchParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<String> hiddenFacetCodes;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final m facetsWithDetails;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private FilterItemListEvent lastFilterItemListEvent;

    /* JADX INFO: compiled from: ProductFiltersUseCase.kt */
    @f(c = "nl.kruidvat.customer.app.ui.plp.flter.ProductFiltersUseCase$2", f = "ProductFiltersUseCase.kt", l = {50}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48065a;

        /* JADX INFO: renamed from: ld0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProductFiltersUseCase.kt */
        @f(c = "nl.kruidvat.customer.app.ui.plp.flter.ProductFiltersUseCase$2$1", f = "ProductFiltersUseCase.kt", l = {R.styleable.AppCompatTheme_colorBackgroundFloating}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/d0;", "searchParams", "Ll30/j0;", "<anonymous>", "(Lna0/d0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0700a extends kotlin.coroutines.jvm.internal.m implements p<SearchParams, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f48067a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f48068b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f48069c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0700a(d dVar, Continuation<? super C0700a> continuation) {
                super(2, continuation);
                this.f48069c = dVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SearchParams searchParams, Continuation<? super j0> continuation) {
                return ((C0700a) create(searchParams, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0700a c0700a = new C0700a(this.f48069c, continuation);
                c0700a.f48068b = obj;
                return c0700a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                SearchParams searchParams = (SearchParams) this.f48068b;
                Object objF = q30.b.f();
                int i11 = this.f48067a;
                if (i11 == 0) {
                    v.b(obj);
                    d dVar = this.f48069c;
                    this.f48068b = l.a(searchParams);
                    this.f48067a = 1;
                    obj = dVar.g(searchParams, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                ProductSearch productSearch = (ProductSearch) obj;
                if (productSearch != null) {
                    this.f48069c.r(productSearch);
                }
                return j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f48065a;
            if (i11 == 0) {
                v.b(obj);
                g gVarA = i.A(d.this._currentSearchParams);
                C0700a c0700a = new C0700a(d.this, null);
                this.f48065a = 1;
                if (i.j(gVarA, c0700a, this) == objF) {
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

    /* JADX INFO: compiled from: ProductFiltersUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48070a;

        static {
            int[] iArr = new int[PLPType.values().length];
            try {
                iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f48070a = iArr;
        }
    }

    /* JADX INFO: renamed from: ld0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ProductFiltersUseCase.kt */
    @f(c = "nl.kruidvat.customer.app.ui.plp.flter.ProductFiltersUseCase", f = "ProductFiltersUseCase.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMinor, 137}, m = "getFiltersSearch", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0701d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f48071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f48072b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f48074d;

        C0701d(Continuation<? super C0701d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f48072b = obj;
            this.f48074d |= Integer.MIN_VALUE;
            return d.this.g(null, this);
        }
    }

    public d(o0 coroutineScope, PLPType plpType) {
        s.i(coroutineScope, "coroutineScope");
        s.i(plpType, "plpType");
        this.plpType = plpType;
        b0<ProductFiltersUiState> b0VarA = r0.a(new ProductFiltersUiState(false, null, null, null, false, false, null, 0, null, false, false, false, false, null, 16383, null));
        this._productFiltersUiState = b0VarA;
        this.productFiltersUiState = i.b(b0VarA);
        this._currentSearchParams = r0.a(null);
        this.hiddenFacetCodes = new ArrayList();
        this.facetsWithDetails = n.b(new z30.a() { // from class: ld0.c
            @Override // z30.a
            public final Object invoke() {
                return d.e();
            }
        });
        List list = (List) KVApp.INSTANCE.get().E(aa0.a.HiddenFacets);
        if (list != null) {
            this.hiddenFacetCodes.addAll(list);
        }
        k.d(coroutineScope, null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e() {
        return (List) KVApp.INSTANCE.get().E(aa0.a.PLPFilterMenuFacetCodesToNavigate);
    }

    private final List<String> f() {
        return (List) this.facetsWithDetails.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009d, code lost:
    
        if (r15 == r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d4, code lost:
    
        if (r15 == r0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(na0.SearchParams r14, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.product.ProductSearch> r15) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ld0.d.g(na0.d0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final ProductController h() {
        return KVApp.INSTANCE.getApis().getProductController();
    }

    private final PurchasedProductsController j() {
        return KVApp.INSTANCE.getApis().getPurchasedProductsController();
    }

    private final void q(Value facetValue, Facet facet) {
        boolean zE = s.e(facetValue.getSelected(), Boolean.TRUE);
        boolean z11 = !zE;
        String name = facet.getName();
        if (name == null) {
            name = "";
        }
        String name2 = facetValue.getName();
        String str = name2 != null ? name2 : "";
        Integer count = facetValue.getCount();
        if (count == null || zE) {
            count = null;
        }
        FilterItemListEvent filterItemListEvent = new FilterItemListEvent(name, str, z11, count);
        if (zE) {
            this.lastFilterItemListEvent = filterItemListEvent;
        } else {
            e90.a.f25306a.a(filterItemListEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(com.ovolab.asw.consumer2.network.model.product.ProductSearch r29) {
        /*
            Method dump skipped, instruction units count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ld0.d.r(com.ovolab.asw.consumer2.network.model.product.ProductSearch):void");
    }

    public final p0<ProductFiltersUiState> i() {
        return this.productFiltersUiState;
    }

    public final SearchParams k() {
        return this._currentSearchParams.getValue();
    }

    public final void l(String brandFacet) {
        s.i(brandFacet, "brandFacet");
        this.hiddenFacetCodes.add(brandFacet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v2 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final void m(com.ovolab.asw.consumer2.network.model.product.Facet r20) {
        /*
            r19 = this;
            java.lang.String r0 = "facet"
            r1 = r20
            kotlin.jvm.internal.s.i(r1, r0)
            r0 = r19
            i70.b0<na0.d0> r2 = r0._currentSearchParams
        Lb:
            java.lang.Object r3 = r2.getValue()
            r4 = r3
            na0.d0 r4 = (na0.SearchParams) r4
            r5 = 0
            if (r4 == 0) goto L77
            java.lang.String r6 = r4.getQuery()
            if (r6 == 0) goto L6c
            java.lang.String r7 = ":"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            r10 = 6
            r11 = 0
            r8 = 0
            r9 = 0
            java.util.List r6 = x60.r.P0(r6, r7, r8, r9, r10, r11)
            if (r6 == 0) goto L6c
            r7 = 2
            java.util.List r6 = kotlin.collections.u.g0(r6, r7)
            if (r6 == 0) goto L6c
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L3b:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L56
            java.lang.Object r8 = r6.next()
            r9 = r8
            java.util.List r9 = (java.util.List) r9
            java.lang.String r10 = r1.getCode()
            boolean r9 = kotlin.collections.u.h0(r9, r10)
            if (r9 != 0) goto L3b
            r7.add(r8)
            goto L3b
        L56:
            java.util.List r10 = kotlin.collections.u.A(r7)
            if (r10 == 0) goto L6c
            r17 = 62
            r18 = 0
            java.lang.String r11 = ":"
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            java.lang.String r5 = kotlin.collections.u.C0(r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L6c:
            r7 = r5
            r9 = 11
            r10 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            na0.d0 r5 = na0.SearchParams.e(r4, r5, r6, r7, r8, r9, r10)
        L77:
            boolean r3 = r2.d(r3, r5)
            if (r3 == 0) goto Lb
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ld0.d.m(com.ovolab.asw.consumer2.network.model.product.Facet):void");
    }

    public final void n(Facet facet) {
        ProductFiltersUiState value;
        ProductFiltersUiState productFiltersUiState;
        b0<ProductFiltersUiState> b0Var = this._productFiltersUiState;
        do {
            value = b0Var.getValue();
            productFiltersUiState = value;
        } while (!b0Var.d(value, productFiltersUiState.a((393 & 1) != 0 ? productFiltersUiState.isLoading : false, (393 & 2) != 0 ? productFiltersUiState.filters : null, (393 & 4) != 0 ? productFiltersUiState.sorts : null, (393 & 8) != 0 ? productFiltersUiState.detailFacetCode : facet != null ? facet.getCode() : null, (393 & 16) != 0 ? productFiltersUiState.showResetAllButton : false, (393 & 32) != 0 ? productFiltersUiState.showResetDetailsButton : false, (393 & 64) != 0 ? productFiltersUiState.productsCount : null, (393 & 128) != 0 ? productFiltersUiState.expandedFiltersIndexes : 0, (393 & 256) != 0 ? productFiltersUiState.promoQuickFilter : null, (393 & 512) != 0 ? productFiltersUiState.showPromoQuickFilter : false, (393 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? productFiltersUiState.isPromoQuickFilterActive : false, (393 & 2048) != 0 ? productFiltersUiState.showBrandQuickFilter : false, (393 & 4096) != 0 ? productFiltersUiState.isBrandQuickFilterActive : false, (393 & 8192) != 0 ? productFiltersUiState.brandValueFacets : null)));
    }

    public final void o(SearchParams searchParams) {
        s.i(searchParams, "searchParams");
        this._currentSearchParams.setValue(searchParams);
    }

    public final void p(Value facetValue, Facet facet) {
        SearchParams value;
        SearchParams searchParams;
        s.i(facetValue, "facetValue");
        s.i(facet, "facet");
        q(facetValue, facet);
        b0<SearchParams> b0Var = this._currentSearchParams;
        do {
            value = b0Var.getValue();
            searchParams = value;
        } while (!b0Var.d(value, searchParams != null ? SearchParams.e(searchParams, null, null, ValueExtKt.getQueryValue(facetValue), null, 11, null) : null));
    }
}
