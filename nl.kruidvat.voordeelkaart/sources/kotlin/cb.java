package kotlin;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import c80.d;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.ImageFormat;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.ProductBadge;
import com.ovolab.asw.consumer2.network.model.product.Stock;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.OrderWarning;
import da0.QuantityUpdate;
import ee0.l0;
import fc0.f1;
import gb0.j1;
import i6.v;
import ie0.ProductMedicalInfo;
import ie0.ProductUiState;
import java.util.ArrayList;
import java.util.List;
import kotlin.C1435p;
import kotlin.C1436q;
import kotlin.C1437r;
import kotlin.C3423nc;
import kotlin.C3503t2;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l00.a;
import l30.j0;
import l30.z;
import l6.i;
import l6.x;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.f;
import t2.a4;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import x5.TextStyle;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: KVProductGridEntry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u00ad\u0001\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aÿ\u0002\u00103\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\u001a\u0010-\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00130,0+2\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u00132\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u000bH\u0007¢\u0006\u0004\b3\u00104¨\u00066²\u0006\u000e\u00105\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lie0/e0;", "productUiState", "", "isMultiplePromoEnabled", "isScrolling", "showWishlist", "Lkotlin/Function0;", "Ll30/j0;", "onOpen", "Lkotlin/Function1;", "Lda0/p;", "onUpdateCart", "onToggleWishlist", "Lda0/k;", "onQuantityWarning", "onFastlaneInfoClick", "onAddNote", "", "onClickUrl", "k", "(Lo4/m;Lie0/e0;ZZZLz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz3/q;III)V", "image", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "unitPrice", "oldUnitPrice", "priceLabel", "priceLabelDescription", "", "quantity", "maxQuantity", "stockQuantity", "minQuantity", "inWishlist", "isWishlistEnabled", "isPharmacy", "isFastlane", "isOfflineNoteEnabled", "outOfStockLabel", "isMarketplace", "isSponsored", "", "Ll30/s;", "promoRoundels", "Ltb0/y;", "cartProductType", "Lie0/d0;", "medicalInfo", "accessibilityProductName", "l", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;IZZZZZZLjava/lang/String;ZZZLjava/util/List;Ltb0/y;Lie0/d0;Ljava/lang/String;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz3/q;IIIIII)V", "showWelcomeSheet", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class cb {
    public static final void k(m mVar, final ProductUiState productUiState, final boolean z11, final boolean z12, final boolean z13, final a<j0> onOpen, final l<? super QuantityUpdate, j0> onUpdateCart, final a<j0> onToggleWishlist, final l<? super OrderWarning, j0> onQuantityWarning, final a<j0> onFastlaneInfoClick, final a<j0> onAddNote, final l<? super String, j0> onClickUrl, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        m mVar2;
        int i14;
        int i15;
        InterfaceC3901q interfaceC3901q2;
        final m mVar3;
        String str;
        int i16;
        Integer numValueOf;
        String strF;
        boolean z14;
        boolean z15;
        Product product;
        TopPromotion topPromotionG;
        ProductBadge badge;
        String url;
        ProductBadge badge2;
        ImageResource image;
        Long stockLevel;
        Double value;
        s.i(productUiState, "productUiState");
        s.i(onOpen, "onOpen");
        s.i(onUpdateCart, "onUpdateCart");
        s.i(onToggleWishlist, "onToggleWishlist");
        s.i(onQuantityWarning, "onQuantityWarning");
        s.i(onFastlaneInfoClick, "onFastlaneInfoClick");
        s.i(onAddNote, "onAddNote");
        s.i(onClickUrl, "onClickUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1223989384);
        int i17 = i13 & 1;
        if (i17 != 0) {
            i14 = i11 | 6;
            mVar2 = mVar;
        } else {
            mVar2 = mVar;
            if ((i11 & 6) == 0) {
                i14 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
            } else {
                i14 = i11;
            }
        }
        if ((i11 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(productUiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= interfaceC3901qJ.b(z12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i14 |= interfaceC3901qJ.b(z13) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpen) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= interfaceC3901qJ.G(onUpdateCart) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= interfaceC3901qJ.G(onToggleWishlist) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i14 |= interfaceC3901qJ.G(onQuantityWarning) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i14 |= interfaceC3901qJ.G(onFastlaneInfoClick) ? 536870912 : 268435456;
        }
        int i18 = i14;
        if ((i12 & 6) == 0) {
            i15 = i12 | (interfaceC3901qJ.G(onAddNote) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= interfaceC3901qJ.G(onClickUrl) ? 32 : 16;
        }
        int i19 = i15;
        if (interfaceC3901qJ.q(((i18 & 306783379) == 306783378 && (i19 & 19) == 18) ? false : true, i18 & 1)) {
            m mVar4 = i17 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1223989384, i18, i19, "nl.kruidvat.customer.app.ui.common.KVProductGridEntry (KVProductGridEntry.kt:81)");
            }
            Product product2 = productUiState.getProduct();
            Price price = product2.getPrice();
            boolean z16 = (price == null || (value = price.getValue()) == null || value.doubleValue() <= 0.0d) ? false : true;
            Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            String name = product2.getName();
            if (name == null) {
                name = "";
            }
            String shortDescription = product2.getShortDescription();
            String str2 = shortDescription != null ? shortDescription : "";
            String strD = C1437r.d(product2, ImageFormat.PRODUCT);
            boolean z17 = false;
            Integer cartMaxOrderQuantity = productUiState.getCartMaxOrderQuantity();
            String str3 = name;
            int cartMinOrderQuantity = productUiState.getCartMinOrderQuantity();
            int quantity = productUiState.getQuantity();
            Stock stock = product2.getStock();
            String str4 = null;
            if (stock == null || (stockLevel = stock.getStockLevel()) == null) {
                str = strD;
                i16 = i18;
                numValueOf = null;
            } else {
                str = strD;
                i16 = i18;
                numValueOf = Integer.valueOf((int) stockLevel.longValue());
            }
            if (price == null || (strF = C1435p.f(price)) == null || !z16) {
                strF = null;
            }
            String strD2 = C1435p.d(price);
            if (strD2 != null && z16) {
                str4 = strD2;
            }
            String strB = C1435p.b(price, context);
            String strC = C1435p.c(price, context);
            String str5 = str2;
            boolean inWishlist = productUiState.getInWishlist();
            boolean isLoggedUser = productUiState.getIsLoggedUser();
            if (productUiState.getHasWishlist() && z13) {
                z14 = false;
                z17 = true;
            } else {
                z14 = false;
            }
            Integer num = numValueOf;
            Boolean pharmacy = product2.getPharmacy();
            String str6 = strF;
            Boolean bool = Boolean.TRUE;
            boolean zE = s.e(pharmacy, bool);
            boolean zE2 = s.e(product2.getMarketplaceProduct(), bool);
            int i21 = i16;
            boolean isOfflineNoteEnabled = productUiState.getIsOfflineNoteEnabled();
            String outOfStockLabel = productUiState.getOutOfStockLabel();
            boolean isSponsored = productUiState.getIsSponsored();
            boolean zE3 = s.e(product2.getFastlane(), bool);
            ArrayList arrayList = new ArrayList();
            TopPromotion topPromotion = product2.getTopPromotion();
            if (topPromotion == null || (badge2 = topPromotion.getBadge()) == null || (image = badge2.getImage()) == null) {
                z15 = zE3;
                product = product2;
            } else {
                z15 = zE3;
                String url2 = image.getUrl();
                product = product2;
                if (url2 != null) {
                    arrayList.add(z.a(url2, badge2.getHeadline()));
                }
            }
            if (z11 && (topPromotionG = C1436q.g(product)) != null && (badge = topPromotionG.getBadge()) != null) {
                ImageResource image2 = badge.getImage();
                if (image2 != null && (url = image2.getUrl()) != null) {
                    arrayList.add(z.a(url, badge.getHeadline()));
                    j0 j0Var = j0.f45804a;
                }
                j0 j0Var2 = j0.f45804a;
            }
            EnumC3197y cartProductType = productUiState.getCartProductType();
            ProductMedicalInfo medicalInfo = productUiState.getMedicalInfo();
            String name2 = product.getName();
            if ((458752 & i21) == 131072) {
                z14 = true;
            }
            Object objE = interfaceC3901qJ.E();
            if (z14 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a() { // from class: tb0.ab
                    @Override // z30.a
                    public final Object invoke() {
                        return cb.t(onOpen);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            int i22 = i21 << 3;
            int i23 = i19 << 3;
            interfaceC3901q2 = interfaceC3901qJ;
            l(mVar4, str, str3, str5, str6, str4, strB, strC, quantity, cartMaxOrderQuantity, num, cartMinOrderQuantity, inWishlist, isLoggedUser, z17, zE, z15, isOfflineNoteEnabled, outOfStockLabel, zE2, z12, isSponsored, arrayList, cartProductType, medicalInfo, name2, (a) objE, onUpdateCart, onToggleWishlist, onQuantityWarning, onFastlaneInfoClick, onAddNote, onClickUrl, interfaceC3901q2, i21 & 14, 0, ((i21 >> 9) & 14) | (i22 & 29360128) | (i22 & 234881024) | (i22 & 1879048192), ((i21 >> 27) & 14) | (i23 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i23 & 896), 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.bb
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return cb.u(mVar3, productUiState, z11, z12, z13, onOpen, onUpdateCart, onToggleWishlist, onQuantityWarning, onFastlaneInfoClick, onAddNote, onClickUrl, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean, int] */
    public static final void l(m mVar, final String str, final String title, final String subtitle, final String str2, final String str3, final String str4, final String str5, final int i11, final Integer num, final Integer num2, final int i12, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final boolean z15, final boolean z16, final String str6, final boolean z17, final boolean z18, boolean z19, final List<l30.s<String, String>> promoRoundels, final EnumC3197y cartProductType, final ProductMedicalInfo productMedicalInfo, final String str7, final a<j0> onOpen, final l<? super QuantityUpdate, j0> onUpdateCart, final a<j0> onToggleWishlist, final l<? super OrderWarning, j0> onQuantityWarning, final a<j0> onFastlaneInfoClick, final a<j0> onAddNote, final l<? super String, j0> onClickUrl, InterfaceC3901q interfaceC3901q, final int i13, final int i14, final int i15, final int i16, final int i17, final int i18) {
        int i19;
        int i21;
        InterfaceC3901q interfaceC3901q2;
        final m mVar2;
        final boolean z21;
        String strB;
        ?? r72;
        float fJ;
        int i22;
        String str8;
        int i23;
        char c11;
        boolean z22;
        s.i(title, "title");
        s.i(subtitle, "subtitle");
        s.i(promoRoundels, "promoRoundels");
        s.i(cartProductType, "cartProductType");
        s.i(onOpen, "onOpen");
        s.i(onUpdateCart, "onUpdateCart");
        s.i(onToggleWishlist, "onToggleWishlist");
        s.i(onQuantityWarning, "onQuantityWarning");
        s.i(onFastlaneInfoClick, "onFastlaneInfoClick");
        s.i(onAddNote, "onAddNote");
        s.i(onClickUrl, "onClickUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1330920722);
        int i24 = i17 & 1;
        if (i24 != 0) {
            i19 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            i19 = i13 | (interfaceC3901qJ.X(mVar) ? 4 : 2);
        } else {
            i19 = i13;
        }
        if ((i13 & 48) == 0) {
            i19 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i19 |= interfaceC3901qJ.X(title) ? 256 : 128;
        }
        int i25 = i13 & 3072;
        int i26 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i25 == 0) {
            i19 |= interfaceC3901qJ.X(subtitle) ? 2048 : 1024;
        }
        if ((i13 & 24576) == 0) {
            i19 |= interfaceC3901qJ.X(str2) ? 16384 : 8192;
        }
        int i27 = i13 & 196608;
        int i28 = WXMediaMessage.THUMB_LENGTH_LIMIT;
        if (i27 == 0) {
            i21 = 196608;
            i19 |= interfaceC3901qJ.X(str3) ? 131072 : 65536;
        } else {
            i21 = 196608;
        }
        if ((i13 & 1572864) == 0) {
            i19 |= interfaceC3901qJ.X(str4) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i19 |= interfaceC3901qJ.X(str5) ? 8388608 : 4194304;
        }
        if ((i13 & 100663296) == 0) {
            i19 |= interfaceC3901qJ.d(i11) ? 67108864 : 33554432;
        }
        if ((i13 & 805306368) == 0) {
            i19 |= interfaceC3901qJ.X(num) ? 536870912 : 268435456;
        }
        int i29 = i19;
        int i31 = (i14 & 6) == 0 ? i14 | (interfaceC3901qJ.X(num2) ? 4 : 2) : i14;
        if ((i14 & 48) == 0) {
            i31 |= interfaceC3901qJ.d(i12) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i31 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i31 |= interfaceC3901qJ.b(z12) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i31 |= interfaceC3901qJ.b(z13) ? 16384 : 8192;
        }
        if ((i14 & 1572864) == 0) {
            i31 |= interfaceC3901qJ.b(z15) ? 1048576 : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i31 |= interfaceC3901qJ.b(z16) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i31 |= interfaceC3901qJ.X(str6) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i31 |= interfaceC3901qJ.b(z17) ? 536870912 : 268435456;
        }
        int i32 = i31;
        int i33 = (i15 & 6) == 0 ? i15 | (interfaceC3901qJ.b(z18) ? 4 : 2) : i15;
        int i34 = i17 & 2097152;
        if (i34 != 0) {
            i33 |= 48;
        } else if ((i15 & 48) == 0) {
            i33 |= interfaceC3901qJ.b(z19) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i33 |= interfaceC3901qJ.G(promoRoundels) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            if (interfaceC3901qJ.d(cartProductType.ordinal())) {
                i26 = 2048;
            }
            i33 |= i26;
        }
        if ((i15 & 24576) == 0) {
            i33 |= interfaceC3901qJ.G(productMedicalInfo) ? 16384 : 8192;
        }
        if ((i15 & i21) == 0) {
            if (interfaceC3901qJ.X(str7)) {
                i28 = 131072;
            }
            i33 |= i28;
        }
        if ((i15 & 1572864) == 0) {
            i33 |= interfaceC3901qJ.G(onOpen) ? 1048576 : 524288;
        }
        if ((i15 & 12582912) == 0) {
            i33 |= interfaceC3901qJ.G(onUpdateCart) ? 8388608 : 4194304;
        }
        if ((i15 & 100663296) == 0) {
            i33 |= interfaceC3901qJ.G(onToggleWishlist) ? 67108864 : 33554432;
        }
        if ((i15 & 805306368) == 0) {
            i33 |= interfaceC3901qJ.G(onQuantityWarning) ? 536870912 : 268435456;
        }
        int i35 = i33;
        int i36 = (i16 & 6) == 0 ? i16 | (interfaceC3901qJ.G(onFastlaneInfoClick) ? 4 : 2) : i16;
        if ((i16 & 48) == 0) {
            i36 |= interfaceC3901qJ.G(onAddNote) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i36 |= interfaceC3901qJ.G(onClickUrl) ? 256 : 128;
        }
        int i37 = i36;
        if (interfaceC3901qJ.q(((i29 & 306783379) == 306783378 && (306717843 & i32) == 306717842 && (i35 & 306783379) == 306783378 && (i37 & 147) == 146) ? false : true, i29 & 1)) {
            m mVar3 = i24 != 0 ? m.INSTANCE : mVar;
            boolean z23 = i34 != 0 ? false : z19;
            if (C3804c0.m()) {
                C3804c0.q(-1330920722, i29, i32, "nl.kruidvat.customer.app.ui.common.KVProductGridEntry (KVProductGridEntry.kt:183)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            j jVar = j.f70622a;
            float f11 = 8;
            j.f fVarR = jVar.r(i.j(f11));
            m mVarD = n2.j.d(mVar3, ce0.a.e0(), null, 2, null);
            m mVar4 = mVar3;
            boolean z24 = (i35 & 3670016) == 1048576;
            Object objE2 = interfaceC3901qJ.E();
            if (z24 || objE2 == companion.a()) {
                objE2 = new a() { // from class: tb0.sa
                    @Override // z30.a
                    public final Object invoke() {
                        return cb.x(onOpen);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            m mVarL = l0.l(mVarD, (a) objE2);
            float f12 = 16;
            m mVarR = e3.r(e3.p(mVarL, i.j(f12), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, i.j(f12), 7, null);
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = new l() { // from class: tb0.ta
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return cb.m((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            m mVarD2 = w.d(mVarR, false, (l) objE3, 1, null);
            e.Companion companion2 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, companion2.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarD2);
            g.Companion companion3 = g.INSTANCE;
            a<g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion4 = m.INSTANCE;
            m mVarC = j0Var.c(e3.r(companion4, 0.0f, i.j(f12), 0.0f, 0.0f, 13, null), companion2.g());
            if (z23) {
                interfaceC3901qJ.Y(752633911);
                strB = f.b(nl.kruidvat.voordeelkaart.R.string.plp_sponsored_product, interfaceC3901qJ, 6);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(1856869786);
                interfaceC3901qJ.R();
                strB = "";
            }
            C3423nc.o(strB, mVarC, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, x.g(16), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 0, 0, 131068);
            if (z23) {
                fJ = i.j(f11);
                r72 = 0;
            } else {
                r72 = 0;
                fJ = i.j(0);
            }
            m mVarR2 = e3.r(companion4, 0.0f, fJ, 0.0f, 0.0f, 13, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), r72);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, r72));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE2 = k.e(interfaceC3901qJ, mVarR2);
            a<g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            y yVar = y.f70889a;
            C3126q1.b(str, x3.i(x3.h(companion4, 0.0f, 1, null), i.j(144)), null, null, InterfaceC2414l.INSTANCE.e(), null, null, interfaceC3901qJ, ((i29 >> 3) & 14) | 221232, 76);
            List<l30.s<String, String>> list = !promoRoundels.isEmpty() ? promoRoundels : null;
            if (list == null) {
                interfaceC3901qJ.Y(414194526);
                interfaceC3901qJ.R();
                i22 = 6;
            } else {
                interfaceC3901qJ.Y(414194527);
                e.b bVarG = companion2.g();
                j.m mVarT = jVar.t(i.j(4), companion2.i());
                m mVarJ = yVar.j(companion4, companion2.n());
                InterfaceC2455v0 interfaceC2455v0A2 = f0.a(mVarT, bVarG, interfaceC3901qJ, 54);
                int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
                m mVarE3 = k.e(interfaceC3901qJ, mVarJ);
                a<g> aVarB3 = companion3.b();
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
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion3.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
                C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
                C3970z5.g(interfaceC3901qC3, companion3.a());
                C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
                interfaceC3901qJ.Y(-56530986);
                int i38 = 0;
                for (Object obj : list) {
                    int i39 = i38 + 1;
                    if (i38 < 0) {
                        u.x();
                    }
                    l30.s sVar = (l30.s) obj;
                    String str9 = (String) sVar.a();
                    String str10 = (String) sVar.b();
                    if (str10 == null) {
                        interfaceC3901qJ.Y(1429600279);
                        interfaceC3901qJ.R();
                        str8 = null;
                    } else {
                        interfaceC3901qJ.Y(1429600280);
                        String strC = f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_promo_roundel, new Object[]{str10}, interfaceC3901qJ, 6);
                        interfaceC3901qJ.R();
                        str8 = strC;
                    }
                    C3126q1.b(str9, x3.r(m.INSTANCE, i.j(48)), null, null, null, str8, null, interfaceC3901qJ, 48, 92);
                    i38 = i39;
                }
                i22 = 6;
                interfaceC3901qJ.R();
                interfaceC3901qJ.y();
                j0 j0Var2 = j0.f45804a;
                interfaceC3901qJ.R();
            }
            if (z13) {
                interfaceC3901qJ.Y(415032457);
                boolean z25 = ((i32 & 7168) == 2048) | ((i35 & 234881024) == 67108864);
                Object objE4 = interfaceC3901qJ.E();
                if (z25 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new a() { // from class: tb0.ua
                        @Override // z30.a
                        public final Object invoke() {
                            return cb.n(z12, onToggleWishlist, interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                a aVar = (a) objE4;
                m mVarR3 = x3.r(yVar.j(m.INSTANCE, e.INSTANCE.o()), i.j(24));
                Object objE5 = interfaceC3901qJ.E();
                if (objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new l() { // from class: tb0.va
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return cb.o((i0) obj2);
                        }
                    };
                    interfaceC3901qJ.w(objE5);
                }
                i23 = 1;
                c11 = '6';
                C3503t2.c(aVar, w.d(mVarR3, false, (l) objE5, 1, null), false, null, null, null, h4.m.e(-246001053, true, new p() { // from class: tb0.wa
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return cb.p(z11, str7, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 1572864, 60);
            } else {
                i23 = 1;
                c11 = '6';
                interfaceC3901qJ.Y(405361976);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            int i41 = i29 >> 9;
            int i42 = i22;
            int i43 = i23;
            oa.w(null, str2, str3, str4, str5, 0L, interfaceC3901qJ, i41 & 65520, 33);
            if (z17) {
                interfaceC3901qJ.Y(1860042514);
                C3022f7.f(null, interfaceC3901qJ, 0, i43);
            } else {
                interfaceC3901qJ.Y(1848773022);
            }
            interfaceC3901qJ.R();
            if (z15) {
                interfaceC3901qJ.Y(1860195220);
                z22 = false;
                j1.d(e3.r(m.INSTANCE, 0.0f, 0.0f, i.j(f12), 0.0f, 11, null), onFastlaneInfoClick, interfaceC3901qJ, ((i37 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | i42, 0);
            } else {
                z22 = false;
                interfaceC3901qJ.Y(1848773022);
            }
            interfaceC3901qJ.R();
            TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(14), new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(18), null, null, null, 0, 0, null, 16646104, null);
            int iC = d.c(3, null, interfaceC3901qJ, i42, 2);
            v.Companion companion5 = v.INSTANCE;
            C3423nc.o(title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion5.b(), false, iC, 0, null, textStyle, interfaceC3901qJ, (i29 >> 6) & 14, 384, 110590);
            C3423nc.o(subtitle, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion5.b(), false, 1, 1, null, new TextStyle(ce0.a.v0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, i41 & 14, 221568, 77822);
            interfaceC3901q2 = interfaceC3901qJ;
            m.Companion companion6 = m.INSTANCE;
            a4.a(t2.i0.e(j0Var, companion6, 1.0f, false, 2, null), interfaceC3901q2, 0);
            if (str2 != null) {
                interfaceC3901q2.Y(1861277058);
                if (str6 != null) {
                    interfaceC3901q2.Y(1861284002);
                    C3423nc.o(str6, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.k(), x.g(16), new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, (i32 >> 24) & 14, 0, 131070);
                    interfaceC3901q2 = interfaceC3901q2;
                } else {
                    interfaceC3901q2.Y(1848773022);
                }
                interfaceC3901q2.R();
                boolean z26 = str6 != null;
                InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
                float fD = k00.a.d(36, 0.0f, new a.Max(i.j(48), null), interfaceC3901q3, 6, 1);
                float fJ2 = i.j(0);
                m mVarR4 = e3.r(companion6, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null);
                Object objE6 = interfaceC3901q3.E();
                if (objE6 == InterfaceC3901q.INSTANCE.a()) {
                    objE6 = new l() { // from class: tb0.xa
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return cb.q((i0) obj2);
                        }
                    };
                    interfaceC3901q3.w(objE6);
                }
                int i44 = i35 << 9;
                int i45 = i35 >> 6;
                C3210z3.F(w.d(mVarR4, false, (l) objE6, 1, null), i11, num, i12, num2, z26, z16, productMedicalInfo, str7, z18, fD, fJ2, 0.0f, false, true, true, 0L, false, false, false, false, cartProductType, 0, 0, false, false, onUpdateCart, onQuantityWarning, null, null, onAddNote, onClickUrl, interfaceC3901q3, ((i29 >> 21) & 1008) | ((i32 << 6) & 7168) | ((i32 << 12) & 57344) | ((i32 >> 3) & 3670016) | (29360128 & i44) | (i44 & 234881024) | ((i35 << 27) & 1879048192), 224304, (i45 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | ((i35 >> 3) & 3670016) | (i45 & 29360128), (i37 >> 3) & R.styleable.AppCompatTheme_windowNoTitle, 870256640, 0);
                interfaceC3901q2 = interfaceC3901q3;
            } else {
                interfaceC3901q2.Y(1848773022);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (v(interfaceC3848i2)) {
                interfaceC3901q2.Y(1686525528);
                Object objE7 = interfaceC3901q2.E();
                if (objE7 == InterfaceC3901q.INSTANCE.a()) {
                    objE7 = new z30.a() { // from class: tb0.ya
                        @Override // z30.a
                        public final Object invoke() {
                            return cb.r(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE7);
                }
                f1.g(true, (z30.a) objE7, interfaceC3901q2, 54, 0);
            } else {
                interfaceC3901q2.Y(1672450164);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            z21 = z23;
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar2 = mVar;
            z21 = z19;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.za
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return cb.s(mVar2, str, title, subtitle, str2, str3, str4, str5, i11, num, num2, i12, z11, z12, z13, z14, z15, z16, str6, z17, z18, z21, promoRoundels, cartProductType, productMedicalInfo, str7, onOpen, onUpdateCart, onToggleWishlist, onQuantityWarning, onFastlaneInfoClick, onAddNote, onClickUrl, i13, i14, i15, i16, i17, i18, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        g0.E0(semantics, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(boolean z11, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (z11) {
            aVar.invoke();
        } else {
            w(interfaceC3848i2, true);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, -2.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(boolean z11, String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-246001053, i11, -1, "nl.kruidvat.customer.app.ui.common.KVProductGridEntry.<anonymous>.<anonymous>.<anonymous> (KVProductGridEntry.kt:259)");
            }
            z4.c cVarC = s5.d.c(z11 ? nl.kruidvat.voordeelkaart.R.drawable.ic_favourites_full : nl.kruidvat.voordeelkaart.R.drawable.ic_favourites, interfaceC3901q, 0);
            long jH = r1.INSTANCE.h();
            int i12 = z11 ? nl.kruidvat.voordeelkaart.R.string.accessibility_icon_remove_from_wishlist : nl.kruidvat.voordeelkaart.R.string.accessibility_icon_add_to_wishlist;
            if (str == null) {
                str = "";
            }
            C3559x2.e(cVarC, f.c(i12, new Object[]{str}, interfaceC3901q, 0), x3.r(m.INSTANCE, i.j(24)), jH, interfaceC3901q, z4.c.f91912g | 3456, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 5.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(InterfaceC3848i2 interfaceC3848i2) {
        w(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(m mVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, Integer num, Integer num2, int i12, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, String str8, boolean z17, boolean z18, boolean z19, List list, EnumC3197y enumC3197y, ProductMedicalInfo productMedicalInfo, String str9, z30.a aVar, l lVar, z30.a aVar2, l lVar2, z30.a aVar3, z30.a aVar4, l lVar3, int i13, int i14, int i15, int i16, int i17, int i18, InterfaceC3901q interfaceC3901q, int i19) {
        l(mVar, str, str2, str3, str4, str5, str6, str7, i11, num, num2, i12, z11, z12, z13, z14, z15, z16, str8, z17, z18, z19, list, enumC3197y, productMedicalInfo, str9, aVar, lVar, aVar2, lVar2, aVar3, aVar4, lVar3, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), C3905q3.a(i15), C3905q3.a(i16), i17, i18);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(m mVar, ProductUiState productUiState, boolean z11, boolean z12, boolean z13, z30.a aVar, l lVar, z30.a aVar2, l lVar2, z30.a aVar3, z30.a aVar4, l lVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        k(mVar, productUiState, z11, z12, z13, aVar, lVar, aVar2, lVar2, aVar3, aVar4, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    private static final boolean v(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void w(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }
}
