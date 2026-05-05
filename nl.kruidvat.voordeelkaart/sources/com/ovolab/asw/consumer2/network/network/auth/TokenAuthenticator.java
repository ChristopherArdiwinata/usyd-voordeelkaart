package com.ovolab.asw.consumer2.network.network.auth;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.extension.TokenExtKt;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.network.ApiManagerType;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.utils.StorageManager;
import f70.j;
import f70.o0;
import gk0.y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import ve0.b;
import ve0.b0;
import ve0.d0;
import ve0.f0;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: TokenAuthenticator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 /2\u00020\u0001:\u0001/Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012:\u0010\u000b\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0006\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cRH\u0010\u000b\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\"\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/TokenAuthenticator;", "Lve0/b;", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oAuthManager", "Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;", "authenticationHandler", "Lkotlin/Function3;", "", "Lkotlin/coroutines/Continuation;", "", "", "getHeaders", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Ll30/j0;", "onInvalidateToken", "<init>", "(Lcom/ovolab/asw/consumer2/network/network/OAuthManager;Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;Lz30/q;Lz30/l;)V", "invalidateToken", "()V", "Lve0/f0;", "route", "Lve0/d0;", "response", "Lve0/b0;", "authenticate", "(Lve0/f0;Lve0/d0;)Lve0/b0;", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;", "Lz30/q;", "Lz30/l;", "", "ignoreToken", "Z", "getIgnoreToken", "()Z", "setIgnoreToken", "(Z)V", "token", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "getToken", "()Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "setToken", "(Lcom/ovolab/asw/consumer2/network/model/oauth/Token;)V", "", "retryCount", "I", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TokenAuthenticator implements b {
    public static final int MAX_ATTEMPTS = 3;
    private final AuthenticationHandler authenticationHandler;
    private final q<String, String, Continuation<? super Map<String, String>>, Object> getHeaders;
    private boolean ignoreToken;
    private final OAuthManager oAuthManager;
    private final l<Token, j0> onInvalidateToken;
    private int retryCount;
    private Token token;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = TokenAuthenticator.class.getSimpleName();

    /* JADX INFO: compiled from: TokenAuthenticator.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/TokenAuthenticator$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "MAX_ATTEMPTS", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return TokenAuthenticator.TAG;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TokenAuthenticator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiManagerType.values().length];
            try {
                iArr[ApiManagerType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiManagerType.GUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.auth.TokenAuthenticator$authenticate$1, reason: invalid class name */
    /* JADX INFO: compiled from: TokenAuthenticator.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.auth.TokenAuthenticator$authenticate$1", f = "TokenAuthenticator.kt", l = {39}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lve0/b0;", "<anonymous>", "(Lf70/o0;)Lve0/b0;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass1 extends m implements p<o0, Continuation<? super b0>, Object> {
        final /* synthetic */ d0 $response;
        final /* synthetic */ Token $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(d0 d0Var, Token token, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = d0Var;
            this.$token = token;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return TokenAuthenticator.this.new AnonymousClass1(this.$response, this.$token, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super b0> continuation) {
            return ((AnonymousClass1) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0093 A[LOOP:0: B:18:0x008d->B:20:0x0093, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                l30.v.b(r5)
                goto L43
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                l30.v.b(r5)
                com.ovolab.asw.consumer2.network.network.auth.TokenAuthenticator r5 = com.ovolab.asw.consumer2.network.network.auth.TokenAuthenticator.this
                z30.q r5 = com.ovolab.asw.consumer2.network.network.auth.TokenAuthenticator.access$getGetHeaders$p(r5)
                if (r5 == 0) goto L46
                ve0.d0 r1 = r4.$response
                ve0.b0 r1 = r1.getRequest()
                ve0.v r1 = r1.getUrl()
                java.lang.String r1 = r1.getUrl()
                ve0.d0 r3 = r4.$response
                ve0.b0 r3 = r3.getRequest()
                java.lang.String r3 = r3.getMethod()
                r4.label = r2
                java.lang.Object r5 = r5.invoke(r1, r3, r4)
                if (r5 != r0) goto L43
                return r0
            L43:
                java.util.Map r5 = (java.util.Map) r5
                goto L47
            L46:
                r5 = 0
            L47:
                if (r5 != 0) goto L4d
                java.util.Map r5 = kotlin.collections.r0.i()
            L4d:
                java.util.Map r5 = kotlin.collections.r0.w(r5)
                ve0.d0 r0 = r4.$response
                ve0.b0 r0 = r0.getRequest()
                ve0.b0$a r0 = r0.h()
                java.lang.String r1 = "Authorization"
                ve0.b0$a r0 = r0.i(r1)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                com.ovolab.asw.consumer2.network.model.oauth.Token r3 = r4.$token
                java.lang.String r3 = r3.getTokenType()
                r2.append(r3)
                r3 = 32
                r2.append(r3)
                com.ovolab.asw.consumer2.network.model.oauth.Token r3 = r4.$token
                java.lang.String r3 = r3.getAccessToken()
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                ve0.b0$a r0 = r0.a(r1, r2)
                java.util.Set r5 = r5.entrySet()
                java.util.Iterator r5 = r5.iterator()
            L8d:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto Lb3
                java.lang.Object r1 = r5.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r2 = r1.getKey()
                java.lang.String r2 = (java.lang.String) r2
                ve0.b0$a r2 = r0.i(r2)
                java.lang.Object r3 = r1.getKey()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                r2.a(r3, r1)
                goto L8d
            Lb3:
                ve0.b0 r5 = r0.b()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.auth.TokenAuthenticator.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TokenAuthenticator(OAuthManager oAuthManager, AuthenticationHandler authenticationHandler, q<? super String, ? super String, ? super Continuation<? super Map<String, String>>, ? extends Object> qVar, l<? super Token, j0> onInvalidateToken) {
        s.i(oAuthManager, "oAuthManager");
        s.i(authenticationHandler, "authenticationHandler");
        s.i(onInvalidateToken, "onInvalidateToken");
        this.oAuthManager = oAuthManager;
        this.authenticationHandler = authenticationHandler;
        this.getHeaders = qVar;
        this.onInvalidateToken = onInvalidateToken;
    }

    private final void invalidateToken() {
        Token token = this.token;
        if (token != null) {
            token.setTokenInvalidated(true);
        }
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.oAuthManager.getApiManagerType().ordinal()];
        if (i11 == 1) {
            StorageManager.INSTANCE.saveToken(this.oAuthManager.getContext(), this.token);
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            StorageManager.INSTANCE.saveGuestToken(this.oAuthManager.getContext(), this.token);
        }
        this.onInvalidateToken.invoke(this.token);
    }

    @Override // ve0.b
    public b0 authenticate(f0 route, d0 response) {
        d0 d0VarI;
        s.i(response, "response");
        if (this.ignoreToken) {
            return response.getRequest();
        }
        int i11 = this.retryCount;
        if (i11 >= 3) {
            this.retryCount = 0;
            return null;
        }
        this.retryCount = i11 + 1;
        Token token = this.token;
        if (token != null && !TokenExtKt.isTokenInvalid(token)) {
            invalidateToken();
        }
        ResponseApi<? extends Token, ? extends y<? extends Token>> responseApiHandleAuthentication = this.authenticationHandler.handleAuthentication(this.oAuthManager);
        Token token2 = this.token;
        if (responseApiHandleAuthentication.isSuccessful() && token2 != null) {
            return (b0) j.b(null, new AnonymousClass1(response, token2, null), 1, null);
        }
        if (this.retryCount != 3) {
            return response.getRequest().h().b();
        }
        y response2 = responseApiHandleAuthentication.getResponse();
        if (response2 == null || (d0VarI = response2.i()) == null) {
            return null;
        }
        return d0VarI.getRequest();
    }

    public final boolean getIgnoreToken() {
        return this.ignoreToken;
    }

    public final Token getToken() {
        return this.token;
    }

    public final void setIgnoreToken(boolean z11) {
        this.ignoreToken = z11;
    }

    public final void setToken(Token token) {
        this.token = token;
    }
}
