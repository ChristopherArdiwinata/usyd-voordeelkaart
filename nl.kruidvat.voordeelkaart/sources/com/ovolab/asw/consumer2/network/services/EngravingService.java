package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.engraving.EngravingConfiguration;
import gk0.y;
import jk0.f;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: EngravingService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/EngravingService;", "", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/engraving/EngravingConfiguration;", "getEngravingConfiguration", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface EngravingService {
    @f("engravingConfiguration")
    Object getEngravingConfiguration(@t("fields") FieldsRequested fieldsRequested, Continuation<? super y<EngravingConfiguration>> continuation);
}
