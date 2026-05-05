package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.contact.ContactReasonsResponse;
import gk0.y;
import java.util.Map;
import jk0.f;
import jk0.l;
import jk0.o;
import jk0.r;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import ve0.c0;

/* JADX INFO: compiled from: ContactService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJJ\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\b\b\u0001\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u00022\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\fH§@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/ContactService;", "", "", "type", "lang", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/contact/ContactReasonsResponse;", "getContactReasons", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consignmentId", "userId", "secretKey", "", "Lve0/c0;", "partMap", "Ll30/j0;", "contactSeller", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ContactService {
    @o("users/{userId}/messages/consignment/{consignmentId}")
    @l
    Object contactSeller(@s("consignmentId") String str, @s("userId") String str2, @t("secretKey") String str3, @r Map<String, c0> map, Continuation<? super y<j0>> continuation);

    @f("reasons")
    Object getContactReasons(@t("type") String str, @t("lang") String str2, Continuation<? super y<ContactReasonsResponse>> continuation);
}
