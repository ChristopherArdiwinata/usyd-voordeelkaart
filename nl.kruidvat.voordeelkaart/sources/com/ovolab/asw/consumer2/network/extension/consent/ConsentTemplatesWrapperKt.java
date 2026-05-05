package com.ovolab.asw.consumer2.network.extension.consent;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.consent.Consent;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplatesWrapper;
import com.ovolab.asw.consumer2.network.model.consent.MarketingNotifications;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ConsentTemplatesWrapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0003\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0003\u001a\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0003¨\u0006\b"}, d2 = {"getValidTemplates", "", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplatesWrapper;", "getEmailConsent", "", "getMailConsent", "getRecommendationConsent", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ConsentTemplatesWrapperKt {
    public static final boolean getEmailConsent(ConsentTemplatesWrapper consentTemplatesWrapper) {
        Object next;
        Consent currentConsent;
        s.i(consentTemplatesWrapper, "<this>");
        List<ConsentTemplate> consentTemplates = consentTemplatesWrapper.getConsentTemplates();
        if (consentTemplates == null) {
            return false;
        }
        Iterator<T> it = consentTemplates.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((ConsentTemplate) next).getId(), MarketingNotifications.INTERNAL_EMAIL_FLAG.getValue())) {
                break;
            }
        }
        ConsentTemplate consentTemplate = (ConsentTemplate) next;
        if (consentTemplate == null || (currentConsent = consentTemplate.getCurrentConsent()) == null) {
            return false;
        }
        return s.e(currentConsent.getActive(), Boolean.TRUE);
    }

    public static final boolean getMailConsent(ConsentTemplatesWrapper consentTemplatesWrapper) {
        Object next;
        Consent currentConsent;
        s.i(consentTemplatesWrapper, "<this>");
        List<ConsentTemplate> consentTemplates = consentTemplatesWrapper.getConsentTemplates();
        if (consentTemplates == null) {
            return false;
        }
        Iterator<T> it = consentTemplates.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((ConsentTemplate) next).getId(), MarketingNotifications.INTERNAL_MAIL_FLAG.getValue())) {
                break;
            }
        }
        ConsentTemplate consentTemplate = (ConsentTemplate) next;
        if (consentTemplate == null || (currentConsent = consentTemplate.getCurrentConsent()) == null) {
            return false;
        }
        return s.e(currentConsent.getActive(), Boolean.TRUE);
    }

    public static final boolean getRecommendationConsent(ConsentTemplatesWrapper consentTemplatesWrapper) {
        Object next;
        Consent currentConsent;
        s.i(consentTemplatesWrapper, "<this>");
        List<ConsentTemplate> consentTemplates = consentTemplatesWrapper.getConsentTemplates();
        if (consentTemplates == null) {
            return false;
        }
        Iterator<T> it = consentTemplates.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((ConsentTemplate) next).getId(), MarketingNotifications.PERSONALIZED_RECOMMENDATIONS.getValue())) {
                break;
            }
        }
        ConsentTemplate consentTemplate = (ConsentTemplate) next;
        if (consentTemplate == null || (currentConsent = consentTemplate.getCurrentConsent()) == null) {
            return false;
        }
        return s.e(currentConsent.getActive(), Boolean.TRUE);
    }

    public static final List<ConsentTemplate> getValidTemplates(ConsentTemplatesWrapper consentTemplatesWrapper) {
        s.i(consentTemplatesWrapper, "<this>");
        List<ConsentTemplate> consentTemplates = consentTemplatesWrapper.getConsentTemplates();
        if (consentTemplates == null) {
            return u.n();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : consentTemplates) {
            ConsentTemplate consentTemplate = (ConsentTemplate) obj;
            if (consentTemplate.getName() != null && consentTemplate.getId() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
