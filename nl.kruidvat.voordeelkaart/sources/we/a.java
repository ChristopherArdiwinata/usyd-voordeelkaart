package we;

import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ne.BinLookupData;

/* JADX INFO: compiled from: BinLookupDataMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/adyen/checkout/card/internal/data/model/a;", "Lne/b;", "a", "(Lcom/adyen/checkout/card/internal/data/model/a;)Lne/b;", "card_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final BinLookupData a(DetectedCardType detectedCardType) {
        s.i(detectedCardType, "<this>");
        return new BinLookupData(detectedCardType.getCardBrand().getTxVariant(), detectedCardType.getPaymentMethodVariant(), detectedCardType.getIsReliable());
    }
}
