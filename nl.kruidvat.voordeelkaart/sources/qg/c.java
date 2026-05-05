package qg;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import df.o;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import nf.e;
import ol.b0;
import ol.d0;
import ol.g;
import pl.CountryModel;
import rg.EContextInputData;
import rg.EContextOutputData;
import z30.l;

/* JADX INFO: compiled from: EContextDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00062\u00020\u00072\u00020\bJ#\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lqg/c;", "Lcom/adyen/checkout/components/core/paymentmethod/EContextPaymentMethod;", "EContextPaymentMethodT", "Ldf/o;", "EContextComponentStateT", "Lnf/e;", "Lol/d0;", "Lol/g;", "Lol/b0;", "Lkotlin/Function1;", "Lrg/a;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "", "Lpl/h;", "j", "()Ljava/util/List;", "i", "()Lpl/h;", "Lrg/b;", "b", "()Lrg/b;", "outputData", "econtext_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c<EContextPaymentMethodT extends EContextPaymentMethod, EContextComponentStateT extends o<EContextPaymentMethodT>> extends e<EContextComponentStateT>, d0, g, b0 {
    void a(l<? super EContextInputData, j0> update);

    EContextOutputData b();

    CountryModel i();

    List<CountryModel> j();
}
