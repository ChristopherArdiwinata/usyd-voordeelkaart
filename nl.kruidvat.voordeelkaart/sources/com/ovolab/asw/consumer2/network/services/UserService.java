package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.UserGiftCard;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import com.ovolab.asw.consumer2.network.model.product.Promotion;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.user.ActivatedOffersResponse;
import com.ovolab.asw.consumer2.network.model.user.AgeVerificationResponse;
import com.ovolab.asw.consumer2.network.model.user.BuyBoxOffer;
import com.ovolab.asw.consumer2.network.model.user.ChangePasswordWsDTO;
import com.ovolab.asw.consumer2.network.model.user.ChildrenList;
import com.ovolab.asw.consumer2.network.model.user.ClaimedPointsResponse;
import com.ovolab.asw.consumer2.network.model.user.CustomerAgreements;
import com.ovolab.asw.consumer2.network.model.user.DeactivateCustomerForm;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import com.ovolab.asw.consumer2.network.model.user.VipReward;
import gk0.y;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jk0.a;
import jk0.b;
import jk0.f;
import jk0.k;
import jk0.n;
import jk0.o;
import jk0.p;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.e;
import l30.j0;

/* JADX INFO: compiled from: UserService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J6\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\tJ4\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u0002H§@¢\u0006\u0004\b\b\u0010\fJ4\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\fJ*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u0010H§@¢\u0006\u0004\b\u000f\u0010\u0012J6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u000f\u0010\tJ8\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0013H§@¢\u0006\u0004\b\u0017\u0010\u0018Jf\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b!\u0010\"J \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b$\u0010%J4\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010&\u001a\u00020\u00022\b\b\u0001\u0010(\u001a\u00020'H§@¢\u0006\u0004\b)\u0010*J*\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010+\u001a\u00020\u0002H§@¢\u0006\u0004\b-\u0010.J*\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010&\u001a\u00020\u0002H§@¢\u0006\u0004\b/\u0010.J&\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b2\u0010%J,\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b3\u00104J6\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b5\u00106J6\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b7\u00106J6\u00108\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b8\u00106J@\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u00109\u001a\u00020\u00132\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b:\u0010;J \u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b=\u0010%J6\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b>\u00106J \u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b?\u0010%J \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b@\u0010%J*\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010B\u001a\u00020AH§@¢\u0006\u0004\bC\u0010DJ \u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bF\u0010%J*\u0010H\u001a\b\u0012\u0004\u0012\u00020E0\u00062\b\b\u0001\u0010G\u001a\u00020E2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bH\u0010IJ6\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bJ\u0010\tJ4\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010K\u001a\u00020\u0016H§@¢\u0006\u0004\bL\u0010MJF\u0010R\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020P0Oj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020P`Q0\u00062\b\b\u0001\u0010N\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u001dH§@¢\u0006\u0004\bR\u0010SJ6\u0010U\u001a\b\u0012\u0004\u0012\u00020T0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bU\u0010\tJ6\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u001d2\n\b\u0001\u0010W\u001a\u0004\u0018\u00010VH§@¢\u0006\u0004\bY\u0010ZJ6\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004H§@¢\u0006\u0004\b[\u0010\tJ4\u0010^\u001a\b\u0012\u0004\u0012\u00020\\0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u00109\u001a\u00020\u00132\b\b\u0001\u0010]\u001a\u00020\\H§@¢\u0006\u0004\b^\u0010_J&\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020`000\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\ba\u0010%J*\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010b\u001a\u00020`H§@¢\u0006\u0004\bc\u0010dJ*\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010e\u001a\u00020\u0002H§@¢\u0006\u0004\bf\u0010.¨\u0006g"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/UserService;", "", "", "userId", "", "fields", "Lgk0/y;", "Ll30/j0;", "changeLoginName", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newLoginName", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newPassword", "oldPassword", "changePassword", "Lcom/ovolab/asw/consumer2/network/model/user/ChangePasswordWsDTO;", "changePasswordWsDTO", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/ChangePasswordWsDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "updateInCrm", "updateFromCrm", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "getUser", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "cartId", "", "currentPage", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "pageSize", "sortOption", "Lcom/ovolab/asw/consumer2/network/model/user/BuyBoxOffer;", "getUserBuyBoxOffers", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer;", "getUserOffers", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offerId", "Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "masterBrand", "setUserOffer", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offerCode", "Lcom/ovolab/asw/consumer2/network/model/user/ActivatedOffersResponse;", "activatePersonalOfferReturningOffer", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activatePersonalOffer", "", "Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "getDigitalSavingsAvailableOffers", "registerUser", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestLoyaltyCard", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachLoyaltyCard", "updateUser", "isBabyClub", "updateUserPatch", "(Ljava/lang/String;ZLjava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse;", "verifyDateOfBirth", "updateUserPut", "deleteUser", "maskUser", "Lcom/ovolab/asw/consumer2/network/model/user/DeactivateCustomerForm;", "deactivateCustomerForm", "deactivateUser", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/DeactivateCustomerForm;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/CustomerAgreements;", "getAgreements", "customerAgreements", "updateAgreements", "(Lcom/ovolab/asw/consumer2/network/model/user/CustomerAgreements;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerOnOrderConfirm", "user", "updatePhone", "(Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/user/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "codes", "Ljava/util/HashMap;", "Lcom/ovolab/asw/consumer2/network/model/user/VipReward;", "Lkotlin/collections/HashMap;", "getVipRewards", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/ClaimedPointsResponse;", "claimPoints", "Lcom/ovolab/asw/consumer2/network/services/GiftCardStatusFilter;", "giftCardStatusFilter", "Lcom/ovolab/asw/consumer2/network/model/order/UserGiftCard;", "getGiftCards", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/services/GiftCardStatusFilter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addGiftCard", "Lcom/ovolab/asw/consumer2/network/model/user/ChildrenList;", "childrenList", "updateChildren", "(Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/user/ChildrenList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getFavoriteStoreList", "store", "addFavoriteStore", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "code", "removeStoreFromFavorite", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface UserService {

    /* JADX INFO: compiled from: UserService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object deactivateUser$default(UserService userService, String str, DeactivateCustomerForm deactivateCustomerForm, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deactivateUser");
            }
            if ((i11 & 2) != 0) {
                deactivateCustomerForm = new DeactivateCustomerForm(null, 1, null);
            }
            return userService.deactivateUser(str, deactivateCustomerForm, continuation);
        }

        public static /* synthetic */ Object getVipRewards$default(UserService userService, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVipRewards");
            }
            if ((i11 & 2) != 0) {
                fieldsRequested = FieldsRequested.DEFAULT;
            }
            return userService.getVipRewards(str, fieldsRequested, continuation);
        }
    }

    @n("users/{userId}/offers/activate/{offerId}")
    @k({"Content-Type: application/json"})
    Object activatePersonalOffer(@s("userId") String str, @s("offerId") String str2, Continuation<? super y<j0>> continuation);

    @n("users/{userId}/offers/{offerCode}/activate")
    @k({"Content-Type: application/json"})
    Object activatePersonalOfferReturningOffer(@s("userId") String str, @s("offerCode") String str2, Continuation<? super y<ActivatedOffersResponse>> continuation);

    @p("users/{userId}/favorite/stores")
    Object addFavoriteStore(@s("userId") String str, @a StoreStock storeStock, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/giftcards")
    Object addGiftCard(@s("userId") String str, @a Map<String, String> map, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/loyalty")
    Object attachLoyaltyCard(@a Map<String, Object> map, @s("userId") String str, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/login")
    @e
    Object changeLoginName(@s("userId") String str, @t("newLogin") String str2, @t("password") String str3, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/login")
    Object changeLoginName(@s("userId") String str, @a Map<String, Object> map, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/password")
    Object changePassword(@s("userId") String str, @a ChangePasswordWsDTO changePasswordWsDTO, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/password")
    Object changePassword(@s("userId") String str, @t("new") String str2, @t("old") String str3, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/password")
    Object changePassword(@s("userId") String str, @a Map<String, Object> map, Continuation<? super y<j0>> continuation);

    @o("{userId}/claimpoints")
    Object claimPoints(@s("userId") String str, @a Map<String, Object> map, Continuation<? super y<ClaimedPointsResponse>> continuation);

    @o("users/{userId}/deactivate")
    Object deactivateUser(@s("userId") String str, @a DeactivateCustomerForm deactivateCustomerForm, Continuation<? super y<j0>> continuation);

    @b("users/{userId}")
    Object deleteUser(@s("userId") String str, Continuation<? super y<j0>> continuation);

    @f("users/{userId}/agreements")
    Object getAgreements(@s("userId") String str, Continuation<? super y<CustomerAgreements>> continuation);

    @f("users/{userId}/digital-savings")
    Object getDigitalSavingsAvailableOffers(@s("userId") String str, Continuation<? super y<List<Promotion>>> continuation);

    @f("users/{userId}/favorite/stores")
    Object getFavoriteStoreList(@s("userId") String str, Continuation<? super y<List<StoreStock>>> continuation);

    @f("users/{userId}/giftcards")
    Object getGiftCards(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, @t("giftCardStatusFilter") GiftCardStatusFilter giftCardStatusFilter, Continuation<? super y<UserGiftCard>> continuation);

    @f("users/{userId}")
    Object getUser(@s("userId") String str, @t("updateInCrm") Boolean bool, @t("updateFromCrm") Boolean bool2, Continuation<? super y<User>> continuation);

    @f("users/{userId}/buybox/offers")
    Object getUserBuyBoxOffers(@s("userId") String str, @t("productCode") String str2, @t("cartId") String str3, @t("currentPage") Integer num, @t("fields") FieldsRequested fieldsRequested, @t("pageSize") Integer num2, @t("sortOption") String str4, Continuation<? super y<BuyBoxOffer>> continuation);

    @f("users/{userId}/offers")
    Object getUserOffers(@s("userId") String str, Continuation<? super y<UserOffer>> continuation);

    @f("vipReward")
    Object getVipRewards(@t("codes") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<HashMap<String, VipReward>>> continuation);

    @o("users/{userId}/profile/mask")
    Object maskUser(@s("userId") String str, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/registration-on-order-confirm")
    Object registerOnOrderConfirm(@s("userId") String str, @a Map<String, Object> map, Continuation<? super y<User>> continuation);

    @o("users")
    Object registerUser(@a Map<String, Object> map, Continuation<? super y<User>> continuation);

    @b("users/{userId}/favorite/stores")
    Object removeStoreFromFavorite(@s("userId") String str, @t("code") String str2, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/loyalty/digital")
    Object requestLoyaltyCard(@a Map<String, Object> map, @s("userId") String str, Continuation<? super y<j0>> continuation);

    @n("users/{userId}/offers/{offerId}/activate")
    Object setUserOffer(@s("userId") String str, @s("offerId") String str2, @a MasterBrand masterBrand, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/agreements")
    Object updateAgreements(@a CustomerAgreements customerAgreements, @s("userId") String str, Continuation<? super y<CustomerAgreements>> continuation);

    @o("users/{userId}/children")
    Object updateChildren(@s("userId") String str, @t("isBabyClub") boolean z11, @a ChildrenList childrenList, Continuation<? super y<ChildrenList>> continuation);

    @p("users/{userId}/updatePhone")
    Object updatePhone(@s("userId") String str, @t("updateInCrm") boolean z11, @a User user, Continuation<? super y<j0>> continuation);

    @n("users/{userId}")
    Object updateUser(@a Map<String, Object> map, @s("userId") String str, Continuation<? super y<j0>> continuation);

    @n("users/{userId}/with-give-consent")
    Object updateUserPatch(@s("userId") String str, @t("isBabyClub") boolean z11, @a Map<String, Object> map, Continuation<? super y<j0>> continuation);

    @p("users/{userId}")
    Object updateUserPut(@a Map<String, Object> map, @s("userId") String str, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/verifyDateOfBirth")
    Object verifyDateOfBirth(@s("userId") String str, Continuation<? super y<AgeVerificationResponse>> continuation);
}
