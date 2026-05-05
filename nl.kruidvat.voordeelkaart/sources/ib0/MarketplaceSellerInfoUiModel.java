package ib0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.store.MarketShopDetail;
import j$.time.LocalDateTime;
import j$.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ib0.l, reason: from toString */
/* JADX INFO: compiled from: MarketplaceSellerInfoUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u000bR\u0019\u0010$\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b#\u0010\u000bR\u0019\u0010%\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b \u0010\u000bR\u0019\u0010'\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010(\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010+\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010\u000bR\u0019\u0010,\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b)\u0010\u000bR\u0019\u00100\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b&\u0010/¨\u00061"}, d2 = {"Lib0/l;", "", "Lcom/ovolab/asw/consumer2/network/model/store/MarketShopDetail;", "info", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/MarketShopDetail;)V", "", "dateString", "a", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/store/MarketShopDetail;", "getInfo", "()Lcom/ovolab/asw/consumer2/network/model/store/MarketShopDetail;", "Ljava/text/SimpleDateFormat;", "b", "Ljava/text/SimpleDateFormat;", "getTarget", "()Ljava/text/SimpleDateFormat;", "target", "c", "Ljava/lang/String;", "e", "logo", "d", "f", "name", "h", "registrationDate", OTUXParamsKeys.OT_UX_DESCRIPTION, "g", "deliveryInfoLabel", "deliveryInformation", "i", "j", "returnPolicyLabel", "returnPolicy", "k", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ordersCount", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MarketplaceSellerInfoUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final MarketShopDetail info;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat target;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String logo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String registrationDate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String description;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String deliveryInfoLabel;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String deliveryInformation;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String returnPolicyLabel;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String returnPolicy;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Integer ordersCount;

    public MarketplaceSellerInfoUiModel(MarketShopDetail info) {
        s.i(info, "info");
        this.info = info;
        this.target = new SimpleDateFormat("dd MMMM yyyy", Locale.getDefault());
        this.logo = info.getLogo();
        this.name = info.getName();
        String registrationDate = info.getRegistrationDate();
        this.registrationDate = registrationDate != null ? a(registrationDate) : null;
        this.description = info.getDescription();
        this.deliveryInfoLabel = info.getDeliveryInfoLabel();
        this.deliveryInformation = info.getDeliveryInformation();
        this.returnPolicyLabel = info.getReturnPolicyLabel();
        this.returnPolicy = info.getReturnPolicy();
        this.ordersCount = info.getOrdersCount();
    }

    private final String a(String dateString) {
        String str = LocalDateTime.parse(dateString, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssZ", Locale.getDefault())).format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.getDefault()));
        s.h(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDeliveryInfoLabel() {
        return this.deliveryInfoLabel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeliveryInformation() {
        return this.deliveryInformation;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MarketplaceSellerInfoUiModel) && s.e(this.info, ((MarketplaceSellerInfoUiModel) other).info);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getOrdersCount() {
        return this.ordersCount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getRegistrationDate() {
        return this.registrationDate;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getReturnPolicy() {
        return this.returnPolicy;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getReturnPolicyLabel() {
        return this.returnPolicyLabel;
    }

    public String toString() {
        return "MarketplaceSellerInfoUiModel(info=" + this.info + ")";
    }
}
