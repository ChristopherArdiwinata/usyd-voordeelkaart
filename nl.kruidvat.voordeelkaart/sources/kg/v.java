package kg;

import android.content.Context;
import com.adyen.checkout.dropin.internal.ui.n;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: StoredPaymentMethodModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkg/u;", "Landroid/content/Context;", "context", "Lcom/adyen/checkout/dropin/internal/ui/n$h;", "a", "(Lkg/u;Landroid/content/Context;)Lcom/adyen/checkout/dropin/internal/ui/n$h;", "drop-in_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {
    public static final n.StoredPaymentMethodItem a(u uVar, Context context) {
        kotlin.jvm.internal.s.i(uVar, "<this>");
        kotlin.jvm.internal.s.i(context, "context");
        if (uVar instanceof StoredCardModel) {
            int i11 = eg.l.f26465v;
            StoredCardModel storedCardModel = (StoredCardModel) uVar;
            String string = context.getString(i11, storedCardModel.getLastFour());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            return new n.StoredPaymentMethodItem(string, pf.j.f(storedCardModel.getExpiryMonth(), storedCardModel.getExpiryYear()), uVar.getImageId(), storedCardModel.getEnvironment(), context.getString(i11, storedCardModel.getLastFour()));
        }
        if (uVar instanceof GenericStoredModel) {
            GenericStoredModel genericStoredModel = (GenericStoredModel) uVar;
            return new n.StoredPaymentMethodItem(genericStoredModel.getName(), genericStoredModel.getDescription(), uVar.getImageId(), genericStoredModel.getEnvironment(), null);
        }
        if (uVar instanceof StoredPayByBankUSModel) {
            StoredPayByBankUSModel storedPayByBankUSModel = (StoredPayByBankUSModel) uVar;
            return new n.StoredPaymentMethodItem(storedPayByBankUSModel.getName(), storedPayByBankUSModel.getDescription(), uVar.getImageId(), storedPayByBankUSModel.getEnvironment(), storedPayByBankUSModel.getName());
        }
        if (!(uVar instanceof StoredACHDirectDebitModel)) {
            if (!(uVar instanceof StoredPayToModel)) {
                throw new NoWhenBranchMatchedException();
            }
            StoredPayToModel storedPayToModel = (StoredPayToModel) uVar;
            return new n.StoredPaymentMethodItem(storedPayToModel.getName(), storedPayToModel.getDescription(), uVar.getImageId(), storedPayToModel.getEnvironment(), storedPayToModel.getName());
        }
        int i12 = eg.l.f26465v;
        StoredACHDirectDebitModel storedACHDirectDebitModel = (StoredACHDirectDebitModel) uVar;
        String string2 = context.getString(i12, storedACHDirectDebitModel.getLastFour());
        kotlin.jvm.internal.s.h(string2, "getString(...)");
        return new n.StoredPaymentMethodItem(string2, null, uVar.getImageId(), storedACHDirectDebitModel.getEnvironment(), context.getString(i12, storedACHDirectDebitModel.getLastFour()));
    }
}
