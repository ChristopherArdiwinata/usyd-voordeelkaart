package ue;

import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import ne.InstallmentConfiguration;
import ne.h;
import of.SessionInstallmentConfiguration;
import of.SessionInstallmentOptionsParams;
import sf.CardBrand;
import ue.l;

/* JADX INFO: compiled from: InstallmentsParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u0005*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\t*\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lue/n;", "", "<init>", "()V", "Lne/h$c;", "Lue/l$b;", "d", "(Lne/h$c;)Lue/l$b;", "Lne/h$a;", "Lue/l$a;", "b", "(Lne/h$a;)Lue/l$a;", "Lof/q;", "c", "(Lof/q;)Lue/l$b;", "", "txVariant", "a", "(Lof/q;Ljava/lang/String;)Lue/l$a;", "Lof/p;", "installmentConfiguration", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Ljava/util/Locale;", "shopperLocale", "Lue/m;", "f", "(Lof/p;Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;)Lue/m;", "Lne/g;", "e", "(Lne/g;Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;)Lue/m;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {
    private final l.CardBasedInstallmentOptions a(SessionInstallmentOptionsParams sessionInstallmentOptionsParams, String str) {
        List<Integer> listN;
        List<String> listA;
        if (sessionInstallmentOptionsParams == null || (listN = sessionInstallmentOptionsParams.b()) == null) {
            listN = u.n();
        }
        return new l.CardBasedInstallmentOptions(listN, (sessionInstallmentOptionsParams == null || (listA = sessionInstallmentOptionsParams.a()) == null) ? false : u.h0(listA, k.REVOLVING.getType()), new CardBrand(str));
    }

    private final l.CardBasedInstallmentOptions b(h.CardBasedInstallmentOptions cardBasedInstallmentOptions) {
        return new l.CardBasedInstallmentOptions(cardBasedInstallmentOptions.a(), cardBasedInstallmentOptions.getIncludeRevolving(), cardBasedInstallmentOptions.getCardBrand());
    }

    private final l.DefaultInstallmentOptions c(SessionInstallmentOptionsParams sessionInstallmentOptionsParams) {
        List<Integer> listN;
        List<String> listA;
        if (sessionInstallmentOptionsParams == null || (listN = sessionInstallmentOptionsParams.b()) == null) {
            listN = u.n();
        }
        return new l.DefaultInstallmentOptions(listN, (sessionInstallmentOptionsParams == null || (listA = sessionInstallmentOptionsParams.a()) == null) ? false : u.h0(listA, k.REVOLVING.getType()));
    }

    private final l.DefaultInstallmentOptions d(h.DefaultInstallmentOptions defaultInstallmentOptions) {
        List<Integer> listN;
        if (defaultInstallmentOptions == null || (listN = defaultInstallmentOptions.a()) == null) {
            listN = u.n();
        }
        return new l.DefaultInstallmentOptions(listN, defaultInstallmentOptions != null ? defaultInstallmentOptions.getIncludeRevolving() : false);
    }

    public final InstallmentParams e(InstallmentConfiguration installmentConfiguration, Amount amount, Locale shopperLocale) {
        s.i(shopperLocale, "shopperLocale");
        if (installmentConfiguration == null) {
            return null;
        }
        h.DefaultInstallmentOptions defaultOptions = installmentConfiguration.getDefaultOptions();
        l.DefaultInstallmentOptions defaultInstallmentOptionsD = defaultOptions != null ? d(defaultOptions) : null;
        List<h.CardBasedInstallmentOptions> listA = installmentConfiguration.a();
        ArrayList arrayList = new ArrayList(u.y(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(b((h.CardBasedInstallmentOptions) it.next()));
        }
        return new InstallmentParams(defaultInstallmentOptionsD, arrayList, amount, shopperLocale, installmentConfiguration.getShowInstallmentAmount());
    }

    public final InstallmentParams f(SessionInstallmentConfiguration installmentConfiguration, Amount amount, Locale shopperLocale) {
        s.i(shopperLocale, "shopperLocale");
        l.DefaultInstallmentOptions defaultInstallmentOptionsC = null;
        if (installmentConfiguration == null || installmentConfiguration.a() == null) {
            return null;
        }
        Boolean showInstallmentAmount = installmentConfiguration.getShowInstallmentAmount();
        boolean zBooleanValue = showInstallmentAmount != null ? showInstallmentAmount.booleanValue() : false;
        ArrayList arrayList = new ArrayList();
        Map<String, SessionInstallmentOptionsParams> mapA = installmentConfiguration.a();
        if (mapA != null) {
            for (Map.Entry<String, SessionInstallmentOptionsParams> entry : mapA.entrySet()) {
                String key = entry.getKey();
                SessionInstallmentOptionsParams value = entry.getValue();
                if (s.e(key, "card")) {
                    defaultInstallmentOptionsC = c(value);
                } else {
                    arrayList.add(a(value, key));
                }
            }
        }
        return new InstallmentParams(defaultInstallmentOptionsC, arrayList, amount, shopperLocale, zBooleanValue);
    }
}
