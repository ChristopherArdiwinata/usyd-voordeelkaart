package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.wishlist.ShareWishlist;
import com.ovolab.asw.consumer2.network.model.wishlist.ShareWishlistRequest;
import com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry;
import com.ovolab.asw.consumer2.network.model.wishlist.Wishlist;
import com.ovolab.asw.consumer2.network.model.wishlist.WishlistPaginatedResponse;
import com.ovolab.asw.consumer2.network.model.wishlist.WishlistResponse;
import com.ovolab.asw.consumer2.network.model.wishlist.WishlistsResponse;
import gk0.y;
import jk0.a;
import jk0.b;
import jk0.f;
import jk0.n;
import jk0.o;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: WishlistService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\tJ6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\n\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000b\u0010\fJ@\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\u0011J8\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0013H§@¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\b\b\u0001\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0019\u0010\u001aJ4\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\b\b\u0001\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0019\u0010\u001bJ*\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\b\b\u0001\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001c\u0010\u001aJ \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010\u001d\u001a\u00020\u0004H§@¢\u0006\u0004\b\u001f\u0010 J*\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b!\u0010\u001aJ4\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b!\u0010\u001bJ4\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010#\u001a\u00020\"2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b$\u0010%J>\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010#\u001a\u00020\"2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b$\u0010&J*\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010\u001d\u001a\u00020\u00042\b\b\u0001\u0010'\u001a\u00020\u0007H§@¢\u0006\u0004\b(\u0010)J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0006H§@¢\u0006\u0004\b+\u0010,JJ\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00062\b\b\u0001\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010\u001d\u001a\u00020\u00042\b\b\u0001\u0010-\u001a\u00020\u00132\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b/\u00100J4\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00062\b\b\u0001\u0010\u001d\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u00102\u001a\u000201H§@¢\u0006\u0004\b4\u00105J,\u00106\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b6\u0010\tJB\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00062\b\b\u0001\u0010\u001d\u001a\u00020\u00042\n\b\u0001\u00107\u001a\u0004\u0018\u00010\"2\n\b\u0001\u00108\u001a\u0004\u0018\u00010\"2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/WishlistService;", "", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "", "sort", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "getWishlist", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeCode", "getWishlistStore", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "code", "token", "getSharedWishlist", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wishlistName", "", "wishlistPrivacy", "createWishlist", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistResponse;", "addProduct", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAllWishlistEntriesToCart", "wishlistCode", "Ll30/j0;", "deleteWishlist", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProduct", "", "quantity", "editProductQuantity", "(Ljava/lang/String;ILcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;ILcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wishlist", "updateWishlist", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistsResponse;", "getAllWishlists", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReserved", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;", "updateProductReservationStatus", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/ShareWishlistRequest;", "request", "Lcom/ovolab/asw/consumer2/network/model/wishlist/ShareWishlist;", "shareWishlist", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/model/wishlist/ShareWishlistRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSaveForLater", "currentPage", "pageSize", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistPaginatedResponse;", "getWishlistPaginated", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface WishlistService {

    /* JADX INFO: compiled from: WishlistService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object updateProductReservationStatus$default(WishlistService wishlistService, String str, String str2, boolean z11, String str3, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateProductReservationStatus");
            }
            if ((i11 & 8) != 0) {
                str3 = null;
            }
            return wishlistService.updateProductReservationStatus(str, str2, z11, str3, fieldsRequested, continuation);
        }
    }

    @o("wishlist/{code}/current/entries")
    Object addAllWishlistEntriesToCart(@s("code") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<WishlistResponse>> continuation);

    @o("wishlist/entries/{productCode}")
    Object addProduct(@s("productCode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<WishlistResponse>> continuation);

    @o("wishlist/{code}/entries/{productCode}")
    Object addProduct(@s("code") String str, @s("productCode") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<WishlistResponse>> continuation);

    @o("wishlist")
    Object createWishlist(@t("fields") FieldsRequested fieldsRequested, @t("wishlistName") String str, @t("wishlistPrivacy") Boolean bool, Continuation<? super y<Wishlist>> continuation);

    @b("wishlist/entries/{productCode}")
    Object deleteProduct(@s("productCode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<j0>> continuation);

    @b("wishlist/{code}/entries/{productCode}")
    Object deleteProduct(@s("code") String str, @s("productCode") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<j0>> continuation);

    @b("wishlist/{wishlistCode}")
    Object deleteWishlist(@s("wishlistCode") String str, Continuation<? super y<j0>> continuation);

    @n("wishlist/entries/{productCode}/{quantity}")
    Object editProductQuantity(@s("productCode") String str, @s("quantity") int i11, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<j0>> continuation);

    @n("wishlist/{code}/entries/{productCode}/{quantity}")
    Object editProductQuantity(@s("code") String str, @s("productCode") String str2, @s("quantity") int i11, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<j0>> continuation);

    @f("wishlists")
    Object getAllWishlists(Continuation<? super y<WishlistsResponse>> continuation);

    @f("wishlist/saveForLater")
    Object getSaveForLater(@t("fields") FieldsRequested fieldsRequested, @t("sort") String str, Continuation<? super y<Wishlist>> continuation);

    @f("wishlist/{code}")
    Object getSharedWishlist(@s("code") String str, @t("token") String str2, @t("fields") FieldsRequested fieldsRequested, @t("sort") String str3, Continuation<? super y<Wishlist>> continuation);

    @f("wishlist")
    Object getWishlist(@t("fields") FieldsRequested fieldsRequested, @t("sort") String str, Continuation<? super y<Wishlist>> continuation);

    @f("wishlist/{code}")
    Object getWishlist(@s("code") String str, @t("fields") FieldsRequested fieldsRequested, @t("sort") String str2, Continuation<? super y<Wishlist>> continuation);

    @f("wishlist/{wishlistCode}/entries")
    Object getWishlistPaginated(@s("wishlistCode") String str, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<WishlistPaginatedResponse>> continuation);

    @f("wishlist")
    Object getWishlistStore(@t("fields") FieldsRequested fieldsRequested, @t("sort") String str, @t("storeCode") String str2, Continuation<? super y<Wishlist>> continuation);

    @o("wishlist/{wishlistCode}/share")
    Object shareWishlist(@s("wishlistCode") String str, @t("fields") FieldsRequested fieldsRequested, @a ShareWishlistRequest shareWishlistRequest, Continuation<? super y<ShareWishlist>> continuation);

    @n("wishlist/{wishlistCode}/reserve/entries/{productCode}")
    Object updateProductReservationStatus(@s("productCode") String str, @s("wishlistCode") String str2, @t("isReserved") boolean z11, @t("token") String str3, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<WishListEntry>> continuation);

    @n("wishlist/{wishlistCode}")
    Object updateWishlist(@s("wishlistCode") String str, @a Wishlist wishlist, Continuation<? super y<j0>> continuation);
}
