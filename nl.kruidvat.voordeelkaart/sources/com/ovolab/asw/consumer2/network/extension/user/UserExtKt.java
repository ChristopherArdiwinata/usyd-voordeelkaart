package com.ovolab.asw.consumer2.network.extension.user;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: UserExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getLoyaltyCardNumber", "", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class UserExtKt {
    public static final String getLoyaltyCardNumber(User user) {
        String cardNumber;
        s.i(user, "<this>");
        LoyaltyInformation loyaltyInformation = user.getLoyaltyInformation();
        if (loyaltyInformation == null || (cardNumber = loyaltyInformation.getCardNumber()) == null || !s.e(user.getLoyalty(), Boolean.TRUE)) {
            return null;
        }
        return cardNumber;
    }
}
