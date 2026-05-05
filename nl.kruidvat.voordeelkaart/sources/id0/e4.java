package id0;

import android.app.Application;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.Value;
import com.ovolab.asw.consumer2.network.network.controller.ComponentController;
import com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.CartUpdate;
import da0.OrderWarning;
import f70.b2;
import g80.c;
import ib0.KVOfflineOrderEntryUiModel;
import id0.e4;
import ie0.ProductUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C1427h;
import kotlin.C3837g5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld0.ProductFiltersUiState;
import na0.BrandCatalogResult;
import na0.ProductSearchResult;
import na0.SearchParams;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.model.PLPType;
import pa0.c;
import u80.SortItemListEvent;

/* JADX INFO: compiled from: ProductListViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001:\u0006geicakB\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0012\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J!\u0010)\u001a\u00020#2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010!¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020#2\b\u0010+\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010!¢\u0006\u0004\b,\u0010-J#\u0010/\u001a\u00020#2\b\u0010.\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010!¢\u0006\u0004\b/\u0010-J\u0015\u00101\u001a\u00020#2\u0006\u00100\u001a\u00020!¢\u0006\u0004\b1\u0010%J\u0015\u00104\u001a\u00020#2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020#¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020#¢\u0006\u0004\b8\u00107J#\u0010=\u001a\u00020#2\u0006\u00109\u001a\u0002022\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020#2\u0006\u00109\u001a\u000202¢\u0006\u0004\b?\u00105J\u0017\u0010B\u001a\u00020#2\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020#¢\u0006\u0004\bD\u00107J7\u0010N\u001a\u00020#2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u0002022\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ!\u0010S\u001a\u00020#2\u0006\u0010Q\u001a\u00020P2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010!¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020#¢\u0006\u0004\bU\u00107J\u0015\u0010W\u001a\u00020#2\u0006\u0010V\u001a\u00020!¢\u0006\u0004\bW\u0010%J\u0015\u0010Y\u001a\u00020#2\u0006\u0010X\u001a\u00020!¢\u0006\u0004\bY\u0010%J\u0015\u0010[\u001a\u00020#2\u0006\u0010Z\u001a\u00020!¢\u0006\u0004\b[\u0010%J\u0015\u0010\\\u001a\u00020#2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020#¢\u0006\u0004\b^\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\u0018\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010pR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R!\u0010\u0087\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001f\u0010\u008c\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R$\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001f\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0093\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008b\u0001R$\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0093\u00010\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u008f\u0001\u001a\u0006\b\u0097\u0001\u0010\u0091\u0001R\u001f\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u008b\u0001R$\u0010\u009e\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u008f\u0001\u001a\u0006\b\u009d\u0001\u0010\u0091\u0001R\u001f\u0010¡\u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u008b\u0001R$\u0010¤\u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b¢\u0001\u0010\u008f\u0001\u001a\u0006\b£\u0001\u0010\u0091\u0001R,\u0010«\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020!\u0018\u00010¦\u00010¥\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010¯\u0001\u001a\u00030¬\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R \u0010±\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010!0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010\u008b\u0001R&\u0010µ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010²\u00010¥\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010¨\u0001\u001a\u0006\b´\u0001\u0010ª\u0001R\u0018\u0010¹\u0001\u001a\u00030¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R+\u0010¾\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030»\u00010º\u00010¥\u00018\u0006¢\u0006\u0010\n\u0006\b¼\u0001\u0010¨\u0001\u001a\u0006\b½\u0001\u0010ª\u0001R\u001d\u0010Ä\u0001\u001a\u00030¿\u00018\u0006¢\u0006\u0010\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R/\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020&0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R\u0018\u0010Ô\u0001\u001a\u00030¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010¸\u0001R$\u0010Ö\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0:0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010\u008b\u0001R*\u0010Ù\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030»\u00010:0¥\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0001\u0010¨\u0001\u001a\u0006\bØ\u0001\u0010ª\u0001¨\u0006Ú\u0001"}, d2 = {"Lid0/e4;", "Lpa0/c;", "Landroid/app/Application;", "application", "Lid0/r0;", "plpParams", "Lna0/c0;", "productsRepository", "Lna0/l0;", "wishlistRepository", "Lna0/f;", "cartRepository", "Lna0/u;", "notifyProductsRepository", "Lna0/r;", "marketplaceRepository", "Lba0/b;", "storage", "Lqb0/b;", "cartPrefs", "Lle0/e;", "criteoUseCase", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "cartSharedPreferences", "Lle0/b;", "criteoProductsUseCase", "Lna0/k;", "configurationsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "<init>", "(Landroid/app/Application;Lid0/r0;Lna0/c0;Lna0/l0;Lna0/f;Lna0/u;Lna0/r;Lba0/b;Lqb0/b;Lle0/e;Lnl/kruidvat/customer/utils/n;Lqb0/b;Lle0/b;Lna0/k;Lnl/kruidvat/customer/app/core/c;)V", "", "url", "Ll30/j0;", "B0", "(Ljava/lang/String;)V", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "category", "query", "G0", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/lang/String;)V", "promoCode", "I0", "(Ljava/lang/String;Ljava/lang/String;)V", "searchTerm", "M0", "brandCode", "F0", "", "isPromoActive", "K0", "(Z)V", "D0", "()V", "R0", "isActive", "", "Lcom/ovolab/asw/consumer2/network/model/product/Value;", "values", "T0", "(ZLjava/util/List;)V", "W0", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sorting", "P0", "(Lcom/ovolab/asw/consumer2/network/model/SortType;)V", "A0", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "index", "Lg80/c;", "listId", "isSponsored", "Ljd0/g;", "visualization", "Y0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILg80/c;ZLjd0/g;)V", "Lda0/f;", "cartUpdate", "searchTerms", "Z0", "(Lda0/f;Ljava/lang/String;)V", "p0", "term", "E0", "text", "e1", "note", "V0", "m0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "o0", "g", "Landroid/app/Application;", "h", "Lid0/r0;", "i", "Lna0/c0;", "j", "Lna0/l0;", "k", "Lna0/f;", "l", "Lna0/u;", "m", "Lna0/r;", "n", "Lba0/b;", "o", "Lqb0/b;", "p", "Lle0/e;", "q", "Lnl/kruidvat/customer/utils/n;", "r", "x", "Lle0/b;", "r0", "()Lle0/b;", "y", "Lna0/k;", "A", "Lnl/kruidvat/customer/app/core/c;", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "B", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "componentController", "Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "C", "Ll30/m;", "q0", "()Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "configurationsController", "Li70/b0;", "Lid0/e4$k;", m20.a.f49006c, "Li70/b0;", "_productListUiState", "Li70/p0;", "E", "Li70/p0;", "y0", "()Li70/p0;", "productListUiState", "Lid0/e4$j;", "F", "_productListHeaderUiState", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "x0", "productListHeaderUiState", "Lid0/e4$i;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "_productListCategoriesCarouselUiState", "M", "getProductListCategoriesCarouselUiState", "productListCategoriesCarouselUiState", "Lid0/e4$h;", "N", "_productListActionsUiState", "Q", "w0", "productListActionsUiState", "Li70/g;", "", "X", "Li70/g;", "z0", "()Li70/g;", "searchHistoryState", "Lf70/a0;", "Y", "Lf70/a0;", "quantityUpdateCartJob", "Z", "_offlineNote", "Lid0/e4$m;", "d1", "u0", "offlineNoteState", "Lie0/i0;", "s1", "Lie0/i0;", "productUseCase", "Ll9/n0;", "Lie0/e0;", "x1", "v0", "pagingData", "Lld0/d;", "y1", "Lld0/d;", "s0", "()Lld0/d;", "filtersUseCase", "Lna0/d0;", "W1", "Lna0/d0;", "initialSearchParams", "X1", "Ljava/lang/String;", "initialSortCode", "Y1", "Ljava/util/List;", "getCurrentSubcategories", "()Ljava/util/List;", "setCurrentSubcategories", "(Ljava/util/List;)V", "currentSubcategories", "Z1", "highlightedProductsUseCase", "a2", "highlightedProducts", "b2", "t0", "highlightedProductsUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e4 extends pa0.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ComponentController componentController;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final l30.m configurationsController;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final i70.b0<ProductListUiState> _productListUiState;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final i70.p0<ProductListUiState> productListUiState;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final i70.b0<ProductListHeaderUiState> _productListHeaderUiState;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final i70.p0<ProductListHeaderUiState> productListHeaderUiState;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final i70.b0<ProductListCategoriesCarouselUiState> _productListCategoriesCarouselUiState;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final i70.p0<ProductListCategoriesCarouselUiState> productListCategoriesCarouselUiState;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final i70.b0<ProductListActionsUiState> _productListActionsUiState;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final i70.p0<ProductListActionsUiState> productListActionsUiState;

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private SearchParams initialSearchParams;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final i70.g<Set<String>> searchHistoryState;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private String initialSortCode;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private f70.a0 quantityUpdateCartJob;

    /* JADX INFO: renamed from: Y1, reason: from kotlin metadata */
    private List<NavigationCategoryHierarchy> currentSubcategories;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final i70.b0<String> _offlineNote;

    /* JADX INFO: renamed from: Z1, reason: from kotlin metadata */
    private final ie0.i0 highlightedProductsUseCase;

    /* JADX INFO: renamed from: a2, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<List<Product>> highlightedProducts;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<ProductUiState>> highlightedProductsUiState;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    private final i70.g<SearchOfflineNoteState> offlineNoteState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ProductListParams plpParams;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.c0 productsRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final na0.l0 wishlistRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final na0.u notifyProductsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final na0.r marketplaceRepository;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final ba0.b storage;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartPrefs;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final le0.e criteoUseCase;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.n connectivityHandler;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartSharedPreferences;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    private final ie0.i0 productUseCase;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final le0.b criteoProductsUseCase;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final i70.g<l9.n0<ProductUiState>> pagingData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final ld0.d filtersUseCase;

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$10", f = "ProductListViewModel.kt", l = {414}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37434a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f37434a;
            if (i11 == 0) {
                l30.v.b(obj);
                ConfigurationsController configurationsControllerQ0 = e4.this.q0();
                this.f37434a = 1;
                obj = la0.a.a(configurationsControllerQ0, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            Boolean bool = (Boolean) obj;
            i70.b0 b0Var = e4.this._productListUiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, ProductListUiState.b((ProductListUiState) value, bool != null ? bool.booleanValue() : false, null, 2, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$2", f = "ProductListViewModel.kt", l = {192}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37436a;

        /* JADX INFO: compiled from: ProductListViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$2$1", f = "ProductListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lld0/b;", "it", "Ll30/j0;", "<anonymous>", "(Lld0/b;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<ProductFiltersUiState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37438a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37439b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e4 f37440c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e4 e4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f37440c = e4Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ProductFiltersUiState productFiltersUiState, Continuation<? super l30.j0> continuation) {
                return ((a) create(productFiltersUiState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f37440c, continuation);
                aVar.f37439b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object next;
                ProductFiltersUiState productFiltersUiState = (ProductFiltersUiState) this.f37439b;
                q30.b.f();
                if (this.f37438a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                List<SortType> listM = productFiltersUiState.m();
                if (listM.isEmpty()) {
                    listM = null;
                }
                if (listM != null) {
                    e4 e4Var = this.f37440c;
                    Iterator<T> it = listM.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (kotlin.jvm.internal.s.e(((SortType) next).getCode(), e4Var.initialSortCode)) {
                            break;
                        }
                    }
                    SortType sortType = (SortType) next;
                    if (sortType != null) {
                        e4Var.P0(sortType);
                        e4Var.initialSortCode = null;
                    }
                }
                return l30.j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return e4.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37436a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<ProductFiltersUiState> p0VarI = e4.this.getFiltersUseCase().i();
                a aVar = new a(e4.this, null);
                this.f37436a = 1;
                if (i70.i.j(p0VarI, aVar, this) == objF) {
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

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((b) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$5", f = "ProductListViewModel.kt", l = {280}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37441a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PLPType f37443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<String> f37444d;

        /* JADX INFO: compiled from: ProductListViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$5$1", f = "ProductListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/a0;", "searchResults", "Ll30/j0;", "<anonymous>", "(Lna0/a0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<ProductSearchResult, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37445a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37446b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e4 f37447c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ PLPType f37448d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ List<String> f37449e;

            /* JADX INFO: renamed from: id0.e4$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProductListViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final /* synthetic */ class C0531a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f37450a;

                static {
                    int[] iArr = new int[PLPType.values().length];
                    try {
                        iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f37450a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e4 e4Var, PLPType pLPType, List<String> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f37447c = e4Var;
                this.f37448d = pLPType;
                this.f37449e = list;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ProductSearchResult productSearchResult, Continuation<? super l30.j0> continuation) {
                return ((a) create(productSearchResult, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f37447c, this.f37448d, this.f37449e, continuation);
                aVar.f37446b = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:114:0x01fa  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x01fe  */
            /* JADX WARN: Removed duplicated region for block: B:121:0x0217 A[LOOP:0: B:15:0x0035->B:121:0x0217, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:124:0x0136 A[EDGE_INSN: B:124:0x0136->B:67:0x0136 BREAK  A[LOOP:0: B:15:0x0035->B:121:0x0217], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00ca  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r29) {
                /*
                    Method dump skipped, instruction units count: 549
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: id0.e4.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PLPType pLPType, List<String> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f37443c = pLPType;
            this.f37444d = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new c(this.f37443c, this.f37444d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37441a;
            if (i11 == 0) {
                l30.v.b(obj);
                e4.this.wishlistRepository.t();
                na0.f.X(e4.this.cartRepository, false, 1, null);
                e4.this.notifyProductsRepository.k();
                i70.p0<ProductSearchResult> p0VarW = e4.this.productsRepository.w();
                a aVar = new a(e4.this, this.f37443c, this.f37444d, null);
                this.f37441a = 1;
                if (i70.i.j(p0VarW, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$6", f = "ProductListViewModel.kt", l = {331}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37451a;

        /* JADX INFO: compiled from: ProductListViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$6$1", f = "ProductListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/d0;", "productsSearch", "Ll30/j0;", "<anonymous>", "(Lna0/d0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<SearchParams, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37453a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37454b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e4 f37455c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e4 e4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f37455c = e4Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SearchParams searchParams, Continuation<? super l30.j0> continuation) {
                return ((a) create(searchParams, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f37455c, continuation);
                aVar.f37454b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                SearchParams searchParams = (SearchParams) this.f37454b;
                q30.b.f();
                if (this.f37453a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f37455c.getFiltersUseCase().o(searchParams);
                return l30.j0.f45804a;
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37451a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = i70.i.A(e4.this.productsRepository.s());
                a aVar = new a(e4.this, null);
                this.f37451a = 1;
                if (i70.i.j(gVarA, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$7", f = "ProductListViewModel.kt", l = {337}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37456a;

        /* JADX INFO: compiled from: ProductListViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$7$1", f = "ProductListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/a0;", "results", "Ll30/j0;", "<anonymous>", "(Lna0/a0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<ProductSearchResult, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37458a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37459b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e4 f37460c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e4 e4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f37460c = e4Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ProductSearchResult productSearchResult, Continuation<? super l30.j0> continuation) {
                return ((a) create(productSearchResult, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f37460c, continuation);
                aVar.f37459b = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:114:0x009f A[EDGE_INSN: B:114:0x009f->B:47:0x009f BREAK  A[LOOP:1: B:20:0x0047->B:117:?], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:117:? A[LOOP:1: B:20:0x0047->B:117:?, LOOP_END, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00a3  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r25) {
                /*
                    Method dump skipped, instruction units count: 392
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: id0.e4.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37456a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<ProductSearchResult> p0VarW = e4.this.productsRepository.w();
                a aVar = new a(e4.this, null);
                this.f37456a = 1;
                if (i70.i.j(p0VarW, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$8", f = "ProductListViewModel.kt", l = {376}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37461a;

        /* JADX INFO: compiled from: ProductListViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$8$1", f = "ProductListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/b;", "brandCatalogResult", "Ll30/j0;", "<anonymous>", "(Lna0/b;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<BrandCatalogResult, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37463a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37464b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e4 f37465c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e4 e4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f37465c = e4Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final SearchParams m(e4 e4Var, BrandCatalogResult brandCatalogResult, SearchParams searchParams) {
                Category category;
                PLPType pLPType = PLPType.BRAND;
                String query = e4Var.plpParams.getQuery();
                MasterBrand masterBrand = (MasterBrand) kotlin.collections.u.u0(brandCatalogResult.getBrands().getBrands());
                SearchParams searchParamsE = SearchParams.e(searchParams, pLPType, (masterBrand == null || (category = masterBrand.getCategory()) == null) ? null : category.getCode(), query, null, 8, null);
                if (e4Var.initialSearchParams == null) {
                    e4Var.initialSearchParams = searchParamsE;
                }
                return searchParamsE;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f37465c, continuation);
                aVar.f37464b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                ProductListHeaderUiState productListHeaderUiState;
                String url;
                MasterBrand masterBrand;
                ImageResource smallLogo;
                final BrandCatalogResult brandCatalogResult = (BrandCatalogResult) this.f37464b;
                q30.b.f();
                if (this.f37463a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                if (brandCatalogResult != null) {
                    i70.b0 b0Var = this.f37465c._productListHeaderUiState;
                    do {
                        value = b0Var.getValue();
                        productListHeaderUiState = (ProductListHeaderUiState) value;
                        MasterBrand masterBrand2 = (MasterBrand) kotlin.collections.u.u0(brandCatalogResult.getBrands().getBrands());
                        url = (masterBrand2 == null || (smallLogo = masterBrand2.getSmallLogo()) == null) ? null : smallLogo.getUrl();
                        masterBrand = (MasterBrand) kotlin.collections.u.u0(brandCatalogResult.getBrands().getBrands());
                    } while (!b0Var.d(value, ProductListHeaderUiState.b(productListHeaderUiState, null, null, null, null, null, false, 0, masterBrand != null ? masterBrand.getName() : null, null, false, false, null, null, null, false, url, 32639, null)));
                    na0.c0 c0Var = this.f37465c.productsRepository;
                    final e4 e4Var = this.f37465c;
                    c0Var.F(new z30.l() { // from class: id0.f4
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return e4.f.a.m(e4Var, brandCatalogResult, (SearchParams) obj2);
                        }
                    });
                }
                return l30.j0.f45804a;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(BrandCatalogResult brandCatalogResult, Continuation<? super l30.j0> continuation) {
                return ((a) create(brandCatalogResult, continuation)).invokeSuspend(l30.j0.f45804a);
            }
        }

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37461a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<BrandCatalogResult> p0VarU = e4.this.productsRepository.u();
                a aVar = new a(e4.this, null);
                this.f37461a = 1;
                if (i70.i.j(p0VarU, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$9", f = "ProductListViewModel.kt", l = {402}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37466a;

        /* JADX INFO: compiled from: ProductListViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$9$1", f = "ProductListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "categoryDetails", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/catalog/Category;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<Category, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37468a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37469b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e4 f37470c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e4 e4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f37470c = e4Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Category category, Continuation<? super l30.j0> continuation) {
                return ((a) create(category, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f37470c, continuation);
                aVar.f37469b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                ProductListHeaderUiState productListHeaderUiStateB;
                Category category = (Category) this.f37469b;
                q30.b.f();
                if (this.f37468a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                i70.b0 b0Var = this.f37470c._productListHeaderUiState;
                do {
                    value = b0Var.getValue();
                    productListHeaderUiStateB = (ProductListHeaderUiState) value;
                    String title = productListHeaderUiStateB.getTitle();
                    if ((title == null || x60.r.q0(title)) && productListHeaderUiStateB.getPlpType() == PLPType.CATEGORY) {
                        productListHeaderUiStateB = ProductListHeaderUiState.b(productListHeaderUiStateB, null, null, null, null, null, false, 0, category != null ? category.getName() : null, null, false, false, null, null, null, false, null, 65407, null);
                    }
                } while (!b0Var.d(value, productListHeaderUiStateB));
                return l30.j0.f45804a;
            }
        }

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new g(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37466a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<Category> p0VarV = e4.this.productsRepository.v();
                a aVar = new a(e4.this, null);
                this.f37466a = 1;
                if (i70.i.j(p0VarV, aVar, this) == objF) {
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

    /* JADX INFO: renamed from: id0.e4$h, reason: from toString */
    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lid0/e4$h;", "", "", "filtersCount", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "currentSorting", "", "isDefaultSorting", "<init>", "(ILcom/ovolab/asw/consumer2/network/model/SortType;Z)V", "a", "(ILcom/ovolab/asw/consumer2/network/model/SortType;Z)Lid0/e4$h;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "d", "b", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "c", "()Lcom/ovolab/asw/consumer2/network/model/SortType;", "Z", "e", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ProductListActionsUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int filtersCount;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final SortType currentSorting;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isDefaultSorting;

        public ProductListActionsUiState() {
            this(0, null, false, 7, null);
        }

        public static /* synthetic */ ProductListActionsUiState b(ProductListActionsUiState productListActionsUiState, int i11, SortType sortType, boolean z11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = productListActionsUiState.filtersCount;
            }
            if ((i12 & 2) != 0) {
                sortType = productListActionsUiState.currentSorting;
            }
            if ((i12 & 4) != 0) {
                z11 = productListActionsUiState.isDefaultSorting;
            }
            return productListActionsUiState.a(i11, sortType, z11);
        }

        public final ProductListActionsUiState a(int filtersCount, SortType currentSorting, boolean isDefaultSorting) {
            return new ProductListActionsUiState(filtersCount, currentSorting, isDefaultSorting);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final SortType getCurrentSorting() {
            return this.currentSorting;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getFiltersCount() {
            return this.filtersCount;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsDefaultSorting() {
            return this.isDefaultSorting;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductListActionsUiState)) {
                return false;
            }
            ProductListActionsUiState productListActionsUiState = (ProductListActionsUiState) other;
            return this.filtersCount == productListActionsUiState.filtersCount && kotlin.jvm.internal.s.e(this.currentSorting, productListActionsUiState.currentSorting) && this.isDefaultSorting == productListActionsUiState.isDefaultSorting;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.filtersCount) * 31;
            SortType sortType = this.currentSorting;
            return ((iHashCode + (sortType == null ? 0 : sortType.hashCode())) * 31) + Boolean.hashCode(this.isDefaultSorting);
        }

        public String toString() {
            return "ProductListActionsUiState(filtersCount=" + this.filtersCount + ", currentSorting=" + this.currentSorting + ", isDefaultSorting=" + this.isDefaultSorting + ")";
        }

        public ProductListActionsUiState(int i11, SortType sortType, boolean z11) {
            this.filtersCount = i11;
            this.currentSorting = sortType;
            this.isDefaultSorting = z11;
        }

        public /* synthetic */ ProductListActionsUiState(int i11, SortType sortType, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? null : sortType, (i12 & 4) != 0 ? true : z11);
        }
    }

    /* JADX INFO: renamed from: id0.e4$i, reason: from toString */
    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ<\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lid0/e4$i;", "", "Lda0/t;", "category", "La70/c;", "subcategories", "Lcom/ovolab/asw/consumer2/network/model/product/Value;", "facetSubcategories", "<init>", "(Lda0/t;La70/c;La70/c;)V", "a", "(Lda0/t;La70/c;La70/c;)Lid0/e4$i;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lda0/t;", "c", "()Lda0/t;", "b", "La70/c;", "getSubcategories", "()La70/c;", "getFacetSubcategories", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ProductListCategoriesCarouselUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final da0.t category;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a70.c<da0.t> subcategories;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final a70.c<Value> facetSubcategories;

        public ProductListCategoriesCarouselUiState() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProductListCategoriesCarouselUiState b(ProductListCategoriesCarouselUiState productListCategoriesCarouselUiState, da0.t tVar, a70.c cVar, a70.c cVar2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                tVar = productListCategoriesCarouselUiState.category;
            }
            if ((i11 & 2) != 0) {
                cVar = productListCategoriesCarouselUiState.subcategories;
            }
            if ((i11 & 4) != 0) {
                cVar2 = productListCategoriesCarouselUiState.facetSubcategories;
            }
            return productListCategoriesCarouselUiState.a(tVar, cVar, cVar2);
        }

        public final ProductListCategoriesCarouselUiState a(da0.t category, a70.c<da0.t> subcategories, a70.c<Value> facetSubcategories) {
            kotlin.jvm.internal.s.i(subcategories, "subcategories");
            kotlin.jvm.internal.s.i(facetSubcategories, "facetSubcategories");
            return new ProductListCategoriesCarouselUiState(category, subcategories, facetSubcategories);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final da0.t getCategory() {
            return this.category;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductListCategoriesCarouselUiState)) {
                return false;
            }
            ProductListCategoriesCarouselUiState productListCategoriesCarouselUiState = (ProductListCategoriesCarouselUiState) other;
            return kotlin.jvm.internal.s.e(this.category, productListCategoriesCarouselUiState.category) && kotlin.jvm.internal.s.e(this.subcategories, productListCategoriesCarouselUiState.subcategories) && kotlin.jvm.internal.s.e(this.facetSubcategories, productListCategoriesCarouselUiState.facetSubcategories);
        }

        public int hashCode() {
            da0.t tVar = this.category;
            return ((((tVar == null ? 0 : tVar.hashCode()) * 31) + this.subcategories.hashCode()) * 31) + this.facetSubcategories.hashCode();
        }

        public String toString() {
            return "ProductListCategoriesCarouselUiState(category=" + this.category + ", subcategories=" + this.subcategories + ", facetSubcategories=" + this.facetSubcategories + ")";
        }

        public ProductListCategoriesCarouselUiState(da0.t tVar, a70.c<da0.t> subcategories, a70.c<Value> facetSubcategories) {
            kotlin.jvm.internal.s.i(subcategories, "subcategories");
            kotlin.jvm.internal.s.i(facetSubcategories, "facetSubcategories");
            this.category = tVar;
            this.subcategories = subcategories;
            this.facetSubcategories = facetSubcategories;
        }

        public /* synthetic */ ProductListCategoriesCarouselUiState(da0.t tVar, a70.c cVar, a70.c cVar2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : tVar, (i11 & 2) != 0 ? a70.a.a() : cVar, (i11 & 4) != 0 ? a70.a.a() : cVar2);
        }
    }

    /* JADX INFO: renamed from: id0.e4$j, reason: from toString */
    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJÄ\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b%\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\b5\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b6\u0010\u001eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010$\u001a\u0004\b8\u0010\u001eR\u0017\u0010\u0011\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b9\u00101\u001a\u0004\b:\u00103R\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u00103R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010$\u001a\u0004\b7\u0010\u001eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b:\u0010=\u001a\u0004\b9\u0010>R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u0010$\u001a\u0004\b;\u0010\u001eR\u0017\u0010\u0017\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b?\u00103R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010$\u001a\u0004\b@\u0010\u001eR\u0017\u0010B\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bA\u00101\u001a\u0004\bA\u00103R\u0017\u0010C\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\bC\u00103¨\u0006D"}, d2 = {"Lid0/e4$j;", "", "", "categoryId", "categoryName", "Ljd0/g;", "currentVisualization", "Lnl/kruidvat/customer/model/PLPType;", "plpType", "Lv4/r1;", "navBarColor", "", "isModal", "", "productsCount", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "showMedGuide", "showLottieLoading", "promoCode", "Lid0/e4$l;", "promoDetails", "searchedText", "showSearchBar", "brandImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljd0/g;Lnl/kruidvat/customer/model/PLPType;Lv4/r1;ZILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lid0/e4$l;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljd0/g;Lnl/kruidvat/customer/model/PLPType;Lv4/r1;ZILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lid0/e4$l;Ljava/lang/String;ZLjava/lang/String;)Lid0/e4$j;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "d", "Ljd0/g;", "e", "()Ljd0/g;", "Lnl/kruidvat/customer/model/PLPType;", "g", "()Lnl/kruidvat/customer/model/PLPType;", "Lv4/r1;", "f", "()Lv4/r1;", "Z", "r", "()Z", "I", "h", "p", "i", "o", "j", "m", "k", "l", "Lid0/e4$l;", "()Lid0/e4$l;", "n", "getBrandImageUrl", "q", "isList", "isGrid", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ProductListHeaderUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String categoryId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String categoryName;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final jd0.g currentVisualization;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final PLPType plpType;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final v4.r1 navBarColor;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isModal;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final int productsCount;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
        private final String subtitle;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean showMedGuide;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean showLottieLoading;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
        private final String promoCode;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
        private final PromoDetails promoDetails;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
        private final String searchedText;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean showSearchBar;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
        private final String brandImageUrl;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final boolean isList;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private final boolean isGrid;

        public /* synthetic */ ProductListHeaderUiState(String str, String str2, jd0.g gVar, PLPType pLPType, v4.r1 r1Var, boolean z11, int i11, String str3, String str4, boolean z12, boolean z13, String str5, PromoDetails promoDetails, String str6, boolean z14, String str7, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, gVar, pLPType, r1Var, z11, i11, str3, str4, z12, z13, str5, promoDetails, str6, z14, str7);
        }

        public static /* synthetic */ ProductListHeaderUiState b(ProductListHeaderUiState productListHeaderUiState, String str, String str2, jd0.g gVar, PLPType pLPType, v4.r1 r1Var, boolean z11, int i11, String str3, String str4, boolean z12, boolean z13, String str5, PromoDetails promoDetails, String str6, boolean z14, String str7, int i12, Object obj) {
            return productListHeaderUiState.a((i12 & 1) != 0 ? productListHeaderUiState.categoryId : str, (i12 & 2) != 0 ? productListHeaderUiState.categoryName : str2, (i12 & 4) != 0 ? productListHeaderUiState.currentVisualization : gVar, (i12 & 8) != 0 ? productListHeaderUiState.plpType : pLPType, (i12 & 16) != 0 ? productListHeaderUiState.navBarColor : r1Var, (i12 & 32) != 0 ? productListHeaderUiState.isModal : z11, (i12 & 64) != 0 ? productListHeaderUiState.productsCount : i11, (i12 & 128) != 0 ? productListHeaderUiState.title : str3, (i12 & 256) != 0 ? productListHeaderUiState.subtitle : str4, (i12 & 512) != 0 ? productListHeaderUiState.showMedGuide : z12, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? productListHeaderUiState.showLottieLoading : z13, (i12 & 2048) != 0 ? productListHeaderUiState.promoCode : str5, (i12 & 4096) != 0 ? productListHeaderUiState.promoDetails : promoDetails, (i12 & 8192) != 0 ? productListHeaderUiState.searchedText : str6, (i12 & 16384) != 0 ? productListHeaderUiState.showSearchBar : z14, (i12 & 32768) != 0 ? productListHeaderUiState.brandImageUrl : str7);
        }

        public final ProductListHeaderUiState a(String categoryId, String categoryName, jd0.g currentVisualization, PLPType plpType, v4.r1 navBarColor, boolean isModal, int productsCount, String title, String subtitle, boolean showMedGuide, boolean showLottieLoading, String promoCode, PromoDetails promoDetails, String searchedText, boolean showSearchBar, String brandImageUrl) {
            kotlin.jvm.internal.s.i(currentVisualization, "currentVisualization");
            return new ProductListHeaderUiState(categoryId, categoryName, currentVisualization, plpType, navBarColor, isModal, productsCount, title, subtitle, showMedGuide, showLottieLoading, promoCode, promoDetails, searchedText, showSearchBar, brandImageUrl, null);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getCategoryName() {
            return this.categoryName;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final jd0.g getCurrentVisualization() {
            return this.currentVisualization;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductListHeaderUiState)) {
                return false;
            }
            ProductListHeaderUiState productListHeaderUiState = (ProductListHeaderUiState) other;
            return kotlin.jvm.internal.s.e(this.categoryId, productListHeaderUiState.categoryId) && kotlin.jvm.internal.s.e(this.categoryName, productListHeaderUiState.categoryName) && this.currentVisualization == productListHeaderUiState.currentVisualization && this.plpType == productListHeaderUiState.plpType && kotlin.jvm.internal.s.e(this.navBarColor, productListHeaderUiState.navBarColor) && this.isModal == productListHeaderUiState.isModal && this.productsCount == productListHeaderUiState.productsCount && kotlin.jvm.internal.s.e(this.title, productListHeaderUiState.title) && kotlin.jvm.internal.s.e(this.subtitle, productListHeaderUiState.subtitle) && this.showMedGuide == productListHeaderUiState.showMedGuide && this.showLottieLoading == productListHeaderUiState.showLottieLoading && kotlin.jvm.internal.s.e(this.promoCode, productListHeaderUiState.promoCode) && kotlin.jvm.internal.s.e(this.promoDetails, productListHeaderUiState.promoDetails) && kotlin.jvm.internal.s.e(this.searchedText, productListHeaderUiState.searchedText) && this.showSearchBar == productListHeaderUiState.showSearchBar && kotlin.jvm.internal.s.e(this.brandImageUrl, productListHeaderUiState.brandImageUrl);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final v4.r1 getNavBarColor() {
            return this.navBarColor;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final PLPType getPlpType() {
            return this.plpType;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getProductsCount() {
            return this.productsCount;
        }

        public int hashCode() {
            String str = this.categoryId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.categoryName;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.currentVisualization.hashCode()) * 31;
            PLPType pLPType = this.plpType;
            int iHashCode3 = (iHashCode2 + (pLPType == null ? 0 : pLPType.hashCode())) * 31;
            v4.r1 r1Var = this.navBarColor;
            int iV = (((((iHashCode3 + (r1Var == null ? 0 : v4.r1.v(r1Var.getValue()))) * 31) + Boolean.hashCode(this.isModal)) * 31) + Integer.hashCode(this.productsCount)) * 31;
            String str3 = this.title;
            int iHashCode4 = (iV + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.subtitle;
            int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.showMedGuide)) * 31) + Boolean.hashCode(this.showLottieLoading)) * 31;
            String str5 = this.promoCode;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            PromoDetails promoDetails = this.promoDetails;
            int iHashCode7 = (iHashCode6 + (promoDetails == null ? 0 : promoDetails.hashCode())) * 31;
            String str6 = this.searchedText;
            int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.showSearchBar)) * 31;
            String str7 = this.brandImageUrl;
            return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getPromoCode() {
            return this.promoCode;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final PromoDetails getPromoDetails() {
            return this.promoDetails;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getSearchedText() {
            return this.searchedText;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getShowLottieLoading() {
            return this.showLottieLoading;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getShowMedGuide() {
            return this.showMedGuide;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getShowSearchBar() {
            return this.showSearchBar;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getIsList() {
            return this.isList;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getIsModal() {
            return this.isModal;
        }

        public String toString() {
            return "ProductListHeaderUiState(categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", currentVisualization=" + this.currentVisualization + ", plpType=" + this.plpType + ", navBarColor=" + this.navBarColor + ", isModal=" + this.isModal + ", productsCount=" + this.productsCount + ", title=" + this.title + ", subtitle=" + this.subtitle + ", showMedGuide=" + this.showMedGuide + ", showLottieLoading=" + this.showLottieLoading + ", promoCode=" + this.promoCode + ", promoDetails=" + this.promoDetails + ", searchedText=" + this.searchedText + ", showSearchBar=" + this.showSearchBar + ", brandImageUrl=" + this.brandImageUrl + ")";
        }

        private ProductListHeaderUiState(String str, String str2, jd0.g currentVisualization, PLPType pLPType, v4.r1 r1Var, boolean z11, int i11, String str3, String str4, boolean z12, boolean z13, String str5, PromoDetails promoDetails, String str6, boolean z14, String str7) {
            kotlin.jvm.internal.s.i(currentVisualization, "currentVisualization");
            this.categoryId = str;
            this.categoryName = str2;
            this.currentVisualization = currentVisualization;
            this.plpType = pLPType;
            this.navBarColor = r1Var;
            this.isModal = z11;
            this.productsCount = i11;
            this.title = str3;
            this.subtitle = str4;
            this.showMedGuide = z12;
            this.showLottieLoading = z13;
            this.promoCode = str5;
            this.promoDetails = promoDetails;
            this.searchedText = str6;
            this.showSearchBar = z14;
            this.brandImageUrl = str7;
            this.isList = currentVisualization == jd0.g.SINGLE;
            this.isGrid = currentVisualization == jd0.g.DOUBLE;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ProductListHeaderUiState(String str, String str2, jd0.g gVar, PLPType pLPType, v4.r1 r1Var, boolean z11, int i11, String str3, String str4, boolean z12, boolean z13, String str5, PromoDetails promoDetails, String str6, boolean z14, String str7, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            String str8 = (i12 & 1) != 0 ? null : str;
            String str9 = (i12 & 2) != 0 ? null : str2;
            jd0.g gVar2 = (i12 & 4) != 0 ? jd0.g.DOUBLE : gVar;
            PLPType pLPType2 = (i12 & 8) != 0 ? null : pLPType;
            v4.r1 r1Var2 = (i12 & 16) != 0 ? null : r1Var;
            boolean z15 = (i12 & 32) != 0 ? false : z11;
            int i13 = (i12 & 64) != 0 ? 0 : i11;
            String str10 = (i12 & 128) != 0 ? null : str3;
            String str11 = (i12 & 256) != 0 ? null : str4;
            boolean z16 = (i12 & 512) != 0 ? false : z12;
            boolean z17 = (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? false : z13;
            String str12 = (i12 & 2048) != 0 ? null : str5;
            PromoDetails promoDetails2 = (i12 & 4096) != 0 ? null : promoDetails;
            String str13 = (i12 & 8192) != 0 ? null : str6;
            boolean z18 = (i12 & 16384) != 0 ? false : z14;
            String str14 = str9;
            jd0.g gVar3 = gVar2;
            PLPType pLPType3 = pLPType2;
            v4.r1 r1Var3 = r1Var2;
            boolean z19 = z15;
            int i14 = i13;
            String str15 = str10;
            String str16 = str11;
            boolean z21 = z16;
            boolean z22 = z17;
            String str17 = str12;
            PromoDetails promoDetails3 = promoDetails2;
            this(str8, str14, gVar3, pLPType3, r1Var3, z19, i14, str15, str16, z21, z22, str17, promoDetails3, str13, z18, (i12 & 32768) != 0 ? null : str7, null);
        }
    }

    /* JADX INFO: renamed from: id0.e4$k, reason: from toString */
    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lid0/e4$k;", "", "", "enableMultiplePromos", "", "webViewUrl", "<init>", "(ZLjava/lang/String;)V", "a", "(ZLjava/lang/String;)Lid0/e4$k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "b", "Ljava/lang/String;", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ProductListUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean enableMultiplePromos;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String webViewUrl;

        /* JADX WARN: Multi-variable type inference failed */
        public ProductListUiState() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ProductListUiState b(ProductListUiState productListUiState, boolean z11, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = productListUiState.enableMultiplePromos;
            }
            if ((i11 & 2) != 0) {
                str = productListUiState.webViewUrl;
            }
            return productListUiState.a(z11, str);
        }

        public final ProductListUiState a(boolean enableMultiplePromos, String webViewUrl) {
            return new ProductListUiState(enableMultiplePromos, webViewUrl);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getEnableMultiplePromos() {
            return this.enableMultiplePromos;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getWebViewUrl() {
            return this.webViewUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductListUiState)) {
                return false;
            }
            ProductListUiState productListUiState = (ProductListUiState) other;
            return this.enableMultiplePromos == productListUiState.enableMultiplePromos && kotlin.jvm.internal.s.e(this.webViewUrl, productListUiState.webViewUrl);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.enableMultiplePromos) * 31;
            String str = this.webViewUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ProductListUiState(enableMultiplePromos=" + this.enableMultiplePromos + ", webViewUrl=" + this.webViewUrl + ")";
        }

        public ProductListUiState(boolean z11, String str) {
            this.enableMultiplePromos = z11;
            this.webViewUrl = str;
        }

        public /* synthetic */ ProductListUiState(boolean z11, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: renamed from: id0.e4$l, reason: from toString */
    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lid0/e4$l;", "", "", OTUXParamsKeys.OT_UX_DESCRIPTION, "dueDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class PromoDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String description;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String dueDate;

        public PromoDetails(String str, String str2) {
            this.description = str;
            this.dueDate = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDueDate() {
            return this.dueDate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromoDetails)) {
                return false;
            }
            PromoDetails promoDetails = (PromoDetails) other;
            return kotlin.jvm.internal.s.e(this.description, promoDetails.description) && kotlin.jvm.internal.s.e(this.dueDate, promoDetails.dueDate);
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.dueDate;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "PromoDetails(description=" + this.description + ", dueDate=" + this.dueDate + ")";
        }
    }

    /* JADX INFO: renamed from: id0.e4$m, reason: from toString */
    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lid0/e4$m;", "", "", "text", "", "isChecked", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class SearchOfflineNoteState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String text;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isChecked;

        /* JADX WARN: Multi-variable type inference failed */
        public SearchOfflineNoteState() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchOfflineNoteState)) {
                return false;
            }
            SearchOfflineNoteState searchOfflineNoteState = (SearchOfflineNoteState) other;
            return kotlin.jvm.internal.s.e(this.text, searchOfflineNoteState.text) && this.isChecked == searchOfflineNoteState.isChecked;
        }

        public int hashCode() {
            String str = this.text;
            return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isChecked);
        }

        public String toString() {
            return "SearchOfflineNoteState(text=" + this.text + ", isChecked=" + this.isChecked + ")";
        }

        public SearchOfflineNoteState(String str, boolean z11) {
            this.text = str;
            this.isChecked = z11;
        }

        public /* synthetic */ SearchOfflineNoteState(String str, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? false : z11);
        }
    }

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f37502b;

        static {
            int[] iArr = new int[PLPType.values().length];
            try {
                iArr[PLPType.PROMOTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PLPType.BRAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PLPType.CATEGORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PLPType.SEARCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f37501a = iArr;
            int[] iArr2 = new int[jd0.g.values().length];
            try {
                iArr2[jd0.g.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[jd0.g.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f37502b = iArr2;
        }
    }

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$deleteRecentTerms$1", f = "ProductListViewModel.kt", l = {753}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37503a;

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new o(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((o) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37503a;
            if (i11 == 0) {
                l30.v.b(obj);
                ba0.b bVar = e4.this.storage;
                this.f37503a = 1;
                if (bVar.e(this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$offlineNoteState$1$1", f = "ProductListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lid0/e4$m;", "<anonymous>", "(Ljava/lang/String;)Lid0/e4$m;"}, k = 3, mv = {2, 2, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<String, Continuation<? super SearchOfflineNoteState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f37506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<KVOfflineOrderEntryUiModel> f37507c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(List<KVOfflineOrderEntryUiModel> list, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f37507c = list;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, Continuation<? super SearchOfflineNoteState> continuation) {
            return ((p) create(str, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            p pVar = new p(this.f37507c, continuation);
            pVar.f37506b = obj;
            return pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String str = (String) this.f37506b;
            q30.b.f();
            if (this.f37505a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (str == null) {
                return null;
            }
            List<KVOfflineOrderEntryUiModel> list = this.f37507c;
            boolean z11 = false;
            if (list == null || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (kotlin.jvm.internal.s.e(((KVOfflineOrderEntryUiModel) it.next()).getSearchText(), str)) {
                        z11 = true;
                        break;
                    }
                }
            }
            return new SearchOfflineNoteState(str, z11);
        }
    }

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class q extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        q(Object obj) {
            super(1, obj, e4.class, "openWebView", "openWebView(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).B0(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$saveRecentTerms$1", f = "ProductListViewModel.kt", l = {759}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class r extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37508a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37510c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f37510c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new r(this.f37510c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((r) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37508a;
            if (i11 == 0) {
                l30.v.b(obj);
                ba0.b bVar = e4.this.storage;
                String str = this.f37510c;
                this.f37508a = 1;
                if (bVar.o(str, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$setBrand$1", f = "ProductListViewModel.kt", l = {524}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class s extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f37512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f37513c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f37515e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(String str, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f37515e = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new s(this.f37515e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((s) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37513c;
            if (i11 == 0) {
                l30.v.b(obj);
                KVApp.Companion companion = KVApp.INSTANCE;
                String str = (String) companion.get().E(aa0.a.CatalogId);
                String str2 = (String) companion.get().E(aa0.a.CatalogVersionId);
                if (str != null && !x60.r.q0(str) && str2 != null && !x60.r.q0(str2)) {
                    na0.c0 c0Var = e4.this.productsRepository;
                    List<String> listE = kotlin.collections.u.e(this.f37515e);
                    this.f37511a = kotlin.coroutines.jvm.internal.l.a(str);
                    this.f37512b = kotlin.coroutines.jvm.internal.l.a(str2);
                    this.f37513c = 1;
                    if (c0Var.m(str, str2, listE, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$setCategory$2", f = "ProductListViewModel.kt", l = {441}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class t extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e4 f37519d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(String str, String str2, e4 e4Var, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f37517b = str;
            this.f37518c = str2;
            this.f37519d = e4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new t(this.f37517b, this.f37518c, this.f37519d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((t) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37516a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (this.f37517b == null && this.f37518c != null) {
                    na0.c0 c0Var = this.f37519d.productsRepository;
                    String str = this.f37518c;
                    this.f37516a = 1;
                    if (c0Var.p(str, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$setPromoCode$3", f = "ProductListViewModel.kt", l = {489}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class u extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37520a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37522c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(String str, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f37522c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new u(this.f37522c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((u) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37520a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.c0 c0Var = e4.this.productsRepository;
                String str = this.f37522c;
                FieldsRequested fieldsRequested = FieldsRequested.FULL;
                this.f37520a = 1;
                obj = c0Var.t(str, fieldsRequested, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            List list = (List) obj;
            if (list != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    e4.this.highlightedProducts.setValue(list);
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$special$$inlined$flatMapLatest$1", f = "ProductListViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class v extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super SearchOfflineNoteState>, List<KVOfflineOrderEntryUiModel>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f37524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f37525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e4 f37526d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Continuation continuation, e4 e4Var) {
            super(3, continuation);
            this.f37526d = e4Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super SearchOfflineNoteState> hVar, List<KVOfflineOrderEntryUiModel> list, Continuation<? super l30.j0> continuation) {
            v vVar = new v(continuation, this.f37526d);
            vVar.f37524b = hVar;
            vVar.f37525c = list;
            return vVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37523a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f37524b;
                Object obj2 = this.f37525c;
                i70.g gVarL = i70.i.L(this.f37526d._offlineNote, new p((List) obj2, null));
                this.f37524b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f37525c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f37523a = 1;
                if (i70.i.w(hVar, gVarL, this) == objF) {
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

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$special$$inlined$flatMapLatest$2", f = "ProductListViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class w extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, List<? extends Product>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f37528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f37529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e4 f37530d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(Continuation continuation, e4 e4Var) {
            super(3, continuation);
            this.f37530d = e4Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, List<? extends Product> list, Continuation<? super l30.j0> continuation) {
            w wVar = new w(continuation, this.f37530d);
            wVar.f37528b = hVar;
            wVar.f37529c = list;
            return wVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37527a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f37528b;
                Object obj2 = this.f37529c;
                i70.g gVarF = ie0.i0.f(this.f37530d.highlightedProductsUseCase, (List) obj2, true, false, 4, null);
                this.f37528b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f37529c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f37527a = 1;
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$toggleWishlist$1", f = "ProductListViewModel.kt", l = {690}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class x extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37531a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Product f37533c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f37534d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g80.c f37535e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f37536f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ jd0.g f37537g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(Product product, int i11, g80.c cVar, boolean z11, jd0.g gVar, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f37533c = product;
            this.f37534d = i11;
            this.f37535e = cVar;
            this.f37536f = z11;
            this.f37537g = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new x(this.f37533c, this.f37534d, this.f37535e, this.f37536f, this.f37537g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((x) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37531a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.i0 i0Var = e4.this.productUseCase;
                Product product = this.f37533c;
                Integer numD = kotlin.coroutines.jvm.internal.b.d(this.f37534d);
                g80.c cVar = this.f37535e;
                boolean z11 = this.f37536f;
                jd0.g gVar = this.f37537g;
                this.f37531a = 1;
                if (i0Var.o(product, numD, cVar, z11, gVar, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$updateCartQuantity$2$1", f = "ProductListViewModel.kt", l = {720}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class y extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37538a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37540c;

        /* JADX INFO: compiled from: ProductListViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e4 f37541a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f37542b;

            a(e4 e4Var, String str) {
                this.f37541a = e4Var;
                this.f37542b = str;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<KVOfflineOrderEntryUiModel> list, Continuation<? super l30.j0> continuation) {
                String str = this.f37542b;
                Iterator<KVOfflineOrderEntryUiModel> it = list.iterator();
                int i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.s.e(it.next().getSearchText(), str)) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1) {
                    qb0.b bVar = this.f37541a.cartSharedPreferences;
                    String str2 = this.f37542b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    bVar.j(str2);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(String str, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f37540c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new y(this.f37540c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((y) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37538a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarW = i70.i.W(e4.this.cartSharedPreferences.g(), 1);
                a aVar = new a(e4.this, this.f37540c);
                this.f37538a = 1;
                if (gVarW.collect(aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ProductListViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListViewModel$updateCartQuantity$3$1", f = "ProductListViewModel.kt", l = {733}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class z extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37543a;

        z(Continuation<? super z> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e4.this.new z(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((z) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f37543a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f37543a = 1;
                if (f70.y0.b(1000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            na0.f.X(e4.this.cartRepository, false, 1, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e4(Application application, ProductListParams plpParams, na0.c0 productsRepository, na0.l0 wishlistRepository, na0.f cartRepository, na0.u notifyProductsRepository, na0.r marketplaceRepository, ba0.b storage, qb0.b cartPrefs, le0.e criteoUseCase, nl.kruidvat.customer.utils.n connectivityHandler, qb0.b cartSharedPreferences, le0.b criteoProductsUseCase, na0.k configurationsRepository, nl.kruidvat.customer.app.core.c urlManager) {
        int[] iArr;
        PLPType pLPType;
        super(application);
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(plpParams, "plpParams");
        kotlin.jvm.internal.s.i(productsRepository, "productsRepository");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(storage, "storage");
        kotlin.jvm.internal.s.i(cartPrefs, "cartPrefs");
        kotlin.jvm.internal.s.i(criteoUseCase, "criteoUseCase");
        kotlin.jvm.internal.s.i(connectivityHandler, "connectivityHandler");
        kotlin.jvm.internal.s.i(cartSharedPreferences, "cartSharedPreferences");
        kotlin.jvm.internal.s.i(criteoProductsUseCase, "criteoProductsUseCase");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.application = application;
        this.plpParams = plpParams;
        this.productsRepository = productsRepository;
        this.wishlistRepository = wishlistRepository;
        this.cartRepository = cartRepository;
        this.notifyProductsRepository = notifyProductsRepository;
        this.marketplaceRepository = marketplaceRepository;
        this.storage = storage;
        this.cartPrefs = cartPrefs;
        this.criteoUseCase = criteoUseCase;
        this.connectivityHandler = connectivityHandler;
        this.cartSharedPreferences = cartSharedPreferences;
        this.criteoProductsUseCase = criteoProductsUseCase;
        this.configurationsRepository = configurationsRepository;
        this.urlManager = urlManager;
        this.componentController = KVApp.INSTANCE.getApis().getComponentController();
        this.configurationsController = l30.n.b(new z30.a() { // from class: id0.x3
            @Override // z30.a
            public final Object invoke() {
                return e4.n0();
            }
        });
        i70.b0<ProductListUiState> b0VarA = i70.r0.a(new ProductListUiState(false, null, 3, null == true ? 1 : 0));
        this._productListUiState = b0VarA;
        this.productListUiState = i70.i.b(b0VarA);
        i70.b0<ProductListHeaderUiState> b0VarA2 = i70.r0.a(new ProductListHeaderUiState(null, null, null, null, null, false, 0, null, null, false, false, null, null, null, false, null, 65535, null));
        this._productListHeaderUiState = b0VarA2;
        this.productListHeaderUiState = i70.i.b(b0VarA2);
        int i11 = 7;
        i70.b0<ProductListCategoriesCarouselUiState> b0VarA3 = i70.r0.a(new ProductListCategoriesCarouselUiState(null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, i11, null == true ? 1 : 0));
        this._productListCategoriesCarouselUiState = b0VarA3;
        this.productListCategoriesCarouselUiState = i70.i.b(b0VarA3);
        i70.b0<ProductListActionsUiState> b0VarA4 = i70.r0.a(new ProductListActionsUiState(0, null == true ? 1 : 0, false, i11, null == true ? 1 : 0));
        this._productListActionsUiState = b0VarA4;
        this.productListActionsUiState = i70.i.b(b0VarA4);
        this.searchHistoryState = storage.h();
        this.quantityUpdateCartJob = f70.w2.b(null, 1, null);
        this._offlineNote = i70.r0.a(null);
        this.offlineNoteState = i70.i.Y(cartPrefs.g(), new v(null, this));
        DefaultConstructorMarker defaultConstructorMarker = null;
        ie0.i0 i0Var = new ie0.i0(t(), androidx.view.e1.a(this), cartRepository, wishlistRepository, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager, null, 256, defaultConstructorMarker);
        this.productUseCase = i0Var;
        this.pagingData = i0Var.j(l9.d.a(new l9.l0(new l9.m0(20, 10, false, 20, 0, 0, 48, null), 0, new z30.a() { // from class: id0.y3
            @Override // z30.a
            public final Object invoke() {
                return e4.C0(this.f37965a);
            }
        }).a(), androidx.view.e1.a(this)));
        this.filtersUseCase = new ld0.d(androidx.view.e1.a(this), plpParams.getPlpType());
        this.currentSubcategories = kotlin.collections.u.n();
        this.highlightedProductsUseCase = new ie0.i0(t(), androidx.view.e1.a(this), cartRepository, wishlistRepository, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager, null, 256, defaultConstructorMarker);
        i70.b0<List<Product>> b0VarA5 = i70.r0.a(kotlin.collections.u.n());
        this.highlightedProducts = b0VarA5;
        this.highlightedProductsUiState = i70.i.Y(b0VarA5, new w(null, this));
        lk0.a.INSTANCE.a("init PLP " + plpParams, new Object[0]);
        String sort = plpParams.getSort();
        if (sort != null) {
            this.initialSortCode = sort;
        }
        C1427h.b(androidx.view.e1.a(this), null, new b(null), 1, null);
        PLPType plpType = plpParams.getPlpType();
        while (true) {
            ProductListHeaderUiState value = b0VarA2.getValue();
            ProductListHeaderUiState productListHeaderUiState = value;
            boolean z11 = plpType == PLPType.SEARCH && this.plpParams.getShowSearchBar();
            NavigationCategoryHierarchy category = this.plpParams.getCategory();
            String categoryCode = category != null ? category.getCategoryCode() : null;
            NavigationCategoryHierarchy category2 = this.plpParams.getCategory();
            String name = category2 != null ? category2.getName() : null;
            iArr = n.f37501a;
            pLPType = plpType;
            if (b0VarA2.d(value, ProductListHeaderUiState.b(productListHeaderUiState, categoryCode, name, z11 ? jd0.g.SINGLE : jd0.g.DOUBLE, pLPType, v4.r1.j(iArr[plpType.ordinal()] == 1 ? ce0.a.d0() : ce0.a.c()), this.plpParams.getIsModal(), 0, null, null, false, plpType.isPurchasedProduct(), null, null, null, z11, null, 48064, null))) {
                break;
            } else {
                plpType = pLPType;
            }
        }
        switch (iArr[pLPType.ordinal()]) {
            case 1:
                String promoCode = this.productListHeaderUiState.getValue().getPromoCode();
                if (promoCode == null || x60.r.q0(promoCode)) {
                    I0(this.plpParams.getPromoCode(), this.plpParams.getQuery());
                }
                break;
            case 2:
                String str = (String) KVApp.INSTANCE.get().E(aa0.a.PLPMasterBrandNameFacetCode);
                if (str != null && !x60.r.q0(str)) {
                    this.filtersUseCase.l(str);
                }
                String brandCode = this.plpParams.getBrandCode();
                if (brandCode != null) {
                    F0(brandCode);
                }
                break;
            case 3:
                if (this.productListCategoriesCarouselUiState.getValue().getCategory() == null) {
                    G0(this.plpParams.getCategory(), this.plpParams.getQuery());
                }
                break;
            case 4:
                M0(this.plpParams.getSearchTerm(), this.plpParams.getQuery());
                break;
            case 5:
                K0(false);
                break;
            case 6:
                K0(true);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        List list = (List) KVApp.INSTANCE.get().E(aa0.a.HiddenFacets);
        if (kotlin.jvm.internal.s.e(this.connectivityHandler.d().getValue().getConnectionState(), "CONNECTED")) {
            f70.k.d(androidx.view.e1.a(this), null, null, new c(pLPType, list, null), 3, null);
            f70.k.d(androidx.view.e1.a(this), null, null, new d(null), 3, null);
            f70.k.d(androidx.view.e1.a(this), null, null, new e(null), 3, null);
            f70.k.d(androidx.view.e1.a(this), null, null, new f(null), 3, null);
            f70.k.d(androidx.view.e1.a(this), null, null, new g(null), 3, null);
            f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new a(null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(String url) {
        ProductListUiState value;
        i70.b0<ProductListUiState> b0Var = this._productListUiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, ProductListUiState.b(value, false, url, 1, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l9.x0 C0(e4 e4Var) {
        na0.c0 c0Var = e4Var.productsRepository;
        PLPType plpType = e4Var.plpParams.getPlpType();
        NavigationCategoryHierarchy category = e4Var.plpParams.getCategory();
        String categoryCode = category != null ? category.getCategoryCode() : null;
        if (categoryCode == null) {
            categoryCode = "";
        }
        return na0.c0.l(c0Var, null, plpType, categoryCode, new q(e4Var), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchParams H0(String str, String str2, e4 e4Var, SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        SearchParams searchParamsE = SearchParams.e(it, PLPType.CATEGORY, str, str2, null, 8, null);
        if (e4Var.initialSearchParams == null) {
            e4Var.initialSearchParams = searchParamsE;
        }
        return searchParamsE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchParams J0(String str, String str2, e4 e4Var, SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        SearchParams searchParamsE = SearchParams.e(it, PLPType.PROMOTION, str, str2, null, 8, null);
        if (e4Var.initialSearchParams == null) {
            e4Var.initialSearchParams = searchParamsE;
        }
        return searchParamsE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchParams L0(boolean z11, e4 e4Var, SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        SearchParams searchParamsE = SearchParams.e(it, z11 ? PLPType.PURCHASED_PRODUCTS_IN_OFFER : PLPType.PURCHASED_PRODUCTS, null, z11 ? "::isPromoItem:true" : null, null, 10, null);
        if (e4Var.initialSearchParams == null) {
            e4Var.initialSearchParams = searchParamsE;
        }
        return searchParamsE;
    }

    public static /* synthetic */ void N0(e4 e4Var, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        e4Var.M0(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchParams O0(String str, String str2, e4 e4Var, SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        SearchParams searchParamsE = SearchParams.e(it, PLPType.SEARCH, null, str == null ? str2 : str, null, 10, null);
        e4Var.initialSearchParams = searchParamsE;
        return searchParamsE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchParams Q0(SortType sortType, SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        return SearchParams.e(it, null, null, null, sortType, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchParams S0(SearchParams searchParams, SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        return searchParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchParams U0(boolean z11, List list, SearchParams params) {
        String str;
        String str2;
        List listP0;
        kotlin.jvm.internal.s.i(params, "params");
        if (z11) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String code = ((Value) it.next()).getCode();
                if (code != null) {
                    str = "masterBrandName:" + x60.r.P(code, " ", "+", false, 4, null);
                } else {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            String strC0 = kotlin.collections.u.C0(arrayList, ":", null, null, 0, null, null, 62, null);
            String query = params.getQuery();
            if (query == null) {
                SortType sorting = params.getSorting();
                query = ":" + (sorting != null ? sorting.getCode() : null);
            }
            return SearchParams.e(params, null, null, x60.r.P(query, ":" + strC0, "", false, 4, null), null, 11, null);
        }
        StringBuilder sb2 = new StringBuilder();
        String str3 = "";
        if (params.getPlpType() == PLPType.SEARCH) {
            String query2 = params.getQuery();
            String str4 = (query2 == null || (listP0 = x60.r.P0(query2, new String[]{":"}, false, 0, 6, null)) == null) ? null : (String) kotlin.collections.u.u0(listP0);
            if (str4 != null) {
                str3 = str4;
            }
        }
        sb2.append(str3 + ":");
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String code2 = ((Value) it2.next()).getCode();
            if (code2 != null) {
                str2 = "masterBrandName:" + x60.r.P(code2, " ", "+", false, 4, null);
            } else {
                str2 = null;
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
        }
        sb2.append(":" + kotlin.collections.u.C0(arrayList2, ":", null, null, 0, null, null, 62, null));
        return SearchParams.e(params, null, null, sb2.toString(), null, 11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchParams X0(boolean z11, SearchParams params) {
        String strP;
        String str;
        kotlin.jvm.internal.s.i(params, "params");
        String query = params.getQuery();
        String strP2 = null;
        if (z11) {
            if (query != null && (strP = x60.r.P(query, "::isPromoItem:true", "", false, 4, null)) != null) {
                strP2 = x60.r.P(strP, ":isPromoItem:true", "", false, 4, null);
            }
        } else {
            if (query == null || query.length() == 0) {
                str = "::isPromoItem:true";
                return SearchParams.e(params, null, null, str, null, 11, null);
            }
            if (x60.r.b0(query, ":", false, 2, null)) {
                strP2 = query + ":isPromoItem:true";
            } else {
                strP2 = query + "::isPromoItem:true";
            }
        }
        str = strP2;
        return SearchParams.e(params, null, null, str, null, 11, null);
    }

    public static /* synthetic */ void a1(e4 e4Var, CartUpdate cartUpdate, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        e4Var.Z0(cartUpdate, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b1(e4 e4Var, int i11) {
        c.EventUiState value;
        c.EventUiState eventUiState;
        i70.b0<c.EventUiState> b0VarZ = e4Var.z();
        do {
            value = b0VarZ.getValue();
            eventUiState = value;
        } while (!b0VarZ.d(value, eventUiState.a(C3837g5.s(kotlin.collections.u.Q0(eventUiState.b(), new c.a.CartWarnings(new OrderWarning(i11, OrderWarning.a.MAXIMALE)))))));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c1(e4 e4Var, CartUpdate cartUpdate, String str) {
        f70.k.d(androidx.view.e1.a(e4Var), null, null, e4Var.new y(str, null), 3, null);
        d80.a aVar = d80.a.f23479a;
        aVar.i(CartUpdate.b(cartUpdate, null, null, aVar.g(e4Var.plpParams.getPlpType()), null, 11, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d1(e4 e4Var) {
        b2.a.a(e4Var.quantityUpdateCartJob, null, 1, null);
        e4Var.quantityUpdateCartJob = f70.w2.b(null, 1, null);
        f70.k.d(androidx.view.e1.a(e4Var), e4Var.quantityUpdateCartJob, null, e4Var.new z(null), 2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigurationsController n0() {
        return KVApp.INSTANCE.getApis().getConfigurationsController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConfigurationsController q0() {
        return (ConfigurationsController) this.configurationsController.getValue();
    }

    public final void A0() {
        ProductListHeaderUiState value;
        ProductListHeaderUiState productListHeaderUiState;
        jd0.g gVar;
        i70.b0<ProductListHeaderUiState> b0Var = this._productListHeaderUiState;
        do {
            value = b0Var.getValue();
            productListHeaderUiState = value;
            int i11 = n.f37502b[productListHeaderUiState.getCurrentVisualization().ordinal()];
            if (i11 == 1) {
                gVar = jd0.g.DOUBLE;
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                gVar = jd0.g.SINGLE;
            }
        } while (!b0Var.d(value, ProductListHeaderUiState.b(productListHeaderUiState, null, null, gVar, null, null, false, 0, null, null, false, false, null, null, null, false, null, 65531, null)));
    }

    public final void D0() {
        List listP0;
        SearchParams searchParams = this.initialSearchParams;
        if (searchParams != null) {
            ld0.d dVar = this.filtersUseCase;
            PLPType plpType = searchParams.getPlpType();
            int i11 = plpType == null ? -1 : n.f37501a[plpType.ordinal()];
            String query = null;
            String categoryCode = (i11 == 1 || i11 == 2 || i11 == 3) ? searchParams.getCategoryCode() : null;
            PLPType plpType2 = searchParams.getPlpType();
            int i12 = plpType2 != null ? n.f37501a[plpType2.ordinal()] : -1;
            if (i12 == 4) {
                String query2 = searchParams.getQuery();
                if (query2 != null && (listP0 = x60.r.P0(query2, new String[]{":"}, false, 0, 6, null)) != null) {
                    query = (String) kotlin.collections.u.u0(listP0);
                }
            } else if (i12 == 5 || i12 == 6) {
                query = searchParams.getQuery();
            }
            dVar.o(SearchParams.e(searchParams, null, categoryCode, query, null, 9, null));
        }
    }

    public final void E0(String term) {
        kotlin.jvm.internal.s.i(term, "term");
        f70.k.d(androidx.view.e1.a(this), null, null, new r(term, null), 3, null);
    }

    public final void F0(String brandCode) {
        kotlin.jvm.internal.s.i(brandCode, "brandCode");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new s(brandCode, null), 2, null);
    }

    public final void G0(NavigationCategoryHierarchy category, final String query) {
        if (category == null) {
            return;
        }
        String name = category.getName();
        boolean z11 = true;
        String str = !(name == null || x60.r.q0(name)) ? name : null;
        final String categoryCode = category.getCategoryCode();
        i70.b0<ProductListHeaderUiState> b0Var = this._productListHeaderUiState;
        while (true) {
            ProductListHeaderUiState value = b0Var.getValue();
            ProductListHeaderUiState productListHeaderUiState = value;
            List list = (List) ((KVApp) t()).E(aa0.a.MedGuideCategoryCodes);
            if (b0Var.d(value, ProductListHeaderUiState.b(productListHeaderUiState, null, null, null, null, null, false, 0, str, null, (list == null || kotlin.collections.u.h0(list, categoryCode) != z11) ? false : z11, false, null, null, null, false, null, 64895, null))) {
                break;
            } else {
                z11 = true;
            }
        }
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new t(str, categoryCode, this, null), 2, null);
        this.productsRepository.F(new z30.l() { // from class: id0.t3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e4.H0(categoryCode, query, this, (SearchParams) obj);
            }
        });
        List<NavigationCategoryHierarchy> subcategories = category.getSubcategories();
        if (subcategories == null) {
            subcategories = kotlin.collections.u.n();
        }
        this.currentSubcategories = subcategories;
    }

    public final void I0(String promoCode, final String query) {
        if (promoCode == null) {
            return;
        }
        i70.b0<ProductListHeaderUiState> b0Var = this._productListHeaderUiState;
        while (true) {
            ProductListHeaderUiState value = b0Var.getValue();
            i70.b0<ProductListHeaderUiState> b0Var2 = b0Var;
            if (b0Var2.d(value, ProductListHeaderUiState.b(value, null, null, null, null, null, false, 0, null, null, false, false, promoCode, null, null, false, null, 63487, null))) {
                final String str = "promo_" + promoCode;
                this.productsRepository.F(new z30.l() { // from class: id0.a4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return e4.J0(str, query, this, (SearchParams) obj);
                    }
                });
                f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new u(str, null), 2, null);
                return;
            }
            b0Var = b0Var2;
        }
    }

    public final void K0(final boolean isPromoActive) {
        ProductListHeaderUiState value;
        ProductListHeaderUiState productListHeaderUiState;
        KVApp kVApp = (KVApp) t();
        i70.b0<ProductListHeaderUiState> b0Var = this._productListHeaderUiState;
        do {
            value = b0Var.getValue();
            productListHeaderUiState = value;
        } while (!b0Var.d(value, isPromoActive ? ProductListHeaderUiState.b(productListHeaderUiState, null, null, null, null, null, false, 0, kVApp.getString(nl.kruidvat.voordeelkaart.R.string.purchased_products_inpromp_title), null, false, false, null, null, null, false, null, 65407, null) : ProductListHeaderUiState.b(productListHeaderUiState, null, null, null, null, null, false, 0, kVApp.getString(nl.kruidvat.voordeelkaart.R.string.purchased_products_title), null, false, false, null, null, null, false, null, 65407, null)));
        this.productsRepository.F(new z30.l() { // from class: id0.z3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e4.L0(isPromoActive, this, (SearchParams) obj);
            }
        });
    }

    public final void M0(final String searchTerm, final String query) {
        final e4 e4Var;
        d80.a.f23479a.f(new z80.b(searchTerm, new c.Search(searchTerm == null ? "" : searchTerm)));
        if (searchTerm != null) {
            i70.b0<ProductListHeaderUiState> b0Var = this._productListHeaderUiState;
            while (true) {
                ProductListHeaderUiState value = b0Var.getValue();
                i70.b0<ProductListHeaderUiState> b0Var2 = b0Var;
                if (b0Var2.d(value, ProductListHeaderUiState.b(value, null, null, null, null, null, false, 0, null, null, false, false, null, null, searchTerm, false, null, 57343, null))) {
                    break;
                } else {
                    b0Var = b0Var2;
                }
            }
            e4Var = this;
            e4Var._offlineNote.setValue(searchTerm);
        } else {
            e4Var = this;
        }
        e4Var.productsRepository.F(new z30.l() { // from class: id0.c4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e4.O0(query, searchTerm, e4Var, (SearchParams) obj);
            }
        });
    }

    public final void P0(SortType sorting) {
        final SortType sortType;
        SearchParams searchParamsE;
        String name;
        i70.b0<ProductListActionsUiState> b0Var = this._productListActionsUiState;
        while (true) {
            ProductListActionsUiState value = b0Var.getValue();
            sortType = sorting;
            if (b0Var.d(value, ProductListActionsUiState.b(value, 0, sortType, kotlin.jvm.internal.s.e(sorting, kotlin.collections.u.u0(this.filtersUseCase.i().getValue().m())), 1, null))) {
                break;
            } else {
                sorting = sortType;
            }
        }
        this.productsRepository.F(new z30.l() { // from class: id0.b4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e4.Q0(sortType, (SearchParams) obj);
            }
        });
        SearchParams searchParams = this.initialSearchParams;
        if (searchParams != null) {
            searchParamsE = SearchParams.e(searchParams, null, null, null, sortType, 7, null);
            sortType = sortType;
        } else {
            searchParamsE = null;
        }
        this.initialSearchParams = searchParamsE;
        if (sortType == null || (name = sortType.getName()) == null) {
            return;
        }
        e90.a.f25306a.a(new SortItemListEvent(name));
    }

    public final void R0() {
        final SearchParams searchParamsK = this.filtersUseCase.k();
        if (searchParamsK == null) {
            return;
        }
        this.productsRepository.F(new z30.l() { // from class: id0.d4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e4.S0(searchParamsK, (SearchParams) obj);
            }
        });
    }

    public final void T0(final boolean isActive, final List<Value> values) {
        kotlin.jvm.internal.s.i(values, "values");
        this.productsRepository.F(new z30.l() { // from class: id0.u3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e4.U0(isActive, values, (SearchParams) obj);
            }
        });
    }

    public final void V0(String note) {
        kotlin.jvm.internal.s.i(note, "note");
        this.cartPrefs.n(note);
    }

    public final void W0(final boolean isActive) {
        this.productsRepository.F(new z30.l() { // from class: id0.s3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e4.X0(isActive, (SearchParams) obj);
            }
        });
    }

    public final void Y0(Product product, int index, g80.c listId, boolean isSponsored, jd0.g visualization) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(listId, "listId");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new x(product, index, listId, isSponsored, visualization, null), 2, null);
    }

    public final void Z0(final CartUpdate cartUpdate, final String searchTerms) {
        kotlin.jvm.internal.s.i(cartUpdate, "cartUpdate");
        this.productUseCase.p(cartUpdate.getProduct(), cartUpdate.getQuantityUpdate().getNewQuantity(), new z30.l() { // from class: id0.r3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e4.b1(this.f37894a, ((Integer) obj).intValue());
            }
        }, new z30.a() { // from class: id0.v3
            @Override // z30.a
            public final Object invoke() {
                return e4.c1(this.f37939a, cartUpdate, searchTerms);
            }
        }, new z30.a() { // from class: id0.w3
            @Override // z30.a
            public final Object invoke() {
                return e4.d1(this.f37946a);
            }
        });
    }

    public final void e1(String text) {
        kotlin.jvm.internal.s.i(text, "text");
        this._offlineNote.setValue(text);
    }

    public final void m0(Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        this.cartPrefs.e(product);
    }

    public final void o0() {
        ProductListUiState value;
        i70.b0<ProductListUiState> b0Var = this._productListUiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, ProductListUiState.b(value, false, null, 1, null)));
    }

    public final void p0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new o(null), 3, null);
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public final le0.b getCriteoProductsUseCase() {
        return this.criteoProductsUseCase;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final ld0.d getFiltersUseCase() {
        return this.filtersUseCase;
    }

    public final i70.g<List<ProductUiState>> t0() {
        return this.highlightedProductsUiState;
    }

    public final i70.g<SearchOfflineNoteState> u0() {
        return this.offlineNoteState;
    }

    public final i70.g<l9.n0<ProductUiState>> v0() {
        return this.pagingData;
    }

    public final i70.p0<ProductListActionsUiState> w0() {
        return this.productListActionsUiState;
    }

    public final i70.p0<ProductListHeaderUiState> x0() {
        return this.productListHeaderUiState;
    }

    public final i70.p0<ProductListUiState> y0() {
        return this.productListUiState;
    }

    public final i70.g<Set<String>> z0() {
        return this.searchHistoryState;
    }
}
