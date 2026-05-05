package com.ovolab.asw.consumer2.app;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.app.ConsumerApp;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConsumerAppCompanion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\u0006\u001a\u00028\u0000¢\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/app/ConsumerAppCompanion;", "T", "Lcom/ovolab/asw/consumer2/app/ConsumerApp;", "", "<init>", "()V", "get", "()Lcom/ovolab/asw/consumer2/app/ConsumerApp;", "getApis", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "getGuestApis", "getOauth", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "getGuestOauth", "getUser", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class ConsumerAppCompanion<T extends ConsumerApp> {
    public final T get() {
        T t11 = (T) ConsumerApp.INSTANCE.getInstance();
        kotlin.jvm.internal.s.g(t11, "null cannot be cast to non-null type T of com.ovolab.asw.consumer2.app.ConsumerAppCompanion");
        return t11;
    }

    public final ApiManager getApis() {
        return get().getApiServices();
    }

    public final ApiManager getGuestApis() {
        return get().getGuestApiServices();
    }

    public final OAuthManager getGuestOauth() {
        return get().getGuestOauthManager();
    }

    public final OAuthManager getOauth() {
        return get().getOauthManager();
    }

    public final User getUser() {
        return get().getUser().e();
    }
}
