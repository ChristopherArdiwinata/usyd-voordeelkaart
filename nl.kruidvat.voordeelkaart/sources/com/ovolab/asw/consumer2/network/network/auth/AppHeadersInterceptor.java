package com.ovolab.asw.consumer2.network.network.auth;

import com.adyen.threeds2.R;
import f70.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.b0;
import ve0.d0;
import ve0.w;
import z30.q;

/* JADX INFO: compiled from: AppHeadersInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010BC\u0012:\u0010\u0007\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eRH\u0010\u0007\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/AppHeadersInterceptor;", "Lve0/w;", "Lkotlin/Function3;", "", "Lkotlin/coroutines/Continuation;", "", "", "getHeaders", "<init>", "(Lz30/q;)V", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "Lz30/q;", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AppHeadersInterceptor implements w {
    public static final String ACCEPT_HEADER_KEY = "Accept";
    public static final String ACCEPT_HEADER_VALUE = "application/json";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = AppHeadersInterceptor.class.getSimpleName();
    private final q<String, String, Continuation<? super Map<String, String>>, Object> getHeaders;

    /* JADX INFO: compiled from: AppHeadersInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/AppHeadersInterceptor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "ACCEPT_HEADER_KEY", "ACCEPT_HEADER_VALUE", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return AppHeadersInterceptor.TAG;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppHeadersInterceptor(q<? super String, ? super String, ? super Continuation<? super Map<String, String>>, ? extends Object> qVar) {
        this.getHeaders = qVar;
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) {
        s.i(chain, "chain");
        b0.a aVarH = chain.f().h();
        Map map = (Map) j.b(null, new AppHeadersInterceptor$intercept$newRequest$1$headers$1(this, chain, null), 1, null);
        if (!map.containsKey(ACCEPT_HEADER_KEY)) {
            map.put(ACCEPT_HEADER_KEY, ACCEPT_HEADER_VALUE);
        }
        for (Map.Entry entry : map.entrySet()) {
            aVarH.a((String) entry.getKey(), (String) entry.getValue());
        }
        return chain.a(aVarH.b());
    }
}
