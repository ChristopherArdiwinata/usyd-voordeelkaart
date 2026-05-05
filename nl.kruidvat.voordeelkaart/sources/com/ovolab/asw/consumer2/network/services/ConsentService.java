package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplateGroupList;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplatesWrapper;
import gk0.y;
import jk0.a;
import jk0.b;
import jk0.f;
import jk0.o;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: ConsentService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000b\u0010\tJ*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\nH§@¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/ConsentService;", "", "", "userId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplateGroupList;", "getConsentGroups", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplatesWrapper;", "getConsentTemplates", "consents", "updateCustomerConsents", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplatesWrapper;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consentCode", "Ll30/j0;", "withdrawCustomerConsent", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ConsentService {
    @f("users/{userId}/consentgroups")
    Object getConsentGroups(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<ConsentTemplateGroupList>> continuation);

    @f("users/{userId}/consenttemplates")
    Object getConsentTemplates(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<ConsentTemplatesWrapper>> continuation);

    @o("users/{userId}/consents")
    Object updateCustomerConsents(@s("userId") String str, @a ConsentTemplatesWrapper consentTemplatesWrapper, Continuation<? super y<ConsentTemplatesWrapper>> continuation);

    @b("users/{userId}/consents/{consentCode}")
    Object withdrawCustomerConsent(@s("userId") String str, @s("consentCode") String str2, Continuation<? super y<j0>> continuation);
}
