package zb0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import com.ovolab.aswgandalf.model.GandalfAdditionalInformation;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfExtendedProductCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfPageProperty;
import com.ovolab.aswgandalf.model.GandalfProductsAdditionalInformation;
import com.ovolab.aswgandalf.model.GandalfTemplate;
import da0.CartUpdate;
import ie0.ProductUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import na0.GandalfUIState;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Á\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001I\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+J\u001f\u00100\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u001c¢\u0006\u0004\b2\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001a0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020R0M8\u0006¢\u0006\f\n\u0004\bV\u0010O\u001a\u0004\bW\u0010XR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020Z0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010TR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020Z0M8\u0006¢\u0006\f\n\u0004\b]\u0010O\u001a\u0004\b^\u0010XR\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020a0`8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR#\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020l0k0`8\u0006¢\u0006\f\n\u0004\bm\u0010c\u001a\u0004\bn\u0010eR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020p0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010TR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020p0M8\u0006¢\u0006\f\n\u0004\bs\u0010O\u001a\u0004\bt\u0010X¨\u0006v"}, d2 = {"Lzb0/n2;", "Landroidx/lifecycle/d1;", "Landroid/content/Context;", "context", "", "pageUrl", "Lie0/z;", "loyaltyUseCase", "Lie0/u;", "digitalSavingsUseCase", "Lcom/ovolab/aswgandalf/repository/e;", "gandalfRepository", "Lna0/f;", "cartRepository", "Lna0/l0;", "wishlistRepository", "Lna0/r;", "marketplaceRepository", "Lna0/u;", "notifyProductsRepository", "Lna0/k;", "configurationsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lie0/z;Lie0/u;Lcom/ovolab/aswgandalf/repository/e;Lna0/f;Lna0/l0;Lna0/r;Lna0/u;Lna0/k;Lnl/kruidvat/customer/app/core/c;)V", "Lna0/q;", "gandalf", "Ll30/j0;", "Q", "(Lna0/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O", "(Lna0/q;)V", "accountId", "Lcom/ovolab/aswgandalf/model/GandalfPageProperty;", "gandalfPageProperties", "Lf70/b2;", "M", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfPageProperty;)Lf70/b2;", "url", "E", "(Ljava/lang/String;)V", "N", "()V", "Lda0/f;", "cartUpdate", "Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "info", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lda0/f;Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;)V", "F", "b", "Ljava/lang/String;", "c", "Lie0/z;", "d", "Lie0/u;", "I", "()Lie0/u;", "e", "Lcom/ovolab/aswgandalf/repository/e;", "f", "Lna0/f;", "g", "Lna0/l0;", "h", "Lna0/r;", "i", "Lna0/u;", "j", "Lna0/k;", "k", "Lnl/kruidvat/customer/app/core/c;", "zb0/n2$e", "l", "Lzb0/n2$e;", "digitalSavingsRepository", "Li70/p0;", "m", "Li70/p0;", "_gandalfState", "Li70/b0;", "Lzb0/l2;", "n", "Li70/b0;", "_campaignUiState", "o", "G", "()Li70/p0;", "campaignUiState", "Lzb0/s1;", "p", "_overviewUiState", "q", "J", "overviewUiState", "Li70/g;", "Lcom/ovolab/aswgandalf/model/GandalfTemplate;", "r", "Li70/g;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Li70/g;", "startDestination", "Lie0/i0;", "x", "Lie0/i0;", "productUseCase", "", "Lie0/e0;", "y", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "digitalSavingsProductsState", "Lzb0/u1;", "A", "_productsDetailsState", "B", "K", "productDetailsState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n2 extends androidx.view.d1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.b0<DigitalSavingsProductDetailsState> _productsDetailsState;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final i70.p0<DigitalSavingsProductDetailsState> productDetailsState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String pageUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ie0.z loyaltyUseCase;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ie0.u digitalSavingsUseCase;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.ovolab.aswgandalf.repository.e gandalfRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final na0.l0 wishlistRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final na0.r marketplaceRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.u notifyProductsRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final e digitalSavingsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<GandalfUIState> _gandalfState;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<DigitalSavingsUiState> _campaignUiState;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<DigitalSavingsUiState> campaignUiState;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<DigitalSavingsOverviewUiState> _overviewUiState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<DigitalSavingsOverviewUiState> overviewUiState;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final i70.g<GandalfTemplate> startDestination;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final ie0.i0 productUseCase;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<ProductUiState>> digitalSavingsProductsState;

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$1", f = "DigitalSavingsViewModel.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92717a;

        /* JADX INFO: renamed from: zb0.n2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$1$1", f = "DigitalSavingsViewModel.kt", l = {R.styleable.AppCompatTheme_windowFixedWidthMinor}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/q;", "gandalf", "Ll30/j0;", "<anonymous>", "(Lna0/q;)V"}, k = 3, mv = {2, 2, 0})
        static final class C1347a extends kotlin.coroutines.jvm.internal.m implements z30.p<GandalfUIState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f92719a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f92720b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ n2 f92721c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1347a(n2 n2Var, Continuation<? super C1347a> continuation) {
                super(2, continuation);
                this.f92721c = n2Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(GandalfUIState gandalfUIState, Continuation<? super l30.j0> continuation) {
                return ((C1347a) create(gandalfUIState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C1347a c1347a = new C1347a(this.f92721c, continuation);
                c1347a.f92720b = obj;
                return c1347a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                GandalfUIState gandalfUIState = (GandalfUIState) this.f92720b;
                Object objF = q30.b.f();
                int i11 = this.f92719a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    GandalfPageProperty pageProperties = gandalfUIState.getPageProperties();
                    String template = pageProperties != null ? pageProperties.getTemplate() : null;
                    if (kotlin.jvm.internal.s.e(template, GandalfTemplate.DIGITAL_SAVINGS_CAMPAIGN.getCode())) {
                        this.f92721c.O(gandalfUIState);
                    } else if (kotlin.jvm.internal.s.e(template, GandalfTemplate.DIGITAL_SAVINGS_OVERVIEW.getCode())) {
                        n2 n2Var = this.f92721c;
                        this.f92720b = kotlin.coroutines.jvm.internal.l.a(gandalfUIState);
                        this.f92719a = 1;
                        if (n2Var.Q(gandalfUIState, this) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return n2.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f92717a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0 p0Var = n2.this._gandalfState;
                C1347a c1347a = new C1347a(n2.this, null);
                this.f92717a = 1;
                if (i70.i.j(p0Var, c1347a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$2", f = "DigitalSavingsViewModel.kt", l = {162}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92722a;

        /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$2$2", f = "DigitalSavingsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lna0/q;", "gandalf", "Lna0/h;", "cartState", "", "<anonymous>", "(Lna0/q;Lna0/h;)I"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<GandalfUIState, na0.h, Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f92724a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f92725b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f92726c;

            a(Continuation<? super a> continuation) {
                super(3, continuation);
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(GandalfUIState gandalfUIState, na0.h hVar, Continuation<? super Integer> continuation) {
                a aVar = new a(continuation);
                aVar.f92725b = gandalfUIState;
                aVar.f92726c = hVar;
                return aVar.invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                List<GandalfProductsAdditionalInformation> gandalfProductsAdditionalInformation;
                Object next;
                CartPromotion cartPromotion;
                Integer approvedQuantity;
                List<CartPromotion> appliedPromotions;
                Object next2;
                GandalfUIState gandalfUIState = (GandalfUIState) this.f92725b;
                na0.h hVar = (na0.h) this.f92726c;
                q30.b.f();
                if (this.f92724a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                Cart cart = hVar.getCart();
                List<OrderEntry> entries = cart != null ? cart.getEntries() : null;
                if (entries == null || entries.isEmpty()) {
                    entries = null;
                }
                int i11 = 0;
                if (entries == null) {
                    return kotlin.coroutines.jvm.internal.b.d(0);
                }
                List<GandalfComponent> listC = gandalfUIState.c();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listC) {
                    if (obj2 instanceof GandalfExtendedProductCarouselComponent) {
                        arrayList.add(obj2);
                    }
                }
                GandalfExtendedProductCarouselComponent gandalfExtendedProductCarouselComponent = (GandalfExtendedProductCarouselComponent) kotlin.collections.u.u0(arrayList);
                if (gandalfExtendedProductCarouselComponent != null && (gandalfProductsAdditionalInformation = gandalfExtendedProductCarouselComponent.getGandalfProductsAdditionalInformation()) != null) {
                    int i12 = 0;
                    for (GandalfProductsAdditionalInformation gandalfProductsAdditionalInformation2 : gandalfProductsAdditionalInformation) {
                        GandalfAdditionalInformation additionalInformation = gandalfProductsAdditionalInformation2.getAdditionalInformation();
                        if (additionalInformation != null) {
                            int digitalSavingsCardCost = additionalInformation.getDigitalSavingsCardCost();
                            Iterator<T> it = entries.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                Product product = ((OrderEntry) next).getProduct();
                                if (kotlin.jvm.internal.s.e(product != null ? product.getCode() : null, gandalfProductsAdditionalInformation2.getCode())) {
                                    break;
                                }
                            }
                            OrderEntry orderEntry = (OrderEntry) next;
                            if (orderEntry == null || (appliedPromotions = orderEntry.getAppliedPromotions()) == null) {
                                cartPromotion = null;
                            } else {
                                Iterator<T> it2 = appliedPromotions.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it2.next();
                                    if (kotlin.jvm.internal.s.e(((CartPromotion) next2).getApprovablePromoType(), da0.e.DIGITAL_SAVING.getValue())) {
                                        break;
                                    }
                                }
                                cartPromotion = (CartPromotion) next2;
                            }
                            int iIntValue = (cartPromotion == null || (approvedQuantity = cartPromotion.getApprovedQuantity()) == null) ? 0 : approvedQuantity.intValue();
                            if (iIntValue > 0) {
                                i12 += iIntValue * digitalSavingsCardCost;
                            }
                        }
                    }
                    i11 = i12;
                }
                return kotlin.coroutines.jvm.internal.b.d(i11);
            }
        }

        /* JADX INFO: renamed from: zb0.n2$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$2$3", f = "DigitalSavingsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "usedCards", "Ll30/j0;", "<anonymous>", "(I)V"}, k = 3, mv = {2, 2, 0})
        static final class C1348b extends kotlin.coroutines.jvm.internal.m implements z30.p<Integer, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f92727a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ int f92728b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ n2 f92729c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1348b(n2 n2Var, Continuation<? super C1348b> continuation) {
                super(2, continuation);
                this.f92729c = n2Var;
            }

            public final Object c(int i11, Continuation<? super l30.j0> continuation) {
                return ((C1348b) create(Integer.valueOf(i11), continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C1348b c1348b = new C1348b(this.f92729c, continuation);
                c1348b.f92728b = ((Number) obj).intValue();
                return c1348b;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super l30.j0> continuation) {
                return c(num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                DigitalSavingsUiState digitalSavingsUiState;
                int i11 = this.f92728b;
                q30.b.f();
                if (this.f92727a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                i70.b0 b0Var = this.f92729c._campaignUiState;
                do {
                    value = b0Var.getValue();
                    digitalSavingsUiState = (DigitalSavingsUiState) value;
                } while (!b0Var.d(value, DigitalSavingsUiState.b(digitalSavingsUiState, false, null, null, null, null, DigitalSavingsPointsState.b(digitalSavingsUiState.getPoints(), 0, 0, 0, 0, i11, 15, null), null, null, null, null, null, 2015, null)));
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c implements i70.g<GandalfUIState> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f92730a;

            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ i70.h f92731a;

                /* JADX INFO: renamed from: zb0.n2$b$c$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$2$invokeSuspend$$inlined$filter$1$2", f = "DigitalSavingsViewModel.kt", l = {50}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C1349a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f92732a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f92733b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f92734c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f92735d;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f92737f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f92738g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    int f92739h;

                    public C1349a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f92732a = obj;
                        this.f92733b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(i70.h hVar) {
                    this.f92731a = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof zb0.n2.b.c.a.C1349a
                        if (r0 == 0) goto L13
                        r0 = r7
                        zb0.n2$b$c$a$a r0 = (zb0.n2.b.c.a.C1349a) r0
                        int r1 = r0.f92733b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f92733b = r1
                        goto L18
                    L13:
                        zb0.n2$b$c$a$a r0 = new zb0.n2$b$c$a$a
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.f92732a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f92733b
                        r3 = 1
                        if (r2 == 0) goto L39
                        if (r2 != r3) goto L31
                        java.lang.Object r6 = r0.f92738g
                        i70.h r6 = (i70.h) r6
                        java.lang.Object r6 = r0.f92735d
                        zb0.n2$b$c$a$a r6 = (zb0.n2.b.c.a.C1349a) r6
                        l30.v.b(r7)
                        goto L7d
                    L31:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L39:
                        l30.v.b(r7)
                        i70.h r7 = r5.f92731a
                        r2 = r6
                        na0.q r2 = (na0.GandalfUIState) r2
                        com.ovolab.aswgandalf.model.GandalfPageProperty r2 = r2.getPageProperties()
                        if (r2 == 0) goto L4c
                        java.lang.String r2 = r2.getTemplate()
                        goto L4d
                    L4c:
                        r2 = 0
                    L4d:
                        com.ovolab.aswgandalf.model.GandalfTemplate r4 = com.ovolab.aswgandalf.model.GandalfTemplate.DIGITAL_SAVINGS_CAMPAIGN
                        java.lang.String r4 = r4.getCode()
                        boolean r2 = kotlin.jvm.internal.s.e(r2, r4)
                        if (r2 == 0) goto L7d
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f92734c = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                        r0.f92735d = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f92737f = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r7)
                        r0.f92738g = r2
                        r2 = 0
                        r0.f92739h = r2
                        r0.f92733b = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L7d
                        return r1
                    L7d:
                        l30.j0 r6 = l30.j0.f45804a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: zb0.n2.b.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(i70.g gVar) {
                this.f92730a = gVar;
            }

            @Override // i70.g
            public Object collect(i70.h<? super GandalfUIState> hVar, Continuation continuation) {
                Object objCollect = this.f92730a.collect(new a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return n2.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f92722a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarM = i70.i.m(new c(n2.this._gandalfState), n2.this.cartRepository.M(), new a(null));
                C1348b c1348b = new C1348b(n2.this, null);
                this.f92722a = 1;
                if (i70.i.j(gVarM, c1348b, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$3", f = "DigitalSavingsViewModel.kt", l = {174}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92740a;

        /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$3$1", f = "DigitalSavingsViewModel.kt", l = {182}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/q;", "gandalf", "Ll30/j0;", "<anonymous>", "(Lna0/q;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<GandalfUIState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f92742a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f92743b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f92744c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f92745d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ n2 f92746e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n2 n2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f92746e = n2Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(GandalfUIState gandalfUIState, Continuation<? super l30.j0> continuation) {
                return ((a) create(gandalfUIState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f92746e, continuation);
                aVar.f92745d = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object next;
                List<Product> gandalfProducts;
                Map<String, Product> map;
                Object value;
                GandalfUIState gandalfUIState = (GandalfUIState) this.f92745d;
                Object objF = q30.b.f();
                int i11 = this.f92744c;
                if (i11 == 0) {
                    l30.v.b(obj);
                    Iterator<T> it = gandalfUIState.c().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((GandalfComponent) next) instanceof GandalfExtendedProductCarouselComponent) {
                            break;
                        }
                    }
                    GandalfExtendedProductCarouselComponent gandalfExtendedProductCarouselComponent = next instanceof GandalfExtendedProductCarouselComponent ? (GandalfExtendedProductCarouselComponent) next : null;
                    if (gandalfExtendedProductCarouselComponent == null || (gandalfProducts = gandalfExtendedProductCarouselComponent.getGandalfProducts()) == null) {
                        return l30.j0.f45804a;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it2 = gandalfProducts.iterator();
                    while (it2.hasNext()) {
                        String code = ((Product) it2.next()).getCode();
                        if (code != null) {
                            arrayList.add(code);
                        }
                    }
                    ProductController productController = KVApp.INSTANCE.getApis().getProductController();
                    this.f92745d = kotlin.coroutines.jvm.internal.l.a(gandalfUIState);
                    this.f92742a = kotlin.coroutines.jvm.internal.l.a(gandalfExtendedProductCarouselComponent);
                    this.f92743b = kotlin.coroutines.jvm.internal.l.a(arrayList);
                    this.f92744c = 1;
                    obj = productController.getProductsDetail(arrayList, "BASIC,productInformation,description,ean,extendedAttributes", this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                ResponseApi responseApi = (ResponseApi) (((ResponseApi) obj).isSuccessful() ? obj : null);
                if (responseApi != null && (map = (Map) responseApi.getBody()) != null) {
                    i70.b0 b0Var = this.f92746e._productsDetailsState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, ((DigitalSavingsProductDetailsState) value).a(map)));
                }
                return l30.j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return n2.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f92740a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0 p0Var = n2.this._gandalfState;
                a aVar = new a(n2.this, null);
                this.f92740a = 1;
                if (i70.i.j(p0Var, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f92747a;

        static {
            int[] iArr = new int[g0.values().length];
            try {
                iArr[g0.REDEEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g0.CARDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g0.ABOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f92747a = iArr;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"zb0/n2$e", "Lna0/a;", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e extends na0.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ n2 f92748g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, n2 n2Var, com.ovolab.aswgandalf.repository.e eVar) {
            super(context, eVar);
            this.f92748g = n2Var;
        }

        @Override // na0.a
        public String e(Context context) {
            kotlin.jvm.internal.s.i(context, "context");
            lk0.a.INSTANCE.a("URL digital savings " + this.f92748g.pageUrl, new Object[0]);
            return this.f92748g.pageUrl;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$launchUpdateCampaignPointsBalance$1", f = "DigitalSavingsViewModel.kt", l = {336}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92749a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f92751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GandalfPageProperty f92752d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, GandalfPageProperty gandalfPageProperty, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f92751c = str;
            this.f92752d = gandalfPageProperty;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return n2.this.new f(this.f92751c, this.f92752d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objD;
            Object value;
            DigitalSavingsUiState digitalSavingsUiState;
            GandalfDigitalSavings gandalfDigitalSavings;
            Integer fullCard;
            Object objF = q30.b.f();
            int i11 = this.f92749a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.z zVar = n2.this.loyaltyUseCase;
                String str = this.f92751c;
                this.f92749a = 1;
                objD = zVar.d(str, this);
                if (objD == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                objD = obj;
            }
            int iIntValue = ((Number) objD).intValue();
            GandalfPageProperty gandalfPageProperty = this.f92752d;
            int iIntValue2 = (gandalfPageProperty == null || (gandalfDigitalSavings = gandalfPageProperty.getGandalfDigitalSavings()) == null || (fullCard = gandalfDigitalSavings.getFullCard()) == null) ? 0 : fullCard.intValue();
            int i12 = iIntValue2 > 0 ? iIntValue / iIntValue2 : 0;
            int i13 = iIntValue2 > 0 ? iIntValue - (i12 * iIntValue2) : 0;
            i70.b0 b0Var = n2.this._campaignUiState;
            do {
                value = b0Var.getValue();
                digitalSavingsUiState = (DigitalSavingsUiState) value;
            } while (!b0Var.d(value, DigitalSavingsUiState.b(digitalSavingsUiState, false, null, null, null, null, DigitalSavingsPointsState.b(digitalSavingsUiState.getPoints(), iIntValue, i12, i13, iIntValue2, 0, 16, null), null, null, null, null, null, 2015, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$refresh$1", f = "DigitalSavingsViewModel.kt", l = {359}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92753a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return n2.this.new g(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f92753a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.z zVar = n2.this.loyaltyUseCase;
                this.f92753a = 1;
                if (zVar.f(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            n2.this.digitalSavingsRepository.m();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements i70.g<GandalfUIState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f92755a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f92756a;

            /* JADX INFO: renamed from: zb0.n2$h$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$special$$inlined$filter$1$2", f = "DigitalSavingsViewModel.kt", l = {50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1350a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f92757a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f92758b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f92759c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f92760d;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f92762f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f92763g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f92764h;

                public C1350a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f92757a = obj;
                    this.f92758b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f92756a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof zb0.n2.h.a.C1350a
                    if (r0 == 0) goto L13
                    r0 = r7
                    zb0.n2$h$a$a r0 = (zb0.n2.h.a.C1350a) r0
                    int r1 = r0.f92758b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f92758b = r1
                    goto L18
                L13:
                    zb0.n2$h$a$a r0 = new zb0.n2$h$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f92757a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f92758b
                    r3 = 1
                    if (r2 == 0) goto L39
                    if (r2 != r3) goto L31
                    java.lang.Object r6 = r0.f92763g
                    i70.h r6 = (i70.h) r6
                    java.lang.Object r6 = r0.f92760d
                    zb0.n2$h$a$a r6 = (zb0.n2.h.a.C1350a) r6
                    l30.v.b(r7)
                    goto L71
                L31:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L39:
                    l30.v.b(r7)
                    i70.h r7 = r5.f92756a
                    r2 = r6
                    na0.q r2 = (na0.GandalfUIState) r2
                    com.ovolab.aswgandalf.model.GandalfTemplate r2 = r2.e()
                    com.ovolab.aswgandalf.model.GandalfTemplate r4 = com.ovolab.aswgandalf.model.GandalfTemplate.DIGITAL_SAVINGS_CAMPAIGN
                    if (r2 == r4) goto L4d
                    com.ovolab.aswgandalf.model.GandalfTemplate r4 = com.ovolab.aswgandalf.model.GandalfTemplate.DIGITAL_SAVINGS_OVERVIEW
                    if (r2 != r4) goto L71
                L4d:
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f92759c = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                    r0.f92760d = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f92762f = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r7)
                    r0.f92763g = r2
                    r2 = 0
                    r0.f92764h = r2
                    r0.f92758b = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L71
                    return r1
                L71:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: zb0.n2.h.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public h(i70.g gVar) {
            this.f92755a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super GandalfUIState> hVar, Continuation continuation) {
            Object objCollect = this.f92755a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$special$$inlined$flatMapLatest$1", f = "DigitalSavingsViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class i extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, GandalfUIState, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f92766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f92767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n2 f92768d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Continuation continuation, n2 n2Var) {
            super(3, continuation);
            this.f92768d = n2Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, GandalfUIState gandalfUIState, Continuation<? super l30.j0> continuation) {
            i iVar = new i(continuation, this.f92768d);
            iVar.f92766b = hVar;
            iVar.f92767c = gandalfUIState;
            return iVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object next;
            Object objF = q30.b.f();
            int i11 = this.f92765a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f92766b;
                Object obj2 = this.f92767c;
                Iterator<T> it = ((GandalfUIState) obj2).c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((GandalfComponent) next) instanceof GandalfExtendedProductCarouselComponent) {
                        break;
                    }
                }
                GandalfExtendedProductCarouselComponent gandalfExtendedProductCarouselComponent = next instanceof GandalfExtendedProductCarouselComponent ? (GandalfExtendedProductCarouselComponent) next : null;
                ie0.i0 i0Var = this.f92768d.productUseCase;
                List<Product> gandalfProducts = gandalfExtendedProductCarouselComponent != null ? gandalfExtendedProductCarouselComponent.getGandalfProducts() : null;
                if (gandalfProducts == null) {
                    gandalfProducts = kotlin.collections.u.n();
                }
                i70.g gVarF = ie0.i0.f(i0Var, gandalfProducts, false, false, 4, null);
                this.f92766b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f92767c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f92765a = 1;
                if (i70.i.w(hVar, gVarF, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$startDestination$2", f = "DigitalSavingsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/q;", "it", "Lcom/ovolab/aswgandalf/model/GandalfTemplate;", "<anonymous>", "(Lna0/q;)Lcom/ovolab/aswgandalf/model/GandalfTemplate;"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<GandalfUIState, Continuation<? super GandalfTemplate>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f92770b;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(GandalfUIState gandalfUIState, Continuation<? super GandalfTemplate> continuation) {
            return ((j) create(gandalfUIState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(continuation);
            jVar.f92770b = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            GandalfUIState gandalfUIState = (GandalfUIState) this.f92770b;
            q30.b.f();
            if (this.f92769a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return gandalfUIState.e();
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel$updateCart$1", f = "DigitalSavingsViewModel.kt", l = {373, 381, 388}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f92771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f92772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f92773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CartUpdate f92774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n2 f92775e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f92776f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(CartUpdate cartUpdate, n2 n2Var, String str, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f92774d = cartUpdate;
            this.f92775e = n2Var;
            this.f92776f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f92774d, this.f92775e, this.f92776f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0084, code lost:
        
            if (r2.y(r4, r5, r10) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00ab, code lost:
        
            if (na0.f.B(r4, r5, false, r10, 2, null) == r0) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r10.f92773c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2f
                if (r1 == r4) goto L27
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                java.lang.Object r0 = r10.f92772b
                na0.f$c r0 = (na0.f.c) r0
                java.lang.Object r0 = r10.f92771a
                da0.p r0 = (da0.QuantityUpdate) r0
                l30.v.b(r11)
                goto Lae
            L27:
                java.lang.Object r1 = r10.f92771a
                da0.p r1 = (da0.QuantityUpdate) r1
                l30.v.b(r11)
                goto L53
            L2f:
                l30.v.b(r11)
                da0.f r11 = r10.f92774d
                da0.p r1 = r11.getQuantityUpdate()
                zb0.n2 r11 = r10.f92775e
                na0.f r11 = zb0.n2.t(r11)
                da0.f r5 = r10.f92774d
                com.ovolab.asw.consumer2.network.model.product.Product r5 = r5.getProduct()
                int r6 = r1.getNewQuantity()
                r10.f92771a = r1
                r10.f92773c = r4
                java.lang.Object r11 = r11.c0(r5, r6, r10)
                if (r11 != r0) goto L53
                goto Lad
            L53:
                na0.f$c r11 = (na0.f.c) r11
                boolean r4 = r11 instanceof na0.f.c.b
                if (r4 == 0) goto Lae
                d80.a r4 = d80.a.f23479a
                da0.f r5 = r10.f92774d
                r4.i(r5)
                int r4 = r1.getNewQuantity()
                if (r4 <= 0) goto L87
                zb0.n2 r2 = r10.f92775e
                na0.f r2 = zb0.n2.t(r2)
                java.lang.String r4 = r10.f92776f
                int r5 = r1.getNewQuantity()
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r1)
                r10.f92771a = r1
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.l.a(r11)
                r10.f92772b = r11
                r10.f92773c = r3
                java.lang.Object r11 = r2.y(r4, r5, r10)
                if (r11 != r0) goto Lae
                goto Lad
            L87:
                int r3 = r1.getNewQuantity()
                if (r3 != 0) goto Lae
                zb0.n2 r3 = r10.f92775e
                na0.f r4 = zb0.n2.t(r3)
                java.lang.String r5 = r10.f92776f
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r1)
                r10.f92771a = r1
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.l.a(r11)
                r10.f92772b = r11
                r10.f92773c = r2
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r11 = na0.f.B(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto Lae
            Lad:
                return r0
            Lae:
                l30.j0 r11 = l30.j0.f45804a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: zb0.n2.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsViewModel", f = "DigitalSavingsViewModel.kt", l = {229, 232}, m = "updateOverviewState", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f92777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f92778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f92779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f92780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f92781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f92782f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f92783g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f92784h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f92785i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f92787k;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f92785i = obj;
            this.f92787k |= Integer.MIN_VALUE;
            return n2.this.Q(null, this);
        }
    }

    public n2(Context context, String pageUrl, ie0.z loyaltyUseCase, ie0.u digitalSavingsUseCase, com.ovolab.aswgandalf.repository.e gandalfRepository, na0.f cartRepository, na0.l0 wishlistRepository, na0.r marketplaceRepository, na0.u notifyProductsRepository, na0.k configurationsRepository, nl.kruidvat.customer.app.core.c urlManager) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(pageUrl, "pageUrl");
        kotlin.jvm.internal.s.i(loyaltyUseCase, "loyaltyUseCase");
        kotlin.jvm.internal.s.i(digitalSavingsUseCase, "digitalSavingsUseCase");
        kotlin.jvm.internal.s.i(gandalfRepository, "gandalfRepository");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.pageUrl = pageUrl;
        this.loyaltyUseCase = loyaltyUseCase;
        this.digitalSavingsUseCase = digitalSavingsUseCase;
        this.gandalfRepository = gandalfRepository;
        this.cartRepository = cartRepository;
        this.wishlistRepository = wishlistRepository;
        this.marketplaceRepository = marketplaceRepository;
        this.notifyProductsRepository = notifyProductsRepository;
        this.configurationsRepository = configurationsRepository;
        this.urlManager = urlManager;
        e eVar = new e(context, this, gandalfRepository);
        this.digitalSavingsRepository = eVar;
        i70.p0<GandalfUIState> p0VarF = eVar.f();
        this._gandalfState = p0VarF;
        i70.b0<DigitalSavingsUiState> b0VarA = i70.r0.a(new DigitalSavingsUiState(false, null, null, null, null, null, null, null, null, null, null, 2047, null));
        this._campaignUiState = b0VarA;
        this.campaignUiState = i70.i.b(b0VarA);
        i70.b0<DigitalSavingsOverviewUiState> b0VarA2 = i70.r0.a(new DigitalSavingsOverviewUiState(null, null, null, false, null, 31, null));
        this._overviewUiState = b0VarA2;
        this.overviewUiState = i70.i.b(b0VarA2);
        this.startDestination = i70.i.W(i70.i.L(new h(p0VarF), new j(null)), 1);
        this.productUseCase = new ie0.i0(context, androidx.view.e1.a(this), cartRepository, wishlistRepository, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager, da0.e.DIGITAL_SAVING);
        this.digitalSavingsProductsState = i70.i.Y(p0VarF, new i(null, this));
        i70.b0<DigitalSavingsProductDetailsState> b0VarA3 = i70.r0.a(new DigitalSavingsProductDetailsState(null, 1, null));
        this._productsDetailsState = b0VarA3;
        this.productDetailsState = i70.i.b(b0VarA3);
        na0.a.k(eVar, false, null, 2, null);
        f70.k.d(androidx.view.e1.a(this), null, null, new a(null), 3, null);
        f70.k.d(androidx.view.e1.a(this), null, null, new b(null), 3, null);
        f70.k.d(androidx.view.e1.a(this), null, null, new c(null), 3, null);
    }

    private final f70.b2 M(String accountId, GandalfPageProperty gandalfPageProperties) {
        return f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new f(accountId, gandalfPageProperties, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce A[PHI: r9
      0x00ce: PHI (r9v4 java.lang.String) = (r9v3 java.lang.String), (r9v5 java.lang.String), (r9v6 java.lang.String) binds: [B:61:0x00e1, B:58:0x00da, B:52:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O(na0.GandalfUIState r27) {
        /*
            Method dump skipped, instruction units count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zb0.n2.O(na0.q):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(na0.GandalfUIState r24, kotlin.coroutines.Continuation<? super l30.j0> r25) {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zb0.n2.Q(na0.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void E(String url) {
        kotlin.jvm.internal.s.i(url, "url");
        this.digitalSavingsRepository.j(true, url);
    }

    public final void F() {
        DigitalSavingsUiState value;
        i70.b0<DigitalSavingsUiState> b0Var = this._campaignUiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, DigitalSavingsUiState.b(value, false, null, null, null, null, null, null, null, null, null, null, 1535, null)));
    }

    public final i70.p0<DigitalSavingsUiState> G() {
        return this.campaignUiState;
    }

    public final i70.g<List<ProductUiState>> H() {
        return this.digitalSavingsProductsState;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final ie0.u getDigitalSavingsUseCase() {
        return this.digitalSavingsUseCase;
    }

    public final i70.p0<DigitalSavingsOverviewUiState> J() {
        return this.overviewUiState;
    }

    public final i70.p0<DigitalSavingsProductDetailsState> K() {
        return this.productDetailsState;
    }

    public final i70.g<GandalfTemplate> L() {
        return this.startDestination;
    }

    public final void N() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new g(null), 2, null);
    }

    public final void P(CartUpdate cartUpdate, GandalfAdditionalInformation info) {
        String digitalSavingsPromoCode;
        kotlin.jvm.internal.s.i(cartUpdate, "cartUpdate");
        if (info == null || (digitalSavingsPromoCode = info.getDigitalSavingsPromoCode()) == null) {
            return;
        }
        f70.k.d(androidx.view.e1.a(this), null, null, new k(cartUpdate, this, digitalSavingsPromoCode, null), 3, null);
    }
}
