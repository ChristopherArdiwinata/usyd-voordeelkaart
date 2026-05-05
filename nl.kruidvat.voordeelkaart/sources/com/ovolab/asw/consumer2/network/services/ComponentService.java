package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Configuration;
import com.ovolab.asw.consumer2.network.model.ConfigurationEngraving;
import com.ovolab.asw.consumer2.network.model.page.Component;
import com.ovolab.asw.consumer2.network.model.page.ComponentList;
import gk0.y;
import java.util.List;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ComponentService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jt\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000f\u0010\u0010JN\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\r2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\rH§@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/ComponentService;", "", "", "catalogCode", "categoryCode", "componentIds", "", "currentPage", "pageSize", "productCode", "sort", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentList;", "getComponents", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "componentId", "Lcom/ovolab/asw/consumer2/network/model/page/Component;", "getComponent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lang", "", "Lcom/ovolab/asw/consumer2/network/model/Configuration;", "getConfigurationGroup", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/ConfigurationEngraving;", "getEngravingConfiguration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ComponentService {

    /* JADX INFO: compiled from: ComponentService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getConfigurationGroup$default(ComponentService componentService, String str, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConfigurationGroup");
            }
            if ((i11 & 1) != 0) {
                str = null;
            }
            return componentService.getConfigurationGroup(str, continuation);
        }
    }

    @f("cms/components/{componentId}")
    Object getComponent(@s("componentId") String str, @t("catalogCode") String str2, @t("categoryCode") String str3, @t("productCode") String str4, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Component>> continuation);

    @f("cms/components")
    Object getComponents(@t("catalogCode") String str, @t("categoryCode") String str2, @t("componentIds") String str3, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("productCode") String str4, @t("sort") String str5, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<ComponentList>> continuation);

    @f("configurations/group")
    Object getConfigurationGroup(@t("lang") String str, Continuation<? super y<List<Configuration>>> continuation);

    @f("engravingConfiguration")
    Object getEngravingConfiguration(Continuation<? super y<ConfigurationEngraving>> continuation);
}
