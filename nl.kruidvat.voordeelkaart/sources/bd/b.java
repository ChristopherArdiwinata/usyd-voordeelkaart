package bd;

import ad.b;
import android.content.Context;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import ef.h;
import ef.m;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.e;

/* JADX INFO: compiled from: ActionHandlingPaymentMethodConfigurationBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0005B!\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB!\b\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lbd/b;", "Lef/m;", "ConfigurationT", "Lef/h;", "BuilderT", "", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "<init>", "(Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "Lad/b$a;", "f", "Lad/b$a;", "i", "()Lad/b$a;", "genericActionConfigurationBuilder", "action-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b<ConfigurationT extends m, BuilderT extends h<ConfigurationT, BuilderT>> extends h<ConfigurationT, BuilderT> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b.a genericActionConfigurationBuilder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Locale locale, Environment environment, String clientKey) {
        super(locale, environment, clientKey);
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
        b.a aVar = new b.a(environment, clientKey);
        if (locale != null) {
            aVar.h(locale);
        }
        this.genericActionConfigurationBuilder = aVar;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    protected final b.a getGenericActionConfigurationBuilder() {
        return this.genericActionConfigurationBuilder;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @e
    public b(Context context, Environment environment, String clientKey) {
        this((Locale) null, environment, clientKey);
        s.i(context, "context");
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
    }
}
