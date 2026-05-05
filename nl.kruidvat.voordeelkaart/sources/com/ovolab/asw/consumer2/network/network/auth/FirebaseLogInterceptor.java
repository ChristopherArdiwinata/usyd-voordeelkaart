package com.ovolab.asw.consumer2.network.network.auth;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.d0;
import ve0.w;

/* JADX INFO: compiled from: FirebaseLogInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/FirebaseLogInterceptor;", "Lve0/w;", "<init>", "()V", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FirebaseLogInterceptor implements w {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = FirebaseLogInterceptor.class.getSimpleName();

    /* JADX INFO: compiled from: FirebaseLogInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/FirebaseLogInterceptor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return FirebaseLogInterceptor.TAG;
        }

        private Companion() {
        }
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) {
        s.i(chain, "chain");
        com.google.firebase.crashlytics.a.b().d("ASWCONSUMER2 API CALL - METHOD: " + chain.getRequest().getMethod() + " - URL: " + chain.getRequest().getUrl().getHost() + chain.getRequest().getUrl().d());
        return chain.a(chain.getRequest());
    }
}
