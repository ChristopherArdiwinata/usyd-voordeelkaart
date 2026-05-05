package com.ovolab.asw.consumer2.network.network.auth;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.network.extension.TokenExtKt;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import gk0.y;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import lk0.a;
import ve0.b0;
import ve0.d0;
import ve0.e0;
import ve0.w;

/* JADX INFO: compiled from: TokenExpiredNetworkInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/TokenExpiredNetworkInterceptor;", "Lve0/w;", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oAuthManager", "Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;", "authenticationHandler", "<init>", "(Lcom/ovolab/asw/consumer2/network/network/OAuthManager;Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;)V", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "token", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "getToken", "()Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "setToken", "(Lcom/ovolab/asw/consumer2/network/model/oauth/Token;)V", "", "ignoreToken", "Z", "getIgnoreToken", "()Z", "setIgnoreToken", "(Z)V", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TokenExpiredNetworkInterceptor implements w {
    private final AuthenticationHandler authenticationHandler;
    private boolean ignoreToken;
    private final OAuthManager oAuthManager;
    private Token token;

    public TokenExpiredNetworkInterceptor(OAuthManager oAuthManager, AuthenticationHandler authenticationHandler) {
        s.i(oAuthManager, "oAuthManager");
        s.i(authenticationHandler, "authenticationHandler");
        this.oAuthManager = oAuthManager;
        this.authenticationHandler = authenticationHandler;
    }

    public final boolean getIgnoreToken() {
        return this.ignoreToken;
    }

    public final Token getToken() {
        return this.token;
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) {
        s.i(chain, "chain");
        b0 request = chain.getRequest();
        Token token = this.token;
        if (this.ignoreToken) {
            return chain.a(request.h().i(ApiManager.HEADER_AUTHORIZATION).b());
        }
        if (token != null && !TokenExtKt.isTokenInvalid(token)) {
            return chain.a(request);
        }
        a.Companion companion = lk0.a.INSTANCE;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Called TokenExpiredNetworkInterceptor isTokenInvalid: ");
        sb2.append(token != null ? Boolean.valueOf(TokenExtKt.isTokenInvalid(token)) : null);
        sb2.append(" tokenInvalidated: ");
        sb2.append(token != null ? Boolean.valueOf(token.getTokenInvalidated()) : null);
        companion.a(sb2.toString(), new Object[0]);
        ResponseApi<? extends Token, ? extends y<? extends Token>> responseApiHandleAuthentication = this.authenticationHandler.handleAuthentication(this.oAuthManager);
        y response = responseApiHandleAuthentication.getResponse();
        Token token2 = this.token;
        if (responseApiHandleAuthentication.isSuccessful() && token2 != null) {
            return chain.a(request.h().i(ApiManager.HEADER_AUTHORIZATION).a(ApiManager.HEADER_AUTHORIZATION, token2.getTokenType() + ' ' + token2.getAccessToken()).b());
        }
        if (response == null) {
            return chain.a(request);
        }
        d0 d0VarI = response.i();
        e0.Companion companion2 = e0.INSTANCE;
        String json = new Gson().toJson(d0VarI.getBody());
        s.h(json, "toJson(...)");
        return new d0.a().g(response.b()).p(d0VarI.getProtocol()).r(request).b(e0.Companion.e(companion2, json, null, 1, null)).m(d0VarI.getMessage()).c();
    }

    public final void setIgnoreToken(boolean z11) {
        this.ignoreToken = z11;
    }

    public final void setToken(Token token) {
        this.token = token;
    }
}
