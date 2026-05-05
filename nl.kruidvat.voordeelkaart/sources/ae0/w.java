package ae0;

import android.app.Application;
import androidx.view.C1387b;
import be0.CategoryPromotionsTabUiModel;
import be0.CategoryPromotionsUiModel;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsTab;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.ComponentController;
import com.ovolab.asw.consumer2.network.network.controller.GenericController;
import com.ovolab.asw.consumer2.network.network.controller.PromotionsController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: ProductListerTaxonomyViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0014\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0016\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0019J\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJE\u0010\"\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u0002060:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lae0/w;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Ll30/j0;", "C", "()V", "", "topComponentUid", "bottomComponentUid", "G", "(Ljava/lang/String;Ljava/lang/String;)V", "promotionId", "promotionName", "", "zeroIndex", "creativeSlotPrefix", "creativeName", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "K", "selectedTab", "E", "(Ljava/lang/String;)V", "index", m20.a.f49006c, "(Ljava/lang/String;I)V", "selectedCategoryName", "F", "A", "Ld80/b;", "trackingType", "J", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ld80/b;)V", "I", "c", "Landroid/app/Application;", "B", "()Landroid/app/Application;", "Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "d", "Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "promotionsController", "Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;", "e", "Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;", "genericController", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "f", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "componentsController", "Li70/b0;", "Lae0/v;", "g", "Li70/b0;", "_uiState", "Li70/p0;", "h", "Li70/p0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Li70/p0;", "uiState", "", "i", "Ljava/util/List;", "trackedPromotions", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PromotionsController promotionsController;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final GenericController genericController;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ComponentController componentsController;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<ProductListerTaxonomyUiState> _uiState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<ProductListerTaxonomyUiState> uiState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<String> trackedPromotions;

    /* JADX INFO: compiled from: ProductListerTaxonomyViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.ProductListerTaxonomyViewModel$getAvailableCategories$1", f = "ProductListerTaxonomyViewModel.kt", l = {170}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1995d;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x010a  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0142  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 375
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ae0.w.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ProductListerTaxonomyViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.ProductListerTaxonomyViewModel$getCategoriesForTab$1", f = "ProductListerTaxonomyViewModel.kt", l = {R.styleable.AppCompatTheme_toolbarStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1998b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f2000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f2001e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, int i11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f2000d = str;
            this.f2001e = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w.this.new b(this.f2000d, this.f2001e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:78:0x01c0  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 536
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ae0.w.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ProductListerTaxonomyViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.ProductListerTaxonomyViewModel$getPromotionsTabs$1", f = "ProductListerTaxonomyViewModel.kt", l = {R.styleable.AppCompatTheme_dialogTheme}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f2002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f2004c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f2006e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f2006e = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = w.this.new c(this.f2006e, continuation);
            cVar.f2004c = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object categoriesPromotions$default;
            Object value2;
            Object value3;
            Integer numD;
            Object value4;
            CategoriesPromotionsTab categoriesPromotionsTab;
            f70.o0 o0Var = (f70.o0) this.f2004c;
            Object objF = q30.b.f();
            int i11 = this.f2003b;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0 b0Var = w.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, ProductListerTaxonomyUiState.b((ProductListerTaxonomyUiState) value, true, null, null, 0, null, null, null, null, 0L, null, null, 2046, null)));
                String str = (String) KVApp.INSTANCE.a(w.this.getApp(), aa0.a.TaxonomyDefaultTab);
                if (str == null) {
                    i70.b0 b0Var2 = w.this._uiState;
                    do {
                        value2 = b0Var2.getValue();
                    } while (!b0Var2.d(value2, ProductListerTaxonomyUiState.b((ProductListerTaxonomyUiState) value2, false, null, null, 0, null, null, null, null, 0L, null, null, 2046, null)));
                    return l30.j0.f45804a;
                }
                PromotionsController promotionsController = w.this.promotionsController;
                this.f2004c = kotlin.coroutines.jvm.internal.l.a(o0Var);
                this.f2002a = kotlin.coroutines.jvm.internal.l.a(str);
                this.f2003b = 1;
                categoriesPromotions$default = PromotionsController.getCategoriesPromotions$default(promotionsController, "tabComponentContainer", str, "categoryComponentContainer", null, this, 8, null);
                if (categoriesPromotions$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                categoriesPromotions$default = obj;
            }
            ResponseApi responseApi = (ResponseApi) categoriesPromotions$default;
            String localizedUrlLink = null;
            if (responseApi.isSuccessful()) {
                CategoriesPromotionsResponse categoriesPromotionsResponse = (CategoriesPromotionsResponse) responseApi.getBody();
                List<CategoriesPromotionsTab> tabs = categoriesPromotionsResponse != null ? categoriesPromotionsResponse.getTabs() : null;
                String str2 = this.f2006e;
                int iIntValue = 0;
                if (tabs != null) {
                    Iterator<CategoriesPromotionsTab> it = tabs.iterator();
                    int i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i12 = -1;
                            break;
                        }
                        String localizedUrlLink2 = it.next().getLocalizedUrlLink();
                        if (kotlin.jvm.internal.s.e(localizedUrlLink2 != null ? x60.r.P(localizedUrlLink2, "/", "", false, 4, null) : null, str2)) {
                            break;
                        }
                        i12++;
                    }
                    numD = kotlin.coroutines.jvm.internal.b.d(i12);
                } else {
                    numD = null;
                }
                if (numD != null && numD.intValue() >= 0) {
                    iIntValue = numD.intValue();
                }
                int i13 = iIntValue;
                i70.b0 b0Var3 = w.this._uiState;
                do {
                    value4 = b0Var3.getValue();
                } while (!b0Var3.d(value4, ProductListerTaxonomyUiState.b((ProductListerTaxonomyUiState) value4, false, null, tabs, i13, null, null, null, null, 0L, null, null, 2034, null)));
                w wVar = w.this;
                if (tabs != null && (categoriesPromotionsTab = (CategoriesPromotionsTab) kotlin.collections.u.v0(tabs, i13)) != null) {
                    localizedUrlLink = categoriesPromotionsTab.getLocalizedUrlLink();
                }
                if (localizedUrlLink == null) {
                    localizedUrlLink = "";
                }
                wVar.D(localizedUrlLink, i13);
            } else {
                i70.b0 b0Var4 = w.this._uiState;
                do {
                    value3 = b0Var4.getValue();
                } while (!b0Var4.d(value3, ProductListerTaxonomyUiState.b((ProductListerTaxonomyUiState) value3, false, fa0.e.g(new Throwable("can't get tabs"), null, null, 3, null), null, 0, null, null, null, null, 0L, null, null, 2045, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListerTaxonomyViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.ProductListerTaxonomyViewModel$getScrollIndexByCategoryName$1", f = "ProductListerTaxonomyViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2007a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2009c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f2009c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w.this.new d(this.f2009c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List<CategoryPromotionsUiModel> listA;
            Object value;
            ProductListerTaxonomyUiState productListerTaxonomyUiState;
            int i11;
            q30.b.f();
            if (this.f2007a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            CategoryPromotionsTabUiModel categories = ((ProductListerTaxonomyUiState) w.this._uiState.getValue()).getCategories();
            if (categories == null || (listA = categories.a()) == null) {
                return l30.j0.f45804a;
            }
            i70.b0 b0Var = w.this._uiState;
            String str = this.f2009c;
            do {
                value = b0Var.getValue();
                productListerTaxonomyUiState = (ProductListerTaxonomyUiState) value;
                Iterator<CategoryPromotionsUiModel> it = listA.iterator();
                i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    if (x60.r.H(it.next().getCategory().getTitle(), str, true)) {
                        break;
                    }
                    i11++;
                }
            } while (!b0Var.d(value, ProductListerTaxonomyUiState.b(productListerTaxonomyUiState, false, null, null, 0, null, null, null, kotlin.coroutines.jvm.internal.b.d(i11), System.currentTimeMillis(), null, null, 1663, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListerTaxonomyViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.ProductListerTaxonomyViewModel$getTextComponents$1", f = "ProductListerTaxonomyViewModel.kt", l = {214, 216}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f2010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2011b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f2013d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f2014e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, String str2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f2013d = str;
            this.f2014e = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w.this.new e(this.f2013d, this.f2014e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005f, code lost:
        
            if (r0 == r9) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ae0.w.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Application app2) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        this.app = app2;
        KVApp.Companion companion = KVApp.INSTANCE;
        this.promotionsController = companion.getApis().getPromotionsController();
        this.genericController = companion.getApis().getGenericController();
        this.componentsController = companion.getApis().getComponentController();
        i70.b0<ProductListerTaxonomyUiState> b0VarA = i70.r0.a(new ProductListerTaxonomyUiState(false, null, null, 0, null, null, null, null, 0L, null, null, 2047, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.trackedPromotions = new ArrayList();
        String str = (String) companion.a(app2, aa0.a.TaxonomyFreeShippingTextBanner);
        str = str == null ? "" : str;
        String str2 = (String) companion.a(app2, aa0.a.TaxonomyBottomTextBanner);
        G(str, str2 != null ? str2 : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new a(null), 2, null);
    }

    private final void G(String topComponentUid, String bottomComponentUid) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new e(bottomComponentUid, topComponentUid, null), 2, null);
    }

    private final void K(String promotionId, String promotionName, int zeroIndex, String creativeSlotPrefix, String creativeName) {
        d80.a.f23479a.k(promotionId, promotionName, zeroIndex, creativeSlotPrefix, creativeName);
    }

    private final void L(String promotionId, String promotionName, int zeroIndex, String creativeSlotPrefix, String creativeName) {
        List<String> list = this.trackedPromotions;
        int i11 = zeroIndex + 1;
        Locale locale = Locale.ROOT;
        String lowerCase = ("_" + i11).toLowerCase(locale);
        kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
        if (list.contains(creativeSlotPrefix + lowerCase)) {
            return;
        }
        d80.a aVar = d80.a.f23479a;
        String lowerCase2 = creativeSlotPrefix.toLowerCase(locale);
        kotlin.jvm.internal.s.h(lowerCase2, "toLowerCase(...)");
        aVar.m(promotionId, promotionName, zeroIndex, lowerCase2, creativeName);
        List<String> list2 = this.trackedPromotions;
        String lowerCase3 = ("_" + i11).toLowerCase(locale);
        kotlin.jvm.internal.s.h(lowerCase3, "toLowerCase(...)");
        list2.add(creativeSlotPrefix + lowerCase3);
    }

    public final void A() {
        ProductListerTaxonomyUiState value;
        i70.b0<ProductListerTaxonomyUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, ProductListerTaxonomyUiState.b(value, false, null, null, 0, null, null, null, null, System.currentTimeMillis(), null, null, 1663, null)));
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final Application getApp() {
        return this.app;
    }

    public final void D(String selectedTab, int index) {
        kotlin.jvm.internal.s.i(selectedTab, "selectedTab");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new b(selectedTab, index, null), 2, null);
    }

    public final void E(String selectedTab) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new c(selectedTab, null), 2, null);
    }

    public final void F(String selectedCategoryName) {
        kotlin.jvm.internal.s.i(selectedCategoryName, "selectedCategoryName");
        f70.k.d(androidx.view.e1.a(this), null, null, new d(selectedCategoryName, null), 3, null);
    }

    public final i70.p0<ProductListerTaxonomyUiState> H() {
        return this.uiState;
    }

    public final void I() {
        this.trackedPromotions.clear();
    }

    public final void J(String promotionId, String promotionName, int zeroIndex, String creativeSlotPrefix, String creativeName, d80.b trackingType) {
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        kotlin.jvm.internal.s.i(trackingType, "trackingType");
        if (trackingType == d80.b.VIEW) {
            L(promotionId, promotionName, zeroIndex, creativeSlotPrefix, creativeName);
        } else {
            K(promotionId, promotionName, zeroIndex, creativeSlotPrefix, creativeName);
        }
    }
}
