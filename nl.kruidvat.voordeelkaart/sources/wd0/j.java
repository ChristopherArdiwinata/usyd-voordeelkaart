package wd0;

import android.app.Application;
import androidx.view.AbstractC1396f0;
import androidx.view.C1408o;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import f70.b2;
import f70.k;
import f70.o0;
import gk0.y;
import i70.b0;
import i70.p0;
import i70.r0;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import z30.p;

/* JADX INFO: compiled from: SearchByScanViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020$0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+RT\u00101\u001aB\u0012\u0004\u0012\u00020\r\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u00060-j \u0012\u0004\u0012\u00020\r\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lwd0/j;", "Lpa0/c;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Lgk0/y;", "response", "Ll30/j0;", "M", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;)V", "", "code", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljava/lang/String;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()V", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "g", "Ll30/m;", "I", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "productController", "Li70/b0;", "Lwd0/h;", "h", "Li70/b0;", "_uiState", "Li70/p0;", "i", "Li70/p0;", "J", "()Li70/p0;", "uiState", "", "j", "_torchState", "Landroidx/lifecycle/f0;", "k", "Landroidx/lifecycle/f0;", "getTorchState", "()Landroidx/lifecycle/f0;", "torchState", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "l", "Ljava/util/HashMap;", "productCache", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends pa0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final m productController;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b0<SearchByScanState> _uiState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p0<SearchByScanState> uiState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<Boolean> _torchState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1396f0<Boolean> torchState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, ResponseApi<Product, y<Product>>> productCache;

    /* JADX INFO: compiled from: SearchByScanViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.search.SearchByScanViewModel$searchByCode$2", f = "SearchByScanViewModel.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f84089a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f84091c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f84091c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return j.this.new a(this.f84091c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object objF = q30.b.f();
            int i11 = this.f84089a;
            if (i11 == 0) {
                v.b(obj);
                ProductController productControllerI = j.this.I();
                String str = this.f84091c;
                this.f84089a = 1;
                aVar = this;
                obj = ProductController.getProductDetailForEan$default(productControllerI, str, null, aVar, 2, null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                aVar = this;
            }
            ResponseApi responseApi = (ResponseApi) obj;
            j.this.productCache.put(aVar.f84091c, responseApi);
            j.this.M(responseApi);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Application application) {
        super(application);
        s.i(application, "application");
        this.productController = n.b(new z30.a() { // from class: wd0.i
            @Override // z30.a
            public final Object invoke() {
                return j.K();
            }
        });
        b0<SearchByScanState> b0VarA = r0.a(new SearchByScanState(false, null, null, null, 15, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        b0<Boolean> b0VarA2 = r0.a(Boolean.FALSE);
        this._torchState = b0VarA2;
        this.torchState = C1408o.c(b0VarA2, null, 0L, 3, null);
        this.productCache = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductController I() {
        return (ProductController) this.productController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductController K() {
        return KVApp.INSTANCE.getApis().getProductController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(ResponseApi<Product, y<Product>> response) {
        String formattedErrorBody;
        y response2;
        boolean z11 = (response.isSuccessful() || (response2 = response.getResponse()) == null || response2.b() != 400) ? false : true;
        b0<SearchByScanState> b0Var = this._uiState;
        Product body = response.getBody();
        if (body == null || !response.isSuccessful()) {
            body = null;
        }
        if (z11) {
            formattedErrorBody = ((KVApp) t()).getString(nl.kruidvat.voordeelkaart.R.string.search_scan_error_title);
        } else {
            formattedErrorBody = !response.isSuccessful() ? response.getFormattedErrorBody() : null;
        }
        b0Var.setValue(new SearchByScanState(false, formattedErrorBody, z11 ? ((KVApp) t()).getString(nl.kruidvat.voordeelkaart.R.string.search_scan_error_text) : null, body));
    }

    public final void H() {
        this._uiState.setValue(new SearchByScanState(false, null, null, null, 15, null));
    }

    public final p0<SearchByScanState> J() {
        return this.uiState;
    }

    public final void L(String code) {
        s.i(code, "code");
        this._uiState.setValue(new SearchByScanState(true, null, null, null, 14, null));
        ResponseApi<Product, y<Product>> responseApi = this.productCache.get(code);
        if (responseApi != null) {
            M(responseApi);
            return;
        }
        b2 job = getJob();
        if (job != null) {
            b2.a.a(job, null, 1, null);
        }
        C(k.d(e1.a(this), f70.e1.b(), null, new a(code, null), 2, null));
    }
}
