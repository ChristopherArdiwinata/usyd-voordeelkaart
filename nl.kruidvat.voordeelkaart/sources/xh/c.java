package xh;

import com.adyen.checkout.components.core.paymentmethod.IssuerListPaymentMethod;
import com.adyen.threeds2.R;
import df.o;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import ol.b0;
import ol.d0;
import ol.g;
import yh.IssuerListComponentParams;
import yh.IssuerListInputData;
import yh.IssuerModel;
import z30.l;

/* JADX INFO: compiled from: IssuerListDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00062\u00020\u00072\u00020\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH&¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lxh/c;", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "IssuerListPaymentMethodT", "Ldf/o;", "ComponentStateT", "Lnf/e;", "Lol/d0;", "Lol/g;", "Lol/b0;", "", "Lyh/e;", "g", "()Ljava/util/List;", "Lkotlin/Function1;", "Lyh/c;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "Lyh/a;", "e", "()Lyh/a;", "componentParams", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c<IssuerListPaymentMethodT extends IssuerListPaymentMethod, ComponentStateT extends o<IssuerListPaymentMethodT>> extends nf.e<ComponentStateT>, d0, g, b0 {
    void a(l<? super IssuerListInputData, j0> update);

    @Override // nf.b
    IssuerListComponentParams e();

    List<IssuerModel> g();
}
