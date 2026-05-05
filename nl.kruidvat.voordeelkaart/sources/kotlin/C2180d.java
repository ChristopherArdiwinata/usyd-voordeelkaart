package kotlin;

import android.app.Activity;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.z;
import nl.kruidvat.customer.app.core.KVApp;
import nr.b;
import x60.r;
import z30.a;
import z30.l;

/* JADX INFO: renamed from: fe0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GoogleWalletRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\b*\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\b*\u00020\b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lfe0/d;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "cardNumber", "Lkotlin/Function0;", "Ll30/j0;", "onSuccess", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onError", "a", "(Landroid/app/Activity;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/lang/String;Lz30/a;Lz30/l;)V", "name", "surname", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "replacements", "c", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2180d {
    public final void a(Activity activity, User user, String cardNumber, a<j0> onSuccess, l<? super Exception, j0> onError) {
        s.i(activity, "activity");
        s.i(user, "user");
        s.i(cardNumber, "cardNumber");
        s.i(onSuccess, "onSuccess");
        s.i(onError, "onError");
        try {
            String strJ = KVApp.INSTANCE.get().J(aa0.a.GoogleWalletConfigurationKey);
            if (strJ == null) {
                onError.invoke(new Exception("Missing config json"));
                return;
            }
            String firstName = user.getFirstName();
            String str = "";
            if (firstName == null) {
                firstName = "";
            }
            String lastName = user.getLastName();
            if (lastName != null) {
                str = lastName;
            }
            b.a(activity).a(b(strJ, firstName, str, cardNumber), activity, 999);
            onSuccess.invoke();
        } catch (Exception e11) {
            onError.invoke(e11);
        }
    }

    public final String b(String str, String name, String surname, String cardNumber) {
        s.i(str, "<this>");
        s.i(name, "name");
        s.i(surname, "surname");
        s.i(cardNumber, "cardNumber");
        return c(str, r0.l(z.a("IAT_VALUE", String.valueOf(new Date().getTime() / 1000)), z.a("CARD_NUMBER", cardNumber), z.a("USER_INFO", name + " " + surname)));
    }

    public final String c(String str, Map<String, String> replacements) {
        s.i(str, "<this>");
        s.i(replacements, "replacements");
        String strP = str;
        for (Map.Entry<String, String> entry : replacements.entrySet()) {
            strP = r.P(strP, entry.getKey(), entry.getValue(), false, 4, null);
        }
        return strP;
    }
}
