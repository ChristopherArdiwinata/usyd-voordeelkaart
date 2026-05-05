package od0;

import android.app.Activity;
import b6.FontWeight;
import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageFormat;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.ProductBadge;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfNestedBannerComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.CartUpdate;
import da0.OrderWarning;
import da0.QuantityUpdate;
import da0.b;
import g80.c;
import i6.j;
import ib0.MarketplaceSellerInfoUiModel;
import ie0.ProductMedicalInfo;
import ie0.ProductUiState;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kd0.CriteoBeacon;
import kotlin.AbstractC2194c0;
import kotlin.C1436q;
import kotlin.C2188a0;
import kotlin.C2220l;
import kotlin.C3007e2;
import kotlin.C3126q1;
import kotlin.C3154t2;
import kotlin.C3156t4;
import kotlin.C3158t6;
import kotlin.C3210z3;
import kotlin.C3342i6;
import kotlin.C3423nc;
import kotlin.C3503t2;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC1438s;
import kotlin.EnumC3197y;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.ph;
import kotlin.rg;
import l00.a;
import n5.g;
import nl.kruidvat.customer.app.network.powerreviews.Review;
import nl.kruidvat.customer.app.ui.gandalf.composable.e7;
import o4.e;
import o4.m;
import pa0.c;
import pd0.ProductImagePage;
import t2.j;
import v4.s1;
import x4.Stroke;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: ProductDetailScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u008b\u0006\u0010S\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2$\u0010\u001a\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00190\u00162\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\f2\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010&\u001a\u00020%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190-2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00190/2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00190/2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00190-2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00190/2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00190-2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u00190/2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u00190/2&\u0010=\u001a\"\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020<\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00190;2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00190-2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00190-2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00190/2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00190-2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00190-2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190/2\u0014\u0010D\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00190/2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00190-2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00190-2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00190-2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00190-2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00190-2\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00190J2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\u00190/2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00190/H\u0007¢\u0006\u0004\bS\u0010T\u001ai\u0010]\u001a\u00020\u00192\b\b\u0002\u0010V\u001a\u00020U2\b\u0010X\u001a\u0004\u0018\u00010W2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\u000f2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00190-2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020\u00190/2\u0014\u0010D\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00190/H\u0003¢\u0006\u0004\b]\u0010^\u001aG\u0010d\u001a\u00020\u00192\u000e\u0010`\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010\u000f2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010c\u001a\u0004\u0018\u00010a2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\u00190/H\u0003¢\u0006\u0004\bd\u0010e\u001aE\u0010g\u001a\u00020\u00192\b\b\u0002\u0010V\u001a\u00020U2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020[0\u000f2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020\u00190/2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\bg\u0010h\u001a7\u0010p\u001a\u00020\u00192\u0006\u0010i\u001a\u00020\u00112\u0006\u0010j\u001a\u00020 2\u0006\u0010k\u001a\u00020\f2\u0006\u0010m\u001a\u00020l2\u0006\u0010o\u001a\u00020nH\u0003¢\u0006\u0004\bp\u0010q\u001a\u008b\u0001\u0010s\u001a\u00020\u00192\u0006\u0010V\u001a\u00020U2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010m\u001a\u00020l2\u0006\u0010o\u001a\u00020n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00190-2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00190-2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00190-H\u0003¢\u0006\u0004\bs\u0010t\u001aG\u0010x\u001a\u00020\u00192\u0006\u0010V\u001a\u00020U2\u0018\u0010v\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0u0\u000f2\u0014\u0010w\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00190/H\u0003¢\u0006\u0004\bx\u0010y\u001a!\u0010{\u001a\u00020\u00192\b\b\u0002\u0010V\u001a\u00020U2\u0006\u0010z\u001a\u00020\fH\u0003¢\u0006\u0004\b{\u0010|¨\u0006\u0098\u0001²\u0006\u0010\u0010~\u001a\u0004\u0018\u00010}8\n@\nX\u008a\u008e\u0002²\u0006\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\n@\nX\u008a\u008e\u0002²\u0006\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u0001088\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0082\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0083\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0084\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0085\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0086\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0088\u0001\u001a\u00030\u0087\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0089\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u008a\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u008b\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010[8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u008d\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u008e\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u008f\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0090\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0091\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0092\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\r\u0010\u0093\u0001\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\u000f\u0010\u0094\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0095\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0096\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0097\u0001\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Lpa0/c$b;", "eventsUiState", "reviewsEventsUiState", "Lod0/b6;", "pdpUiState", "", "scrollToGSES", "Lod0/h6;", "variantsUiState", "hasReview", "", "averageReviewRating", "", "totalReviewCount", "recommendation", "", "ratingHistogram", "", "priceRatio", "easeOfUse", "Lie0/e0;", "promotedProducts", "Lkotlin/Function3;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Lg80/c;", "Ll30/j0;", "onToggleWishlist", "Li70/g;", "Ll9/n0;", "Ltd0/a;", "reviewsPagingData", "listTotalReviewsCount", "", "currentSearchTerm", "upvotedReviews", "downvotedReviews", "reportedReviews", "Lda0/r;", "currentReviewSorting", "lastViewedProductsUiState", "sponsoredProducts", "Lle0/b;", "criteoProductsUseCase", "Ltc0/c;", "modifaceUseCase", "Lkotlin/Function0;", "onBack", "Lkotlin/Function1;", "Lda0/f;", "onCartUpdate", "Lpa0/c$a;", "onProcessedUiEvent", "onVariantSelected", "goToAllReviews", "onSearchReviewTerm", "onDeleteReviewTerm", "Lnl/kruidvat/customer/app/network/powerreviews/Review;", "onLikeReview", "onDislikeReview", "Lkotlin/Function4;", "Lda0/q;", "onReport", "closeAllReviews", "goToWriteReview", "onChangeReviewSorting", "onShare", "onAddNote", "onOpenProduct", "onClickUrl", "onMedGuide", "onNotify", "onLogin", "onGuestLoyaltyAddToCart", "onNonMemberLoyaltyAddToCart", "Lkotlin/Function2;", "Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "onViewBeacon", "Lpd0/c;", "onImageClicked", "La70/c;", "Lbz/b;", "communicationMessages", "onPromoBannerLinkClicked", "k1", "(Lpa0/c$b;Lpa0/c$b;Lod0/b6;ZLod0/h6;ZDIILjava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Lz30/q;Li70/g;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lda0/r;Ljava/util/List;Ljava/util/List;Lle0/b;Ltc0/c;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/r;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/p;Lz30/l;La70/c;Lz30/l;Lz3/q;IIIIIIII)V", "Lo4/m;", "modifier", "Lie0/d0;", "medicalInfo", "Lcom/ovolab/aswgandalf/model/GandalfNestedBannerComponent;", "medicalCertifications", "Lda0/b;", "onAPDClicked", "G3", "(Lo4/m;Lie0/d0;Ljava/util/List;Lz30/a;Lz30/l;Lz30/l;Lz3/q;II)V", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "galleryImages", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "topPromotion", "secondaryPromotion", "C3", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;Lz30/l;Lz3/q;I)V", "apdItems", "Z0", "(Lo4/m;Ljava/util/List;Lz30/l;ZLz3/q;II)V", "progress", "starRatingLabel", "ratingCount", "Ll6/i;", "reviewVoteCounterWidth", "Lx5/b4;", "reviewVoteTextStyle", "P3", "(FLjava/lang/String;IFLx5/b4;Lz3/q;I)V", "goToReviewExplanation", "J3", "(Lo4/m;DIILjava/util/List;FLx5/b4;Ljava/lang/Float;Ljava/lang/Float;Lz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "Ll30/s;", "related", "onManageUrl", "V3", "(Lo4/m;Ljava/util/List;Lz30/l;Lz3/q;I)V", "cartMinOrderQuantity", "i1", "(Lo4/m;ILz3/q;II)V", "Lda0/k;", "orderWarning", "Lda0/i;", "loyaltyWarning", "reviewUnderReport", "showReviewExplanationDialog", "showReviewsDialog", "showReviewsReportDialog", "showReviewsSortingDialog", "updatedSorting", "Lca0/s;", "currentVariantTypeSelected", "showVariantSelectionDialog", "showFastlaneDialog", "showMarketplaceDialog", "currentAPDItem", "showAPDDialog", "showMultiBuy", "showVirtualTryOn", "showNoteConfirmationToast", "showWelcomeSheet", "showGuestNotifyBottomSheet", "showAnchoredCartButton", "cartButtonInitialised", "isVisible", "isExpanded", "handledScroll", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a6 {

    /* JADX INFO: compiled from: ProductDetailScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreenKt$APDItemsComposable$1$4$1", f = "ProductDetailScreen.kt", l = {1688, 1690}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f57211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f57212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z2.a f57213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f57214e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f57215f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, boolean z12, z2.a aVar, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<Boolean> interfaceC3848i22, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f57211b = z11;
            this.f57212c = z12;
            this.f57213d = aVar;
            this.f57214e = interfaceC3848i2;
            this.f57215f = interfaceC3848i22;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f57211b, this.f57212c, this.f57213d, this.f57214e, this.f57215f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        
            if (z2.a.b(r7, null, r6, 1, null) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f57210a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r7)     // Catch: java.lang.Throwable -> L4d
                goto L4d
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                l30.v.b(r7)
                goto L41
            L1e:
                l30.v.b(r7)
                boolean r7 = r6.f57211b
                if (r7 == 0) goto L52
                boolean r7 = r6.f57212c
                if (r7 == 0) goto L52
                z3.i2<java.lang.Boolean> r7 = r6.f57214e
                boolean r7 = od0.a6.c4(r7)
                if (r7 != 0) goto L52
                z3.i2<java.lang.Boolean> r7 = r6.f57215f
                od0.a6.b4(r7, r3)
                r6.f57210a = r3
                r4 = 100
                java.lang.Object r7 = f70.y0.b(r4, r6)
                if (r7 != r0) goto L41
                goto L4c
            L41:
                z2.a r7 = r6.f57213d     // Catch: java.lang.Throwable -> L4d
                r6.f57210a = r2     // Catch: java.lang.Throwable -> L4d
                r1 = 0
                java.lang.Object r7 = z2.a.b(r7, r1, r6, r3, r1)     // Catch: java.lang.Throwable -> L4d
                if (r7 != r0) goto L4d
            L4c:
                return r0
            L4d:
                z3.i2<java.lang.Boolean> r7 = r6.f57214e
                od0.a6.d4(r7, r3)
            L52:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: od0.a6.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ProductDetailScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreenKt$ProductDetailScreen$25$2$1$1$3$6$1$1", f = "ProductDetailScreen.kt", l = {912}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ee0.v f57217b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ee0.v vVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f57217b = vVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f57217b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57216a;
            if (i11 == 0) {
                l30.v.b(obj);
                v2.z0 listState = this.f57217b.getListState();
                Integer num = this.f57217b.a().get("reviews_item");
                kotlin.jvm.internal.s.f(num);
                int iIntValue = num.intValue();
                this.f57216a = 1;
                if (v2.z0.r(listState, iIntValue, 0, this, 2, null) == objF) {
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

    /* JADX INFO: compiled from: ProductDetailScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreenKt$ProductDetailScreen$25$2$1$1$6$2$1", f = "ProductDetailScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f57219b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f57219b = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f57219b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f57218a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            a6.a2(this.f57219b, true);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductDetailScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreenKt$ProductDetailScreen$25$2$1$1$6$3$1", f = "ProductDetailScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f57221b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f57221b = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f57221b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f57220a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            a6.a2(this.f57221b, true);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductDetailScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreenKt$ProductDetailScreen$25$2$1$1$9$1$1", f = "ProductDetailScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ le0.b f57223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<ProductUiState> f57224c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(le0.b bVar, List<ProductUiState> list, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f57223b = bVar;
            this.f57224c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f57223b, this.f57224c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            CriteoBeacon criteoBeacon;
            q30.b.f();
            if (this.f57222a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            le0.b bVar = this.f57223b;
            ProductUiState productUiState = (ProductUiState) kotlin.collections.u.u0(this.f57224c);
            bVar.j((productUiState == null || (criteoBeacon = productUiState.getCriteoBeacon()) == null) ? null : criteoBeacon.getPlacementDetail());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f57225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GandalfNestedBannerComponent f57226b;

        /* JADX WARN: Multi-variable type inference failed */
        f(z30.l<? super String, l30.j0> lVar, GandalfNestedBannerComponent gandalfNestedBannerComponent) {
            this.f57225a = lVar;
            this.f57226b = gandalfNestedBannerComponent;
        }

        public final void a() {
            this.f57225a.invoke(this.f57226b.getUrlLink());
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f57227a = new g();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(GandalfNestedBannerComponent gandalfNestedBannerComponent) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f57228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f57229b;

        public h(z30.l lVar, List list) {
            this.f57228a = lVar;
            this.f57229b = list;
        }

        public final Object a(int i11) {
            return this.f57228a.invoke(this.f57229b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f57230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l f57231b;

        public i(List list, z30.l lVar) {
            this.f57230a = list;
            this.f57231b = lVar;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            InterfaceC3901q interfaceC3901q2;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            GandalfNestedBannerComponent gandalfNestedBannerComponent = (GandalfNestedBannerComponent) this.f57230a.get(i11);
            interfaceC3901q.Y(1437333345);
            GandalfImage media = gandalfNestedBannerComponent.getMedia();
            String url = media != null ? media.getUrl() : null;
            String str = (url == null || x60.r.q0(url)) ? null : url;
            if (str == null) {
                interfaceC3901q.Y(1437439053);
                interfaceC3901q.R();
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q.Y(1437439054);
                InterfaceC2414l interfaceC2414lF = InterfaceC2414l.INSTANCE.f();
                o4.m mVarI = t2.x3.i(o4.m.INSTANCE, l6.i.j(72));
                boolean zX = interfaceC3901q.X(this.f57231b) | interfaceC3901q.G(gandalfNestedBannerComponent);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new f(this.f57231b, gandalfNestedBannerComponent);
                    interfaceC3901q.w(objE);
                }
                interfaceC3901q2 = interfaceC3901q;
                C3126q1.b(str, ee0.l0.l(mVarI, (z30.a) objE), null, null, interfaceC2414lF, null, null, interfaceC3901q2, 24576, 108);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    private static final boolean A1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A2(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        Q1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    private static final Review A3(InterfaceC3848i2<Review> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void B1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B2(final ProductDetailUIState productDetailUIState, z30.a aVar, Product product, final z30.q qVar, z30.a aVar2, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        List listE;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(780394216, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous> (ProductDetailScreen.kt:607)");
            }
            ProductUiState productUiState = productDetailUIState.getProductUiState();
            if (productUiState == null || !productUiState.getHasWishlist()) {
                interfaceC3901q.Y(68172150);
                listE = kotlin.collections.u.e(new ToolbarItem(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_share, interfaceC3901q, 6), ce0.a.B(), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_share, interfaceC3901q, 6), aVar, false, null, 48, null));
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(66385899);
                ToolbarItem toolbarItem = new ToolbarItem(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_share, interfaceC3901q, 6), ce0.a.B(), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_share, interfaceC3901q, 6), aVar, false, null, 48, null);
                z4.c cVarC = s5.d.c(productDetailUIState.getProductUiState().getInWishlist() ? nl.kruidvat.voordeelkaart.R.drawable.ic_wishlist_full : nl.kruidvat.voordeelkaart.R.drawable.ic_wishlist, interfaceC3901q, 0);
                long jF = productDetailUIState.getProductUiState().getInWishlist() ? ce0.a.F() : ce0.a.B();
                int i12 = productDetailUIState.getProductUiState().getInWishlist() ? nl.kruidvat.voordeelkaart.R.string.accessibility_icon_remove_from_wishlist : nl.kruidvat.voordeelkaart.R.string.accessibility_icon_add_to_wishlist;
                String name = product != null ? product.getName() : null;
                if (name == null) {
                    name = "";
                }
                String strC = s5.f.c(i12, new Object[]{name}, interfaceC3901q, 0);
                boolean zG = interfaceC3901q.G(productDetailUIState) | interfaceC3901q.X(qVar);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: od0.g3
                        @Override // z30.a
                        public final Object invoke() {
                            return a6.C2(productDetailUIState, qVar, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                listE = kotlin.collections.u.q(toolbarItem, new ToolbarItem(cVarC, jF, strC, (z30.a) objE, false, null, 48, null));
                interfaceC3901q.R();
            }
            rg.h(null, 0L, false, null, null, null, null, 0L, listE, false, null, aVar2, interfaceC3901q, 1573248, 0, 1723);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B3(c.EventUiState eventUiState, c.EventUiState eventUiState2, ProductDetailUIState productDetailUIState, boolean z11, ProductVariantsUIState productVariantsUIState, boolean z12, double d11, int i11, int i12, List list, Float f11, Float f12, List list2, z30.q qVar, i70.g gVar, Integer num, String str, List list3, List list4, List list5, da0.r rVar, List list6, List list7, le0.b bVar, tc0.c cVar, z30.a aVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar2, z30.l lVar4, z30.a aVar3, z30.l lVar5, z30.l lVar6, z30.r rVar2, z30.a aVar4, z30.a aVar5, z30.l lVar7, z30.a aVar6, z30.a aVar7, z30.l lVar8, z30.l lVar9, z30.a aVar8, z30.a aVar9, z30.a aVar10, z30.a aVar11, z30.a aVar12, z30.p pVar, z30.l lVar10, a70.c cVar2, z30.l lVar11, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, InterfaceC3901q interfaceC3901q, int i22) {
        k1(eventUiState, eventUiState2, productDetailUIState, z11, productVariantsUIState, z12, d11, i11, i12, list, f11, f12, list2, qVar, gVar, num, str, list3, list4, list5, rVar, list6, list7, bVar, cVar, aVar, lVar, lVar2, lVar3, aVar2, lVar4, aVar3, lVar5, lVar6, rVar2, aVar4, aVar5, lVar7, aVar6, aVar7, lVar8, lVar9, aVar8, aVar9, aVar10, aVar11, aVar12, pVar, lVar10, cVar2, lVar11, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), C3905q3.a(i15), C3905q3.a(i16), C3905q3.a(i17), C3905q3.a(i18), i19, i21);
        return l30.j0.f45804a;
    }

    private static final boolean C1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C2(ProductDetailUIState productDetailUIState, z30.q qVar, InterfaceC3848i2 interfaceC3848i2) {
        if (productDetailUIState.getProductUiState().getIsLoggedUser()) {
            qVar.invoke(null, null, null);
        } else {
            S1(interfaceC3848i2, true);
        }
        return l30.j0.f45804a;
    }

    private static final void C3(final List<ImageResource> list, final TopPromotion topPromotion, final TopPromotion topPromotion2, final z30.l<? super ProductImagePage, l30.j0> lVar, InterfaceC3901q interfaceC3901q, final int i11) {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        m.Companion companion;
        ProductBadge badge;
        ImageResource image;
        ProductBadge badge2;
        ImageResource image2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-897108801);
        int i12 = (i11 & 6) == 0 ? (interfaceC3901qJ.G(list) ? 4 : 2) | i11 : i11;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(topPromotion) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(topPromotion2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(lVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-897108801, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailTop (ProductDetailScreen.kt:1521)");
            }
            o4.m mVarP = t2.e3.p(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarP);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            boolean zX = interfaceC3901qJ.X(list);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                if (list != null) {
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((ImageResource) obj).getFormat() == ImageFormat.PRODUCT) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String url = ((ImageResource) it.next()).getUrl();
                        if (url != null) {
                            arrayList3.add(url);
                        }
                    }
                    arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
                    int i13 = 0;
                    for (Object obj2 : arrayList3) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            kotlin.collections.u.x();
                        }
                        arrayList2.add(new ProductImagePage(i13, (String) obj2));
                        i13 = i14;
                    }
                } else {
                    arrayList2 = null;
                }
                objE = !(arrayList2 == null || arrayList2.isEmpty()) ? arrayList2 : null;
                interfaceC3901qJ.w(objE);
            }
            List list2 = (List) objE;
            if (list2 != null) {
                interfaceC3901qJ.Y(831776226);
                str = null;
                C3154t2.i(list2, ce0.a.c(), null, t2.e3.i(0.0f, l6.i.j(8), 0.0f, l6.i.j(40), 5, null), 0L, ce0.a.j(), h4.m.e(-371388802, true, new z30.r() { // from class: od0.z3
                    @Override // z30.r
                    public final Object f(Object obj3, Object obj4, Object obj5, Object obj6) {
                        return a6.D3(lVar, (ProductImagePage) obj3, ((Integer) obj4).intValue(), (InterfaceC3901q) obj5, ((Integer) obj6).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 1772592, 20);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
            } else {
                str = null;
                interfaceC3901qJ.Y(832455901);
                C3126q1.b(null, t2.x3.i(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(240)), Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.img_placeholder), null, null, null, null, interfaceC3901qJ, 197040, 89);
                interfaceC3901qJ.R();
            }
            m.Companion companion3 = o4.m.INSTANCE;
            e.Companion companion4 = o4.e.INSTANCE;
            o4.m mVarJ = yVar.j(companion3, companion4.n());
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), companion4.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarJ);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB2 = companion5.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String url2 = (topPromotion == null || (badge2 = topPromotion.getBadge()) == null || (image2 = badge2.getImage()) == null) ? str : image2.getUrl();
            if (url2 == null || x60.r.q0(url2)) {
                companion = companion3;
                interfaceC3901qJ.Y(1885230911);
            } else {
                interfaceC3901qJ.Y(1956099484);
                companion = companion3;
                C3126q1.b(url2, t2.x3.r(companion3, l6.i.j(80)), null, null, null, null, null, interfaceC3901qJ, 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            }
            interfaceC3901qJ.R();
            String url3 = (topPromotion2 == null || (badge = topPromotion2.getBadge()) == null || (image = badge.getImage()) == null) ? null : image.getUrl();
            if (url3 == null || x60.r.q0(url3)) {
                interfaceC3901qJ.Y(1885230911);
            } else {
                interfaceC3901qJ.Y(1956406198);
                C3126q1.b(url3, t2.x3.r(companion, l6.i.j(80)), null, null, null, null, null, interfaceC3901qJ, 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.a4
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return a6.F3(list, topPromotion, topPromotion2, lVar, i11, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final void D1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D2(final c.a.CartWarnings cartWarnings, final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        String strA;
        String str;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-603574815, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous> (ProductDetailScreen.kt:660)");
            }
            boolean z11 = (cartWarnings != null ? cartWarnings.getOrderWarning() : null) != null;
            OrderWarning orderWarning = cartWarnings != null ? cartWarnings.getOrderWarning() : null;
            if (orderWarning == null) {
                interfaceC3901q.Y(1930959319);
                interfaceC3901q.R();
                strA = null;
            } else {
                interfaceC3901q.Y(-214805654);
                strA = da0.l.a(orderWarning, interfaceC3901q, 0);
                interfaceC3901q.R();
            }
            m.Companion companion = o4.m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            o4.m mVarH = t2.x3.h(KVScaffold.j(companion, companion2.o()), 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(cartWarnings) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: od0.d3
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.E2(cartWarnings, lVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.u(mVarH, strA, z11, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE, interfaceC3901q, 0, 504);
            boolean z12 = s1(interfaceC3848i2) != null;
            OrderWarning orderWarningS1 = s1(interfaceC3848i2);
            if (orderWarningS1 == null) {
                interfaceC3901q.Y(1931262871);
                interfaceC3901q.R();
                str = null;
            } else {
                interfaceC3901q.Y(-214795862);
                String strA2 = da0.l.a(orderWarningS1, interfaceC3901q, 0);
                interfaceC3901q.R();
                str = strA2;
            }
            o4.m mVarH2 = t2.x3.h(KVScaffold.j(companion, companion2.o()), 0.0f, 1, null);
            Object objE2 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion3.a()) {
                objE2 = new z30.a() { // from class: od0.e3
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.F2(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            eg.u(mVarH2, str, z12, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE2, interfaceC3901q, 805306368, 504);
            boolean zP1 = P1(interfaceC3848i22);
            o4.m mVarH3 = t2.x3.h(KVScaffold.j(companion, companion2.o()), 0.0f, 1, null);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion3.a()) {
                objE3 = new z30.a() { // from class: od0.f3
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.G2(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            eg.o(mVarH3, zP1, 0L, nl.kruidvat.voordeelkaart.R.string.product_note_add_confirmation_title, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE3, interfaceC3901q, 3072, 48, 2036);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D3(final z30.l lVar, final ProductImagePage imagePage, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        kotlin.jvm.internal.s.i(imagePage, "imagePage");
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901q.X(imagePage) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901q.d(i11) ? 32 : 16;
        }
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-371388802, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailTop.<anonymous>.<anonymous> (ProductDetailScreen.kt:1546)");
            }
            o4.m mVarA = s4.f.a(o4.m.INSTANCE, b3.g.c(l6.i.j(8)));
            boolean zX = interfaceC3901q.X(lVar) | ((i13 & 14) == 4);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: od0.w5
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.E3(lVar, imagePage);
                    }
                };
                interfaceC3901q.w(objE);
            }
            pd0.e.b(ee0.l0.l(mVarA, (z30.a) objE), imagePage, i11, interfaceC3901q, (i13 << 3) & 1008, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean E1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E2(c.a.CartWarnings cartWarnings, z30.l lVar) {
        if (cartWarnings != null) {
            lVar.invoke(cartWarnings);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E3(z30.l lVar, ProductImagePage productImagePage) {
        lVar.invoke(productImagePage);
        return l30.j0.f45804a;
    }

    private static final void F1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F2(InterfaceC3848i2 interfaceC3848i2) {
        z1(interfaceC3848i2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F3(List list, TopPromotion topPromotion, TopPromotion topPromotion2, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        C3(list, topPromotion, topPromotion2, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final da0.b G1(InterfaceC3848i2<da0.b> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G2(InterfaceC3848i2 interfaceC3848i2) {
        Q1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    private static final void G3(o4.m mVar, final ProductMedicalInfo productMedicalInfo, final List<GandalfNestedBannerComponent> list, final z30.a<l30.j0> aVar, final z30.l<? super da0.b, l30.j0> lVar, final z30.l<? super String, l30.j0> lVar2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        List<da0.b> listA;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1755910769);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(productMedicalInfo) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(list) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(lVar2) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i13) != 74898, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1755910769, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductMedicalSection (ProductDetailScreen.kt:1429)");
            }
            o4.m mVar5 = mVar4;
            float f11 = 16;
            o4.m mVarO = ee0.l0.o(n2.j.d(mVar4, ce0.a.N(), null, 2, null), l6.i.j(f11));
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarO);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f12 = 8;
            o4.m mVarO2 = t2.e3.o(companion3, l6.i.j(f11), l6.i.j(f12));
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarO2);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_medical_information, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            int i15 = i13;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_warning_24, interfaceC3901qJ, 6), null, t2.e3.p(companion3, 0.0f, l6.i.j(f12), 1, null), ce0.a.u0(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
            String otcWarningTitle = productMedicalInfo != null ? productMedicalInfo.getOtcWarningTitle() : null;
            if (otcWarningTitle == null) {
                otcWarningTitle = "";
            }
            C3423nc.o(otcWarningTitle, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
            List<da0.b> list2 = (productMedicalInfo == null || (listA = productMedicalInfo.a()) == null || listA.isEmpty()) ? null : listA;
            if (list2 == null) {
                interfaceC3901q2.Y(1834949730);
            } else {
                interfaceC3901q2.Y(1834949731);
                C3156t4.b(t2.e3.r(t2.x3.h(companion3, 0.0f, 1, null), 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null), 0L, 0.0f, false, interfaceC3901q2, 6, 14);
                Z0(ee0.l0.o(companion3, l6.i.j(f11)), list2, lVar, false, interfaceC3901q2, (i15 >> 6) & 896, 8);
                interfaceC3901q2 = interfaceC3901q2;
                l30.j0 j0Var2 = l30.j0.f45804a;
            }
            interfaceC3901q2.R();
            j.f fVarR = jVar.r(l6.i.j(f12));
            o4.m mVarP = t2.e3.p(companion3, 0.0f, l6.i.j(f12), 1, null);
            boolean zG = interfaceC3901q2.G(list) | ((i15 & 458752) == 131072);
            Object objE = interfaceC3901q2.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: od0.u5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.H3(list, lVar2, (v2.r0) obj);
                    }
                };
                interfaceC3901q2.w(objE);
            }
            InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
            v2.e.h(mVarP, null, null, false, fVarR, null, null, false, null, (z30.l) objE, interfaceC3901q3, 24582, 494);
            sc0.g.g(ee0.l0.o(companion3, l6.i.j(f11)), s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_medguide_title, interfaceC3901q3, 6), null, s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_medguide_action, interfaceC3901q3, 6), 0L, 0L, 0L, 0L, null, aVar, interfaceC3901q3, (i15 << 18) & 1879048192, 500);
            interfaceC3901qJ = interfaceC3901q3;
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.v5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return a6.I3(mVar3, productMedicalInfo, list, aVar, lVar, lVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void H1(InterfaceC3848i2<da0.b> interfaceC3848i2, da0.b bVar) {
        interfaceC3848i2.setValue(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H2(ProductDetailUIState productDetailUIState, z30.a aVar, final ee0.v vVar, final Product product, final z30.l lVar, final Activity activity, final boolean z11, final double d11, final int i11, final f70.o0 o0Var, final ProductVariantsUIState productVariantsUIState, final z30.a aVar2, final List list, final z30.l lVar2, final z30.q qVar, final z30.l lVar3, final z30.l lVar4, final a70.c cVar, final z30.l lVar5, final z30.a aVar3, final boolean z12, final int i12, final List list2, final float f11, final TextStyle textStyle, final Float f12, final Float f13, final z30.a aVar4, final z30.a aVar5, final List list3, final le0.b bVar, final z30.p pVar, final List list4, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, final z30.q qVar2, final InterfaceC3848i2 interfaceC3848i25, final InterfaceC3848i2 interfaceC3848i26, final InterfaceC3848i2 interfaceC3848i27, final InterfaceC3848i2 interfaceC3848i28, final InterfaceC3848i2 interfaceC3848i29, final InterfaceC3848i2 interfaceC3848i210, final InterfaceC3848i2 interfaceC3848i211, final InterfaceC3848i2 interfaceC3848i212, InterfaceC3928t5 interfaceC3928t5, t2.x KVScaffold, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i13) {
        m.Companion companion;
        final ProductDetailUIState productDetailUIState2;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if (interfaceC3901q.q((i13 & 129) != 128, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(436090159, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous> (ProductDetailScreen.kt:689)");
            }
            if (productDetailUIState.getErrorMsg() != null) {
                interfaceC3901q.Y(-714087705);
                pd0.b.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_product_not_found_subtitle, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_product_not_found_title, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.general_back, interfaceC3901q, 6), aVar, null, interfaceC3901q, 0, 16);
                interfaceC3901q.R();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                return l30.j0.f45804a;
            }
            interfaceC3901q.Y(-714087706);
            interfaceC3901q.R();
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarD = n2.j.d(t2.x3.f(companion2, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            j.m mVarK = t2.j.f70622a.k();
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion3.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVarE2 = t2.i0.e(j0Var, t2.x3.h(companion2, 0.0f, 1, null), 1.0f, false, 2, null);
            boolean zG = interfaceC3901q.G(productDetailUIState) | interfaceC3901q.G(product) | interfaceC3901q.X(lVar) | interfaceC3901q.G(activity) | interfaceC3901q.b(z11) | interfaceC3901q.g(d11) | interfaceC3901q.d(i11) | interfaceC3901q.G(o0Var) | interfaceC3901q.X(vVar) | interfaceC3901q.G(productVariantsUIState) | interfaceC3901q.X(aVar2) | interfaceC3901q.G(list) | interfaceC3901q.X(lVar2) | interfaceC3901q.X(qVar) | interfaceC3901q.X(lVar3) | interfaceC3901q.X(lVar4) | interfaceC3901q.G(cVar) | interfaceC3901q.X(lVar5) | interfaceC3901q.X(aVar3) | interfaceC3901q.b(z12) | interfaceC3901q.d(i12) | interfaceC3901q.G(list2) | interfaceC3901q.c(f11) | interfaceC3901q.X(textStyle) | interfaceC3901q.X(f12) | interfaceC3901q.X(f13) | interfaceC3901q.X(aVar4) | interfaceC3901q.X(aVar5) | interfaceC3901q.G(list3) | interfaceC3901q.G(bVar) | interfaceC3901q.X(pVar) | interfaceC3901q.G(list4);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                companion = companion2;
                productDetailUIState2 = productDetailUIState;
                objE = new z30.l() { // from class: od0.h3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.I2(productDetailUIState2, z11, list3, list4, product, lVar, interfaceC3848i2, d11, i11, o0Var, vVar, productVariantsUIState, activity, interfaceC3848i22, interfaceC3848i23, interfaceC3848i24, aVar2, qVar2, interfaceC3848i25, interfaceC3848i26, list, lVar2, qVar, lVar3, lVar4, aVar3, z12, interfaceC3848i27, interfaceC3848i28, cVar, lVar5, interfaceC3848i29, interfaceC3848i210, i12, list2, f11, textStyle, f12, f13, aVar4, aVar5, interfaceC3848i211, interfaceC3848i212, bVar, pVar, (ee0.u) obj);
                    }
                };
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.w(objE);
            } else {
                productDetailUIState2 = productDetailUIState;
                companion = companion2;
                interfaceC3901q2 = interfaceC3901q;
            }
            InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
            ee0.t.c(mVarE2, vVar, null, false, null, null, null, false, (z30.l) objE, interfaceC3901q3, 0, 252);
            boolean z13 = Y1(interfaceC3928t5) && Z1(interfaceC3848i26) && !productDetailUIState2.getIsInProgress();
            o4.m mVarB = s4.f.b(n2.j.d(companion, v4.r1.INSTANCE.g(), null, 2, null));
            i2.t2 t2VarL = i2.l.l(300, 0, null, 6, null);
            Object objE2 = interfaceC3901q3.E();
            InterfaceC3901q.Companion companion5 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion5.a()) {
                objE2 = new z30.l() { // from class: od0.i3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(a6.x3(((Integer) obj).intValue()));
                    }
                };
                interfaceC3901q3.w(objE2);
            }
            AbstractC2194c0 abstractC2194c0C = C2188a0.E(t2VarL, (z30.l) objE2).c(C2188a0.m(null, companion3.a(), false, null, 13, null));
            i2.t2 t2VarL2 = i2.l.l(600, 0, null, 6, null);
            Object objE3 = interfaceC3901q3.E();
            if (objE3 == companion5.a()) {
                objE3 = new z30.l() { // from class: od0.j3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(a6.y3(((Integer) obj).intValue()));
                    }
                };
                interfaceC3901q3.w(objE3);
            }
            C2220l.d(j0Var, z13, mVarB, abstractC2194c0C, C2188a0.J(t2VarL2, (z30.l) objE3).c(C2188a0.A(null, companion3.a(), false, null, 13, null)), null, h4.m.e(-2090641155, true, new z30.q() { // from class: od0.k3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return a6.z3(product, productDetailUIState2, qVar2, (InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q3, 54), interfaceC3901q3, 1573254, 16);
            interfaceC3901q3.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H3(List list, z30.l lVar, v2.r0 LazyRow) {
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        LazyRow.c(list.size(), null, new h(g.f57227a, list), h4.m.c(802480018, true, new i(list, lVar)));
        return l30.j0.f45804a;
    }

    private static final boolean I1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I2(final ProductDetailUIState productDetailUIState, final boolean z11, final List list, final List list2, final Product product, final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, final double d11, final int i11, final f70.o0 o0Var, final ee0.v vVar, final ProductVariantsUIState productVariantsUIState, final Activity activity, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, final z30.a aVar, final z30.q qVar, final InterfaceC3848i2 interfaceC3848i25, final InterfaceC3848i2 interfaceC3848i26, final List list3, final z30.l lVar2, final z30.q qVar2, final z30.l lVar3, final z30.l lVar4, final z30.a aVar2, final boolean z12, final InterfaceC3848i2 interfaceC3848i27, final InterfaceC3848i2 interfaceC3848i28, final a70.c cVar, final z30.l lVar5, final InterfaceC3848i2 interfaceC3848i29, final InterfaceC3848i2 interfaceC3848i210, final int i12, final List list4, final float f11, final TextStyle textStyle, final Float f12, final Float f13, final z30.a aVar3, final z30.a aVar4, final InterfaceC3848i2 interfaceC3848i211, final InterfaceC3848i2 interfaceC3848i212, final le0.b bVar, final z30.p pVar, ee0.u IndexedLazyColumn) {
        List<da0.s> listU;
        final String outOfStockLabel;
        kotlin.jvm.internal.s.i(IndexedLazyColumn, "$this$IndexedLazyColumn");
        if (productDetailUIState.getIsInProgress()) {
            v2.r0.g(IndexedLazyColumn, "main_loader", null, k.f57492a.e(), 2, null);
        } else {
            v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(713927731, true, new z30.q() { // from class: od0.n3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return a6.J2(product, productDetailUIState, lVar, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(-1958681110, true, new z30.q() { // from class: od0.p3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return a6.K2(productDetailUIState, interfaceC3848i2, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(4422507, true, new z30.q() { // from class: od0.q3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return a6.N2(product, productDetailUIState, z11, d11, i11, o0Var, vVar, productVariantsUIState, activity, interfaceC3848i22, interfaceC3848i23, interfaceC3848i24, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            ProductUiState productUiState = productDetailUIState.getProductUiState();
            if (productUiState != null && (outOfStockLabel = productUiState.getOutOfStockLabel()) != null) {
                if (x60.r.q0(outOfStockLabel)) {
                    outOfStockLabel = null;
                }
                if (outOfStockLabel != null) {
                    v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(-260915437, true, new z30.q() { // from class: od0.r3
                        @Override // z30.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return a6.U2(outOfStockLabel, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                        }
                    }), 3, null);
                }
            }
            v2.r0.g(IndexedLazyColumn, "AddToCartButton", null, h4.m.c(1967526124, true, new z30.q() { // from class: od0.s3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return a6.V2(product, productDetailUIState, aVar, qVar, interfaceC3848i25, interfaceC3848i26, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 2, null);
            v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(-364337555, true, new z30.q() { // from class: od0.t3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return a6.X2(productDetailUIState, list3, lVar2, qVar2, lVar3, lVar4, product, aVar2, z12, interfaceC3848i27, interfaceC3848i22, interfaceC3848i28, cVar, lVar5, interfaceC3848i29, interfaceC3848i210, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            if (z11) {
                v2.r0.g(IndexedLazyColumn, "reviews_item", null, h4.m.c(350098958, true, new z30.q() { // from class: od0.u3
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return a6.g3(d11, i11, i12, list4, f11, textStyle, f12, f13, aVar3, aVar4, interfaceC3848i211, interfaceC3848i212, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 2, null);
            }
            if (!list.isEmpty()) {
                v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(589186309, true, new z30.q() { // from class: od0.v3
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return a6.j3(bVar, list, lVar2, qVar2, lVar3, lVar4, pVar, interfaceC3848i27, interfaceC3848i22, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, null);
            }
            if (!list2.isEmpty()) {
                v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(-1742677370, true, new z30.q() { // from class: od0.x3
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return a6.s3(list2, lVar2, qVar2, lVar3, lVar4, interfaceC3848i27, interfaceC3848i22, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, null);
            }
            if (!productDetailUIState.f().isEmpty()) {
                v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(220426247, true, new z30.q() { // from class: od0.y3
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return a6.w3(productDetailUIState, lVar4, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, null);
            }
            ProductUiState productUiState2 = productDetailUIState.getProductUiState();
            if (productUiState2 != null && (listU = productUiState2.u()) != null && (!listU.isEmpty())) {
                v2.r0.g(IndexedLazyColumn, null, null, h4.m.c(-2111437432, true, new z30.q() { // from class: od0.o3
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return a6.M2(productDetailUIState, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, null);
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I3(o4.m mVar, ProductMedicalInfo productMedicalInfo, List list, z30.a aVar, z30.l lVar, z30.l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        G3(mVar, productMedicalInfo, list, aVar, lVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void J1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J2(Product product, ProductDetailUIState productDetailUIState, z30.l lVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(713927731, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:724)");
            }
            C3(product != null ? product.getGalleryImages() : null, productDetailUIState.getTopPromotion(), product != null ? C1436q.g(product) : null, lVar, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final void J3(final o4.m mVar, final double d11, final int i11, final int i12, final List<Integer> list, final float f11, final TextStyle textStyle, final Float f12, final Float f13, final z30.a<l30.j0> aVar, final z30.a<l30.j0> aVar2, final z30.a<l30.j0> aVar3, InterfaceC3901q interfaceC3901q, final int i13, final int i14) {
        int i15;
        int i16;
        int i17;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(527364519);
        if ((i13 & 6) == 0) {
            i15 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= interfaceC3901qJ.g(d11) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i15 |= interfaceC3901qJ.d(i11) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i15 |= interfaceC3901qJ.d(i12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i13 & 24576) == 0) {
            i15 |= interfaceC3901qJ.G(list) ? 16384 : 8192;
        }
        if ((196608 & i13) == 0) {
            i15 |= interfaceC3901qJ.c(f11) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i13 & 1572864) == 0) {
            i15 |= interfaceC3901qJ.X(textStyle) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i15 |= interfaceC3901qJ.X(f12) ? 8388608 : 4194304;
        }
        if ((i13 & 100663296) == 0) {
            i15 |= interfaceC3901qJ.X(f13) ? 67108864 : 33554432;
        }
        if ((i13 & 805306368) == 0) {
            i15 |= interfaceC3901qJ.G(aVar) ? 536870912 : 268435456;
        }
        if ((i14 & 6) == 0) {
            i16 = i14 | (interfaceC3901qJ.G(aVar2) ? 4 : 2);
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3901qJ.G(aVar3) ? 32 : 16;
        }
        int i18 = i16;
        if (interfaceC3901qJ.q(((i15 & 306783379) == 306783378 && (i18 & 19) == 18) ? false : true, i15 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(527364519, i15, i18, "nl.kruidvat.customer.app.ui.productdetail.ProductReviews (ProductDetailScreen.kt:1796)");
            }
            float f14 = 8;
            o4.m mVarH = n2.p.h(t2.e3.r(t2.x3.h(mVar, 0.0f, 1, null), 0.0f, k00.a.g(8, interfaceC3901qJ, 6), 0.0f, k00.a.g(16, interfaceC3901qJ, 6), 5, null), k00.a.g(1, interfaceC3901qJ, 6), ce0.a.j(), b3.g.c(l6.i.j(f14)));
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            int i19 = i15;
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_section_label, interfaceC3901qJ, 6);
            m.Companion companion3 = o4.m.INSTANCE;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
            if (objE == companion4.a()) {
                objE = new z30.l() { // from class: od0.p5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.K3((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarR = t2.e3.r(t2.e3.p(u5.w.d(companion3, false, (z30.l) objE, 1, null), k00.a.g(16, interfaceC3901qJ, 6), 0.0f, 2, null), 0.0f, k00.a.g(8, interfaceC3901qJ, 6), 0.0f, 0.0f, 13, null);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarB = ce0.c.b();
            FontWeight.Companion companion5 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarR, ce0.a.u0(), null, jG, null, companion5.b(), mVarB, 0L, null, null, jG2, 0, false, 0, 0, null, null, interfaceC3901qJ, 14180736, 48, 259880);
            o4.m mVarH2 = t2.x3.h(t2.e3.p(companion3, k00.a.g(16, interfaceC3901qJ, 6), 0.0f, 2, null), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            Locale locale = Locale.ROOT;
            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(locale);
            decimalFormatSymbols.setDecimalSeparator(',');
            l30.j0 j0Var2 = l30.j0.f45804a;
            final String str = new DecimalFormat("#.#", decimalFormatSymbols).format(d11) + " " + s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_average_label, interfaceC3901qJ, 6) + ", " + s5.f.c(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_total_count_label, new Object[]{Integer.valueOf(i11)}, interfaceC3901qJ, 6) + ", " + i12 + "%, " + s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_recommendation_label, interfaceC3901qJ, 6);
            o4.m mVarA = t2.e2.a(t2.x3.h(t2.e3.r(companion3, 0.0f, k00.a.g(16, interfaceC3901qJ, 6), 0.0f, 0.0f, 13, null), 0.0f, 1, null), t2.g2.Min);
            boolean zX = interfaceC3901qJ.X(str);
            Object objE2 = interfaceC3901qJ.E();
            if (zX || objE2 == companion4.a()) {
                objE2 = new z30.l() { // from class: od0.q5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.L3(str, (u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarA2 = u5.w.a(mVarA, (z30.l) objE2);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.j(), companion.l(), interfaceC3901qJ, 48);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarA2);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            t2.u3 u3Var = t2.u3.f70811a;
            InterfaceC2455v0 interfaceC2455v0A3 = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, companion3);
            z30.a<n5.g> aVarB4 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB4);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0A3, companion2.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion2.c());
            C3970z5.g(interfaceC3901qC4, companion2.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion2.e());
            interfaceC3901qJ.Y(-1684790176);
            e.b bVar = new e.b(0, 1, null);
            int iQ = bVar.q(new SpanStyle(ce0.a.u0(), l6.x.g(36), companion5.a(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
            try {
                DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(locale);
                decimalFormatSymbols2.setDecimalSeparator(',');
                DecimalFormat decimalFormat = new DecimalFormat("#.#", decimalFormatSymbols2);
                decimalFormat.setRoundingMode(RoundingMode.DOWN);
                String str2 = decimalFormat.format(d11);
                kotlin.jvm.internal.s.h(str2, "format(...)");
                bVar.h(str2);
                bVar.n(iQ);
                interfaceC3901qJ.Y(-1684759787);
                iQ = bVar.q(new SpanStyle(ce0.a.u0(), l6.x.g(21), null, null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65500, null));
                try {
                    bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_average_label, interfaceC3901qJ, 6));
                    bVar.n(iQ);
                    interfaceC3901qJ.R();
                    x5.e eVarR = bVar.r();
                    interfaceC3901qJ.R();
                    C3423nc.p(eVarR, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, interfaceC3901qJ, 0, 0, 524286);
                    C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_total_count_label, new Object[]{Integer.valueOf(i11)}, interfaceC3901qJ, 6), null, ce0.a.u0(), null, l6.x.g(16), null, null, ce0.c.b(), 0L, null, null, l6.x.g(20), 0, false, 0, 0, null, null, interfaceC3901qJ, 12607872, 48, 259946);
                    interfaceC3901qJ.y();
                    float f15 = 16;
                    C3156t4.b(t2.e3.p(companion3, l6.i.j(f15), 0.0f, 2, null), 0L, 0.0f, false, interfaceC3901qJ, 3078, 6);
                    InterfaceC2455v0 interfaceC2455v0A4 = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
                    int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                    InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901qJ.t();
                    o4.m mVarE5 = o4.k.e(interfaceC3901qJ, companion3);
                    z30.a<n5.g> aVarB5 = companion2.b();
                    if (interfaceC3901qJ.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901qJ.J();
                    if (interfaceC3901qJ.getInserting()) {
                        interfaceC3901qJ.M(aVarB5);
                    } else {
                        interfaceC3901qJ.u();
                    }
                    InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901qJ);
                    C3970z5.i(interfaceC3901qC5, interfaceC2455v0A4, companion2.d());
                    C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion2.f());
                    C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion2.c());
                    C3970z5.g(interfaceC3901qC5, companion2.a());
                    C3970z5.i(interfaceC3901qC5, mVarE5, companion2.e());
                    InterfaceC2455v0 interfaceC2455v0B2 = t2.q3.b(jVar.j(), companion.a(), interfaceC3901qJ, 48);
                    int iHashCode6 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                    InterfaceC3888o0 interfaceC3888o0T6 = interfaceC3901qJ.t();
                    o4.m mVarE6 = o4.k.e(interfaceC3901qJ, companion3);
                    z30.a<n5.g> aVarB6 = companion2.b();
                    if (interfaceC3901qJ.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901qJ.J();
                    if (interfaceC3901qJ.getInserting()) {
                        interfaceC3901qJ.M(aVarB6);
                    } else {
                        interfaceC3901qJ.u();
                    }
                    InterfaceC3901q interfaceC3901qC6 = C3970z5.c(interfaceC3901qJ);
                    C3970z5.i(interfaceC3901qC6, interfaceC2455v0B2, companion2.d());
                    C3970z5.i(interfaceC3901qC6, interfaceC3888o0T6, companion2.f());
                    C3970z5.d(interfaceC3901qC6, Integer.valueOf(iHashCode6), companion2.c());
                    C3970z5.g(interfaceC3901qC6, companion2.a());
                    C3970z5.i(interfaceC3901qC6, mVarE6, companion2.e());
                    if (i12 >= 75) {
                        interfaceC3901qJ.Y(-258572686);
                        n2.k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_check_pdp_reviews, interfaceC3901qJ, 6), null, null, null, null, 0.0f, s1.Companion.b(v4.s1.INSTANCE, ce0.a.J0(), 0, 2, null), interfaceC3901qJ, z4.c.f91912g | 1572912, 60);
                    } else {
                        interfaceC3901qJ.Y(-340714502);
                    }
                    interfaceC3901qJ.R();
                    C3423nc.o(i12 + "%", t2.e3.r(companion3, k00.a.g(8, interfaceC3901qJ, 6), 0.0f, 0.0f, 0.0f, 14, null), s5.a.a((i12 < 0 || i12 >= 50) ? (50 > i12 || i12 >= 75) ? nl.kruidvat.voordeelkaart.R.color.colorProductDetailRecommendedHigh : nl.kruidvat.voordeelkaart.R.color.colorProductDetailRecommendedMedium : nl.kruidvat.voordeelkaart.R.color.colorProductDetailRecommendedLow, interfaceC3901qJ, 0), null, l6.x.g(30), null, companion5.a(), ce0.c.a(), 0L, null, null, l6.x.g(36), 0, false, 0, 0, null, null, interfaceC3901qJ, 14180352, 48, 259880);
                    interfaceC3901qJ.y();
                    C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_recommendation_label, interfaceC3901qJ, 6), t2.e3.r(companion3, 0.0f, k00.a.g(4, interfaceC3901qJ, 6), 0.0f, 0.0f, 13, null), ce0.a.u0(), null, l6.x.g(16), null, null, ce0.c.b(), 0L, null, null, l6.x.g(20), 0, false, 0, 0, null, null, interfaceC3901qJ, 12607872, 48, 259944);
                    interfaceC3901qJ.y();
                    interfaceC3901qJ.y();
                    C3156t4.b(t2.e3.r(t2.x3.h(companion3, 0.0f, 1, null), 0.0f, l6.i.j(f15), 0.0f, 0.0f, 13, null), 0L, 0.0f, false, interfaceC3901qJ, 6, 14);
                    InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                    interfaceC3901q2.Y(134086819);
                    Iterator<Integer> it = f40.k.t(5, 1).iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((kotlin.collections.o0) it).nextInt();
                        P3(list.get(r9).intValue() / i11, String.valueOf(iNextInt), list.get(iNextInt - 1).intValue(), f11, textStyle, interfaceC3901q2, (i19 >> 6) & 64512);
                    }
                    interfaceC3901q2.R();
                    String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_tooltip_label, interfaceC3901q2, 6);
                    m.Companion companion6 = o4.m.INSTANCE;
                    m.Companion companion7 = companion6;
                    C3423nc.o(strB2, ee0.l0.l(t2.e3.r(companion6, 0.0f, l6.i.j(f15), 0.0f, 0.0f, 13, null), aVar), ce0.a.s0(), null, l6.x.g(12), null, null, ce0.c.b(), 0L, null, null, l6.x.g(14), 0, false, 0, 0, null, null, interfaceC3901q2, 12607872, 48, 259944);
                    if (f12 == null && f13 == null) {
                        interfaceC3901q2.Y(-222225393);
                    } else {
                        interfaceC3901q2.Y(-137341317);
                        C3156t4.b(t2.e3.r(t2.x3.h(companion7, 0.0f, 1, null), 0.0f, k00.a.g(16, interfaceC3901q2, 6), 0.0f, 0.0f, 13, null), 0L, 0.0f, false, interfaceC3901q2, 0, 14);
                        if (f12 != null) {
                            interfaceC3901q2.Y(-137174630);
                            final String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_price_ratio_label_accessible, new Object[]{String.valueOf(f12.floatValue())}, interfaceC3901q2, 6);
                            boolean zX2 = interfaceC3901q2.X(strC);
                            Object objE3 = interfaceC3901q2.E();
                            if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                                objE3 = new z30.l() { // from class: od0.r5
                                    @Override // z30.l
                                    public final Object invoke(Object obj) {
                                        return a6.M3(strC, (u5.i0) obj);
                                    }
                                };
                                interfaceC3901q2.w(objE3);
                            }
                            o4.m mVarR2 = t2.e3.r(t2.x3.h(u5.w.c(companion7, true, (z30.l) objE3), 0.0f, 1, null), 0.0f, k00.a.g(16, interfaceC3901q2, 6), 0.0f, 0.0f, 13, null);
                            InterfaceC2455v0 interfaceC2455v0B3 = t2.q3.b(t2.j.f70622a.j(), o4.e.INSTANCE.l(), interfaceC3901q2, 0);
                            int iHashCode7 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                            InterfaceC3888o0 interfaceC3888o0T7 = interfaceC3901q2.t();
                            o4.m mVarE7 = o4.k.e(interfaceC3901q2, mVarR2);
                            g.Companion companion8 = n5.g.INSTANCE;
                            i17 = 13;
                            z30.a<n5.g> aVarB7 = companion8.b();
                            if (interfaceC3901q2.l() == null) {
                                C3873m.d();
                            }
                            interfaceC3901q2.J();
                            if (interfaceC3901q2.getInserting()) {
                                interfaceC3901q2.M(aVarB7);
                            } else {
                                interfaceC3901q2.u();
                            }
                            InterfaceC3901q interfaceC3901qC7 = C3970z5.c(interfaceC3901q2);
                            C3970z5.i(interfaceC3901qC7, interfaceC2455v0B3, companion8.d());
                            C3970z5.i(interfaceC3901qC7, interfaceC3888o0T7, companion8.f());
                            C3970z5.d(interfaceC3901qC7, Integer.valueOf(iHashCode7), companion8.c());
                            C3970z5.g(interfaceC3901qC7, companion8.a());
                            C3970z5.i(interfaceC3901qC7, mVarE7, companion8.e());
                            t2.u3 u3Var2 = t2.u3.f70811a;
                            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_price_ratio_label, interfaceC3901q2, 6), null, ce0.a.u0(), null, l6.x.g(13), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q2, 14180736, 48, 259882);
                            C3158t6.D(t2.e3.r(companion7, l6.i.j(f14), 0.0f, 0.0f, 0.0f, 14, null), f12.floatValue(), 0, k00.a.d(16, 0.8f, null, interfaceC3901q2, 54, 2), interfaceC3901q2, 6, 4);
                            interfaceC3901q2 = interfaceC3901q2;
                            interfaceC3901q2.y();
                        } else {
                            i17 = 13;
                            interfaceC3901q2.Y(-222225393);
                        }
                        interfaceC3901q2.R();
                        if (f13 != null) {
                            interfaceC3901q2.Y(-135906978);
                            final String strC2 = s5.f.c(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_ease_of_use_label_accessible, new Object[]{String.valueOf(f13.floatValue())}, interfaceC3901q2, 6);
                            boolean zX3 = interfaceC3901q2.X(strC2);
                            Object objE4 = interfaceC3901q2.E();
                            if (zX3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                                objE4 = new z30.l() { // from class: od0.s5
                                    @Override // z30.l
                                    public final Object invoke(Object obj) {
                                        return a6.N3(strC2, (u5.i0) obj);
                                    }
                                };
                                interfaceC3901q2.w(objE4);
                            }
                            o4.m mVarR3 = t2.e3.r(t2.x3.h(u5.w.c(companion7, true, (z30.l) objE4), 0.0f, 1, null), 0.0f, k00.a.g(8, interfaceC3901q2, 6), 0.0f, 0.0f, 13, null);
                            InterfaceC2455v0 interfaceC2455v0B4 = t2.q3.b(t2.j.f70622a.j(), o4.e.INSTANCE.l(), interfaceC3901q2, 0);
                            int iHashCode8 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                            InterfaceC3888o0 interfaceC3888o0T8 = interfaceC3901q2.t();
                            o4.m mVarE8 = o4.k.e(interfaceC3901q2, mVarR3);
                            g.Companion companion9 = n5.g.INSTANCE;
                            z30.a<n5.g> aVarB8 = companion9.b();
                            if (interfaceC3901q2.l() == null) {
                                C3873m.d();
                            }
                            interfaceC3901q2.J();
                            if (interfaceC3901q2.getInserting()) {
                                interfaceC3901q2.M(aVarB8);
                            } else {
                                interfaceC3901q2.u();
                            }
                            InterfaceC3901q interfaceC3901qC8 = C3970z5.c(interfaceC3901q2);
                            C3970z5.i(interfaceC3901qC8, interfaceC2455v0B4, companion9.d());
                            C3970z5.i(interfaceC3901qC8, interfaceC3888o0T8, companion9.f());
                            C3970z5.d(interfaceC3901qC8, Integer.valueOf(iHashCode8), companion9.c());
                            C3970z5.g(interfaceC3901qC8, companion9.a());
                            C3970z5.i(interfaceC3901qC8, mVarE8, companion9.e());
                            t2.u3 u3Var3 = t2.u3.f70811a;
                            InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
                            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_ease_of_use_label, interfaceC3901q2, 6), null, ce0.a.u0(), null, l6.x.g(i17), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q3, 14180736, 48, 259882);
                            o4.m mVarR4 = t2.e3.r(companion7, l6.i.j(f14), 0.0f, 0.0f, 0.0f, 14, null);
                            companion7 = companion7;
                            C3158t6.D(mVarR4, f13.floatValue(), 0, k00.a.d(16, 0.8f, null, interfaceC3901q3, 54, 2), interfaceC3901q3, 6, 4);
                            interfaceC3901q2 = interfaceC3901q3;
                            interfaceC3901q2.y();
                        } else {
                            interfaceC3901q2.Y(-222225393);
                        }
                        interfaceC3901q2.R();
                    }
                    interfaceC3901q2.R();
                    interfaceC3901q2.y();
                    C3156t4.b(t2.e3.r(t2.x3.h(companion7, 0.0f, 1, null), 0.0f, l6.i.j(f15), 0.0f, 0.0f, 13, null), 0L, 0.0f, false, interfaceC3901q2, 6, 14);
                    o4.m mVarR5 = t2.e3.r(ee0.l0.l(t2.x3.h(companion7, 0.0f, 1, null), aVar2), 0.0f, k00.a.g(16, interfaceC3901q2, 6), 0.0f, k00.a.g(16, interfaceC3901q2, 6), 5, null);
                    InterfaceC2455v0 interfaceC2455v0B5 = t2.q3.b(t2.j.f70622a.h(), o4.e.INSTANCE.i(), interfaceC3901q2, 54);
                    int iHashCode9 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                    InterfaceC3888o0 interfaceC3888o0T9 = interfaceC3901q2.t();
                    o4.m mVarE9 = o4.k.e(interfaceC3901q2, mVarR5);
                    g.Companion companion10 = n5.g.INSTANCE;
                    z30.a<n5.g> aVarB9 = companion10.b();
                    if (interfaceC3901q2.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q2.J();
                    if (interfaceC3901q2.getInserting()) {
                        interfaceC3901q2.M(aVarB9);
                    } else {
                        interfaceC3901q2.u();
                    }
                    InterfaceC3901q interfaceC3901qC9 = C3970z5.c(interfaceC3901q2);
                    C3970z5.i(interfaceC3901qC9, interfaceC2455v0B5, companion10.d());
                    C3970z5.i(interfaceC3901qC9, interfaceC3888o0T9, companion10.f());
                    C3970z5.d(interfaceC3901qC9, Integer.valueOf(iHashCode9), companion10.c());
                    C3970z5.g(interfaceC3901qC9, companion10.a());
                    C3970z5.i(interfaceC3901qC9, mVarE9, companion10.e());
                    t2.u3 u3Var4 = t2.u3.f70811a;
                    C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_read_all_the_reviews, interfaceC3901q2, 6), t2.e3.p(companion7, k00.a.g(16, interfaceC3901q2, 6), 0.0f, 2, null), ce0.a.u0(), null, l6.x.g(16), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(20), 0, false, 0, 0, null, null, interfaceC3901q2, 14180736, 48, 259880);
                    InterfaceC3901q interfaceC3901q4 = interfaceC3901q2;
                    n2.k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, interfaceC3901q2, 6), null, t2.e3.r(companion7, 0.0f, 0.0f, k00.a.g(16, interfaceC3901q2, 6), 0.0f, 11, null), null, null, 0.0f, null, interfaceC3901q4, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                    interfaceC3901qJ = interfaceC3901q4;
                    interfaceC3901qJ.y();
                    interfaceC3901qJ.Y(-566514107);
                    interfaceC3901qJ.R();
                    interfaceC3901qJ.y();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                } finally {
                }
            } finally {
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.t5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return a6.O3(mVar, d11, i11, i12, list, f11, textStyle, f12, f13, aVar, aVar2, aVar3, i13, i14, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean K1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K2(ProductDetailUIState productDetailUIState, final InterfaceC3848i2 interfaceC3848i2, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1958681110, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:733)");
            }
            if (productDetailUIState.getShowModiface()) {
                interfaceC3901q2.Y(356852969);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_makeup_vr_button, interfaceC3901q2, 6);
                TextStyle textStyle = new TextStyle(ce0.a.s(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null);
                long jY = ce0.a.Y();
                long jI = ce0.a.i();
                o4.m mVarP = t2.e3.p(t2.x3.E(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), o4.e.INSTANCE.g(), false, 2, null), l6.i.j(16), 0.0f, 2, null);
                Object objE = interfaceC3901q2.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: od0.h5
                        @Override // z30.a
                        public final Object invoke() {
                            return a6.L2(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3007e2.h(strB, textStyle, mVarP, jY, 0L, jI, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE, interfaceC3901q, 200064, 0, 3072, 8388560);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(327606360);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K3(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    private static final void L1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L2(InterfaceC3848i2 interfaceC3848i2) {
        N1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L3(String str, u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        u5.g0.b0(clearAndSetSemantics, str);
        return l30.j0.f45804a;
    }

    private static final boolean M1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M2(ProductDetailUIState productDetailUIState, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2111437432, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1371)");
            }
            ph.e(t2.e3.p(t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), l6.i.j(16), 0.0f, 2, null), productDetailUIState.getProductUiState().u(), productDetailUIState.getProductUiState().i(), interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M3(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    private static final void N1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:139:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0954  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0a66  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 N2(com.ovolab.asw.consumer2.network.model.product.Product r76, od0.ProductDetailUIState r77, boolean r78, double r79, int r81, final f70.o0 r82, final ee0.v r83, od0.ProductVariantsUIState r84, android.app.Activity r85, final kotlin.InterfaceC3848i2 r86, final kotlin.InterfaceC3848i2 r87, kotlin.InterfaceC3848i2 r88, v2.f r89, kotlin.InterfaceC3901q r90, int r91) {
        /*
            Method dump skipped, instruction units count: 2672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: od0.a6.N2(com.ovolab.asw.consumer2.network.model.product.Product, od0.b6, boolean, double, int, f70.o0, ee0.v, od0.h6, android.app.Activity, z3.i2, z3.i2, z3.i2, v2.f, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N3(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    private static final da0.i O1(InterfaceC3848i2<da0.i> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O2(InterfaceC3848i2 interfaceC3848i2) {
        D1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O3(o4.m mVar, double d11, int i11, int i12, List list, float f11, TextStyle textStyle, Float f12, Float f13, z30.a aVar, z30.a aVar2, z30.a aVar3, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        J3(mVar, d11, i11, i12, list, f11, textStyle, f12, f13, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    private static final boolean P1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P2(f70.o0 o0Var, ee0.v vVar) {
        f70.k.d(o0Var, null, null, new b(vVar, null), 3, null);
        return l30.j0.f45804a;
    }

    private static final void P3(final float f11, final String str, final int i11, final float f12, final TextStyle textStyle, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        int i14;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1825066451);
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901qJ.c(f11) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 = i11;
            i13 |= interfaceC3901qJ.d(i14) ? 256 : 128;
        } else {
            i14 = i11;
        }
        if ((i12 & 3072) == 0) {
            i13 |= interfaceC3901qJ.c(f12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 24576) == 0) {
            i13 |= interfaceC3901qJ.X(textStyle) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1825066451, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.RatingItem (ProductDetailScreen.kt:1705)");
            }
            final String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_rating_description, new Object[]{str, Integer.valueOf(b40.a.e(100 * f11)), Integer.valueOf(i14)}, interfaceC3901qJ, 6);
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = t2.e3.r(t2.x3.h(companion, 0.0f, 1, null), 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new z30.l() { // from class: od0.x5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.Q3((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarC = u5.w.c(mVarR, true, (z30.l) objE);
            boolean zX = interfaceC3901qJ.X(strC);
            Object objE2 = interfaceC3901qJ.E();
            if (zX || objE2 == companion2.a()) {
                objE2 = new z30.l() { // from class: od0.y5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.R3(strC, (u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarA = u5.w.a(mVarC, (z30.l) objE2);
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(t2.j.f70622a.j(), companion3.i(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarA);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.u3 u3Var = t2.u3.f70811a;
            int i15 = i13;
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_star_rating_label, new Object[]{str}, interfaceC3901qJ, 6), null, ce0.a.u0(), null, l6.x.g(13), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901qJ, 14180736, 48, 259882);
            o4.m mVarE2 = t2.t3.e(u3Var, t2.e3.p(t2.e2.a(companion, t2.g2.Max), l6.i.j(8), 0.0f, 2, null), 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarE2);
            z30.a<n5.g> aVarB2 = companion4.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE3, companion4.e());
            t2.y yVar = t2.y.f70889a;
            int i16 = i15 & 14;
            boolean z11 = i16 == 4;
            Object objE3 = interfaceC3901qJ.E();
            if (z11 || objE3 == companion2.a()) {
                objE3 = new z30.a() { // from class: od0.c2
                    @Override // z30.a
                    public final Object invoke() {
                        return Float.valueOf(a6.S3(f11));
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            C3342i6.p((z30.a) objE3, t2.x3.h(companion, 0.0f, 1, null), ce0.a.m(), ce0.a.C0(), v4.h4.INSTANCE.b(), 0.0f, null, interfaceC3901qJ, 3504, 96);
            if (f11 == 0.0f) {
                interfaceC3901qJ.Y(1507648939);
            } else {
                interfaceC3901qJ.Y(1584418486);
                o4.m mVarP = t2.e3.p(t2.x3.f(companion, 0.0f, 1, null), 0.0f, l6.i.j((float) 0.5d), 1, null);
                boolean z12 = i16 == 4;
                Object objE4 = interfaceC3901qJ.E();
                if (z12 || objE4 == companion2.a()) {
                    objE4 = new z30.l() { // from class: od0.d2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return a6.T3(f11, (x4.f) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                n2.a0.b(mVarP, (z30.l) objE4, interfaceC3901qJ, 6);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(String.valueOf(i11), t2.x3.q(companion, f12), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q2, 0, (i15 << 9) & 29360128, 131068);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.e2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return a6.U3(f11, str, i11, f12, textStyle, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void Q1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q2(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q3(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        return l30.j0.f45804a;
    }

    private static final boolean R1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R2(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.s(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R3(String str, u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        u5.g0.b0(clearAndSetSemantics, str);
        return l30.j0.f45804a;
    }

    private static final void S1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S2(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        y1(interfaceC3848i2, EnumC1438s.Color);
        B1(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    private static final boolean T1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T2(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        y1(interfaceC3848i2, EnumC1438s.Size);
        B1(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T3(float f11, x4.f Canvas) {
        kotlin.jvm.internal.s.i(Canvas, "$this$Canvas");
        long jT = ce0.a.T();
        float fMin = Math.min((Float.intBitsToFloat((int) (Canvas.a() >> 32)) * f11) + 4.0f, Float.intBitsToFloat((int) (Canvas.a() >> 32)));
        x4.f.e2(Canvas, jT, 0L, u4.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fMin) << 32)), u4.a.b((((long) Float.floatToRawIntBits(10.0f)) & 4294967295L) | (Float.floatToRawIntBits(10.0f) << 32)), new Stroke(2.0f, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 226, null);
        return l30.j0.f45804a;
    }

    private static final void U1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U2(String str, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-260915437, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1019)");
            }
            float f11 = 16;
            C3423nc.o(str, t2.e3.p(t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(f11), 0.0f, 2, null), ce0.a.k(), null, l6.x.g(16), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 14180784, 48, 259880);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U3(float f11, String str, int i11, float f12, TextStyle textStyle, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        P3(f11, str, i11, f12, textStyle, interfaceC3901q, C3905q3.a(i12 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V1(InterfaceC3848i2 interfaceC3848i2) {
        n1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 V2(com.ovolab.asw.consumer2.network.model.product.Product r51, final od0.ProductDetailUIState r52, final z30.a r53, z30.q r54, final kotlin.InterfaceC3848i2 r55, kotlin.InterfaceC3848i2 r56, v2.f r57, kotlin.InterfaceC3901q r58, int r59) {
        /*
            Method dump skipped, instruction units count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: od0.a6.V2(com.ovolab.asw.consumer2.network.model.product.Product, od0.b6, z30.a, z30.q, z3.i2, z3.i2, v2.f, z3.q, int):l30.j0");
    }

    private static final void V3(final o4.m mVar, final List<l30.s<String, String>> list, final z30.l<? super String, l30.j0> lVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(173291489);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(list) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(lVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(173291489, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.RelatedTags (ProductDetailScreen.kt:2090)");
            }
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = o4.m.INSTANCE;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: od0.m4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.W3((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarD = u5.w.d(companion2, false, (z30.l) objE, 1, null);
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_related_label, interfaceC3901qJ, 6), mVarD, ce0.a.u0(), null, l6.x.g(21), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(24), 0, false, 0, 0, null, null, interfaceC3901q2, 14180736, 48, 259880);
            float f11 = 8;
            t2.d1.h(t2.e3.r(companion2, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), jVar.r(l6.i.j(f11)), jVar.r(l6.i.j(f11)), null, 0, 0, h4.m.e(-1440401690, true, new z30.q() { // from class: od0.n4
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return a6.X3(list, lVar, (t2.p1) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q2, 1573302, 56);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.o4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return a6.a4(mVar, list, lVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void W1(InterfaceC3848i2<da0.i> interfaceC3848i2, da0.i iVar) {
        interfaceC3848i2.setValue(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W2(ProductDetailUIState productDetailUIState, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (productDetailUIState.getProductUiState().getIsLoggedUser()) {
            aVar.invoke();
        } else {
            U1(interfaceC3848i2, true);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W3(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X1(ee0.v vVar) {
        List<v2.r> listK = vVar.getListState().C().k();
        boolean z11 = false;
        if (listK == null || !listK.isEmpty()) {
            Iterator<T> it = listK.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (kotlin.jvm.internal.s.e(((v2.r) it.next()).getKey(), "AddToCartButton")) {
                    z11 = true;
                    break;
                }
            }
        }
        return !z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v39 */
    public static final l30.j0 X2(final ProductDetailUIState productDetailUIState, List list, z30.l lVar, z30.q qVar, z30.l lVar2, final z30.l lVar3, Product product, z30.a aVar, boolean z11, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, a70.c cVar, z30.l lVar4, InterfaceC3848i2 interfaceC3848i24, InterfaceC3848i2 interfaceC3848i25, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        String str;
        float f11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        byte b11;
        int i15;
        int i16;
        float f12;
        int i17;
        int i18;
        final InterfaceC3848i2 interfaceC3848i26;
        final InterfaceC3848i2 interfaceC3848i27;
        int i19;
        List<da0.b> listC;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-364337555, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1108)");
            }
            if (productDetailUIState.getTopPromotion() == null || list.size() <= 1) {
                str = null;
                interfaceC3901q2.Y(-596361039);
                f11 = 0.0f;
                z12 = true;
                i12 = 16;
                i13 = 2;
                i14 = 24;
                C3156t4.b(t2.e3.p(t2.e3.r(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null), l6.i.j(16), 0.0f, 2, null), 0L, 0.0f, false, interfaceC3901q2, 6, 14);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-597584888);
                o4.m mVarR = t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null);
                String title = productDetailUIState.getTopPromotion().getTitle();
                c.ProductDetail productDetail = new c.ProductDetail("Promo PDP");
                Object objE = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    objE = new z30.l() { // from class: od0.p4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return a6.Y2(interfaceC3848i2, (OrderWarning) obj);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                z30.l lVar5 = (z30.l) objE;
                Object objE2 = interfaceC3901q2.E();
                if (objE2 == companion.a()) {
                    objE2 = new z30.a() { // from class: od0.q4
                        @Override // z30.a
                        public final Object invoke() {
                            return a6.Z2(interfaceC3848i22);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                z30.a aVar2 = (z30.a) objE2;
                Object objE3 = interfaceC3901q2.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.l() { // from class: od0.r4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return a6.a3((Product) obj);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                z30.l lVar6 = (z30.l) objE3;
                boolean zX = interfaceC3901q2.X(lVar3) | interfaceC3901q2.G(productDetailUIState);
                Object objE4 = interfaceC3901q2.E();
                if (zX || objE4 == companion.a()) {
                    objE4 = new z30.a() { // from class: od0.t4
                        @Override // z30.a
                        public final Object invoke() {
                            return a6.b3(lVar3, productDetailUIState);
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                str = null;
                pd0.l.g(mVarR, list, title, false, productDetail, lVar, qVar, lVar2, lVar5, aVar2, lVar6, (z30.a) objE4, lVar3, interfaceC3901q2, 905969670, 6, 8);
                interfaceC3901q2 = interfaceC3901q2;
                interfaceC3901q2.R();
                f11 = 0.0f;
                z12 = true;
                i12 = 16;
                i13 = 2;
                i14 = 24;
            }
            if (product != null ? kotlin.jvm.internal.s.e(product.getMarketplaceProduct(), Boolean.TRUE) : false) {
                interfaceC3901q2.Y(-595923350);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_marketplace_usp_title, interfaceC3901q2, 6);
                m.Companion companion2 = o4.m.INSTANCE;
                float f13 = i12;
                i15 = i12;
                C3423nc.o(strB, t2.e3.p(t2.e3.r(companion2, 0.0f, l6.i.j(i14), 0.0f, 0.0f, 13, null), l6.i.j(f13), f11, i13, str), ce0.a.u0(), null, l6.x.g(21), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(i14), 0, false, 0, 0, null, null, interfaceC3901q, 14180784, 48, 259880);
                o4.m mVarP = t2.e3.p(companion2, l6.i.j(f13), 0.0f, 2, str);
                InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(t2.j.f70622a.j(), o4.e.INSTANCE.i(), interfaceC3901q, 48);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
                g.Companion companion3 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion3.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
                C3970z5.g(interfaceC3901qC, companion3.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
                t2.u3 u3Var = t2.u3.f70811a;
                MarketplaceSellerInfoUiModel shopDetail = productDetailUIState.getShopDetail();
                String name = shopDetail != null ? shopDetail.getName() : str;
                if (name == null) {
                    name = "";
                }
                C3423nc.o(name, null, ce0.a.u0(), null, l6.x.g(i15), null, null, ce0.c.b(), 0L, null, null, l6.x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 12607872, 48, 259946);
                o4.m mVarR2 = t2.e3.r(companion2, 0.0f, l6.i.j(4), 0.0f, 0.0f, 13, null);
                Object objE5 = interfaceC3901q.E();
                if (objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new z30.a() { // from class: od0.u4
                        @Override // z30.a
                        public final Object invoke() {
                            return a6.c3(interfaceC3848i23);
                        }
                    };
                    interfaceC3901q.w(objE5);
                }
                C3503t2.c((z30.a) objE5, mVarR2, false, null, null, null, k.f57492a.f(), interfaceC3901q, 1572918, 60);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.y();
                interfaceC3901q2.R();
                b11 = -647885643;
            } else {
                b11 = -647885643;
                i15 = i12;
                interfaceC3901q2.Y(-647885643);
                interfaceC3901q2.R();
            }
            String strE = C1436q.e(product);
            if (strE == null) {
                interfaceC3901q2.Y(-594009721);
                interfaceC3901q2.R();
                i18 = 2;
                f12 = 0.0f;
                i17 = 1;
                i16 = 0;
            } else {
                interfaceC3901q2.Y(-594009720);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_about_product_label, interfaceC3901q2, 6);
                m.Companion companion4 = o4.m.INSTANCE;
                Object objE6 = interfaceC3901q2.E();
                if (objE6 == InterfaceC3901q.INSTANCE.a()) {
                    objE6 = new z30.l() { // from class: od0.v4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return a6.d3((u5.i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE6);
                }
                float f14 = 24;
                float f15 = i15;
                i16 = 0;
                C3423nc.o(strB2, t2.e3.p(t2.e3.r(u5.w.d(companion4, false, (z30.l) objE6, 1, str), 0.0f, l6.i.j(f14), 0.0f, 0.0f, 13, null), l6.i.j(f15), 0.0f, 2, str), ce0.a.u0(), null, l6.x.g(21), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(24), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
                C3423nc.o(strE, t2.e3.p(t2.e3.r(companion4, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null), l6.i.j(f15), 0.0f, 2, str), ce0.a.u0(), null, l6.x.g(i15), null, null, ce0.c.b(), 0L, null, null, l6.x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 12607920, 48, 259944);
                b00.b.b(cVar, bz.e.pdp, true, true, false, lVar4, null, interfaceC3901q, GandalfUICMessage.f11447i | 28080, 64);
                f12 = 0.0f;
                i17 = 1;
                i18 = 2;
                interfaceC3901q2 = interfaceC3901q;
                C3156t4.b(t2.e3.p(t2.e3.r(t2.x3.h(companion4, 0.0f, 1, str), 0.0f, l6.i.j(f14), 0.0f, 0.0f, 13, null), l6.i.j(f15), 0.0f, 2, str), 0L, 0.0f, false, interfaceC3901q2, 6, 14);
                l30.j0 j0Var = l30.j0.f45804a;
                interfaceC3901q2.R();
            }
            if ((product != null ? kotlin.jvm.internal.s.e(product.getPharmacy(), Boolean.TRUE) : i16) != 0) {
                interfaceC3901q2.Y(-591854569);
                ProductMedicalInfo medicalInfo = productDetailUIState.getProductUiState().getMedicalInfo();
                List<GandalfNestedBannerComponent> listD = productDetailUIState.d();
                o4.m mVarP2 = t2.e3.p(t2.e3.r(t2.x3.h(o4.m.INSTANCE, f12, i17, str), 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null), l6.i.j(i15), f12, i18, str);
                Object objE7 = interfaceC3901q2.E();
                if (objE7 == InterfaceC3901q.INSTANCE.a()) {
                    interfaceC3848i26 = interfaceC3848i24;
                    interfaceC3848i27 = interfaceC3848i25;
                    objE7 = new z30.l() { // from class: od0.w4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return a6.e3(interfaceC3848i26, interfaceC3848i27, (da0.b) obj);
                        }
                    };
                    interfaceC3901q2.w(objE7);
                } else {
                    interfaceC3848i26 = interfaceC3848i24;
                    interfaceC3848i27 = interfaceC3848i25;
                }
                InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
                G3(mVarP2, medicalInfo, listD, aVar, (z30.l) objE7, lVar3, interfaceC3901q3, 24582, 0);
                interfaceC3901q2 = interfaceC3901q3;
                interfaceC3901q2.R();
                i19 = -647885643;
            } else {
                interfaceC3848i26 = interfaceC3848i24;
                interfaceC3848i27 = interfaceC3848i25;
                i19 = -647885643;
                interfaceC3901q2.Y(-647885643);
                interfaceC3901q2.R();
            }
            ProductUiState productUiState = productDetailUIState.getProductUiState();
            if (((productUiState == null || (listC = productUiState.c()) == null || ((listC.isEmpty() ? 1 : 0) ^ i17) != i17) ? i16 : i17) != 0) {
                interfaceC3901q2.Y(-590990661);
                List<da0.b> listC2 = productDetailUIState.getProductUiState().c();
                Object objE8 = interfaceC3901q2.E();
                if (objE8 == InterfaceC3901q.INSTANCE.a()) {
                    objE8 = new z30.l() { // from class: od0.x4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return a6.f3(interfaceC3848i26, interfaceC3848i27, (da0.b) obj);
                        }
                    };
                    interfaceC3901q2.w(objE8);
                }
                Z0(null, listC2, (z30.l) objE8, z11, interfaceC3901q2, 384, 1);
            } else {
                interfaceC3901q2.Y(i19);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X3(List list, final z30.l lVar, t2.p1 FlowRow, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(FlowRow, "$this$FlowRow");
        boolean z11 = false;
        int i12 = 1;
        int i13 = 16;
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1440401690, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.RelatedTags.<anonymous>.<anonymous> (ProductDetailScreen.kt:2108)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final l30.s sVar = (l30.s) it.next();
                String str = (String) sVar.c();
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q2.X(lVar) | interfaceC3901q2.X(sVar);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: od0.i5
                        @Override // z30.a
                        public final Object invoke() {
                            return a6.Y3(lVar, sVar);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                o4.m mVarL = ee0.l0.l(companion, (z30.a) objE);
                Object objE2 = interfaceC3901q2.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.l() { // from class: od0.j5
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return a6.Z3((u5.i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                float f11 = 360;
                o4.m mVarO = t2.e3.o(n2.j.c(n2.p.g(u5.w.d(mVarL, z11, (z30.l) objE2, i12, null), n2.y.a(l6.i.j(i12), ce0.a.i()), b3.g.c(l6.i.j(f11))), ce0.a.Y(), b3.g.c(l6.i.j(f11))), l6.i.j(i13), l6.i.j(8));
                int i14 = i13;
                C3423nc.o(str, mVarO, ce0.a.s(), null, l6.x.g(i14), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
                interfaceC3901q2 = interfaceC3901q;
                z11 = z11;
                i12 = i12;
                i13 = i14;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean Y1(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y2(InterfaceC3848i2 interfaceC3848i2, OrderWarning it) {
        kotlin.jvm.internal.s.i(it, "it");
        z1(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y3(z30.l lVar, l30.s sVar) {
        lVar.invoke(sVar.d());
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void Z0(o4.m r53, final java.util.List<? extends da0.b> r54, final z30.l<? super da0.b, l30.j0> r55, boolean r56, kotlin.InterfaceC3901q r57, final int r58, final int r59) {
        /*
            Method dump skipped, instruction units count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: od0.a6.Z0(o4.m, java.util.List, z30.l, boolean, z3.q, int, int):void");
    }

    private static final boolean Z1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z2(InterfaceC3848i2 interfaceC3848i2) {
        D1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z3(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    private static final boolean a1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a2(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a3(Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a4(o4.m mVar, List list, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        V3(mVar, list, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b2(z30.a aVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        aVar.invoke();
        p1(interfaceC3848i2, false);
        w1(interfaceC3848i22, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b3(z30.l lVar, ProductDetailUIState productDetailUIState) {
        lVar.invoke(productDetailUIState.getTopPromotion().getPromotionUrl());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c2(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Review it) {
        kotlin.jvm.internal.s.i(it, "it");
        l1(interfaceC3848i2, it);
        r1(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c3(InterfaceC3848i2 interfaceC3848i2) {
        F1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d2(InterfaceC3848i2 interfaceC3848i2) {
        u1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d3(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e1(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e2(z30.r rVar, InterfaceC3848i2 interfaceC3848i2, da0.q flagType, String email, String str) {
        kotlin.jvm.internal.s.i(flagType, "flagType");
        kotlin.jvm.internal.s.i(email, "email");
        Review reviewA3 = A3(interfaceC3848i2);
        kotlin.jvm.internal.s.f(reviewA3);
        rVar.f(reviewA3, email, flagType, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e3(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, da0.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        H1(interfaceC3848i2, it);
        J1(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f1(da0.b bVar, z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        if (bVar instanceof b.ComposableItem) {
            b1(interfaceC3848i2, !a1(interfaceC3848i2));
        } else {
            lVar.invoke(bVar);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f2(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        l1(interfaceC3848i2, null);
        r1(interfaceC3848i22, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f3(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, da0.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        H1(interfaceC3848i2, it);
        J1(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g1(da0.b bVar, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(1101908495, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.APDItemsComposable.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1674)");
        }
        o4.m mVarN = t2.e3.n(o4.m.INSTANCE, l6.i.j(16));
        InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE = o4.k.e(interfaceC3901q, mVarN);
        g.Companion companion = n5.g.INSTANCE;
        z30.a<n5.g> aVarB = companion.b();
        if (interfaceC3901q.l() == null) {
            C3873m.d();
        }
        interfaceC3901q.J();
        if (interfaceC3901q.getInserting()) {
            interfaceC3901q.M(aVarB);
        } else {
            interfaceC3901q.u();
        }
        InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
        C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
        C3970z5.g(interfaceC3901qC, companion.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion.e());
        t2.y yVar = t2.y.f70889a;
        ((b.ComposableItem) bVar).d().invoke(interfaceC3901q, 0);
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g2(z30.l lVar, InterfaceC3848i2 interfaceC3848i2, da0.r it) {
        kotlin.jvm.internal.s.i(it, "it");
        w1(interfaceC3848i2, true);
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g3(double d11, int i11, int i12, List list, float f11, TextStyle textStyle, Float f12, Float f13, final z30.a aVar, z30.a aVar2, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, v2.f item, InterfaceC3901q interfaceC3901q, int i13) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i13 & 17) != 16, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(350098958, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1253)");
            }
            o4.m mVarP = t2.e3.p(t2.e3.r(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), l6.i.j(16), 0.0f, 2, null);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.a() { // from class: od0.f5
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.h3(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar3 = (z30.a) objE;
            boolean zX = interfaceC3901q.X(aVar);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: od0.g5
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.i3(aVar, interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            J3(mVarP, d11, i11, i12, list, f11, textStyle, f12, f13, aVar3, (z30.a) objE2, aVar2, interfaceC3901q, 805306374, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h1(o4.m mVar, List list, z30.l lVar, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        Z0(mVar, list, lVar, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h2(InterfaceC3848i2 interfaceC3848i2) {
        u1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h3(InterfaceC3848i2 interfaceC3848i2) {
        n1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    private static final void i1(o4.m mVar, final int i11, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(159634700);
        int i15 = i13 & 1;
        if (i15 != 0) {
            i14 = i12 | 6;
            mVar2 = mVar;
        } else if ((i12 & 6) == 0) {
            mVar2 = mVar;
            i14 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i12;
        } else {
            mVar2 = mVar;
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.d(i11) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i14 & 19) != 18, i14 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(159634700, i14, -1, "nl.kruidvat.customer.app.ui.productdetail.MinOrderQuantityLabel (ProductDetailScreen.kt:2145)");
            }
            if (i11 > 1) {
                interfaceC3901qJ.Y(1148698776);
                String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.product_detail_label_min_quantity, new Object[]{Integer.valueOf(i11)}, interfaceC3901qJ, 6);
                o4.m mVarH = t2.x3.h(mVar4, 0.0f, 1, null);
                j.Companion companion = i6.j.INSTANCE;
                i6.j jVarH = i6.j.h(companion.a());
                long jG = l6.x.g(16);
                long jG2 = l6.x.g(24);
                mVar3 = mVar4;
                C3423nc.o(strC, mVarH, 0L, null, 0L, null, null, null, 0L, null, jVarH, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), jG, null, null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, companion.a(), 0, jG2, null, null, null, 0, 0, null, 16613212, null), interfaceC3901qJ, 0, 0, 130044);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                mVar3 = mVar4;
                interfaceC3901qJ.Y(1057390198);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.m3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return a6.j1(mVar3, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i2(InterfaceC3848i2 interfaceC3848i2) {
        B1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i3(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        p1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j1(o4.m mVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        i1(mVar, i11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j2(InterfaceC3848i2 interfaceC3848i2) {
        D1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j3(final le0.b bVar, final List list, final z30.l lVar, z30.q qVar, final z30.l lVar2, z30.l lVar3, z30.p pVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(589186309, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1280)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE;
            boolean zK3 = k3(interfaceC3848i23);
            boolean zG = interfaceC3901q.G(bVar) | interfaceC3901q.G(list);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new e(bVar, list, null);
                interfaceC3901q.w(objE2);
            }
            e7.b(zK3, (z30.p) objE2, interfaceC3901q, 0);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_spnsored_carousel_title, interfaceC3901q, 6);
            float f11 = 16;
            float fJ = l6.i.j(f11);
            c.ProductDetail productDetail = new c.ProductDetail("Meer voor jou");
            o4.m mVarR = t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            ee0.a1 a1Var = ee0.a1.HEIGHT;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = new z30.l() { // from class: od0.y4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.m3(interfaceC3848i23, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901q.w(objE3);
            }
            o4.m mVarU = ee0.l0.u(mVarR, 50, a1Var, (z30.l) objE3);
            boolean zG2 = interfaceC3901q.G(list) | interfaceC3901q.G(bVar) | interfaceC3901q.X(lVar);
            Object objE4 = interfaceC3901q.E();
            if (zG2 || objE4 == companion.a()) {
                objE4 = new z30.l() { // from class: od0.z4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.n3(list, lVar, bVar, (CartUpdate) obj);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.l lVar4 = (z30.l) objE4;
            boolean zG3 = interfaceC3901q.G(list) | interfaceC3901q.G(bVar) | interfaceC3901q.X(lVar2);
            Object objE5 = interfaceC3901q.E();
            if (zG3 || objE5 == companion.a()) {
                objE5 = new z30.l() { // from class: od0.a5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.o3(list, lVar2, bVar, (Product) obj);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            z30.l lVar5 = (z30.l) objE5;
            Object objE6 = interfaceC3901q.E();
            if (objE6 == companion.a()) {
                objE6 = new z30.l() { // from class: od0.b5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.p3(interfaceC3848i2, (OrderWarning) obj);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            z30.l lVar6 = (z30.l) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion.a()) {
                objE7 = new z30.a() { // from class: od0.c5
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.q3(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            Object objE8 = interfaceC3901q.E();
            if (objE8 == companion.a()) {
                objE8 = new z30.l() { // from class: od0.e5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.r3((Product) obj);
                    }
                };
                interfaceC3901q.w(objE8);
            }
            nl.kruidvat.customer.app.ui.gandalf.composable.g5.n(mVarU, list, strB, null, false, false, fJ, productDetail, lVar4, qVar, lVar5, lVar6, aVar, (z30.l) objE8, lVar3, null, pVar, interfaceC3901q, 1597440, 3504, 32808);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0c7e  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0c8f  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0cb8  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0cc7  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0d0e  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0d1d  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0d84  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0d95  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x0dfc  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0e0b  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0e37  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0e40  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x0e47  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0e4b  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x0e5b  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0ed7  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0f0c  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x0f1a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0f6d  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x0f80  */
    /* JADX WARN: Removed duplicated region for block: B:747:0x0fa9  */
    /* JADX WARN: Removed duplicated region for block: B:759:0x10e8  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x10fe  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x1109  */
    /* JADX WARN: Removed duplicated region for block: B:774:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k1(final pa0.c.EventUiState r249, final pa0.c.EventUiState r250, final od0.ProductDetailUIState r251, boolean r252, final od0.ProductVariantsUIState r253, final boolean r254, final double r255, final int r257, final int r258, final java.util.List<java.lang.Integer> r259, final java.lang.Float r260, final java.lang.Float r261, final java.util.List<ie0.ProductUiState> r262, final z30.q<? super com.ovolab.asw.consumer2.network.model.product.Product, ? super java.lang.Integer, ? super g80.c, l30.j0> r263, final i70.g<l9.n0<td0.PdpReviewUiModel>> r264, final java.lang.Integer r265, final java.lang.String r266, final java.util.List<java.lang.Integer> r267, final java.util.List<java.lang.Integer> r268, final java.util.List<java.lang.Integer> r269, final da0.r r270, final java.util.List<ie0.ProductUiState> r271, final java.util.List<ie0.ProductUiState> r272, final le0.b r273, final tc0.c r274, final z30.a<l30.j0> r275, final z30.l<? super da0.CartUpdate, l30.j0> r276, final z30.l<? super pa0.c.a, l30.j0> r277, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r278, final z30.a<l30.j0> r279, final z30.l<? super java.lang.String, l30.j0> r280, final z30.a<l30.j0> r281, final z30.l<? super nl.kruidvat.customer.app.network.powerreviews.Review, l30.j0> r282, final z30.l<? super nl.kruidvat.customer.app.network.powerreviews.Review, l30.j0> r283, final z30.r<? super nl.kruidvat.customer.app.network.powerreviews.Review, ? super java.lang.String, ? super da0.q, ? super java.lang.String, l30.j0> r284, final z30.a<l30.j0> r285, final z30.a<l30.j0> r286, final z30.l<? super da0.r, l30.j0> r287, final z30.a<l30.j0> r288, final z30.a<l30.j0> r289, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r290, final z30.l<? super java.lang.String, l30.j0> r291, final z30.a<l30.j0> r292, final z30.a<l30.j0> r293, final z30.a<l30.j0> r294, final z30.a<l30.j0> r295, final z30.a<l30.j0> r296, final z30.p<? super com.ovolab.criteo.model.CriteoPlacementDetail, ? super java.lang.String, l30.j0> r297, final z30.l<? super pd0.ProductImagePage, l30.j0> r298, final a70.c<bz.GandalfUICMessage> r299, final z30.l<? super java.lang.String, l30.j0> r300, kotlin.InterfaceC3901q r301, final int r302, final int r303, final int r304, final int r305, final int r306, final int r307, final int r308, final int r309) {
        /*
            Method dump skipped, instruction units count: 4487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: od0.a6.k1(pa0.c$b, pa0.c$b, od0.b6, boolean, od0.h6, boolean, double, int, int, java.util.List, java.lang.Float, java.lang.Float, java.util.List, z30.q, i70.g, java.lang.Integer, java.lang.String, java.util.List, java.util.List, java.util.List, da0.r, java.util.List, java.util.List, le0.b, tc0.c, z30.a, z30.l, z30.l, z30.l, z30.a, z30.l, z30.a, z30.l, z30.l, z30.r, z30.a, z30.a, z30.l, z30.a, z30.a, z30.l, z30.l, z30.a, z30.a, z30.a, z30.a, z30.a, z30.p, z30.l, a70.c, z30.l, z3.q, int, int, int, int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k2(InterfaceC3848i2 interfaceC3848i2) {
        F1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    private static final boolean k3(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void l1(InterfaceC3848i2<Review> interfaceC3848i2, Review review) {
        interfaceC3848i2.setValue(review);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l2(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        J1(interfaceC3848i2, false);
        H1(interfaceC3848i22, null);
        return l30.j0.f45804a;
    }

    private static final void l3(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean m1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m2(Product product, z30.l lVar, QuantityUpdate update) {
        kotlin.jvm.internal.s.i(update, "update");
        if (product != null) {
            lVar.invoke(new CartUpdate(product, null, null, update));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m3(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        l3(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    private static final void n1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n2(InterfaceC3848i2 interfaceC3848i2) {
        L1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n3(List list, z30.l lVar, le0.b bVar, CartUpdate it) {
        Object next;
        CriteoBeacon criteoBeacon;
        kotlin.jvm.internal.s.i(it, "it");
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (kotlin.jvm.internal.s.e(((ProductUiState) next).getProduct().getCode(), it.getProduct().getCode())) {
                break;
            }
        }
        ProductUiState productUiState = (ProductUiState) next;
        if (productUiState != null && (criteoBeacon = productUiState.getCriteoBeacon()) != null) {
            bVar.f(criteoBeacon, it.getQuantityUpdate().getNewQuantity());
        }
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    private static final boolean o1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o2(InterfaceC3848i2 interfaceC3848i2) {
        S1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o3(List list, z30.l lVar, le0.b bVar, Product it) {
        Object next;
        CriteoBeacon criteoBeacon;
        kotlin.jvm.internal.s.i(it, "it");
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (kotlin.jvm.internal.s.e(((ProductUiState) next).getProduct().getCode(), it.getCode())) {
                break;
            }
        }
        ProductUiState productUiState = (ProductUiState) next;
        if (productUiState != null && (criteoBeacon = productUiState.getCriteoBeacon()) != null) {
            bVar.i(criteoBeacon);
        }
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    private static final void p1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p2(InterfaceC3848i2 interfaceC3848i2) {
        N1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p3(InterfaceC3848i2 interfaceC3848i2, OrderWarning it) {
        kotlin.jvm.internal.s.i(it, "it");
        z1(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    private static final boolean q1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q2(z30.l lVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(new Product(null, null, null, null, null, null, null, null, null, null, null, null, it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4097, -1, -1, -1, -1, 15, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q3(InterfaceC3848i2 interfaceC3848i2) {
        D1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    private static final void r1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r2(z30.l lVar, c.a aVar) {
        lVar.invoke(aVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r3(Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    private static final OrderWarning s1(InterfaceC3848i2<OrderWarning> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s2(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        U1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s3(List list, z30.l lVar, z30.q qVar, z30.l lVar2, z30.l lVar3, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1742677370, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1333)");
            }
            float f11 = 16;
            o4.m mVarR = t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_last_viewed_products_title, interfaceC3901q, 6);
            float fJ = l6.i.j(f11);
            c.ProductDetail productDetail = new c.ProductDetail("Laatst bekeken producten");
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.l() { // from class: od0.b4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.t3(interfaceC3848i2, (OrderWarning) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.l lVar4 = (z30.l) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: od0.c4
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.u3(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar = (z30.a) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = new z30.l() { // from class: od0.d4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.v3((Product) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            nl.kruidvat.customer.app.ui.gandalf.composable.g5.n(mVarR, list, strB, null, false, false, fJ, productDetail, lVar, qVar, lVar2, lVar4, aVar, (z30.l) objE3, lVar3, null, null, interfaceC3901q, 1597446, 3504, 98344);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean t1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t2(InterfaceC3848i2 interfaceC3848i2) {
        U1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t3(InterfaceC3848i2 interfaceC3848i2, OrderWarning it) {
        kotlin.jvm.internal.s.i(it, "it");
        z1(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    private static final void u1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u2(InterfaceC3848i2 interfaceC3848i2) {
        W1(interfaceC3848i2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u3(InterfaceC3848i2 interfaceC3848i2) {
        D1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    private static final boolean v1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v2(ProductDetailUIState productDetailUIState, ee0.v vVar, final Product product, final z30.l lVar, final z30.a aVar, z30.l lVar2, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, o4.m modifier, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        EnumC3197y cartProductType;
        Integer loyaltyProductPoints;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(768833902, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous> (ProductDetailScreen.kt:553)");
            }
            ProductUiState productUiState = productDetailUIState.getProductUiState();
            int quantity = productUiState != null ? productUiState.getQuantity() : 0;
            ProductUiState productUiState2 = productDetailUIState.getProductUiState();
            Integer cartMaxOrderQuantity = productUiState2 != null ? productUiState2.getCartMaxOrderQuantity() : null;
            ProductUiState productUiState3 = productDetailUIState.getProductUiState();
            int cartMinOrderQuantity = productUiState3 != null ? productUiState3.getCartMinOrderQuantity() : 1;
            ProductUiState productUiState4 = productDetailUIState.getProductUiState();
            Integer stockLevel = productUiState4 != null ? productUiState4.getStockLevel() : null;
            boolean zB = vVar.getListState().b();
            int iIntValue = (product == null || (loyaltyProductPoints = product.getLoyaltyProductPoints()) == null) ? 0 : loyaltyProductPoints.intValue();
            ProductUiState productUiState5 = productDetailUIState.getProductUiState();
            int loyaltyPointsBalance = productUiState5 != null ? productUiState5.getLoyaltyPointsBalance() : 0;
            ProductUiState productUiState6 = productDetailUIState.getProductUiState();
            boolean isLoyaltyUser = productUiState6 != null ? productUiState6.getIsLoyaltyUser() : false;
            float fD = k00.a.d(48, 0.0f, new a.Max(l6.i.j(56), null), interfaceC3901q, 6, 1);
            float fJ = l6.i.j(0);
            ProductUiState productUiState7 = productDetailUIState.getProductUiState();
            boolean z11 = (productUiState7 != null ? productUiState7.getOutOfStockLabel() : null) != null;
            ProductUiState productUiState8 = productDetailUIState.getProductUiState();
            boolean isOfflineNoteEnabled = productUiState8 != null ? productUiState8.getIsOfflineNoteEnabled() : false;
            String name = product != null ? product.getName() : null;
            ProductUiState productUiState9 = productDetailUIState.getProductUiState();
            if (productUiState9 == null || (cartProductType = productUiState9.getCartProductType()) == null) {
                cartProductType = EnumC3197y.NORMAL;
            }
            EnumC3197y enumC3197y = cartProductType;
            ProductUiState productUiState10 = productDetailUIState.getProductUiState();
            ProductMedicalInfo medicalInfo = productUiState10 != null ? productUiState10.getMedicalInfo() : null;
            boolean zG = interfaceC3901q.G(product) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: od0.x2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.w2(product, lVar, (QuantityUpdate) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.l lVar3 = (z30.l) objE;
            Object objE2 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: od0.y2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.x2(interfaceC3848i2, (OrderWarning) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.l lVar4 = (z30.l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = new z30.l() { // from class: od0.z2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a6.y2(interfaceC3848i22, (da0.i) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.l lVar5 = (z30.l) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new z30.a() { // from class: od0.b3
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.z2(interfaceC3848i23);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.a aVar2 = (z30.a) objE4;
            boolean zX = interfaceC3901q.X(aVar);
            Object objE5 = interfaceC3901q.E();
            if (zX || objE5 == companion.a()) {
                objE5 = new z30.a() { // from class: od0.c3
                    @Override // z30.a
                    public final Object invoke() {
                        return a6.A2(aVar, interfaceC3848i24);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            C3210z3.F(modifier, quantity, cartMaxOrderQuantity, cartMinOrderQuantity, stockLevel, z11, isOfflineNoteEnabled, medicalInfo, name, zB, fD, fJ, 0.0f, false, true, true, 0L, false, false, false, true, enumC3197y, iIntValue, loyaltyPointsBalance, isLoyaltyUser, true, lVar3, lVar4, lVar5, aVar2, (z30.a) objE5, lVar2, interfaceC3901q, i12 & 14, 12807216, 918749190, 0, 856064, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v3(Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    private static final void w1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w2(Product product, z30.l lVar, QuantityUpdate update) {
        kotlin.jvm.internal.s.i(update, "update");
        if (product != null) {
            lVar.invoke(new CartUpdate(product, null, null, update));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w3(ProductDetailUIState productDetailUIState, z30.l lVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(220426247, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1359)");
            }
            V3(t2.e3.p(t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), l6.i.j(16), 0.0f, 2, null), productDetailUIState.f(), lVar, interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final EnumC1438s x1(InterfaceC3848i2<EnumC1438s> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x2(InterfaceC3848i2 interfaceC3848i2, OrderWarning it) {
        kotlin.jvm.internal.s.i(it, "it");
        z1(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int x3(int i11) {
        return i11 * 2;
    }

    private static final void y1(InterfaceC3848i2<EnumC1438s> interfaceC3848i2, EnumC1438s enumC1438s) {
        interfaceC3848i2.setValue(enumC1438s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y2(InterfaceC3848i2 interfaceC3848i2, da0.i it) {
        kotlin.jvm.internal.s.i(it, "it");
        W1(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int y3(int i11) {
        return i11 * 4;
    }

    private static final void z1(InterfaceC3848i2<OrderWarning> interfaceC3848i2, OrderWarning orderWarning) {
        interfaceC3848i2.setValue(orderWarning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z2(InterfaceC3848i2 interfaceC3848i2) {
        L1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z3(Product product, ProductDetailUIState productDetailUIState, z30.q qVar, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-2090641155, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailScreen.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreen.kt:1397)");
        }
        if ((product != null ? product.getPrice() : null) == null || productDetailUIState.getProductUiState().getIsOutOfStock()) {
            interfaceC3901q.Y(-1034712539);
        } else {
            interfaceC3901q.Y(-969775103);
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, companion);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f11 = 16;
            qVar.invoke(t2.e3.p(t2.e3.r(n2.j.d(companion, ce0.a.c(), null, 2, null), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(f11), 0.0f, 2, null), interfaceC3901q, 54);
            i1(t2.e3.p(t2.e3.r(companion, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null), l6.i.j(f11), 0.0f, 2, null), productDetailUIState.getProductUiState().getCartMinOrderQuantity(), interfaceC3901q, 6, 0);
            t2.a4.a(t2.x3.i(companion, l6.i.j(f11)), interfaceC3901q, 6);
            interfaceC3901q.y();
        }
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float S3(float f11) {
        return f11;
    }
}
