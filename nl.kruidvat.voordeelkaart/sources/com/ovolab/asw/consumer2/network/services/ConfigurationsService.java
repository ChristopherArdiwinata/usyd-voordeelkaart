package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue;
import gk0.y;
import java.util.List;
import jk0.f;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConfigurationsService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/ConfigurationsService;", "", "Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/configuration/ConfigurationValue;", "getConfigurations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "getConfigurationValue", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ConfigurationsService {
    @f("configurations")
    Object getConfigurationValue(@t("key") String str, Continuation<? super y<ConfigurationValue>> continuation);

    @f("configurations/group")
    Object getConfigurations(Continuation<? super y<List<ConfigurationValue>>> continuation);
}
