package kotlin;

import androidx.compose.ui.window.v;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ee0.l0;
import fc0.f1;
import gb0.j1;
import ie0.ProductMedicalInfo;
import ie0.ProductUiState;
import java.util.Locale;
import kotlin.C2375b0;
import kotlin.C2396g1;
import kotlin.C3423nc;
import kotlin.C3503t2;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.o;
import l6.x;
import n2.w0;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import s5.f;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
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
import z4.c;

/* JADX INFO: compiled from: KVProductListEntry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a§\u0001\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u009f\u0003\u00105\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u00122\b\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010+\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020-2\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u00010\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b5\u00106\u001aó\u0001\u00108\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010+\u001a\u0004\u0018\u00010\u00122\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\b\u00107\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u00122\b\u00104\u001a\u0004\u0018\u00010\u00122\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b8\u00109\u001aO\u0010@\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u00010\u00122\u0006\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u00020-2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\u0010=\u001a\u0004\u0018\u00010\u00122\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\b@\u0010A¨\u0006H²\u0006\u0010\u0010C\u001a\u0004\u0018\u00010B8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010D\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010E\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010G\u001a\u0004\u0018\u00010F8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lie0/e0;", "productUiState", "", "showWishlist", "isScrolling", "Lkotlin/Function0;", "Ll30/j0;", "onOpen", "Lkotlin/Function1;", "Lda0/p;", "onUpdateCart", "onToggleWishlist", "Lda0/k;", "onQuantityWarning", "onFastlaneInfoClick", "onAddNote", "", "onClickUrl", "E", "(Lo4/m;Lie0/e0;ZZLz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz3/q;III)V", "image", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "unitPrice", "oldPrice", "oldPriceLabel", "oldPriceLabelDescription", "", "quantity", "maxQuantity", "minQuantity", "stockQuantity", "isMarketplace", "inWishlist", "isWishlistEnabled", "isFastlane", "isPharmacy", "isSponsored", "isOfflineNotesEnabled", "outOfStockLabel", "promoLabel", "promoPopupTitle", "promoDescription", "Lv4/r1;", "promoTextColor", "promoBackgroundColor", "Ltb0/y;", "cartProductType", "Lie0/d0;", "medicalInfo", "accessibilityProductName", "G", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/Integer;ZZZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLtb0/y;Lie0/d0;Ljava/lang/String;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz3/q;IIIIII)V", "promoPopupDescription", "v", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZZLjava/lang/String;Ljava/lang/String;Lz30/a;Lz30/a;Lz3/q;IIII)V", "label", "labelTextColor", "labelBackgroundColor", OTUXParamsKeys.OT_UX_DESCRIPTION, "Ll6/i;", "popupPaddingHorizontal", i.f21752m, "(Lo4/m;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;FLz3/q;II)V", "Ll6/s;", "cellSize", "showWelcomeSheet", "showPromoDescription", "Lu4/e;", "promoPopupOffset", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class yb {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 3.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(boolean z11, String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(124433260, i11, -1, "nl.kruidvat.customer.app.ui.common.KVProductInfo.<anonymous>.<anonymous>.<anonymous>.<anonymous> (KVProductListEntry.kt:357)");
            }
            c cVarC = d.c(z11 ? nl.kruidvat.voordeelkaart.R.drawable.ic_favourites_full : nl.kruidvat.voordeelkaart.R.drawable.ic_favourites, interfaceC3901q, 0);
            long jH = r1.INSTANCE.h();
            int i12 = z11 ? nl.kruidvat.voordeelkaart.R.string.accessibility_icon_remove_from_wishlist : nl.kruidvat.voordeelkaart.R.string.accessibility_icon_add_to_wishlist;
            if (str == null) {
                str = "";
            }
            C3559x2.e(cVarC, f.c(i12, new Object[]{str}, interfaceC3901q, 0), x3.r(m.INSTANCE, l6.i.j(24)), jH, interfaceC3901q, c.f91912g | 3456, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(InterfaceC3848i2 interfaceC3848i2) {
        x(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(m mVar, String str, String str2, String str3, String str4, String str5, long j11, long j12, String str6, String str7, String str8, String str9, String str10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str11, String str12, a aVar, a aVar2, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        v(mVar, str, str2, str3, str4, str5, j11, j12, str6, str7, str8, str9, str10, z11, z12, z13, z14, z15, z16, z17, str11, str12, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void E(o4.m r49, final ie0.ProductUiState r50, boolean r51, final boolean r52, final z30.a<l30.j0> r53, final z30.l<? super da0.QuantityUpdate, l30.j0> r54, final z30.a<l30.j0> r55, final z30.l<? super da0.OrderWarning, l30.j0> r56, final z30.a<l30.j0> r57, final z30.a<l30.j0> r58, final z30.l<? super java.lang.String, l30.j0> r59, kotlin.InterfaceC3901q r60, final int r61, final int r62, final int r63) {
        /*
            Method dump skipped, instruction units count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.yb.E(o4.m, ie0.e0, boolean, boolean, z30.a, z30.l, z30.a, z30.l, z30.a, z30.a, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(m mVar, ProductUiState productUiState, boolean z11, boolean z12, a aVar, l lVar, a aVar2, l lVar2, a aVar3, a aVar4, l lVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        E(mVar, productUiState, z11, z12, aVar, lVar, aVar2, lVar2, aVar3, aVar4, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:406:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void G(o4.m r61, final java.lang.String r62, final java.lang.String r63, final java.lang.String r64, final java.lang.String r65, java.lang.String r66, java.lang.String r67, java.lang.String r68, final int r69, final java.lang.Integer r70, final int r71, final java.lang.Integer r72, final boolean r73, final boolean r74, final boolean r75, boolean r76, final boolean r77, final boolean r78, final boolean r79, boolean r80, final boolean r81, final java.lang.String r82, final java.lang.String r83, final java.lang.String r84, java.lang.String r85, long r86, long r88, final kotlin.EnumC3197y r90, final ie0.ProductMedicalInfo r91, final java.lang.String r92, final z30.a<l30.j0> r93, final z30.l<? super da0.QuantityUpdate, l30.j0> r94, final z30.a<l30.j0> r95, final z30.l<? super da0.OrderWarning, l30.j0> r96, final z30.a<l30.j0> r97, final z30.a<l30.j0> r98, final z30.l<? super java.lang.String, l30.j0> r99, kotlin.InterfaceC3901q r100, final int r101, final int r102, final int r103, final int r104, final int r105, final int r106) {
        /*
            Method dump skipped, instruction units count: 2082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.yb.G(o4.m, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Integer, int, java.lang.Integer, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, tb0.y, ie0.d0, java.lang.String, z30.a, z30.l, z30.a, z30.l, z30.a, z30.a, z30.l, z3.q, int, int, int, int, int, int):void");
    }

    private static final l6.s H(InterfaceC3848i2<l6.s> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void I(InterfaceC3848i2<l6.s> interfaceC3848i2, l6.s sVar) {
        interfaceC3848i2.setValue(sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.E0(semantics, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 it) {
        s.i(it, "it");
        if (H(interfaceC3848i2) == null) {
            I(interfaceC3848i2, l6.s.b(it.b()));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        g0.F0(semantics, 5.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(m mVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, Integer num, int i12, Integer num2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, String str8, String str9, String str10, String str11, long j11, long j12, EnumC3197y enumC3197y, ProductMedicalInfo productMedicalInfo, String str12, a aVar, l lVar, a aVar2, l lVar2, a aVar3, a aVar4, l lVar3, int i13, int i14, int i15, int i16, int i17, int i18, InterfaceC3901q interfaceC3901q, int i19) {
        G(mVar, str, str2, str3, str4, str5, str6, str7, i11, num, i12, num2, z11, z12, z13, z14, z15, z16, z17, z18, z19, str8, str9, str10, str11, j11, j12, enumC3197y, productMedicalInfo, str12, aVar, lVar, aVar2, lVar2, aVar3, aVar4, lVar3, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), C3905q3.a(i15), C3905q3.a(i16), i17, i18);
        return j0.f45804a;
    }

    public static final void P(m mVar, final String str, final long j11, final long j12, final String str2, final String str3, final float f11, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        int i14;
        InterfaceC3848i2 interfaceC3848i2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1205781020);
        int i15 = i12 & 1;
        if (i15 != 0) {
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.e(j12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.X(str3) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.c(f11) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i13) != 599186, i13 & 1)) {
            if (i15 != 0) {
                mVar2 = m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1205781020, i13, -1, "nl.kruidvat.customer.app.ui.common.KVProductPromoInfoText (KVProductListEntry.kt:490)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                i14 = 2;
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            } else {
                i14 = 2;
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(null, null, i14, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE2;
            f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_popup_close_button, interfaceC3901qJ, 6);
            if (str == null) {
                interfaceC3901qJ.Y(1684603465);
                interfaceC3901qJ.R();
                interfaceC3848i2 = interfaceC3848i23;
            } else {
                interfaceC3901qJ.Y(1684603466);
                j.f fVarR = j.f70622a.r(l6.i.j(4));
                e.c cVarI = e.INSTANCE.i();
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == companion.a()) {
                    objE3 = new l() { // from class: tb0.kb
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return yb.U(interfaceC3848i23, (InterfaceC2371a0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                m mVarA = C2396g1.a(mVar2, (l) objE3);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                m mVarE = k.e(interfaceC3901qJ, mVarA);
                g.Companion companion2 = g.INSTANCE;
                interfaceC3848i2 = interfaceC3848i23;
                a<g> aVarB = companion2.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                u3 u3Var = u3.f70811a;
                String upperCase = str.toUpperCase(Locale.ROOT);
                s.h(upperCase, "toUpperCase(...)");
                C3022f7.d(null, upperCase, j11, j12, r1.j(j11), 0, interfaceC3901qJ, (i13 & 8064) | (57344 & (i13 << 6)), 33);
                interfaceC3901qJ = interfaceC3901qJ;
                if (str3 == null) {
                    interfaceC3901qJ.Y(1000837737);
                } else {
                    interfaceC3901qJ.Y(1000837738);
                    c cVarC = d.c(com.ovolab.asw.consumer2.forms.R.drawable.icon_info, interfaceC3901qJ, 6);
                    String strC = f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_more_info_about, new Object[]{str}, interfaceC3901qJ, 6);
                    long jB = ce0.a.B();
                    m.Companion companion3 = m.INSTANCE;
                    Object objE4 = interfaceC3901qJ.E();
                    if (objE4 == companion.a()) {
                        objE4 = new a() { // from class: tb0.lb
                            @Override // z30.a
                            public final Object invoke() {
                                return yb.V(interfaceC3848i22);
                            }
                        };
                        interfaceC3901qJ.w(objE4);
                    }
                    m mVarL = l0.l(companion3, (a) objE4);
                    Object objE5 = interfaceC3901qJ.E();
                    if (objE5 == companion.a()) {
                        objE5 = new l() { // from class: tb0.mb
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return yb.W((i0) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE5);
                    }
                    C3559x2.e(cVarC, strC, w.d(mVarL, false, (l) objE5, 1, null), jB, interfaceC3901qJ, c.f91912g | 3072, 0);
                    interfaceC3901qJ = interfaceC3901qJ;
                    j0 j0Var = j0.f45804a;
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.y();
                j0 j0Var2 = j0.f45804a;
                interfaceC3901qJ.R();
            }
            if (Q(interfaceC3848i22)) {
                interfaceC3901qJ.Y(1685935505);
                if (str == null || str3 == null) {
                    interfaceC3901qJ.Y(1665785598);
                } else {
                    interfaceC3901qJ.Y(1685985291);
                    u4.e eVarS = S(interfaceC3848i2);
                    androidx.compose.ui.window.c.c(null, o.d((4294967295L & ((long) (eVarS != null ? (int) Float.intBitsToFloat((int) (eVarS.getPackedValue() & 4294967295L)) : 0))) | (((long) 0) << 32)), null, new v(true, true, false, false, 8, (DefaultConstructorMarker) null), h4.m.e(67530385, true, new p() { // from class: tb0.nb
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return yb.X(f11, str3, str2, interfaceC3848i22, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    }, interfaceC3901qJ, 54), interfaceC3901qJ, 27648, 5);
                }
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(1665785598);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final m mVar3 = mVar2;
            interfaceC3878m4M.a(new p() { // from class: tb0.pb
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return yb.b0(mVar3, str, j11, j12, str2, str3, f11, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean Q(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void R(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final u4.e S(InterfaceC3848i2<u4.e> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void T(InterfaceC3848i2<u4.e> interfaceC3848i2, u4.e eVar) {
        interfaceC3848i2.setValue(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 it) {
        s.i(it, "it");
        T(interfaceC3848i2, u4.e.d(C2375b0.g(it)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(InterfaceC3848i2 interfaceC3848i2) {
        R(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 2.0f);
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(float f11, String str, String str2, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(67530385, i11, -1, "nl.kruidvat.customer.app.ui.common.KVProductPromoInfoText.<anonymous> (KVProductListEntry.kt:542)");
            }
            m.Companion companion = m.INSTANCE;
            m mVarB = w0.b(e3.n(n2.j.d(s4.f.a(e3.r(e3.p(companion, f11, 0.0f, 2, null), 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null), b3.g.c(l6.i.j(8))), ce0.a.e0(), null, 2, null), l6.i.j(16)), false, null, 3, null);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new l() { // from class: tb0.db
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return yb.Y((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarC = w.c(mVarB, true, (l) objE);
            j jVar = j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion3 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion3.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarC);
            g.Companion companion4 = g.INSTANCE;
            a<g> aVarB = companion4.b();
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
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.h(), companion3.l(), interfaceC3901q, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            m mVarE2 = k.e(interfaceC3901q, companion);
            a<g> aVarB2 = companion4.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            m mVarE3 = t3.e(u3.f70811a, companion, 1.0f, false, 2, null);
            String str3 = str2 == null ? "" : str2;
            String str4 = str3;
            C3423nc.o(str4, mVarE3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion2.a()) {
                objE2 = new a() { // from class: tb0.ob
                    @Override // z30.a
                    public final Object invoke() {
                        return yb.Z(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            m mVarP = n2.f0.p(companion, false, null, null, null, (a) objE2, 15, null);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion2.a()) {
                objE3 = new l() { // from class: tb0.qb
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return yb.a0((i0) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_toolbar_close, interfaceC3901q, 6), f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_popup_close_button, interfaceC3901q, 6), w.d(mVarP, false, (l) objE3, 1, null), ce0.a.B(), interfaceC3901q, c.f91912g | 3072, 0);
            interfaceC3901q.y();
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.c(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(i0 semantics) {
        s.i(semantics, "$this$semantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(InterfaceC3848i2 interfaceC3848i2) {
        R(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(m mVar, String str, long j11, long j12, String str2, String str3, float f11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        P(mVar, str, j11, j12, str2, str3, f11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void v(m mVar, final String str, final String str2, final String str3, final String str4, final String str5, final long j11, final long j12, final String str6, final String str7, final String str8, final String str9, final String str10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final boolean z15, final boolean z16, boolean z17, final String str11, final String str12, final a<j0> aVar, final a<j0> aVar2, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13, final int i14) {
        int i15;
        int i16;
        int i17;
        a<j0> aVar3;
        InterfaceC3901q interfaceC3901q2;
        final m mVar2;
        final boolean z18;
        InterfaceC3901q interfaceC3901q3;
        j jVar;
        m.Companion companion;
        InterfaceC3848i2 interfaceC3848i2;
        m.Companion companion2;
        boolean z19;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1698312979);
        int i18 = i14 & 1;
        if (i18 != 0) {
            i15 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i15 = i11 | (interfaceC3901qJ.X(mVar) ? 4 : 2);
        } else {
            i15 = i11;
        }
        if ((i11 & 48) == 0) {
            i15 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i15 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        int i19 = i11 & 3072;
        int i21 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i19 == 0) {
            i15 |= interfaceC3901qJ.X(str3) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i15 |= interfaceC3901qJ.X(str4) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i15 |= interfaceC3901qJ.X(str5) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i15 |= interfaceC3901qJ.e(j11) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i15 |= interfaceC3901qJ.e(j12) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i15 |= interfaceC3901qJ.X(str6) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i15 |= interfaceC3901qJ.X(str7) ? 536870912 : 268435456;
        }
        int i22 = i15;
        if ((i12 & 6) == 0) {
            i16 = i12 | (interfaceC3901qJ.X(str8) ? 4 : 2);
        } else {
            i16 = i12;
        }
        if ((i12 & 48) == 0) {
            i16 |= interfaceC3901qJ.X(str9) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i16 |= interfaceC3901qJ.X(str10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i16 |= interfaceC3901qJ.b(z11) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            i16 |= interfaceC3901qJ.b(z12) ? 16384 : 8192;
        }
        if ((i12 & 1572864) == 0) {
            i16 |= interfaceC3901qJ.b(z14) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i16 |= interfaceC3901qJ.b(z15) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i16 |= interfaceC3901qJ.b(z16) ? 67108864 : 33554432;
        }
        int i23 = i14 & 524288;
        if (i23 != 0) {
            i16 |= 805306368;
        } else if ((i12 & 805306368) == 0) {
            i16 |= interfaceC3901qJ.b(z17) ? 536870912 : 268435456;
        }
        int i24 = i16;
        if ((i13 & 6) == 0) {
            i17 = i13 | (interfaceC3901qJ.X(str11) ? 4 : 2);
        } else {
            i17 = i13;
        }
        if ((i13 & 48) == 0) {
            i17 |= interfaceC3901qJ.X(str12) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i17 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            aVar3 = aVar2;
            if (interfaceC3901qJ.G(aVar3)) {
                i21 = 2048;
            }
            i17 |= i21;
        } else {
            aVar3 = aVar2;
        }
        int i25 = i17;
        if (interfaceC3901qJ.q(((i22 & 306783379) == 306783378 && (306717843 & i24) == 306717842 && (i25 & 1171) == 1170) ? false : true, i22 & 1)) {
            m mVar3 = i18 != 0 ? m.INSTANCE : mVar;
            boolean z21 = i23 != 0 ? true : z17;
            if (C3804c0.m()) {
                C3804c0.q(1698312979, i22, i24, "nl.kruidvat.customer.app.ui.common.KVProductInfo (KVProductListEntry.kt:302)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            j jVar2 = j.f70622a;
            j.m mVarK = jVar2.k();
            e.Companion companion4 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion4.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVar3);
            g.Companion companion5 = g.INSTANCE;
            m mVar4 = mVar3;
            a<g> aVarB = companion5.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion5.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (z11) {
                interfaceC3901qJ.Y(-961653528);
                jVar = jVar2;
                C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.plp_sponsored_product, interfaceC3901qJ, 6), e3.r(m.INSTANCE, l6.i.j(16), 0.0f, 0.0f, l6.i.j(8), 6, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, x.g(16), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 48, 0, 131068);
                interfaceC3901q3 = interfaceC3901qJ;
            } else {
                interfaceC3901q3 = interfaceC3901qJ;
                jVar = jVar2;
                interfaceC3901q3.Y(-973818951);
            }
            interfaceC3901q3.R();
            float fJ = l6.i.j(80);
            float f11 = 16;
            j.f fVarR = jVar.r(l6.i.j(f11));
            e.c cVarI = companion4.i();
            m.Companion companion6 = m.INSTANCE;
            Object objE2 = interfaceC3901q3.E();
            j jVar3 = jVar;
            if (objE2 == companion3.a()) {
                objE2 = new l() { // from class: tb0.eb
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return yb.y((i0) obj);
                    }
                };
                interfaceC3901q3.w(objE2);
            }
            m mVarD = w.d(companion6, false, (l) objE2, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901q3, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q3, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q3.t();
            m mVarE2 = k.e(interfaceC3901q3, mVarD);
            a<g> aVarB2 = companion5.b();
            if (interfaceC3901q3.l() == null) {
                C3873m.d();
            }
            interfaceC3901q3.J();
            if (interfaceC3901q3.getInserting()) {
                interfaceC3901q3.M(aVarB2);
            } else {
                interfaceC3901q3.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q3);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
            u3 u3Var = u3.f70811a;
            m mVarR = x3.r(companion6, fJ);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion4.o(), false);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q3, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q3.t();
            m mVarE3 = k.e(interfaceC3901q3, mVarR);
            a<g> aVarB3 = companion5.b();
            if (interfaceC3901q3.l() == null) {
                C3873m.d();
            }
            interfaceC3901q3.J();
            if (interfaceC3901q3.getInserting()) {
                interfaceC3901q3.M(aVarB3);
            } else {
                interfaceC3901q3.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q3);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I, companion5.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion5.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion5.c());
            C3970z5.g(interfaceC3901qC3, companion5.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion5.e());
            y yVar = y.f70889a;
            int i26 = i22 >> 3;
            C3126q1.b(str, yVar.g(companion6), null, null, null, str2, null, interfaceC3901q3, (i26 & 14) | ((i22 << 9) & 458752), 92);
            if (z21) {
                interfaceC3901q3.Y(-388238023);
                boolean z22 = ((i25 & 896) == 256) | ((i24 & 234881024) == 67108864);
                Object objE3 = interfaceC3901q3.E();
                if (z22 || objE3 == companion3.a()) {
                    objE3 = new a() { // from class: tb0.fb
                        @Override // z30.a
                        public final Object invoke() {
                            return yb.z(z16, aVar, interfaceC3848i22);
                        }
                    };
                    interfaceC3901q3.w(objE3);
                }
                a aVar4 = (a) objE3;
                m mVarR2 = x3.r(yVar.j(companion6, companion4.o()), l6.i.j(24));
                Object objE4 = interfaceC3901q3.E();
                if (objE4 == companion3.a()) {
                    objE4 = new l() { // from class: tb0.gb
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return yb.A((i0) obj);
                        }
                    };
                    interfaceC3901q3.w(objE4);
                }
                companion = companion6;
                interfaceC3848i2 = interfaceC3848i22;
                C3503t2.c(aVar4, w.d(mVarR2, false, (l) objE4, 1, null), false, null, null, null, h4.m.e(124433260, true, new p() { // from class: tb0.hb
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return yb.B(z15, str12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q3, 54), interfaceC3901q3, 1572864, 60);
            } else {
                companion = companion6;
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901q3.Y(-401530513);
            }
            interfaceC3901q3.R();
            interfaceC3901q3.y();
            m.Companion companion7 = companion;
            m mVarR3 = e3.r(t3.e(u3Var, companion7, 1.0f, false, 2, null), 0.0f, 0.0f, l6.i.j(32), 0.0f, 11, null);
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar3.k(), companion4.k(), interfaceC3901q3, 0);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q3, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q3.t();
            m mVarE4 = k.e(interfaceC3901q3, mVarR3);
            a<g> aVarB4 = companion5.b();
            if (interfaceC3901q3.l() == null) {
                C3873m.d();
            }
            interfaceC3901q3.J();
            if (interfaceC3901q3.getInserting()) {
                interfaceC3901q3.M(aVarB4);
            } else {
                interfaceC3901q3.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q3);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0A2, companion5.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion5.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion5.c());
            C3970z5.g(interfaceC3901qC4, companion5.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion5.e());
            if (str7 == null) {
                interfaceC3901q3.Y(-1395566869);
                C3022f7.h(e3.r(companion7, 0.0f, 0.0f, 0.0f, l6.i.j(8), 7, null), interfaceC3901q3, 6, 0);
            } else {
                interfaceC3901q3.Y(-1410562561);
            }
            interfaceC3901q3.R();
            if (z12) {
                interfaceC3901q3.Y(-1395383349);
                C3022f7.f(e3.r(companion7, 0.0f, 0.0f, 0.0f, l6.i.j(8), 7, null), interfaceC3901q3, 6, 0);
            } else {
                interfaceC3901q3.Y(-1410562561);
            }
            interfaceC3901q3.R();
            if (z14) {
                interfaceC3901q3.Y(-1395002018);
                companion2 = companion7;
                z19 = false;
                j1.d(e3.r(companion7, 0.0f, 0.0f, l6.i.j(f11), l6.i.j(8), 3, null), aVar3, interfaceC3901q3, ((i25 >> 6) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
            } else {
                companion2 = companion7;
                z19 = false;
                interfaceC3901q3.Y(-1410562561);
            }
            interfaceC3901q3.R();
            InterfaceC3901q interfaceC3901q4 = interfaceC3901q3;
            C3423nc.o(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(14), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(18), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q4, (i22 >> 6) & 14, 0, 131070);
            int i27 = i22 >> 9;
            C3423nc.o(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q4, i27 & 14, 0, 131070);
            float f12 = 8;
            int i28 = i22 >> 12;
            P(e3.r(companion2, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), str4, j11, j12, str5, str6, fJ, interfaceC3901q4, (i28 & 896) | (i27 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 1572870 | (i28 & 7168) | (i26 & 57344) | (i27 & 458752), 0);
            interfaceC3901q2 = interfaceC3901q4;
            if (str7 != null) {
                interfaceC3901q2.Y(-1393523814);
                m.Companion companion8 = companion2;
                int i29 = i24 << 6;
                oa.A(e3.r(companion8, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), str7, str8, str9, str10, x.g(26), null, 0L, false, false, false, false, null, false, null, interfaceC3901q2, ((i22 >> 24) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 196614 | (i29 & 896) | (i29 & 7168) | (i29 & 57344), 384, 28608);
                interfaceC3901q2 = interfaceC3901q2;
                if (str11 != null) {
                    interfaceC3901q2.Y(-1393012841);
                    C3423nc.o(str11, e3.r(companion8, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.k(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, (i25 & 14) | 48, 0, 131068);
                    interfaceC3901q2 = interfaceC3901q2;
                } else {
                    interfaceC3901q2.Y(-1410562561);
                }
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1410562561);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (w(interfaceC3848i2)) {
                interfaceC3901q2.Y(-955667831);
                Object objE5 = interfaceC3901q2.E();
                if (objE5 == companion3.a()) {
                    final InterfaceC3848i2 interfaceC3848i23 = interfaceC3848i2;
                    objE5 = new a() { // from class: tb0.ib
                        @Override // z30.a
                        public final Object invoke() {
                            return yb.C(interfaceC3848i23);
                        }
                    };
                    interfaceC3901q2.w(objE5);
                }
                f1.g(true, (a) objE5, interfaceC3901q2, 54, 0);
            } else {
                interfaceC3901q2.Y(-973818951);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            z18 = z21;
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar2 = mVar;
            z18 = z17;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.jb
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return yb.D(mVar2, str, str2, str3, str4, str5, j11, j12, str6, str7, str8, str9, str10, z11, z12, z13, z14, z15, z16, z18, str11, str12, aVar, aVar2, i11, i12, i13, i14, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean w(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void x(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.E0(semantics, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(boolean z11, a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (z11) {
            aVar.invoke();
        } else {
            x(interfaceC3848i2, true);
        }
        return j0.f45804a;
    }
}
