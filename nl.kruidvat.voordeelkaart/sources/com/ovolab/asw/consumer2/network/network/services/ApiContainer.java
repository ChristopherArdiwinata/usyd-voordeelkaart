package com.ovolab.asw.consumer2.network.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.services.Services;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ApiContainer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B3\u0012*\u0010\u0002\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u0001`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u0002H\u000b\"\u0006\b\u0000\u0010\u000b\u0018\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0004H\u0086\b¢\u0006\u0002\u0010\rR5\u0010\u0002\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/services/ApiContainer;", "", "services", "Ljava/util/HashMap;", "Lcom/ovolab/asw/consumer2/network/network/services/Services$ServiceType;", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/util/HashMap;)V", "getServices", "()Ljava/util/HashMap;", "getService", "T", "serviceType", "(Lcom/ovolab/asw/consumer2/network/network/services/Services$ServiceType;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ApiContainer {
    private final HashMap<Services.ServiceType<?>, Object> services;

    public ApiContainer(HashMap<Services.ServiceType<?>, Object> services) {
        s.i(services, "services");
        this.services = services;
    }

    public final /* synthetic */ <T> T getService(Services.ServiceType<T> serviceType) {
        s.i(serviceType, "serviceType");
        T t11 = (T) getServices().get(serviceType);
        s.n(1, "T");
        return t11;
    }

    public final HashMap<Services.ServiceType<?>, Object> getServices() {
        return this.services;
    }
}
