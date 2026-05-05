package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import gk0.y;
import java.util.Map;
import jk0.a;
import jk0.o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: ForgottenPasswordService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/ForgottenPasswordService;", "", "", "", "fields", "Lgk0/y;", "Ll30/j0;", "forgotPasswordTokens", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ForgottenPasswordService {
    @o("forgottenpasswordtokens")
    Object forgotPasswordTokens(@a Map<String, Object> map, Continuation<? super y<j0>> continuation);
}
