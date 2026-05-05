package we;

import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import sf.CardBrand;
import ue.CardBrandItem;
import ue.DualBrandData;

/* JADX INFO: compiled from: DualBrandedCardHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0012\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\u0006\u0010\f\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u000bJ;\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u0010*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001f¨\u0006 "}, d2 = {"Lwe/i;", "", "Lcom/adyen/checkout/core/Environment;", "environment", "<init>", "(Lcom/adyen/checkout/core/Environment;)V", "", "Lcom/adyen/checkout/card/internal/data/model/a;", "detectedCardTypes", "", "d", "(Ljava/util/List;)Z", "isSelectable", "Lsf/c;", "Lcom/adyen/checkout/card/CardBrand;", "selectedBrand", "Lue/c;", "brandOptions", "b", "(ZLjava/util/List;Lsf/c;Ljava/util/List;)Lsf/c;", "a", "(Ljava/util/List;Lsf/c;)Lcom/adyen/checkout/card/internal/data/model/a;", "c", "f", "(Ljava/util/List;Lsf/c;Z)Ljava/util/List;", "isSelected", "e", "(Lcom/adyen/checkout/card/internal/data/model/a;Z)Lue/c;", "Lue/i;", "g", "(Ljava/util/List;Lsf/c;)Lue/i;", "Lcom/adyen/checkout/core/Environment;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f84100c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Environment environment;

    static {
        List listQ = u.q(sf.d.CARTEBANCAIRE, sf.d.BCMC, sf.d.DANKORT);
        ArrayList arrayList = new ArrayList(u.y(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(((sf.d) it.next()).getTxVariant());
        }
        f84100c = arrayList;
    }

    public i(Environment environment) {
        s.i(environment, "environment");
        this.environment = environment;
    }

    private final DetectedCardType a(List<DetectedCardType> detectedCardTypes, CardBrand selectedBrand) {
        Object obj;
        Iterator<T> it = detectedCardTypes.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (s.e(((DetectedCardType) next).getCardBrand().getTxVariant(), selectedBrand != null ? selectedBrand.getTxVariant() : null)) {
                obj = next;
                break;
            }
        }
        return (DetectedCardType) obj;
    }

    private final CardBrand b(boolean isSelectable, List<DetectedCardType> detectedCardTypes, CardBrand selectedBrand, List<CardBrandItem> brandOptions) {
        CardBrand cardBrand;
        if (isSelectable) {
            DetectedCardType detectedCardTypeA = a(detectedCardTypes, selectedBrand);
            if (detectedCardTypeA != null && (cardBrand = detectedCardTypeA.getCardBrand()) != null) {
                return cardBrand;
            }
            CardBrandItem cardBrandItem = (CardBrandItem) u.u0(brandOptions);
            if (cardBrandItem != null) {
                return cardBrandItem.getBrand();
            }
        }
        return null;
    }

    private final boolean c(List<DetectedCardType> detectedCardTypes) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : detectedCardTypes) {
            DetectedCardType detectedCardType = (DetectedCardType) obj;
            if (detectedCardType.getIsSupported() && detectedCardType.getIsReliable()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() > 1;
    }

    private final boolean d(List<DetectedCardType> detectedCardTypes) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : detectedCardTypes) {
            DetectedCardType detectedCardType = (DetectedCardType) obj;
            if (detectedCardType.getIsSupported() && detectedCardType.getIsReliable()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (f84100c.contains(((DetectedCardType) it.next()).getCardBrand().getTxVariant())) {
                return true;
            }
        }
        return false;
    }

    private final CardBrandItem e(DetectedCardType detectedCardType, boolean z11) {
        String localizedBrand = detectedCardType.getLocalizedBrand();
        if (localizedBrand == null) {
            localizedBrand = detectedCardType.getCardBrand().getTxVariant();
        }
        return new CardBrandItem(localizedBrand, detectedCardType.getCardBrand(), z11, this.environment);
    }

    private final List<CardBrandItem> f(List<DetectedCardType> detectedCardTypes, CardBrand selectedBrand, boolean isSelectable) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : detectedCardTypes) {
            DetectedCardType detectedCardType = (DetectedCardType) obj;
            if (detectedCardType.getIsSupported() && detectedCardType.getIsReliable()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
        int i11 = 0;
        for (Object obj2 : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            DetectedCardType detectedCardType2 = (DetectedCardType) obj2;
            arrayList2.add(selectedBrand == null ? e(detectedCardType2, isSelectable && i11 == 0) : e(detectedCardType2, isSelectable && s.e(detectedCardType2.getCardBrand().getTxVariant(), selectedBrand.getTxVariant())));
            i11 = i12;
        }
        return arrayList2;
    }

    public final DualBrandData g(List<DetectedCardType> detectedCardTypes, CardBrand selectedBrand) {
        s.i(detectedCardTypes, "detectedCardTypes");
        if (!c(detectedCardTypes)) {
            return null;
        }
        boolean zD = d(detectedCardTypes);
        List<CardBrandItem> listF = f(detectedCardTypes, selectedBrand, zD);
        return new DualBrandData(b(zD, detectedCardTypes, selectedBrand, listF), listF, zD);
    }
}
