package com.ovolab.asw.consumer2.network.model.order;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: UserGiftCard.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/UserGiftCard;", "", "giftCards", "", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "totalAvailableBalance", "Lcom/ovolab/asw/consumer2/network/model/Price;", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "getGiftCards", "()Ljava/util/List;", "getTotalAvailableBalance", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class UserGiftCard {

    @SerializedName("giftCards")
    private final List<GiftCard> giftCards;

    @SerializedName("totalAvailableBalance")
    private final Price totalAvailableBalance;

    /* JADX WARN: Multi-variable type inference failed */
    public UserGiftCard() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserGiftCard copy$default(UserGiftCard userGiftCard, List list, Price price, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = userGiftCard.giftCards;
        }
        if ((i11 & 2) != 0) {
            price = userGiftCard.totalAvailableBalance;
        }
        return userGiftCard.copy(list, price);
    }

    public final List<GiftCard> component1() {
        return this.giftCards;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Price getTotalAvailableBalance() {
        return this.totalAvailableBalance;
    }

    public final UserGiftCard copy(List<GiftCard> giftCards, Price totalAvailableBalance) {
        return new UserGiftCard(giftCards, totalAvailableBalance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserGiftCard)) {
            return false;
        }
        UserGiftCard userGiftCard = (UserGiftCard) other;
        return s.e(this.giftCards, userGiftCard.giftCards) && s.e(this.totalAvailableBalance, userGiftCard.totalAvailableBalance);
    }

    public final List<GiftCard> getGiftCards() {
        return this.giftCards;
    }

    public final Price getTotalAvailableBalance() {
        return this.totalAvailableBalance;
    }

    public int hashCode() {
        List<GiftCard> list = this.giftCards;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Price price = this.totalAvailableBalance;
        return iHashCode + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "UserGiftCard(giftCards=" + this.giftCards + ", totalAvailableBalance=" + this.totalAvailableBalance + ')';
    }

    public UserGiftCard(List<GiftCard> list, Price price) {
        this.giftCards = list;
        this.totalAvailableBalance = price;
    }

    public /* synthetic */ UserGiftCard(List list, Price price, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : price);
    }
}
