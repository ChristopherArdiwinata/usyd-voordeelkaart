package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyCardHistory;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPointsResponseList;
import com.ovolab.asw.consumer2.network.model.loyalty.UpdateLoyaltyInfo;
import com.ovolab.asw.consumer2.network.model.user.LoyaltyCardFromPhoneNumber;
import com.ovolab.asw.consumer2.network.model.user.LoyaltyPhoneVerification;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.model.voucher.LoyaltyVoucherList;
import gk0.y;
import java.util.Map;
import jk0.a;
import jk0.f;
import jk0.o;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: LoyaltyService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J6\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0003H§@¢\u0006\u0004\b\b\u0010\tJ6\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0003H§@¢\u0006\u0004\b\n\u0010\tJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0018\u0010\u0019JL\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u00032\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u001d\u001a\u00020\u001c2\b\b\u0001\u0010\u001e\u001a\u00020\u001cH§@¢\u0006\u0004\b \u0010!J \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00062\b\b\u0001\u0010\"\u001a\u00020\u0017H§@¢\u0006\u0004\b$\u0010%J,\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u0003H§@¢\u0006\u0004\b$\u0010'J*\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\"\u001a\u00020(2\b\b\u0001\u0010\u0005\u001a\u00020\u0003H§@¢\u0006\u0004\b)\u0010*J \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\b\b\u0001\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b+\u0010\u000eJ \u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0003H§@¢\u0006\u0004\b-\u0010\u0016¨\u0006."}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/LoyaltyService;", "", "", "", "fields", "userId", "Lgk0/y;", "Ll30/j0;", "enrollAsDigitalLoyalty", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePhysicalLoyalty", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "getUserFromLoyalty", "(Lcom/ovolab/asw/consumer2/network/model/user/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyPhoneVerification;", "loyaltyPhoneVerification", "Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyCardFromPhoneNumber;", "getLoyaltyCardFromPhoneNumber", "(Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyPhoneVerification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/voucher/LoyaltyVoucherList;", "getLoyaltyVouchers", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "findLoyalty", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateFrom", "dateTo", "", "pageNumber", "pageSize", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyCardHistory;", "getLoyaltyHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "getLoyaltyPoints", "(Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accountId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/UpdateLoyaltyInfo;", "enrollAsPhysicalLoyalty", "(Lcom/ovolab/asw/consumer2/network/model/loyalty/UpdateLoyaltyInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCardPinRequired", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPointsResponseList;", "getAccountsPoints", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface LoyaltyService {

    /* JADX INFO: compiled from: LoyaltyService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getLoyaltyPoints$default(LoyaltyService loyaltyService, String str, String str2, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLoyaltyPoints");
            }
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            return loyaltyService.getLoyaltyPoints(str, str2, continuation);
        }
    }

    @o("users/{userId}/loyalty/digital")
    Object enrollAsDigitalLoyalty(@a Map<String, Object> map, @s("userId") String str, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/loyalty")
    Object enrollAsPhysicalLoyalty(@a UpdateLoyaltyInfo updateLoyaltyInfo, @s("userId") String str, Continuation<? super y<j0>> continuation);

    @o("customers/loyalty/search")
    Object findLoyalty(@a Map<String, Object> map, Continuation<? super y<LoyaltyInformation>> continuation);

    @f("users/{userId}/loyalty/accounts/points")
    Object getAccountsPoints(@s("userId") String str, Continuation<? super y<LoyaltyPointsResponseList>> continuation);

    @o("loyalty-card/phoneNumber")
    Object getLoyaltyCardFromPhoneNumber(@a LoyaltyPhoneVerification loyaltyPhoneVerification, Continuation<? super y<LoyaltyCardFromPhoneNumber>> continuation);

    @f("users/{userId}/loyalty/history")
    Object getLoyaltyHistory(@s("userId") String str, @t("dateFrom") String str2, @t("dateTo") String str3, @t("pageNumber") int i11, @t("pageSize") int i12, Continuation<? super y<LoyaltyCardHistory>> continuation);

    @o("customers/loyalty/points")
    Object getLoyaltyPoints(@a LoyaltyInformation loyaltyInformation, Continuation<? super y<LoyaltyPoints>> continuation);

    @f("users/{userId}/loyalty/points")
    Object getLoyaltyPoints(@s("userId") String str, @t("accountId") String str2, Continuation<? super y<LoyaltyPoints>> continuation);

    @f("users/{userId}/loyalty/vouchers")
    Object getLoyaltyVouchers(@s("userId") String str, Continuation<? super y<LoyaltyVoucherList>> continuation);

    @o("forms/prefill")
    Object getUserFromLoyalty(@a User user, Continuation<? super y<User>> continuation);

    @o("forms/pincode-required")
    Object isCardPinRequired(@a User user, Continuation<? super y<LoyaltyInformation>> continuation);

    @o("users/{userId}/loyalty/physical")
    Object updatePhysicalLoyalty(@a Map<String, Object> map, @s("userId") String str, Continuation<? super y<j0>> continuation);
}
