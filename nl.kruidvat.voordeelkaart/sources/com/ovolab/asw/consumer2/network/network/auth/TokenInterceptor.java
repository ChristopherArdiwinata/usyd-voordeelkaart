package com.ovolab.asw.consumer2.network.network.auth;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.b0;
import ve0.d0;
import ve0.w;

/* JADX INFO: compiled from: TokenInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/TokenInterceptor;", "Lve0/w;", "<init>", "()V", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "token", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "getToken", "()Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "setToken", "(Lcom/ovolab/asw/consumer2/network/model/oauth/Token;)V", "", "ignoreToken", "Z", "getIgnoreToken", "()Z", "setIgnoreToken", "(Z)V", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TokenInterceptor implements w {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = TokenInterceptor.class.getSimpleName();
    private boolean ignoreToken;
    private Token token;

    /* JADX INFO: compiled from: TokenInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/TokenInterceptor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return TokenInterceptor.TAG;
        }

        private Companion() {
        }
    }

    public final boolean getIgnoreToken() {
        return this.ignoreToken;
    }

    public final Token getToken() {
        return this.token;
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) {
        b0 b0VarF;
        s.i(chain, "chain");
        Token token = this.token;
        if (this.ignoreToken) {
            b0VarF = chain.f().h().i(ApiManager.HEADER_AUTHORIZATION).b();
        } else if (token != null) {
            b0VarF = chain.f().h().a(ApiManager.HEADER_AUTHORIZATION, token.getTokenType() + ' ' + token.getAccessToken()).b();
        } else {
            b0VarF = chain.f();
        }
        return chain.a(b0VarF);
    }

    public final void setIgnoreToken(boolean z11) {
        this.ignoreToken = z11;
    }

    public final void setToken(Token token) {
        this.token = token;
    }
}
