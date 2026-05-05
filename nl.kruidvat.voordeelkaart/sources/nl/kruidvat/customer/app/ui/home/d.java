package nl.kruidvat.customer.app.ui.home;

import android.app.Application;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.user.CrmInformation;
import com.ovolab.asw.consumer2.network.model.user.CrmSegment;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry;
import com.ovolab.asw.consumer2.network.model.wishlist.Wishlist;
import com.ovolab.criteo.ASWCriteo;
import f70.b2;
import f70.e1;
import f70.k0;
import f70.o0;
import i70.f0;
import i70.h0;
import i70.p0;
import i70.r0;
import ie0.ProductUiState;
import ie0.i0;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C1431l;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import l30.j0;
import lb0.KVConsignmentUiModel;
import lc0.HomeBannerOrders;
import lc0.LoadingState;
import lc0.LoyaltySignUpState;
import lc0.StoreState;
import lc0.a3;
import lc0.b3;
import lc0.p3;
import na0.GandalfUIState;
import na0.WishlistState;
import na0.g0;
import na0.l0;
import nc0.HomeUIState;
import nc0.LastOrderParams;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.home.a;
import nl.kruidvat.customer.app.ui.home.b;
import oc0.b;
import tj0.DefinitionParameters;
import vz.GandalfUIHomepage;
import vz.GandalfUIMultipleHP;
import x5.TextStyle;

/* JADX INFO: compiled from: HomeViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 È\u00012\u00020\u0001:\u0002É\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001e¢\u0006\u0004\b!\u0010 J\u0015\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001e¢\u0006\u0004\b&\u0010 J\u0015\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u001e¢\u0006\u0004\b+\u0010 J\u0015\u0010.\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u001e2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u001e¢\u0006\u0004\b4\u0010 J\u0015\u00107\u001a\u00020\u001e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\u00020\u001e2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001eH\u0002¢\u0006\u0004\b=\u0010 J\u000f\u0010>\u001a\u00020\u001eH\u0002¢\u0006\u0004\b>\u0010 J\u000f\u0010?\u001a\u00020\u001eH\u0002¢\u0006\u0004\b?\u0010 J\u000f\u0010@\u001a\u00020\u001eH\u0002¢\u0006\u0004\b@\u0010 J\u000f\u0010A\u001a\u00020\u001eH\u0002¢\u0006\u0004\bA\u0010 J\u0017\u0010D\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u001eH\u0002¢\u0006\u0004\bF\u0010 J\u000f\u0010G\u001a\u00020\u001eH\u0002¢\u0006\u0004\bG\u0010 J\u000f\u0010H\u001a\u00020\u001eH\u0002¢\u0006\u0004\bH\u0010 J\u000f\u0010I\u001a\u00020\u001eH\u0002¢\u0006\u0004\bI\u0010 J\u000f\u0010J\u001a\u00020\u001eH\u0002¢\u0006\u0004\bJ\u0010 J\u000f\u0010K\u001a\u00020\u001eH\u0002¢\u0006\u0004\bK\u0010 J\u000f\u0010L\u001a\u00020\u001eH\u0002¢\u0006\u0004\bL\u0010 J\u001d\u0010O\u001a\u00020N2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020'0\u001aH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u001eH\u0002¢\u0006\u0004\bQ\u0010 J\u0010\u0010R\u001a\u00020\u001eH\u0082@¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u001e2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u0018\u0010Y\u001a\u00020\u001e2\u0006\u0010X\u001a\u00020\u001bH\u0082@¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\u00020\u001e2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0\u001aH\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u001eH\u0002¢\u0006\u0004\b_\u0010 J\u000f\u0010`\u001a\u00020\u001eH\u0002¢\u0006\u0004\b`\u0010 J\u0017\u0010a\u001a\u00020\u001e2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\ba\u00108J\u001f\u0010c\u001a\u00020\u001e2\u0006\u00106\u001a\u0002052\u0006\u0010b\u001a\u000200H\u0002¢\u0006\u0004\bc\u0010dJ\"\u0010f\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020\u001b2\b\u0010X\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0004\bf\u0010gR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u001b\u0010}\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u0088\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001f\u0010\u0091\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R$\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u0092\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001f\u0010\u009c\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R$\u0010¢\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u009d\u00018\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\u001f\u0010¥\u0001\u001a\n\u0012\u0005\u0012\u00030£\u00010\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010\u009b\u0001R$\u0010«\u0001\u001a\n\u0012\u0005\u0012\u00030£\u00010¦\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R$\u0010\u00ad\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001a0\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u009b\u0001R)\u0010°\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001a0\u009d\u00018\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010\u009f\u0001\u001a\u0006\b¯\u0001\u0010¡\u0001R$\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010\u009d\u00018\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010\u009f\u0001\u001a\u0006\b³\u0001\u0010¡\u0001R$\u0010¸\u0001\u001a\n\u0012\u0005\u0012\u00030µ\u00010¦\u00018\u0006¢\u0006\u0010\n\u0006\b¶\u0001\u0010¨\u0001\u001a\u0006\b·\u0001\u0010ª\u0001R$\u0010¼\u0001\u001a\n\u0012\u0005\u0012\u00030¹\u00010¦\u00018\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010¨\u0001\u001a\u0006\b»\u0001\u0010ª\u0001R \u0010Á\u0001\u001a\u00030½\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¾\u0001\u0010z\u001a\u0006\b¿\u0001\u0010À\u0001R\u001d\u0010Ç\u0001\u001a\u00030Â\u00018\u0006¢\u0006\u0010\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001¨\u0006Ê\u0001"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/d;", "Lpa0/c;", "Landroid/app/Application;", "app", "Lba0/b;", "localStorage", "Lna0/o;", "homeRepository", "Lgz/a;", "gandalfUIRepository", "Lna0/x;", "ordersRepository", "Lna0/g0;", "storesRepository", "Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "Lie0/i0;", "productUseCase", "Lna0/l0;", "wishlistRepository", "Lie0/c0;", "offersUseCase", "<init>", "(Landroid/app/Application;Lba0/b;Lna0/o;Lgz/a;Lna0/x;Lna0/g0;Lcom/ovolab/criteo/ASWCriteo;Lie0/i0;Lna0/l0;Lie0/c0;)V", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "", "Q0", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)Ljava/util/List;", "Ll30/j0;", "D0", "()V", "E0", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "store", "l1", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;)V", "J0", "Llb0/b;", "consignment", "X0", "(Llb0/b;)V", "j1", "", "isLoading", "o1", "(Z)V", "", "index", "g1", "(I)V", "h1", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "m1", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "Lnl/kruidvat/customer/app/ui/home/a;", "uiAction", "S0", "(Lnl/kruidvat/customer/app/ui/home/a;)V", "Y0", "c1", "B0", "C0", "k1", "", "error", "R0", "(Ljava/lang/Throwable;)V", "w0", "v0", "A0", "Z0", "y0", "z0", "x0", "consignments", "Lnc0/y0;", "t0", "(Ljava/util/List;)Lnc0/y0;", "u0", "a1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loc0/b$a;", "result", "T0", "(Loc0/b$a;)V", "url", "d1", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpz/a;", "components", "U0", "(Ljava/util/List;)V", "i1", "b1", "s0", "newQuantity", "n1", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;I)V", "name", "f1", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Lba0/b;", "h", "Lna0/o;", "i", "Lna0/x;", "j", "Lna0/g0;", "k", "Lcom/ovolab/criteo/ASWCriteo;", "l", "Lie0/i0;", "m", "Lna0/l0;", "n", "Lie0/c0;", "Lne0/a;", "o", "Ll30/m;", "L0", "()Lne0/a;", "locationProvider", "Loc0/m;", "p", "Loc0/m;", "manageHomeCartUseCase", "Loc0/b;", "q", "Loc0/b;", "gandalfUIUseCase", "r", "Z", "isInitializing", "Lf70/b2;", "x", "Lf70/b2;", "gandalfPageJob", "Li70/a0;", "Lnl/kruidvat/customer/app/ui/home/b;", "y", "Li70/a0;", "_onNavigation", "Li70/f0;", "A", "Li70/f0;", "O0", "()Li70/f0;", "onNavigation", "Li70/b0;", "Lnc0/t0;", "B", "Li70/b0;", "_uiState", "Li70/p0;", "C", "Li70/p0;", "P0", "()Li70/p0;", "uiState", "Llc0/k3;", m20.a.f49006c, "_loadingState", "Li70/g;", "E", "Li70/g;", "K0", "()Li70/g;", "loadingState", "F", "_consignmentsState", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "G0", "consignmentsState", "Lna0/q;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "I0", "gandalfState", "Llc0/q3;", "M", "N0", "nearestStoreState", "Llc0/m3;", "N", "M0", "loyaltySignUpState", "Llc0/b3;", "Q", "H0", "()Llc0/b3;", "gandalfPageUseCase", "Lmc0/a;", "X", "Lmc0/a;", "getGandalfUIComponentsHandler", "()Lmc0/a;", "gandalfUIComponentsHandler", "Y", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends pa0.c {
    public static final int Z = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final f0<nl.kruidvat.customer.app.ui.home.b> onNavigation;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final i70.b0<HomeUIState> _uiState;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final p0<HomeUIState> uiState;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final i70.b0<LoadingState> _loadingState;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final i70.g<LoadingState> loadingState;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final i70.b0<List<KVConsignmentUiModel>> _consignmentsState;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final p0<List<KVConsignmentUiModel>> consignmentsState;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final p0<GandalfUIState> gandalfState;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final i70.g<StoreState> nearestStoreState;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final i70.g<LoyaltySignUpState> loyaltySignUpState;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final l30.m gandalfPageUseCase;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final mc0.a gandalfUIComponentsHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ba0.b localStorage;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final na0.o homeRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.x ordersRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g0 storesRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ASWCriteo aswCriteo;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i0 productUseCase;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final l0 wishlistRepository;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final ie0.c0 offersUseCase;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final l30.m locationProvider;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final oc0.m manageHomeCartUseCase;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final oc0.b gandalfUIUseCase;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isInitializing;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private b2 gandalfPageJob;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final i70.a0<nl.kruidvat.customer.app.ui.home.b> _onNavigation;

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$special$$inlined$flatMapLatest$1", f = "HomeViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class a0 extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super LoadingState>, LoadingState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f54123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f54124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f54125d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(Continuation continuation, d dVar) {
            super(3, continuation);
            this.f54125d = dVar;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super LoadingState> hVar, LoadingState loadingState, Continuation<? super j0> continuation) {
            a0 a0Var = new a0(continuation, this.f54125d);
            a0Var.f54123b = hVar;
            a0Var.f54124c = loadingState;
            return a0Var.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54122a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f54123b;
                Object obj2 = this.f54124c;
                i70.g gVarL = i70.i.L(this.f54125d.I0(), new u((LoadingState) obj2, null));
                this.f54123b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f54124c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f54122a = 1;
                if (i70.i.w(hVar, gVarL, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectBuyAgainProducts$1", f = "HomeViewModel.kt", l = {384}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54126a;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectBuyAgainProducts$1$1", f = "HomeViewModel.kt", l = {386}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54128a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f54129b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectBuyAgainProducts$1$1$1", f = "HomeViewModel.kt", l = {387}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lie0/e0;", "productStates", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 2, 0})
            static final class C0836a extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends ProductUiState>, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f54130a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f54131b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ d f54132c;

                /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectBuyAgainProducts$1$1$1$gandalfProducts$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "", "Lsz/j;", "<anonymous>", "(Lf70/o0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
                static final class C0837a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super List<? extends sz.j>>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f54133a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ List<ProductUiState> f54134b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0837a(List<ProductUiState> list, Continuation<? super C0837a> continuation) {
                        super(2, continuation);
                        this.f54134b = list;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                        return new C0837a(this.f54134b, continuation);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final Object invoke2(o0 o0Var, Continuation<? super List<sz.j>> continuation) {
                        return ((C0837a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        q30.b.f();
                        if (this.f54133a != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                        List<ProductUiState> list = this.f54134b;
                        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(p3.b((ProductUiState) it.next()));
                        }
                        return arrayList;
                    }

                    @Override // z30.p
                    public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super List<? extends sz.j>> continuation) {
                        return invoke2(o0Var, (Continuation<? super List<sz.j>>) continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0836a(d dVar, Continuation<? super C0836a> continuation) {
                    super(2, continuation);
                    this.f54132c = dVar;
                }

                @Override // z30.p
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(List<ProductUiState> list, Continuation<? super j0> continuation) {
                    return ((C0836a) create(list, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    C0836a c0836a = new C0836a(this.f54132c, continuation);
                    c0836a.f54131b = obj;
                    return c0836a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objG;
                    Object value;
                    List list = (List) this.f54131b;
                    Object objF = q30.b.f();
                    int i11 = this.f54130a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        k0 k0VarA = e1.a();
                        C0837a c0837a = new C0837a(list, null);
                        this.f54131b = kotlin.coroutines.jvm.internal.l.a(list);
                        this.f54130a = 1;
                        objG = f70.i.g(k0VarA, c0837a, this);
                        if (objG == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                        objG = obj;
                    }
                    List list2 = (List) objG;
                    i70.b0 b0Var = this.f54132c._uiState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, a70.a.d(list2), null, null, null, -1073741825, 3, null)));
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54129b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54129b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f54128a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.g<List<ProductUiState>> gVarZ = this.f54129b.H0().z();
                    C0836a c0836a = new C0836a(this.f54129b, null);
                    this.f54128a = 1;
                    if (i70.i.j(gVarZ, c0836a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectBuyAgainProducts$1$2", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0838b extends kotlin.coroutines.jvm.internal.m implements z30.p<Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54135a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54136b;

            C0838b(Continuation<? super C0838b> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
                return ((C0838b) create(th2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0838b c0838b = new C0838b(continuation);
                c0838b.f54136b = obj;
                return c0838b;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Throwable th2 = (Throwable) this.f54136b;
                q30.b.f();
                if (this.f54135a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                lk0.a.INSTANCE.d(th2, "Failed to collect BuyAgain products", new Object[0]);
                return j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54126a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(d.this, null);
                C0838b c0838b = new C0838b(null);
                this.f54126a = 1;
                if (C1431l.b(aVar, c0838b, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$special$$inlined$flatMapLatest$2", f = "HomeViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class b0 extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super StoreState>, StoreState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f54138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f54139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f54140d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(Continuation continuation, d dVar) {
            super(3, continuation);
            this.f54140d = dVar;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super StoreState> hVar, StoreState storeState, Continuation<? super j0> continuation) {
            b0 b0Var = new b0(continuation, this.f54140d);
            b0Var.f54138b = hVar;
            b0Var.f54139c = storeState;
            return b0Var.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54137a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f54138b;
                Object obj2 = this.f54139c;
                w wVar = new w(this.f54140d.localStorage.f(), (StoreState) obj2);
                this.f54138b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f54139c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f54137a = 1;
                if (i70.i.w(hVar, wVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectCartOperationsInProgress$1", f = "HomeViewModel.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54141a;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectCartOperationsInProgress$1$1", f = "HomeViewModel.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54143a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f54144b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0839a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ d f54145a;

                C0839a(d dVar) {
                    this.f54145a = dVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object emit(Set<String> set, Continuation<? super j0> continuation) {
                    Object value;
                    i70.b0 b0Var = this.f54145a._uiState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, a70.a.d(set), null, null, null, null, false, null, null, null, null, null, -8388609, 3, null)));
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54144b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54144b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f54143a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.g<Set<String>> gVarQ = this.f54144b.manageHomeCartUseCase.q();
                    C0839a c0839a = new C0839a(this.f54144b);
                    this.f54143a = 1;
                    if (gVarQ.collect(c0839a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectCartOperationsInProgress$1$2", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54146a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54147b;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
                return ((b) create(th2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.f54147b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Throwable th2 = (Throwable) this.f54147b;
                q30.b.f();
                if (this.f54146a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                lk0.a.INSTANCE.d(th2, "Failed to collect cart operations in progress", new Object[0]);
                return j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54141a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(d.this, null);
                b bVar = new b(null);
                this.f54141a = 1;
                if (C1431l.b(aVar, bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$toggleFavoriteStore$1", f = "HomeViewModel.kt", l = {431}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c0 extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f54149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ StoreStock f54151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f54152e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c0(StoreStock storeStock, d dVar, Continuation<? super c0> continuation) {
            super(2, continuation);
            this.f54151d = storeStock;
            this.f54152e = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c0(this.f54151d, this.f54152e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c0) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54150c;
            if (i11 == 0) {
                l30.v.b(obj);
                String code = this.f54151d.getCode();
                if (code != null) {
                    ba0.b bVar = this.f54152e.localStorage;
                    this.f54148a = kotlin.coroutines.jvm.internal.l.a(code);
                    this.f54149b = 0;
                    this.f54150c = 1;
                    if (bVar.m(code, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectCartQuantities$1", f = "HomeViewModel.kt", l = {194}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0840d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54153a;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$d$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectCartQuantities$1$1", f = "HomeViewModel.kt", l = {196}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54155a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f54156b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0841a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ d f54157a;

                C0841a(d dVar) {
                    this.f54157a = dVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object emit(a70.d<String, Integer> dVar, Continuation<? super j0> continuation) {
                    Object value;
                    i70.b0 b0Var = this.f54157a._uiState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, dVar, null, null, Integer.MAX_VALUE, 3, null)));
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54156b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54156b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f54155a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.g<a70.d<String, Integer>> gVarR = this.f54156b.manageHomeCartUseCase.r();
                    C0841a c0841a = new C0841a(this.f54156b);
                    this.f54155a = 1;
                    if (gVarR.collect(c0841a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$d$b */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectCartQuantities$1$2", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54158a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54159b;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
                return ((b) create(th2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.f54159b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Throwable th2 = (Throwable) this.f54159b;
                q30.b.f();
                if (this.f54158a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                lk0.a.INSTANCE.d(th2, "Failed to collect cart quantities", new Object[0]);
                return j0.f45804a;
            }
        }

        C0840d(Continuation<? super C0840d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new C0840d(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0840d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54153a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(d.this, null);
                b bVar = new b(null);
                this.f54153a = 1;
                if (C1431l.b(aVar, bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$toggleWishlist$1", f = "HomeViewModel.kt", l = {723}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d0 extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54160a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Product f54162c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d0(Product product, Continuation<? super d0> continuation) {
            super(2, continuation);
            this.f54162c = product;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new d0(this.f54162c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d0) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54160a;
            if (i11 == 0) {
                l30.v.b(obj);
                i0 i0Var = d.this.productUseCase;
                Product product = this.f54162c;
                this.f54160a = 1;
                if (i0Var.o(product, null, null, false, null, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectOrdersRecap$1", f = "HomeViewModel.kt", l = {321}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54163a;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectOrdersRecap$1$1", f = "HomeViewModel.kt", l = {323}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f54166b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0842a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ d f54167a;

                /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectOrdersRecap$1$1$1", f = "HomeViewModel.kt", l = {328}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0843a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f54168a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    Object f54169b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f54170c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f54171d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    Object f54172e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f54173f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f54174g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    Object f54175h;

                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    Object f54176i;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    int f54177j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f54178k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    int f54179l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    /* synthetic */ Object f54180m;

                    /* JADX INFO: renamed from: n, reason: collision with root package name */
                    final /* synthetic */ C0842a<T> f54181n;

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    int f54182o;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0843a(C0842a<? super T> c0842a, Continuation<? super C0843a> continuation) {
                        super(continuation);
                        this.f54181n = c0842a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f54180m = obj;
                        this.f54182o |= Integer.MIN_VALUE;
                        return this.f54181n.emit(null, this);
                    }
                }

                C0842a(d dVar) {
                    this.f54167a = dVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00df  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00c4 -> B:23:0x00c9). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00d1 -> B:25:0x00d4). Please report as a decompilation issue!!! */
                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(lc0.HomeBannerOrders r51, kotlin.coroutines.Continuation<? super l30.j0> r52) {
                    /*
                        Method dump skipped, instruction units count: 398
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.d.e.a.C0842a.emit(lc0.j3, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54166b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54166b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f54165a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    p0<HomeBannerOrders> p0VarF = this.f54166b.ordersRepository.f();
                    C0842a c0842a = new C0842a(this.f54166b);
                    this.f54165a = 1;
                    if (p0VarF.collect(c0842a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectOrdersRecap$1$2", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54183a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54184b;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
                return ((b) create(th2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.f54184b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Throwable th2 = (Throwable) this.f54184b;
                q30.b.f();
                if (this.f54183a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                lk0.a.INSTANCE.d(th2, "Failed to collect orders recap", new Object[0]);
                return j0.f45804a;
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54163a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(d.this, null);
                b bVar = new b(null);
                this.f54163a = 1;
                if (C1431l.b(aVar, bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectUserChanges$1", f = "HomeViewModel.kt", l = {284}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54185a;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectUserChanges$1$1", f = "HomeViewModel.kt", l = {285}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<User, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54187a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54188b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f54189c;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectUserChanges$1$1$1", f = "HomeViewModel.kt", l = {287, 292}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
            static final class C0844a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f54190a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ d f54191b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ User f54192c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0844a(d dVar, User user, Continuation<? super C0844a> continuation) {
                    super(1, continuation);
                    this.f54191b = dVar;
                    this.f54192c = user;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Continuation<?> continuation) {
                    return new C0844a(this.f54191b, this.f54192c, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
                
                    if (na0.x.d(r5, false, r4, 1, null) == r0) goto L17;
                 */
                @Override // kotlin.coroutines.jvm.internal.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    /*
                        r4 = this;
                        java.lang.Object r0 = q30.b.f()
                        int r1 = r4.f54190a
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 != r2) goto L12
                        l30.v.b(r5)
                        goto L5d
                    L12:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L1a:
                        l30.v.b(r5)
                        goto L31
                    L1e:
                        l30.v.b(r5)
                        nl.kruidvat.customer.app.ui.home.d r5 = r4.f54191b
                        nl.kruidvat.customer.app.ui.home.d.O(r5)
                        nl.kruidvat.customer.app.ui.home.d r5 = r4.f54191b
                        r4.f54190a = r3
                        java.lang.Object r5 = nl.kruidvat.customer.app.ui.home.d.j0(r5, r4)
                        if (r5 != r0) goto L31
                        goto L53
                    L31:
                        nl.kruidvat.customer.app.ui.home.d r5 = r4.f54191b
                        na0.o r5 = nl.kruidvat.customer.app.ui.home.d.U(r5)
                        r1 = 0
                        na0.a.k(r5, r3, r1, r2, r1)
                        nl.kruidvat.customer.app.ui.home.d r5 = r4.f54191b
                        nl.kruidvat.customer.app.ui.home.d.Q(r5)
                        com.ovolab.asw.consumer2.network.model.user.User r5 = r4.f54192c
                        if (r5 == 0) goto L54
                        nl.kruidvat.customer.app.ui.home.d r5 = r4.f54191b
                        na0.x r5 = nl.kruidvat.customer.app.ui.home.d.Z(r5)
                        r4.f54190a = r2
                        r2 = 0
                        java.lang.Object r5 = na0.x.d(r5, r2, r4, r3, r1)
                        if (r5 != r0) goto L5d
                    L53:
                        return r0
                    L54:
                        nl.kruidvat.customer.app.ui.home.d r5 = r4.f54191b
                        na0.x r5 = nl.kruidvat.customer.app.ui.home.d.Z(r5)
                        r5.i()
                    L5d:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.d.f.a.C0844a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // z30.l
                public final Object invoke(Continuation<? super j0> continuation) {
                    return ((C0844a) create(continuation)).invokeSuspend(j0.f45804a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54189c = dVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(User user, Continuation<? super j0> continuation) {
                return ((a) create(user, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f54189c, continuation);
                aVar.f54188b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                User user = (User) this.f54188b;
                Object objF = q30.b.f();
                int i11 = this.f54187a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    C0844a c0844a = new C0844a(this.f54189c, user, null);
                    this.f54188b = kotlin.coroutines.jvm.internal.l.a(user);
                    this.f54187a = 1;
                    if (C1431l.a(c0844a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54185a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarT = i70.i.t(i70.i.q(C1408o.a(KVApp.INSTANCE.get().getUser())), 1);
                a aVar = new a(d.this, null);
                this.f54185a = 1;
                if (i70.i.j(gVarT, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectWishlistProducts$1", f = "HomeViewModel.kt", l = {224}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54193a;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectWishlistProducts$1$1", f = "HomeViewModel.kt", l = {226}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54195a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f54196b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0845a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ d f54197a;

                C0845a(d dVar) {
                    this.f54197a = dVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object emit(WishlistState wishlistState, Continuation<? super j0> continuation) {
                    Collection collectionN;
                    Object value;
                    List<WishListEntry> entries;
                    Wishlist wishlist = wishlistState.getWishlist();
                    if (wishlist == null || (entries = wishlist.getEntries()) == null) {
                        collectionN = kotlin.collections.u.n();
                    } else {
                        collectionN = new ArrayList();
                        Iterator<T> it = entries.iterator();
                        while (it.hasNext()) {
                            Product product = ((WishListEntry) it.next()).getProduct();
                            String code = product != null ? product.getCode() : null;
                            if (code != null) {
                                collectionN.add(code);
                            }
                        }
                    }
                    i70.b0 b0Var = this.f54197a._uiState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, a70.a.d(collectionN), null, false, null, null, null, null, null, -67108865, 3, null)));
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54196b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54196b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f54195a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    p0<WishlistState> p0VarL = this.f54196b.wishlistRepository.l();
                    C0845a c0845a = new C0845a(this.f54196b);
                    this.f54195a = 1;
                    if (p0VarL.collect(c0845a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$collectWishlistProducts$1$2", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54198a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54199b;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
                return ((b) create(th2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.f54199b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Throwable th2 = (Throwable) this.f54199b;
                q30.b.f();
                if (this.f54198a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                lk0.a.INSTANCE.d(th2, "Failed to collect wishlist products", new Object[0]);
                return j0.f45804a;
            }
        }

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new g(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54193a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(d.this, null);
                b bVar = new b(null);
                this.f54193a = 1;
                if (C1431l.b(aVar, bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$fetchHomePlacements$1", f = "HomeViewModel.kt", l = {413}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f54200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f54201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54202c;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new h(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54202c;
            if (i11 == 0) {
                l30.v.b(obj);
                boolean zIsInitialized = d.this.aswCriteo.isInitialized();
                d dVar = d.this;
                if (zIsInitialized) {
                    ASWCriteo aSWCriteo = dVar.aswCriteo;
                    this.f54200a = zIsInitialized;
                    this.f54201b = 0;
                    this.f54202c = 1;
                    if (ASWCriteo.fetchHomepagePlacements$default(aSWCriteo, null, this, 1, null) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$fetchNearestStore$1", f = "HomeViewModel.kt", l = {425}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54204a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54204a;
            if (i11 == 0) {
                l30.v.b(obj);
                g0 g0Var = d.this.storesRepository;
                ne0.a aVarL0 = d.this.L0();
                this.f54204a = 1;
                if (g0Var.a(aVarL0, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class j extends kotlin.jvm.internal.p implements z30.l<a, j0> {
        j(Object obj) {
            super(1, obj, d.class, "handleGandalfUIAction", "handleGandalfUIAction(Lnl/kruidvat/customer/app/ui/home/HomeGandalfUIAction;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(a aVar) {
            m(aVar);
            return j0.f45804a;
        }

        public final void m(a p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((d) this.receiver).S0(p02);
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$getLastOrder$1", f = "HomeViewModel.kt", l = {441}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54206a;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new k(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54206a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.x xVar = d.this.ordersRepository;
                this.f54206a = 1;
                if (na0.x.d(xVar, false, this, 1, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$handleGandalfUIAction$1", f = "HomeViewModel.kt", l = {741, 744, 762, 765, 768, 771, 774, 780, 783, 786, 789, 792, 795, 798, 801, 807, 822, 829, 834, 841, 845, 849}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f54209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f54210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f54211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ nl.kruidvat.customer.app.ui.home.a f54212e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d f54213f;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$handleGandalfUIAction$1$1", f = "HomeViewModel.kt", l = {839}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54214a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f54215b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54215b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54215b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f54214a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    ie0.c0 c0Var = this.f54215b.offersUseCase;
                    this.f54214a = 1;
                    if (c0Var.c(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(nl.kruidvat.customer.app.ui.home.a aVar, d dVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f54212e = aVar;
            this.f54213f = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new l(this.f54212e, this.f54213f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:101:0x0287, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x02c6, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x02e8, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x030a, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x030c, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
        
            if (r1.f1(r10, r3, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00c7, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00f1, code lost:
        
            if (r1.f1("Store", r10, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0113, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0135, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x014f, code lost:
        
            if (r1.f1("Blog", r10, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0169, code lost:
        
            if (r1.f1("Content Hub", r10, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0183, code lost:
        
            if (r1.f1("Services", r10, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x019d, code lost:
        
            if (r1.f1("Quick Link", r10, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x01c0, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x01da, code lost:
        
            if (r1.f1("DotVu", r10, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0218, code lost:
        
            if (r10.n(r1, r9) == r0) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0264, code lost:
        
            if (r3.emit(r4, r9) != r0) goto L118;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 840
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.d.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$handleHomeResponse$2", f = "HomeViewModel.kt", l = {626}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54216a;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$handleHomeResponse$2$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54218a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f54219b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54219b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54219b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f54218a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f54219b.B0();
                return j0.f45804a;
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new m(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54216a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(d.this, null);
                this.f54216a = 1;
                if (C1431l.a(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$handleHomeResponse$processedComponents$2$1", f = "HomeViewModel.kt", l = {608}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54220a;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new n(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((n) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54220a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.a0 a0Var = d.this._onNavigation;
                b.j jVar = b.j.f54095a;
                this.f54220a = 1;
                if (a0Var.emit(jVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$hideConsignment$1", f = "HomeViewModel.kt", l = {458, 459}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f54223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ KVConsignmentUiModel f54225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f54226e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(KVConsignmentUiModel kVConsignmentUiModel, d dVar, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f54225d = kVConsignmentUiModel;
            this.f54226e = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new o(this.f54225d, this.f54226e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((o) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x013d, code lost:
        
            if (r6.c(true, r46) == r1) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r47) {
            /*
                Method dump skipped, instruction units count: 326
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.d.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$initialize$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54227a;

        p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new p(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((p) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54227a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d.this.y0();
            d.this.x0();
            d.this.u0();
            d.this.w0();
            d.this.v0();
            d.this.A0();
            d.this.Z0();
            d.this.c1();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$initializeGandalf$1", f = "HomeViewModel.kt", l = {244}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class q extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f54230b;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$initializeGandalf$1$1", f = "HomeViewModel.kt", l = {266, 267}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f54232a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f54233b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f54234c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d f54235d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ o0 f54236e;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$q$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$initializeGandalf$1$1$2", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
            static final class C0846a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f54237a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ d f54238b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0846a(d dVar, Continuation<? super C0846a> continuation) {
                    super(2, continuation);
                    this.f54238b = dVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0846a(this.f54238b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0846a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f54237a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    this.f54238b.C0();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: HomeViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$initializeGandalf$1$1$cartJob$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
            static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f54239a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ d f54240b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(d dVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f54240b = dVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f54240b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f54239a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    this.f54240b.b1();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: HomeViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$initializeGandalf$1$1$homePagesJob$1", f = "HomeViewModel.kt", l = {255}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
            static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f54241a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ d f54242b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(d dVar, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f54242b = dVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f54242b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f54241a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        d dVar = this.f54242b;
                        this.f54241a = 1;
                        if (dVar.a1(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, o0 o0Var, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54235d = dVar;
                this.f54236e = o0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54235d, this.f54236e, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x00ed, code lost:
            
                if (r2.a0(r44) == r1) goto L19;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r45) {
                /*
                    Method dump skipped, instruction units count: 243
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.d.q.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$initializeGandalf$1$2", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54243a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54244b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f54245c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(d dVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f54245c = dVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
                return ((b) create(th2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f54245c, continuation);
                bVar.f54244b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Throwable th2 = (Throwable) this.f54244b;
                q30.b.f();
                if (this.f54243a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f54245c.R0(th2);
                return j0.f45804a;
            }
        }

        q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            q qVar = d.this.new q(continuation);
            qVar.f54230b = obj;
            return qVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((q) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var = (o0) this.f54230b;
            Object objF = q30.b.f();
            int i11 = this.f54229a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(d.this, o0Var, null);
                b bVar = new b(d.this, null);
                this.f54230b = kotlin.coroutines.jvm.internal.l.a(o0Var);
                this.f54229a = 1;
                if (C1431l.b(aVar, bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            d.this.isInitializing = false;
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel", f = "HomeViewModel.kt", l = {528}, m = "initializeHomePages", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class r extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f54246a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54248c;

        r(Continuation<? super r> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f54246a = obj;
            this.f54248c |= Integer.MIN_VALUE;
            return d.this.a1(this);
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$loadLastOrderIfNeeded$1", f = "HomeViewModel.kt", l = {159}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class s extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54249a;

        s(Continuation<? super s> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new s(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((s) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54249a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (KVApp.INSTANCE.get().getUser().e() != null) {
                    na0.x xVar = d.this.ordersRepository;
                    this.f54249a = 1;
                    if (na0.x.d(xVar, false, this, 1, null) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel", f = "HomeViewModel.kt", l = {585}, m = "loadPageComponents", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class t extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f54252b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f54254d;

        t(Continuation<? super t> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f54252b = obj;
            this.f54254d |= Integer.MIN_VALUE;
            return d.this.d1(null, this);
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$loadingState$1$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/q;", "gandalf", "Llc0/k3;", "<anonymous>", "(Lna0/q;)Llc0/k3;"}, k = 3, mv = {2, 2, 0})
    static final class u extends kotlin.coroutines.jvm.internal.m implements z30.p<GandalfUIState, Continuation<? super LoadingState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f54256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoadingState f54257c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(LoadingState loadingState, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f54257c = loadingState;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(GandalfUIState gandalfUIState, Continuation<? super LoadingState> continuation) {
            return ((u) create(gandalfUIState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            u uVar = new u(this.f54257c, continuation);
            uVar.f54256b = obj;
            return uVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            GandalfUIState gandalfUIState = (GandalfUIState) this.f54256b;
            q30.b.f();
            if (this.f54255a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            LoadingState loadingState = this.f54257c;
            return loadingState.a(loadingState.getIsLoading() || gandalfUIState.getIsLoading());
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$loyaltySignUpState$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Llc0/m3;", "<anonymous>", "(Z)Llc0/m3;"}, k = 3, mv = {2, 2, 0})
    static final class v extends kotlin.coroutines.jvm.internal.m implements z30.p<Boolean, Continuation<? super LoyaltySignUpState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ boolean f54259b;

        v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            v vVar = new v(continuation);
            vVar.f54259b = ((Boolean) obj).booleanValue();
            return vVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super LoyaltySignUpState> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            boolean z11 = this.f54259b;
            q30.b.f();
            if (this.f54258a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return new LoyaltySignUpState(z11);
        }

        public final Object invoke(boolean z11, Continuation<? super LoyaltySignUpState> continuation) {
            return ((v) create(Boolean.valueOf(z11), continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class w implements i70.g<StoreState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f54260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StoreState f54261b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f54262a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ StoreState f54263b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$w$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$nearestStoreState$lambda$0$$inlined$map$1$2", f = "HomeViewModel.kt", l = {50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0847a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f54264a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f54265b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f54266c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f54268e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f54269f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f54270g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f54271h;

                public C0847a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f54264a = obj;
                    this.f54265b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar, StoreState storeState) {
                this.f54262a = hVar;
                this.f54263b = storeState;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                /*
                    r13 = this;
                    boolean r0 = r15 instanceof nl.kruidvat.customer.app.ui.home.d.w.a.C0847a
                    if (r0 == 0) goto L13
                    r0 = r15
                    nl.kruidvat.customer.app.ui.home.d$w$a$a r0 = (nl.kruidvat.customer.app.ui.home.d.w.a.C0847a) r0
                    int r1 = r0.f54265b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f54265b = r1
                    goto L18
                L13:
                    nl.kruidvat.customer.app.ui.home.d$w$a$a r0 = new nl.kruidvat.customer.app.ui.home.d$w$a$a
                    r0.<init>(r15)
                L18:
                    java.lang.Object r15 = r0.f54264a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f54265b
                    r3 = 1
                    if (r2 == 0) goto L39
                    if (r2 != r3) goto L31
                    java.lang.Object r14 = r0.f54270g
                    i70.h r14 = (i70.h) r14
                    java.lang.Object r14 = r0.f54268e
                    nl.kruidvat.customer.app.ui.home.d$w$a$a r14 = (nl.kruidvat.customer.app.ui.home.d.w.a.C0847a) r14
                    l30.v.b(r15)
                    goto L8b
                L31:
                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                    java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                    r14.<init>(r15)
                    throw r14
                L39:
                    l30.v.b(r15)
                    i70.h r15 = r13.f54262a
                    r2 = r14
                    java.util.Set r2 = (java.util.Set) r2
                    lc0.q3 r4 = r13.f54263b
                    r12 = 0
                    if (r2 == 0) goto L5c
                    java.lang.Iterable r2 = (java.lang.Iterable) r2
                    com.ovolab.asw.consumer2.network.model.store.StoreStock r5 = r4.getNearestStore()
                    if (r5 == 0) goto L53
                    java.lang.String r5 = r5.getCode()
                    goto L54
                L53:
                    r5 = 0
                L54:
                    boolean r2 = kotlin.collections.u.h0(r2, r5)
                    if (r2 != r3) goto L5c
                    r8 = r3
                    goto L5d
                L5c:
                    r8 = r12
                L5d:
                    r10 = 23
                    r11 = 0
                    r5 = 0
                    r6 = 0
                    r7 = 0
                    r9 = 0
                    lc0.q3 r2 = lc0.StoreState.b(r4, r5, r6, r7, r8, r9, r10, r11)
                    java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r14)
                    r0.f54266c = r4
                    java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r0)
                    r0.f54268e = r4
                    java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r14)
                    r0.f54269f = r14
                    java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r15)
                    r0.f54270g = r14
                    r0.f54271h = r12
                    r0.f54265b = r3
                    java.lang.Object r14 = r15.emit(r2, r0)
                    if (r14 != r1) goto L8b
                    return r1
                L8b:
                    l30.j0 r14 = l30.j0.f45804a
                    return r14
                */
                throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.d.w.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public w(i70.g gVar, StoreState storeState) {
            this.f54260a = gVar;
            this.f54261b = storeState;
        }

        @Override // i70.g
        public Object collect(i70.h<? super StoreState> hVar, Continuation continuation) {
            Object objCollect = this.f54260a.collect(new a(hVar, this.f54261b), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$onTabSelected$1", f = "HomeViewModel.kt", l = {649}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class x extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f54273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f54274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f54275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f54276e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f54278g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(int i11, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f54278g = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new x(this.f54278g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((x) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            GandalfUIMultipleHP gandalfUIMultipleHP;
            Object objF = q30.b.f();
            int i11 = this.f54276e;
            if (i11 == 0) {
                l30.v.b(obj);
                GandalfUIMultipleHP gandalfUIMultipleHP2 = ((HomeUIState) d.this._uiState.getValue()).getGandalfUIMultipleHP();
                if (gandalfUIMultipleHP2 == null) {
                    return j0.f45804a;
                }
                a70.c cVarB = vz.b.b(gandalfUIMultipleHP2.b(), 0L, 1, null);
                GandalfUIHomepage gandalfUIHomepage = (GandalfUIHomepage) kotlin.collections.u.v0(cVarB, this.f54278g);
                if (gandalfUIHomepage == null) {
                    return j0.f45804a;
                }
                String urlLink = gandalfUIHomepage.getUrlLink();
                i70.b0 b0Var = d.this._uiState;
                int i12 = this.f54278g;
                while (true) {
                    Object value = b0Var.getValue();
                    i70.b0 b0Var2 = b0Var;
                    gandalfUIMultipleHP = gandalfUIMultipleHP2;
                    if (b0Var2.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, i12, false, urlLink, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -321, 3, null))) {
                        break;
                    }
                    gandalfUIMultipleHP2 = gandalfUIMultipleHP;
                    b0Var = b0Var2;
                }
                d.this.homeRepository.j(true, urlLink);
                d dVar = d.this;
                this.f54272a = kotlin.coroutines.jvm.internal.l.a(gandalfUIMultipleHP);
                this.f54273b = kotlin.coroutines.jvm.internal.l.a(cVarB);
                this.f54274c = kotlin.coroutines.jvm.internal.l.a(gandalfUIHomepage);
                this.f54275d = kotlin.coroutines.jvm.internal.l.a(urlLink);
                this.f54276e = 1;
                if (dVar.d1(urlLink, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$refreshHomePage$1", f = "HomeViewModel.kt", l = {656}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class y extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f54280b;

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$refreshHomePage$1$1", f = "HomeViewModel.kt", l = {661}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54282a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f54283b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$y$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$refreshHomePage$1$1$2", f = "HomeViewModel.kt", l = {666}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
            static final class C0848a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f54284a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f54285b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private /* synthetic */ Object f54286c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ d f54287d;

                /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$y$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$refreshHomePage$1$1$2$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
                static final class C0849a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f54288a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ d f54289b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0849a(d dVar, Continuation<? super C0849a> continuation) {
                        super(2, continuation);
                        this.f54289b = dVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                        return new C0849a(this.f54289b, continuation);
                    }

                    @Override // z30.p
                    public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                        return ((C0849a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        q30.b.f();
                        if (this.f54288a != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                        this.f54289b.B0();
                        return j0.f45804a;
                    }
                }

                /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.d$y$a$a$b */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$refreshHomePage$1$1$2$2", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
                static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f54290a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ d f54291b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(d dVar, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.f54291b = dVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                        return new b(this.f54291b, continuation);
                    }

                    @Override // z30.p
                    public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                        return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        q30.b.f();
                        if (this.f54290a != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                        this.f54291b.c1();
                        return j0.f45804a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0848a(d dVar, Continuation<? super C0848a> continuation) {
                    super(2, continuation);
                    this.f54287d = dVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    C0848a c0848a = new C0848a(this.f54287d, continuation);
                    c0848a.f54286c = obj;
                    return c0848a;
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0848a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    o0 o0Var = (o0) this.f54286c;
                    Object objF = q30.b.f();
                    int i11 = this.f54285b;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        f70.k.d(o0Var, null, null, new C0849a(this.f54287d, null), 3, null);
                        f70.k.d(o0Var, null, null, new b(this.f54287d, null), 3, null);
                        String selectedGandalfPageId = ((HomeUIState) this.f54287d._uiState.getValue()).getSelectedGandalfPageId();
                        oc0.b bVar = this.f54287d.gandalfUIUseCase;
                        List<String> listG = this.f54287d.P0().getValue().g();
                        this.f54286c = kotlin.coroutines.jvm.internal.l.a(o0Var);
                        this.f54284a = kotlin.coroutines.jvm.internal.l.a(selectedGandalfPageId);
                        this.f54285b = 1;
                        obj = bVar.e(listG, selectedGandalfPageId, this);
                        if (obj == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    b.a aVar = (b.a) obj;
                    String selectedPageUrl = aVar instanceof b.a.MultiplePages ? ((b.a.MultiplePages) aVar).getSelectedPageUrl() : null;
                    if (selectedPageUrl != null) {
                        this.f54287d.homeRepository.j(true, selectedPageUrl);
                    }
                    this.f54287d.T0(aVar);
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54283b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54283b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                Object value2;
                Object objF = q30.b.f();
                int i11 = this.f54282a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.b0 b0Var = this.f54283b._uiState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, true, null, null, null, null, null, false, null, null, null, null, null, -4194305, 3, null)));
                    this.f54283b.k1();
                    C0848a c0848a = new C0848a(this.f54283b, null);
                    this.f54282a = 1;
                    if (f70.p0.f(c0848a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                i70.b0 b0Var2 = this.f54283b._uiState;
                do {
                    value2 = b0Var2.getValue();
                } while (!b0Var2.d(value2, HomeUIState.b((HomeUIState) value2, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -4194305, 3, null)));
                return j0.f45804a;
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX INFO: compiled from: HomeViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$refreshHomePage$1$2", f = "HomeViewModel.kt", l = {686}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "e", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f54292a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f54293b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f54294c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f54295d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f54296e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f54297f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            /* synthetic */ Object f54298g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ d f54299h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ o0 f54300i;

            /* JADX INFO: compiled from: HomeViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$refreshHomePage$1$2$1$1$1", f = "HomeViewModel.kt", l = {688}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
            static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f54301a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ d f54302b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ GandalfUIHomepage f54303c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(d dVar, GandalfUIHomepage gandalfUIHomepage, Continuation<? super a> continuation) {
                    super(1, continuation);
                    this.f54302b = dVar;
                    this.f54303c = gandalfUIHomepage;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Continuation<?> continuation) {
                    return new a(this.f54302b, this.f54303c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f54301a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        this.f54302b.homeRepository.j(true, this.f54303c.getUrlLink());
                        d dVar = this.f54302b;
                        String urlLink = this.f54303c.getUrlLink();
                        this.f54301a = 1;
                        if (dVar.d1(urlLink, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    return j0.f45804a;
                }

                @Override // z30.l
                public final Object invoke(Continuation<? super j0> continuation) {
                    return ((a) create(continuation)).invokeSuspend(j0.f45804a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(d dVar, o0 o0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f54299h = dVar;
                this.f54300i = o0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
                return ((b) create(th2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f54299h, this.f54300i, continuation);
                bVar.f54298g = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                j0 j0Var;
                i70.b0 b0Var;
                Object value;
                Throwable th2 = (Throwable) this.f54298g;
                Object objF = q30.b.f();
                int i11 = this.f54297f;
                if (i11 == 0) {
                    l30.v.b(obj);
                    GandalfUIMultipleHP gandalfUIMultipleHP = ((HomeUIState) this.f54299h._uiState.getValue()).getGandalfUIMultipleHP();
                    if (gandalfUIMultipleHP != null) {
                        d dVar = this.f54299h;
                        j0Var = null;
                        a70.c cVarB = vz.b.b(gandalfUIMultipleHP.b(), 0L, 1, null);
                        GandalfUIHomepage gandalfUIHomepage = (GandalfUIHomepage) kotlin.collections.u.v0(cVarB, ((HomeUIState) dVar._uiState.getValue()).getSelectedTabIndex());
                        if (gandalfUIHomepage != null) {
                            a aVar = new a(dVar, gandalfUIHomepage, null);
                            this.f54298g = th2;
                            this.f54292a = kotlin.coroutines.jvm.internal.l.a(gandalfUIMultipleHP);
                            this.f54293b = kotlin.coroutines.jvm.internal.l.a(cVarB);
                            this.f54294c = kotlin.coroutines.jvm.internal.l.a(gandalfUIHomepage);
                            this.f54295d = 0;
                            this.f54296e = 0;
                            this.f54297f = 1;
                            if (C1431l.a(aVar, this) == objF) {
                                return objF;
                            }
                        }
                        if (j0Var == null) {
                        }
                        b0Var = this.f54299h._uiState;
                        do {
                            value = b0Var.getValue();
                        } while (!b0Var.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -4194305, 3, null)));
                        return j0.f45804a;
                    }
                    this.f54299h.R0(th2);
                    b0Var = this.f54299h._uiState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -4194305, 3, null)));
                    return j0.f45804a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                j0Var = j0.f45804a;
                if (j0Var == null) {
                    this.f54299h.R0(th2);
                }
                b0Var = this.f54299h._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, HomeUIState.b((HomeUIState) value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -4194305, 3, null)));
                return j0.f45804a;
            }
        }

        y(Continuation<? super y> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            y yVar = d.this.new y(continuation);
            yVar.f54280b = obj;
            return yVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((y) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var = (o0) this.f54280b;
            Object objF = q30.b.f();
            int i11 = this.f54279a;
            if (i11 == 0) {
                l30.v.b(obj);
                a aVar = new a(d.this, null);
                b bVar = new b(d.this, o0Var, null);
                this.f54280b = kotlin.coroutines.jvm.internal.l.a(o0Var);
                this.f54279a = 1;
                if (C1431l.b(aVar, bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeViewModel$removeLoyaltyCardSignUp$1", f = "HomeViewModel.kt", l = {470}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class z extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54304a;

        z(Continuation<? super z> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new z(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((z) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54304a;
            if (i11 == 0) {
                l30.v.b(obj);
                ba0.b bVar = d.this.localStorage;
                this.f54304a = 1;
                if (bVar.l(false, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(final Application app2, ba0.b localStorage, na0.o homeRepository, gz.a gandalfUIRepository, na0.x ordersRepository, g0 storesRepository, ASWCriteo aswCriteo, i0 productUseCase, l0 wishlistRepository, ie0.c0 offersUseCase) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(localStorage, "localStorage");
        kotlin.jvm.internal.s.i(homeRepository, "homeRepository");
        kotlin.jvm.internal.s.i(gandalfUIRepository, "gandalfUIRepository");
        kotlin.jvm.internal.s.i(ordersRepository, "ordersRepository");
        kotlin.jvm.internal.s.i(storesRepository, "storesRepository");
        kotlin.jvm.internal.s.i(aswCriteo, "aswCriteo");
        kotlin.jvm.internal.s.i(productUseCase, "productUseCase");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(offersUseCase, "offersUseCase");
        this.localStorage = localStorage;
        this.homeRepository = homeRepository;
        this.ordersRepository = ordersRepository;
        this.storesRepository = storesRepository;
        this.aswCriteo = aswCriteo;
        this.productUseCase = productUseCase;
        this.wishlistRepository = wishlistRepository;
        this.offersUseCase = offersUseCase;
        this.locationProvider = l30.n.b(new z30.a() { // from class: nc0.u0
            @Override // z30.a
            public final Object invoke() {
                return nl.kruidvat.customer.app.ui.home.d.e1(app2);
            }
        });
        this.manageHomeCartUseCase = new oc0.m();
        this.gandalfUIUseCase = new oc0.b(gandalfUIRepository);
        i70.a0<nl.kruidvat.customer.app.ui.home.b> a0VarB = h0.b(0, 0, null, 7, null);
        this._onNavigation = a0VarB;
        this.onNavigation = i70.i.a(a0VarB);
        i70.b0<HomeUIState> b0VarA = r0.a(new HomeUIState(null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -1, 3, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        i70.b0<LoadingState> b0VarA2 = r0.a(new LoadingState(false, 1, null));
        this._loadingState = b0VarA2;
        this.loadingState = i70.i.Y(b0VarA2, new a0(null, this));
        i70.b0<List<KVConsignmentUiModel>> b0VarA3 = r0.a(kotlin.collections.u.n());
        this._consignmentsState = b0VarA3;
        this.consignmentsState = i70.i.b(b0VarA3);
        this.gandalfState = homeRepository.f();
        this.nearestStoreState = i70.i.Y(storesRepository.b(), new b0(null, this));
        this.loyaltySignUpState = i70.i.L(localStorage.i(), new v(null));
        this.gandalfPageUseCase = bk0.b.e(b3.class, null, new z30.a() { // from class: nc0.v0
            @Override // z30.a
            public final Object invoke() {
                return nl.kruidvat.customer.app.ui.home.d.F0(this.f52332a);
            }
        }, 2, null);
        this.gandalfUIComponentsHandler = new mc0.a(new j(this));
        Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new g(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0() {
        H0().o(t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0() {
        User userE = KVApp.INSTANCE.get().getUser().e();
        if (userE != null ? kotlin.jvm.internal.s.e(userE.getLoyalty(), Boolean.TRUE) : false) {
            B0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters F0(d dVar) {
        return new DefinitionParameters(null, null, 3, null).a(a3.HOME).a(dVar.homeRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ne0.a L0() {
        return (ne0.a) this.locationProvider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R0(Throwable error) {
        HomeUIState value;
        i70.b0<HomeUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, HomeUIState.b(value, null, null, false, error.getMessage(), null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -13, 3, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0(b.a result) {
        HomeUIState value;
        HomeUIState value2;
        b.a.MultiplePages multiplePages;
        HomeUIState value3;
        if (result instanceof b.a.SinglePage) {
            i70.b0<HomeUIState> b0Var = this._uiState;
            do {
                value3 = b0Var.getValue();
            } while (!b0Var.d(value3, HomeUIState.b(value3, null, null, true, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -37, 3, null)));
            U0(((b.a.SinglePage) result).a());
            return;
        }
        if (!(result instanceof b.a.MultiplePages)) {
            if (!(result instanceof b.a.Empty)) {
                throw new NoWhenBranchMatchedException();
            }
            i70.b0<HomeUIState> b0Var2 = this._uiState;
            do {
                value = b0Var2.getValue();
            } while (!b0Var2.d(value, HomeUIState.b(value, null, a70.a.a(), false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -7, 3, null)));
            return;
        }
        i70.b0<HomeUIState> b0Var3 = this._uiState;
        do {
            value2 = b0Var3.getValue();
            multiplePages = (b.a.MultiplePages) result;
        } while (!b0Var3.d(value2, HomeUIState.b(value2, null, null, true, null, multiplePages.getResponse(), true, multiplePages.getSelectedIndex(), false, multiplePages.getSelectedPageUrl(), null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -373, 3, null)));
        U0(multiplePages.a());
    }

    private final void U0(List<? extends pz.a> components) {
        HomeUIState value;
        List<pz.a> listH = this.gandalfUIUseCase.h(components, new z30.l() { // from class: nc0.w0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return nl.kruidvat.customer.app.ui.home.d.V0(this.f52334a, (String) obj);
            }
        }, new z30.a() { // from class: nc0.x0
            @Override // z30.a
            public final Object invoke() {
                return nl.kruidvat.customer.app.ui.home.d.W0(this.f52336a);
            }
        });
        i70.b0<HomeUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, HomeUIState.b(value, null, a70.a.d(listH), false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -7, 3, null)));
        if (components == null || !components.isEmpty()) {
            Iterator<T> it = components.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.s.e(((pz.a) it.next()).getProperties().getTypeCode(), "BuyAgainComponent")) {
                    if (this.isInitializing) {
                        return;
                    }
                    f70.k.d(androidx.view.e1.a(this), e1.b(), null, new m(null), 2, null);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V0(d dVar, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        dVar.S0(new a.f("PromoBanner", url));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W0(d dVar) {
        f70.k.d(androidx.view.e1.a(dVar), null, null, dVar.new n(null), 3, null);
        return j0.f45804a;
    }

    private final void Y0() {
        f70.k.d(androidx.view.e1.a(this), e1.b(), null, new p(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new q(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a1(kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof nl.kruidvat.customer.app.ui.home.d.r
            if (r0 == 0) goto L13
            r0 = r6
            nl.kruidvat.customer.app.ui.home.d$r r0 = (nl.kruidvat.customer.app.ui.home.d.r) r0
            int r1 = r0.f54248c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f54248c = r1
            goto L18
        L13:
            nl.kruidvat.customer.app.ui.home.d$r r0 = new nl.kruidvat.customer.app.ui.home.d$r
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f54246a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f54248c
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            l30.v.b(r6)
            goto L4c
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            l30.v.b(r6)
            oc0.b r6 = r5.gandalfUIUseCase
            i70.p0<nc0.t0> r2 = r5.uiState
            java.lang.Object r2 = r2.getValue()
            nc0.t0 r2 = (nc0.HomeUIState) r2
            java.util.List r2 = r2.g()
            r0.f54248c = r3
            java.lang.Object r6 = r6.e(r2, r4, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            oc0.b$a r6 = (oc0.b.a) r6
            boolean r0 = r6 instanceof oc0.b.a.SinglePage
            if (r0 == 0) goto L53
            goto L63
        L53:
            boolean r0 = r6 instanceof oc0.b.a.MultiplePages
            if (r0 == 0) goto L5f
            r0 = r6
            oc0.b$a$b r0 = (oc0.b.a.MultiplePages) r0
            java.lang.String r4 = r0.getSelectedPageUrl()
            goto L63
        L5f:
            boolean r0 = r6 instanceof oc0.b.a.Empty
            if (r0 == 0) goto L71
        L63:
            if (r4 == 0) goto L6b
            na0.o r0 = r5.homeRepository
            r1 = 0
            r0.j(r1, r4)
        L6b:
            r5.T0(r6)
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L71:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.d.a1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1() {
        this.manageHomeCartUseCase.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c1() {
        f70.k.d(androidx.view.e1.a(this), null, null, new s(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d1(java.lang.String r6, kotlin.coroutines.Continuation<? super l30.j0> r7) throws java.lang.Exception {
        /*
            r5 = this;
            boolean r0 = r7 instanceof nl.kruidvat.customer.app.ui.home.d.t
            if (r0 == 0) goto L13
            r0 = r7
            nl.kruidvat.customer.app.ui.home.d$t r0 = (nl.kruidvat.customer.app.ui.home.d.t) r0
            int r1 = r0.f54254d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f54254d = r1
            goto L18
        L13:
            nl.kruidvat.customer.app.ui.home.d$t r0 = new nl.kruidvat.customer.app.ui.home.d$t
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f54252b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f54254d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f54251a
            java.lang.String r6 = (java.lang.String) r6
            l30.v.b(r7)     // Catch: java.lang.Exception -> L2d
            goto L5a
        L2d:
            r6 = move-exception
            goto L62
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            l30.v.b(r7)
            r5.k1()
            oc0.b r7 = r5.gandalfUIUseCase     // Catch: java.lang.Exception -> L2d
            i70.p0<nc0.t0> r2 = r5.uiState     // Catch: java.lang.Exception -> L2d
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L2d
            nc0.t0 r2 = (nc0.HomeUIState) r2     // Catch: java.lang.Exception -> L2d
            java.util.List r2 = r2.g()     // Catch: java.lang.Exception -> L2d
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r6)     // Catch: java.lang.Exception -> L2d
            r0.f54251a = r4     // Catch: java.lang.Exception -> L2d
            r0.f54254d = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r7 = r7.d(r6, r2, r0)     // Catch: java.lang.Exception -> L2d
            if (r7 != r1) goto L5a
            return r1
        L5a:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Exception -> L2d
            r5.U0(r7)     // Catch: java.lang.Exception -> L2d
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L62:
            lk0.a$a r7 = lk0.a.INSTANCE
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "HomeViewModel - Error loading page components"
            r7.d(r6, r1, r0)
            r5.R0(r6)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.d.d1(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ne0.a e1(Application application) {
        hr.b bVarA = hr.f.a(application);
        kotlin.jvm.internal.s.h(bVarA, "getFusedLocationProviderClient(...)");
        hr.l lVarB = hr.f.b(application);
        kotlin.jvm.internal.s.h(lVarB, "getSettingsClient(...)");
        return new ne0.a(bVarA, lVarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object f1(String str, String str2, Continuation<? super j0> continuation) {
        Object objEmit = this._onNavigation.emit(new b.d(str, str2), continuation);
        return objEmit == q30.b.f() ? objEmit : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i1() {
        b2 b2Var = this.gandalfPageJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.gandalfPageJob = f70.k.d(androidx.view.e1.a(this), null, null, new y(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k1() {
        HomeUIState value;
        i70.b0<HomeUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, HomeUIState.b(value, null, null, false, null, null, false, 0, false, null, a70.a.b(), false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -1537, 3, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n1(Product product, int newQuantity) {
        oc0.m.w(this.manageHomeCartUseCase, product, newQuantity, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(Product product) {
        oc0.m.l(this.manageHomeCartUseCase, product, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LastOrderParams t0(List<KVConsignmentUiModel> consignments) throws ParseException {
        kb0.k next;
        KVConsignmentUiModel kVConsignmentUiModel = (KVConsignmentUiModel) kotlin.collections.u.u0(consignments);
        if (kVConsignmentUiModel == null) {
            return new LastOrderParams(false, 0L, null, null, null, 31, null);
        }
        Iterator<kb0.k> it = kb0.k.c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String code = next.getCode();
            String orderDeliveryType = kVConsignmentUiModel.getOrderDeliveryType();
            if (orderDeliveryType == null) {
                orderDeliveryType = "";
            }
            if (kotlin.jvm.internal.s.e(code, orderDeliveryType)) {
                break;
            }
        }
        kb0.k kVar = next;
        if (kVar == null) {
            kVar = kb0.k.PICKUP;
        }
        boolean showCta = kVConsignmentUiModel.getShowCta();
        long jJ0 = ce0.a.J0();
        String strE = kVConsignmentUiModel.e(t(), kVar);
        TextStyle textStyleO = kVConsignmentUiModel.o(kVConsignmentUiModel.getConsignment());
        Application applicationT = t();
        Integer orderIndex = kVConsignmentUiModel.getOrderIndex();
        return new LastOrderParams(showCta, jJ0, strE, textStyleO, kVConsignmentUiModel.f(applicationT, kVar, Integer.valueOf(orderIndex != null ? orderIndex.intValue() : 0), Integer.valueOf(kVConsignmentUiModel.getCount())), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new b(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new c(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new C0840d(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new e(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new f(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0() {
        HomeUIState value;
        List<String> listQ0 = Q0(KVApp.INSTANCE.get().getUser().e());
        i70.b0<HomeUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, HomeUIState.b(value, null, null, false, null, null, false, 0, false, null, null, false, false, null, null, null, false, null, false, null, false, listQ0, null, false, null, null, null, null, null, false, null, null, null, null, null, -1048577, 3, null)));
    }

    public final void D0() {
        f70.k.d(androidx.view.e1.a(this), e1.b(), null, new h(null), 2, null);
    }

    public final void E0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new i(null), 3, null);
    }

    public final p0<List<KVConsignmentUiModel>> G0() {
        return this.consignmentsState;
    }

    public final b3 H0() {
        return (b3) this.gandalfPageUseCase.getValue();
    }

    public final p0<GandalfUIState> I0() {
        return this.gandalfState;
    }

    public final void J0() {
        f70.k.d(androidx.view.e1.a(this), e1.b(), null, new k(null), 2, null);
    }

    public final i70.g<LoadingState> K0() {
        return this.loadingState;
    }

    public final i70.g<LoyaltySignUpState> M0() {
        return this.loyaltySignUpState;
    }

    public final i70.g<StoreState> N0() {
        return this.nearestStoreState;
    }

    public final f0<nl.kruidvat.customer.app.ui.home.b> O0() {
        return this.onNavigation;
    }

    public final p0<HomeUIState> P0() {
        return this.uiState;
    }

    public final List<String> Q0(User user) {
        CrmInformation crmInformation;
        List<CrmSegment> crmSegments = (user == null || (crmInformation = user.getCrmInformation()) == null) ? null : crmInformation.getCrmSegments();
        if (crmSegments == null) {
            return kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = crmSegments.iterator();
        while (it.hasNext()) {
            String code = ((CrmSegment) it.next()).getCode();
            if (code != null) {
                arrayList.add(code);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final void S0(a uiAction) {
        kotlin.jvm.internal.s.i(uiAction, "uiAction");
        f70.k.d(androidx.view.e1.a(this), null, null, new l(uiAction, this, null), 3, null);
    }

    public final void X0(KVConsignmentUiModel consignment) {
        kotlin.jvm.internal.s.i(consignment, "consignment");
        f70.k.d(androidx.view.e1.a(this), null, null, new o(consignment, this, null), 3, null);
    }

    public final void g1(int index) {
        f70.k.d(androidx.view.e1.a(this), null, null, new x(index, null), 3, null);
    }

    public final void h1() {
        b1();
    }

    public final void j1() {
        f70.k.d(androidx.view.e1.a(this), null, null, new z(null), 3, null);
    }

    public final void l1(StoreStock store) {
        kotlin.jvm.internal.s.i(store, "store");
        f70.k.d(androidx.view.e1.a(this), null, null, new c0(store, this, null), 3, null);
    }

    public final void m1(Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        f70.k.d(androidx.view.e1.a(this), e1.b(), null, new d0(product, null), 2, null);
    }

    public final void o1(boolean isLoading) {
        HomeUIState value;
        i70.b0<HomeUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, HomeUIState.b(value, null, null, false, null, null, false, 0, isLoading, null, null, false, false, null, null, null, false, null, false, null, false, null, null, false, null, null, null, null, null, false, null, null, null, null, null, -129, 3, null)));
    }
}
