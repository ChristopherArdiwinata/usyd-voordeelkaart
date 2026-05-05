package ui;

import android.content.Context;
import com.adyen.checkout.components.core.paymentmethod.IssuerListPaymentMethod;
import com.adyen.threeds2.R;
import df.o;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import ol.b0;
import ol.d0;
import vi.OnlineBankingInputData;
import vi.OnlineBankingModel;
import vi.OnlineBankingOutputData;
import z30.l;

/* JADX INFO: compiled from: OnlineBankingDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00062\u00020\u00072\u00020\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lui/c;", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "IssuerListPaymentMethodT", "Ldf/o;", "ComponentStateT", "Lnf/e;", "Lol/d0;", "Lol/g;", "Lol/b0;", "", "Lvi/b;", "g", "()Ljava/util/List;", "Landroid/content/Context;", "context", "Ll30/j0;", "U", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lvi/a;", "update", "a", "(Lz30/l;)V", "Lvi/c;", "b", "()Lvi/c;", "outputData", "online-banking-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c<IssuerListPaymentMethodT extends IssuerListPaymentMethod, ComponentStateT extends o<IssuerListPaymentMethodT>> extends nf.e<ComponentStateT>, d0, ol.g, b0 {
    void U(Context context);

    void a(l<? super OnlineBankingInputData, j0> update);

    OnlineBankingOutputData b();

    List<OnlineBankingModel> g();
}
