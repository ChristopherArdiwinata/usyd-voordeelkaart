package lc0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.ProductSearch;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfCountdownComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent;
import com.ovolab.aswgandalf.model.GandalfPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfTopProductsComponent;
import da0.CartUpdate;
import ie0.ProductUiState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import na0.GandalfUIState;
import na0.f;
import nl.kruidvat.customer.app.core.KVApp;
import uc0.AccountOffersState;

/* JADX INFO: compiled from: GandalfPageUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\"2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\"2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\"2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J%\u00105\u001a\u00020\"2\u0006\u0010.\u001a\u00020-2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\"¢\u0006\u0004\b7\u0010$J\u0017\u00109\u001a\u0004\u0018\u00010%2\u0006\u00108\u001a\u00020%¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b/\u0010Y\u001a\u0004\bZ\u0010[R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\\R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010]R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR%\u0010o\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010k0j8\u0006¢\u0006\f\n\u0004\b9\u0010l\u001a\u0004\bm\u0010nR/\u0010w\u001a\u001a\u0012\u0004\u0012\u00020q\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0r0j0p8\u0006¢\u0006\f\n\u0004\bZ\u0010t\u001a\u0004\bu\u0010vR\"\u0010z\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010r0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010yR#\u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0r0j8\u0006¢\u0006\f\n\u0004\bm\u0010l\u001a\u0004\b{\u0010nR$\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020~0p8\u0006¢\u0006\f\n\u0004\b\u007f\u0010t\u001a\u0004\bg\u0010vR \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u007f\u0010\u0084\u0001R \u0010\u0088\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bA\u0010\u0083\u0001\u001a\u0006\b\u0082\u0001\u0010\u0087\u0001R\"\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u00018\u0006¢\u0006\u000e\n\u0005\b{\u0010\u008b\u0001\u001a\u0005\b_\u0010\u008c\u0001R2\u0010\u0090\u0001\u001a\u001b\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u00020%\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008e\u00010r0p0x8\u0006¢\u0006\r\n\u0004\bu\u0010y\u001a\u0005\bc\u0010\u008f\u0001¨\u0006\u0091\u0001"}, d2 = {"Llc0/b3;", "", "Landroid/content/Context;", "context", "Llc0/a3;", "pageType", "Lna0/a;", "gandalfRepository", "Lba0/b;", "localStorage", "Lnl/kruidvat/customer/app/notifications/a;", "notificationsScheduler", "Lna0/f;", "cartRepository", "Lna0/l0;", "wishlistRepository", "Lna0/u;", "notifyProductsRepository", "Lna0/r;", "marketplaceRepository", "Lqb0/b;", "cartPrefs", "Lna0/y;", "previousPurchaseRepository", "Lie0/z;", "loyaltyUseCase", "Lie0/u;", "digitalSavingsUseCase", "Lna0/k;", "configurationsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "<init>", "(Landroid/content/Context;Llc0/a3;Lna0/a;Lba0/b;Lnl/kruidvat/customer/app/notifications/a;Lna0/f;Lna0/l0;Lna0/u;Lna0/r;Lqb0/b;Lna0/y;Lie0/z;Lie0/u;Lna0/k;Lnl/kruidvat/customer/app/core/c;)V", "Ll30/j0;", "C", "()V", "", "groupType", m20.a.f49006c, "(Ljava/lang/String;)V", "Lda0/f;", "cartUpdate", "B", "(Lda0/f;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "m", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "", "index", "Lg80/c;", "listId", "E", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILg80/c;)V", "n", "accountId", "s", "(Ljava/lang/String;)Ljava/lang/String;", "o", "(Landroid/content/Context;)V", "a", "Landroid/content/Context;", "b", "Llc0/a3;", "y", "()Llc0/a3;", "c", "Lna0/a;", "d", "Lba0/b;", "e", "Lnl/kruidvat/customer/app/notifications/a;", "f", "Lna0/f;", "g", "Lna0/l0;", "h", "Lna0/u;", "i", "Lna0/r;", "j", "Lqb0/b;", "k", "Lna0/y;", "l", "Lie0/z;", "u", "()Lie0/z;", "Lie0/u;", "t", "()Lie0/u;", "Lna0/k;", "Lnl/kruidvat/customer/app/core/c;", "Lf70/a0;", "p", "Lf70/a0;", "job", "Lf70/o0;", "q", "Lf70/o0;", "coroutineScope", "Lie0/i0;", "r", "Lie0/i0;", "productUseCase", "Li70/g;", "", "Li70/g;", "v", "()Li70/g;", "notificationsGroupsState", "", "Lcom/ovolab/aswgandalf/model/GandalfTopProductsComponent;", "", "Lie0/e0;", "Ljava/util/Map;", "A", "()Ljava/util/Map;", "topProductsCarousels", "Li70/b0;", "Li70/b0;", "_purchasedProductsCarousel", "z", "purchasedProductsUiState", "Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;", "Lie0/n;", "w", "countdowns", "Lna0/v;", "x", "Ll30/m;", "()Lna0/v;", "offersRepository", "Lie0/c0;", "()Lie0/c0;", "offersUseCase", "Li70/p0;", "Luc0/a;", "Li70/p0;", "()Li70/p0;", "accountOffersState", "Lcom/ovolab/aswgandalf/model/GandalfPersonalOffersComponent;", "()Li70/b0;", "componentsOffersUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b3 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.b0<Map<String, List<GandalfPersonalOffersComponent>>> componentsOffersUiState;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a3 pageType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final na0.a gandalfRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ba0.b localStorage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.notifications.a notificationsScheduler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final na0.l0 wishlistRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final na0.u notifyProductsRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.r marketplaceRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartPrefs;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final na0.y previousPurchaseRepository;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final ie0.z loyaltyUseCase;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final ie0.u digitalSavingsUseCase;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private f70.a0 job;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ie0.i0 productUseCase;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final i70.g<Set<String>> notificationsGroupsState;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final Map<GandalfTopProductsComponent, i70.g<List<ProductUiState>>> topProductsCarousels;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<List<Product>> _purchasedProductsCarousel;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<ProductUiState>> purchasedProductsUiState;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Map<GandalfCountdownComponent, ie0.n> countdowns;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final l30.m offersRepository;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final l30.m offersUseCase;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<AccountOffersState> accountOffersState;

    /* JADX INFO: compiled from: GandalfPageUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$1", f = "GandalfPageUseCase.kt", l = {R.styleable.AppCompatTheme_tooltipFrameBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f47483b;

        /* JADX INFO: renamed from: lc0.b3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GandalfPageUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$1$1", f = "GandalfPageUseCase.kt", l = {ModuleDescriptor.MODULE_VERSION, 169, 176, 187}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/q;", "state", "Ll30/j0;", "<anonymous>", "(Lna0/q;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0697a extends kotlin.coroutines.jvm.internal.m implements z30.p<GandalfUIState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f47485a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f47486b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f47487c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f47488d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f47489e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f47490f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f47491g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            Object f47492h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            Object f47493i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f47494j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f47495k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f47496l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f47497m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            int f47498n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f47499o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f47500p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ b3 f47501q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ f70.o0 f47502r;

            /* JADX INFO: renamed from: lc0.b3$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: GandalfPageUseCase.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$1$1$1$2", f = "GandalfPageUseCase.kt", l = {135}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
            static final class C0698a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f47503a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ b3 f47504b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0698a(b3 b3Var, Continuation<? super C0698a> continuation) {
                    super(2, continuation);
                    this.f47504b = b3Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C0698a(this.f47504b, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C0698a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    C0698a c0698a;
                    ProductSearch productSearch;
                    Object objF = q30.b.f();
                    int i11 = this.f47503a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        na0.y yVar = this.f47504b.previousPurchaseRepository;
                        FieldsRequested fieldsRequested = FieldsRequested.FULL;
                        Integer numD = kotlin.coroutines.jvm.internal.b.d(0);
                        Double d11 = (Double) KVApp.INSTANCE.get().E(aa0.a.MaxPurchasedProductsCarousel);
                        Integer numD2 = kotlin.coroutines.jvm.internal.b.d(d11 != null ? (int) d11.doubleValue() : 20);
                        this.f47503a = 1;
                        c0698a = this;
                        obj = yVar.b(fieldsRequested, "::isPromoItem:true", null, numD, numD2, c0698a);
                        if (obj == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                        c0698a = this;
                    }
                    ResponseApi responseApi = (ResponseApi) obj;
                    i70.b0 b0Var = c0698a.f47504b._purchasedProductsCarousel;
                    List<Product> listN = null;
                    List<Product> products = (responseApi == null || (productSearch = (ProductSearch) responseApi.getBody()) == null) ? null : productSearch.getProducts();
                    if (responseApi != null && responseApi.isSuccessful()) {
                        listN = products;
                    }
                    if (listN == null) {
                        listN = kotlin.collections.u.n();
                    }
                    b0Var.setValue(listN);
                    return l30.j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0697a(b3 b3Var, f70.o0 o0Var, Continuation<? super C0697a> continuation) {
                super(2, continuation);
                this.f47501q = b3Var;
                this.f47502r = o0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(GandalfUIState gandalfUIState, Continuation<? super l30.j0> continuation) {
                return ((C0697a) create(gandalfUIState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0697a c0697a = new C0697a(this.f47501q, this.f47502r, continuation);
                c0697a.f47500p = obj;
                return c0697a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:76:0x02ab, code lost:
            
                if (r8.e(r15, r24) == r6) goto L94;
             */
            /* JADX WARN: Code restructure failed: missing block: B:93:0x0320, code lost:
            
                if (ie0.c0.g(r2, r1, null, r24, 2, null) == r6) goto L94;
             */
            /* JADX WARN: Code restructure failed: missing block: B:99:0x01b7, code lost:
            
                if (r8 != 0) goto L72;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:17:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0196  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01e1  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x025f  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x02b4  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x02c4  */
            /* JADX WARN: Type inference failed for: r13v17 */
            /* JADX WARN: Type inference failed for: r13v18 */
            /* JADX WARN: Type inference failed for: r13v30 */
            /* JADX WARN: Type inference failed for: r7v0 */
            /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r7v5 */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00ca -> B:51:0x01b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00ed -> B:51:0x01b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ef -> B:51:0x01b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0114 -> B:51:0x01b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0116 -> B:51:0x01b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01af -> B:51:0x01b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01bb -> B:51:0x01b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0227 -> B:51:0x01b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0241 -> B:73:0x0259). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x02ab -> B:78:0x02af). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r25) {
                /*
                    Method dump skipped, instruction units count: 806
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: lc0.b3.a.C0697a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = b3.this.new a(continuation);
            aVar.f47483b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            f70.o0 o0Var = (f70.o0) this.f47483b;
            Object objF = q30.b.f();
            int i11 = this.f47482a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<GandalfUIState> p0VarF = b3.this.gandalfRepository.f();
                C0697a c0697a = new C0697a(b3.this, o0Var, null);
                this.f47483b = kotlin.coroutines.jvm.internal.l.a(o0Var);
                this.f47482a = 1;
                if (i70.i.j(p0VarF, c0697a, this) == objF) {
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

    /* JADX INFO: compiled from: GandalfPageUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$2", f = "GandalfPageUseCase.kt", l = {198}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47505a;

        /* JADX INFO: compiled from: GandalfPageUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$2$1", f = "GandalfPageUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "notifications", "Lna0/q;", "ui", "Ll30/j0;", "<anonymous>", "(Ljava/util/Set;Lna0/q;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<Set<? extends String>, GandalfUIState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f47507a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f47508b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f47509c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b3 f47510d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b3 b3Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f47510d = b3Var;
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Set<String> set, GandalfUIState gandalfUIState, Continuation<? super l30.j0> continuation) {
                a aVar = new a(this.f47510d, continuation);
                aVar.f47508b = set;
                aVar.f47509c = gandalfUIState;
                return aVar.invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Set<String> setD = (Set) this.f47508b;
                GandalfUIState gandalfUIState = (GandalfUIState) this.f47509c;
                q30.b.f();
                if (this.f47507a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                nl.kruidvat.customer.app.notifications.a aVar = this.f47510d.notificationsScheduler;
                if (setD == null) {
                    setD = kotlin.collections.a1.d();
                }
                List<GandalfComponent> listC = gandalfUIState.c();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listC) {
                    if (obj2 instanceof GandalfCountdownComponent) {
                        arrayList.add(obj2);
                    }
                }
                aVar.a(setD, arrayList);
                return l30.j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return b3.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f47505a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarM = i70.i.m(b3.this.v(), b3.this.gandalfRepository.f(), new a(b3.this, null));
                this.f47505a = 1;
                if (i70.i.i(gVarM, this) == objF) {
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

    /* JADX INFO: compiled from: GandalfPageUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$clearCurrentSessionOffers$1", f = "GandalfPageUseCase.kt", l = {247}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47511a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return b3.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f47511a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.c0 c0VarX = b3.this.x();
                this.f47511a = 1;
                if (c0VarX.c(this) == objF) {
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

    /* JADX INFO: compiled from: GandalfPageUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$fetchBuyAgainProducts$1", f = "GandalfPageUseCase.kt", l = {272, 287}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f47513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f47514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f47515c;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return b3.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d6, code lost:
        
            if (r0 == r7) goto L43;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
            /*
                Method dump skipped, instruction units count: 290
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: lc0.b3.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: GandalfPageUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$onCartUpdate$1", f = "GandalfPageUseCase.kt", l = {214}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47517a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CartUpdate f47519c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(CartUpdate cartUpdate, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f47519c = cartUpdate;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return b3.this.new e(this.f47519c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f47517a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.f fVar = b3.this.cartRepository;
                Product product = this.f47519c.getProduct();
                int newQuantity = this.f47519c.getQuantityUpdate().getNewQuantity();
                this.f47517a = 1;
                obj = fVar.b0(product, newQuantity, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            if (((f.c) obj) instanceof f.c.b) {
                d80.a.f23479a.i(this.f47519c);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$special$$inlined$flatMapLatest$1", f = "GandalfPageUseCase.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class f extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, List<? extends Product>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f47521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f47522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b3 f47523d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Continuation continuation, b3 b3Var) {
            super(3, continuation);
            this.f47523d = b3Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, List<? extends Product> list, Continuation<? super l30.j0> continuation) {
            f fVar = new f(continuation, this.f47523d);
            fVar.f47521b = hVar;
            fVar.f47522c = list;
            return fVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f47520a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f47521b;
                Object obj2 = this.f47522c;
                i70.g gVarF = ie0.i0.f(this.f47523d.productUseCase, (List) obj2, true, false, 4, null);
                this.f47521b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f47522c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f47520a = 1;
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

    /* JADX INFO: compiled from: GandalfPageUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$toggleNotificationsGroup$1", f = "GandalfPageUseCase.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47524a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f47526c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f47526c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return b3.this.new g(this.f47526c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f47524a;
            if (i11 == 0) {
                l30.v.b(obj);
                ba0.b bVar = b3.this.localStorage;
                String str = this.f47526c;
                this.f47524a = 1;
                if (bVar.n(str, this) == objF) {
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

    /* JADX INFO: compiled from: GandalfPageUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageUseCase$toggleWishlist$1", f = "GandalfPageUseCase.kt", l = {235}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47527a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Product f47529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f47530d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g80.c f47531e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Product product, int i11, g80.c cVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f47529c = product;
            this.f47530d = i11;
            this.f47531e = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return b3.this.new h(this.f47529c, this.f47530d, this.f47531e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f47527a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.l0 l0Var = b3.this.wishlistRepository;
                Product product = this.f47529c;
                Integer numD = kotlin.coroutines.jvm.internal.b.d(this.f47530d);
                g80.c cVar = this.f47531e;
                this.f47527a = 1;
                if (l0Var.u(product, numD, cVar, false, null, this) == objF) {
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

    public b3(Context context, a3 pageType, na0.a gandalfRepository, ba0.b localStorage, nl.kruidvat.customer.app.notifications.a notificationsScheduler, na0.f cartRepository, na0.l0 wishlistRepository, na0.u notifyProductsRepository, na0.r marketplaceRepository, qb0.b cartPrefs, na0.y previousPurchaseRepository, ie0.z loyaltyUseCase, ie0.u digitalSavingsUseCase, na0.k configurationsRepository, nl.kruidvat.customer.app.core.c urlManager) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(pageType, "pageType");
        kotlin.jvm.internal.s.i(gandalfRepository, "gandalfRepository");
        kotlin.jvm.internal.s.i(localStorage, "localStorage");
        kotlin.jvm.internal.s.i(notificationsScheduler, "notificationsScheduler");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(cartPrefs, "cartPrefs");
        kotlin.jvm.internal.s.i(previousPurchaseRepository, "previousPurchaseRepository");
        kotlin.jvm.internal.s.i(loyaltyUseCase, "loyaltyUseCase");
        kotlin.jvm.internal.s.i(digitalSavingsUseCase, "digitalSavingsUseCase");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.context = context;
        this.pageType = pageType;
        this.gandalfRepository = gandalfRepository;
        this.localStorage = localStorage;
        this.notificationsScheduler = notificationsScheduler;
        this.cartRepository = cartRepository;
        this.wishlistRepository = wishlistRepository;
        this.notifyProductsRepository = notifyProductsRepository;
        this.marketplaceRepository = marketplaceRepository;
        this.cartPrefs = cartPrefs;
        this.previousPurchaseRepository = previousPurchaseRepository;
        this.loyaltyUseCase = loyaltyUseCase;
        this.digitalSavingsUseCase = digitalSavingsUseCase;
        this.configurationsRepository = configurationsRepository;
        this.urlManager = urlManager;
        this.job = f70.w2.b(null, 1, null);
        f70.o0 o0VarA = f70.p0.a(f70.e1.b().plus(this.job));
        this.coroutineScope = o0VarA;
        this.productUseCase = new ie0.i0(context, o0VarA, cartRepository, wishlistRepository, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager, null, 256, null);
        this.notificationsGroupsState = localStorage.g();
        this.topProductsCarousels = new LinkedHashMap();
        i70.b0<List<Product>> b0VarA = i70.r0.a(null);
        this._purchasedProductsCarousel = b0VarA;
        this.purchasedProductsUiState = i70.i.Y(i70.i.A(b0VarA), new f(null, this));
        this.countdowns = new LinkedHashMap();
        this.offersRepository = bk0.b.e(na0.v.class, null, null, 6, null);
        this.offersUseCase = bk0.b.e(ie0.c0.class, null, null, 6, null);
        this.accountOffersState = x().e();
        this.componentsOffersUiState = i70.r0.a(new HashMap());
        f70.k.d(o0VarA, null, null, new a(null), 3, null);
        f70.k.d(o0VarA, null, null, new b(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final na0.v w() {
        return (na0.v) this.offersRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ie0.c0 x() {
        return (ie0.c0) this.offersUseCase.getValue();
    }

    public final Map<GandalfTopProductsComponent, i70.g<List<ProductUiState>>> A() {
        return this.topProductsCarousels;
    }

    public final void B(CartUpdate cartUpdate) {
        kotlin.jvm.internal.s.i(cartUpdate, "cartUpdate");
        f70.k.d(this.coroutineScope, f70.e1.b(), null, new e(cartUpdate, null), 2, null);
    }

    public final void C() {
        this.gandalfRepository.m();
    }

    public final void D(String groupType) {
        kotlin.jvm.internal.s.i(groupType, "groupType");
        f70.k.d(this.coroutineScope, f70.e1.a(), null, new g(groupType, null), 2, null);
    }

    public final void E(Product product, int index, g80.c listId) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(listId, "listId");
        f70.k.d(this.coroutineScope, f70.e1.b(), null, new h(product, index, listId, null), 2, null);
    }

    public final void m(Product product) {
        this.cartPrefs.e(product);
    }

    public final void n() {
        f70.k.d(this.coroutineScope, null, null, new c(null), 3, null);
    }

    public final void o(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        if (OAuthManagerExtKt.isLoggedUser(context)) {
            f70.k.d(this.coroutineScope, f70.e1.b(), null, new d(null), 2, null);
        } else {
            this._purchasedProductsCarousel.setValue(kotlin.collections.u.n());
        }
    }

    public final i70.p0<AccountOffersState> p() {
        return this.accountOffersState;
    }

    public final i70.b0<Map<String, List<GandalfPersonalOffersComponent>>> q() {
        return this.componentsOffersUiState;
    }

    public final Map<GandalfCountdownComponent, ie0.n> r() {
        return this.countdowns;
    }

    public final String s(String accountId) {
        Object next;
        GandalfDigitalSavings gandalfPageEntity;
        kotlin.jvm.internal.s.i(accountId, "accountId");
        List<GandalfComponent> listC = this.gandalfRepository.f().getValue().c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (obj instanceof GandalfDigitalSavingsComponent) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            GandalfDigitalSavings gandalfPageEntity2 = ((GandalfDigitalSavingsComponent) next).getGandalfPageEntity();
            if (kotlin.jvm.internal.s.e(gandalfPageEntity2 != null ? gandalfPageEntity2.getAccountId() : null, accountId)) {
                break;
            }
        }
        GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent = (GandalfDigitalSavingsComponent) next;
        if (gandalfDigitalSavingsComponent == null || (gandalfPageEntity = gandalfDigitalSavingsComponent.getGandalfPageEntity()) == null) {
            return null;
        }
        return gandalfPageEntity.getGandalfPageLink();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final ie0.u getDigitalSavingsUseCase() {
        return this.digitalSavingsUseCase;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final ie0.z getLoyaltyUseCase() {
        return this.loyaltyUseCase;
    }

    public final i70.g<Set<String>> v() {
        return this.notificationsGroupsState;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final a3 getPageType() {
        return this.pageType;
    }

    public final i70.g<List<ProductUiState>> z() {
        return this.purchasedProductsUiState;
    }
}
