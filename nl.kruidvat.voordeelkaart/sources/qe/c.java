package qe;

import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.threeds2.R;
import f70.o0;
import i70.g;
import java.util.List;
import kotlin.Metadata;
import sf.CardBrand;

/* JADX INFO: compiled from: DetectCardTypeRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JK\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lqe/c;", "", "", "cardNumber", "publicKey", "", "Lsf/c;", "supportedCardBrands", "clientKey", "Lf70/o0;", "coroutineScope", "type", "Ll30/j0;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lf70/o0;Ljava/lang/String;)V", "Li70/g;", "Lcom/adyen/checkout/card/internal/data/model/a;", "b", "()Li70/g;", "detectedCardTypesFlow", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c {
    void a(String cardNumber, String publicKey, List<CardBrand> supportedCardBrands, String clientKey, o0 coroutineScope, String type);

    g<List<DetectedCardType>> b();
}
