package com.ovolab.asw.consumer2.network.network;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.extension.TokenExtKt;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor;
import com.ovolab.asw.consumer2.network.network.calls.ApiErrorInterceptor;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import com.ovolab.asw.consumer2.network.network.services.ApiContainer;
import com.ovolab.asw.consumer2.network.network.services.ApiFactory;
import com.ovolab.asw.consumer2.network.network.services.Services;
import com.ovolab.asw.consumer2.network.services.OAuthService;
import com.ovolab.asw.consumer2.utils.Credentials;
import com.ovolab.asw.consumer2.utils.SocialCredentials;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.e1;
import f70.k0;
import f70.o0;
import gk0.y;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ve0.b0;
import ve0.d0;
import ve0.e0;
import ve0.w;
import ve0.z;
import x60.r;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: OAuthManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u008b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012&\b\u0002\u0010\u001d\u001a \u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019\u0012<\b\u0002\u0010 \u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0019¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b'\u0010(J2\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0,0+2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0)H\u0086@¢\u0006\u0004\b-\u0010.J0\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0,\u0018\u00010+2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b/\u00100J<\u00104\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0,0+2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00022\b\b\u0002\u00103\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b4\u00105J,\u00106\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0,0+2\b\b\u0002\u00103\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b6\u00107JL\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0,0+2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00022\b\b\u0002\u00103\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b:\u0010;J<\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0,0+2\u0006\u00108\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00022\b\b\u0002\u00103\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b<\u00105J-\u0010=\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b=\u0010>R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010?R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010?R$\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010@R$\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010@R$\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010@R\u001a\u0010\u000f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\bA\u0010BR\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010F\u001a\u0004\bG\u0010HR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\u0018\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010L\u001a\u0004\bM\u0010NR\u001a\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bP\u0010Q\u0012\u0004\bR\u0010SR\u0014\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "", "", "baseUrl", "baseSiteId", "clientId", "clientSecret", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Ll30/j0;", "onTokenChanged", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "onCredentials", "Lcom/ovolab/asw/consumer2/utils/SocialCredentials;", "onSocialCredentials", "encryptedKey", "Landroid/content/Context;", "context", "Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;", "apiManagerType", "", "Lve0/w;", "customNetworkInterceptors", "", "loggingEnabled", "Lkotlin/Function3;", "Lve0/b0;", "Lve0/d0;", "", "onApiCallError", "Lkotlin/coroutines/Continuation;", "", "requestAppHeaders", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz30/l;Lz30/l;Lz30/l;Ljava/lang/String;Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;Ljava/util/List;ZLz30/q;Lz30/q;)V", "Lcom/ovolab/asw/consumer2/network/services/OAuthService;", "getService", "()Lcom/ovolab/asw/consumer2/network/services/OAuthService;", "customInterceptors", "createServices", "(Ljava/lang/String;Ljava/util/List;)V", "Lkotlin/Function0;", "token", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "getRefreshToken", "(Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeToken", "(Lcom/ovolab/asw/consumer2/network/model/oauth/Token;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "username", "password", "force", "getLoggedUserToken", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestToken", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "socialAccessToken", "provider", "getSocialLoggedToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSocialToken", "updateServicesConfig", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "Lz30/l;", "getEncryptedKey$network_appRelease", "()Ljava/lang/String;", "Landroid/content/Context;", "getContext$network_appRelease", "()Landroid/content/Context;", "Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;", "getApiManagerType$network_appRelease", "()Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;", "Ljava/util/List;", "getCustomNetworkInterceptors$network_appRelease", "()Ljava/util/List;", "Z", "getLoggingEnabled$network_appRelease", "()Z", "Lf70/k0;", "dispatcher", "Lf70/k0;", "getDispatcher$annotations", "()V", "Lcom/ovolab/asw/consumer2/network/network/calls/ApiErrorInterceptor;", "apiErrorInterceptor", "Lcom/ovolab/asw/consumer2/network/network/calls/ApiErrorInterceptor;", "Lcom/ovolab/asw/consumer2/network/network/auth/AppHeadersInterceptor;", "appHeadersInterceptor", "Lcom/ovolab/asw/consumer2/network/network/auth/AppHeadersInterceptor;", "Lcom/ovolab/asw/consumer2/network/network/services/ApiContainer;", "apiContainer", "Lcom/ovolab/asw/consumer2/network/network/services/ApiContainer;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OAuthManager {
    private ApiContainer apiContainer;
    private final ApiErrorInterceptor apiErrorInterceptor;
    private final ApiManagerType apiManagerType;
    private final AppHeadersInterceptor appHeadersInterceptor;
    private String baseSiteId;
    private String clientId;
    private String clientSecret;
    private final Context context;
    private final List<w> customNetworkInterceptors;
    private final k0 dispatcher;
    private final String encryptedKey;
    private final boolean loggingEnabled;
    private final z30.l<Credentials, j0> onCredentials;
    private final z30.l<SocialCredentials, j0> onSocialCredentials;
    private final z30.l<Token, j0> onTokenChanged;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.OAuthManager$getGuestToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.network.network.OAuthManager$getGuestToken$2", f = "OAuthManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ boolean $force;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z11, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$force = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y invokeSuspend$lambda$0(OAuthManager oAuthManager) throws IOException {
            z30.l lVar;
            y yVarH = OAuthService.DefaultImpls.getGuestToken$default(oAuthManager.getService(), oAuthManager.clientId, oAuthManager.clientSecret, oAuthManager.baseSiteId, null, 8, null).h();
            if (yVarH.g() && (lVar = oAuthManager.onTokenChanged) != null) {
                lVar.invoke(yVarH.a());
            }
            s.f(yVarH);
            return yVarH;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return OAuthManager.this.new AnonymousClass2(this.$force, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((AnonymousClass2) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Token storedGuestToken = OAuthManagerExtKt.getStoredGuestToken(OAuthManager.this);
            if (storedGuestToken == null || TokenExtKt.isGuestAndExpired(storedGuestToken) || this.$force) {
                final OAuthManager oAuthManager = OAuthManager.this;
                return NetworkCallsKt.callNetworkSync(new z30.a() { // from class: com.ovolab.asw.consumer2.network.network.g
                    @Override // z30.a
                    public final Object invoke() {
                        return OAuthManager.AnonymousClass2.invokeSuspend$lambda$0(oAuthManager);
                    }
                });
            }
            ResponseApi responseApi = new ResponseApi();
            responseApi.setResponse(y.k(OAuthManagerExtKt.getStoredToken(OAuthManager.this)));
            return responseApi;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.OAuthManager$getLoggedUserToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.network.network.OAuthManager$getLoggedUserToken$2", f = "OAuthManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class C14442 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ boolean $force;
        final /* synthetic */ String $password;
        final /* synthetic */ String $username;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14442(boolean z11, String str, String str2, Continuation<? super C14442> continuation) {
            super(2, continuation);
            this.$force = z11;
            this.$username = str;
            this.$password = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y invokeSuspend$lambda$0(OAuthManager oAuthManager, String str, String str2) throws IOException {
            y yVarH = OAuthService.DefaultImpls.getLoggedUserToken$default(oAuthManager.getService(), oAuthManager.clientId, oAuthManager.clientSecret, str, str2, oAuthManager.baseSiteId, null, 32, null).h();
            if (yVarH.g()) {
                z30.l lVar = oAuthManager.onCredentials;
                if (lVar != null) {
                    lVar.invoke(new Credentials(str, str2));
                }
                z30.l lVar2 = oAuthManager.onTokenChanged;
                if (lVar2 != null) {
                    lVar2.invoke(yVarH.a());
                }
            }
            s.f(yVarH);
            return yVarH;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return OAuthManager.this.new C14442(this.$force, this.$username, this.$password, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((C14442) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Token storedToken = OAuthManagerExtKt.getStoredToken(OAuthManager.this);
            if (storedToken != null && !TokenExtKt.isTokenInvalid(storedToken) && !TokenExtKt.isGuestToken(storedToken) && !this.$force) {
                ResponseApi responseApi = new ResponseApi();
                responseApi.setResponse(y.k(storedToken));
                return responseApi;
            }
            final OAuthManager oAuthManager = OAuthManager.this;
            final String str = this.$username;
            final String str2 = this.$password;
            return NetworkCallsKt.callNetworkSync(new z30.a() { // from class: com.ovolab.asw.consumer2.network.network.h
                @Override // z30.a
                public final Object invoke() {
                    return OAuthManager.C14442.invokeSuspend$lambda$0(oAuthManager, str, str2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.OAuthManager$getRefreshToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.network.network.OAuthManager$getRefreshToken$2", f = "OAuthManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class C14452 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ z30.a<Token> $token;
        int label;
        final /* synthetic */ OAuthManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14452(z30.a<Token> aVar, OAuthManager oAuthManager, Continuation<? super C14452> continuation) {
            super(2, continuation);
            this.$token = aVar;
            this.this$0 = oAuthManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y invokeSuspend$lambda$0(OAuthManager oAuthManager, Token token) throws IOException {
            z30.l lVar;
            y yVarH = OAuthService.DefaultImpls.getRefreshToken$default(oAuthManager.getService(), oAuthManager.clientId, oAuthManager.clientSecret, token.getRefreshToken(), oAuthManager.baseSiteId, null, 16, null).h();
            if (yVarH.g()) {
                z30.l lVar2 = oAuthManager.onTokenChanged;
                if (lVar2 != null) {
                    lVar2.invoke(yVarH.a());
                }
            } else {
                int iB = yVarH.b();
                if (400 <= iB && iB < 600 && (lVar = oAuthManager.onTokenChanged) != null) {
                    lVar.invoke(null);
                }
            }
            s.f(yVarH);
            return yVarH;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C14452(this.$token, this.this$0, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((C14452) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String refreshToken;
            q30.b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            final Token tokenInvoke = this.$token.invoke();
            if (tokenInvoke == null || (refreshToken = tokenInvoke.getRefreshToken()) == null || r.q0(refreshToken)) {
                ResponseApi responseApi = new ResponseApi();
                responseApi.setResponse(y.c(40404, e0.Companion.e(e0.INSTANCE, "Token for refresh was null", null, 1, null)));
                return responseApi;
            }
            if (TokenExtKt.isUserAndExpired(tokenInvoke)) {
                final OAuthManager oAuthManager = this.this$0;
                return NetworkCallsKt.callNetworkSync(new z30.a() { // from class: com.ovolab.asw.consumer2.network.network.i
                    @Override // z30.a
                    public final Object invoke() {
                        return OAuthManager.C14452.invokeSuspend$lambda$0(oAuthManager, tokenInvoke);
                    }
                });
            }
            ResponseApi responseApi2 = new ResponseApi();
            responseApi2.setResponse(y.k(OAuthManagerExtKt.getStoredToken(this.this$0)));
            return responseApi2;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.OAuthManager$getSocialLoggedToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.network.network.OAuthManager$getSocialLoggedToken$2", f = "OAuthManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class C14462 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ boolean $force;
        final /* synthetic */ String $password;
        final /* synthetic */ String $provider;
        final /* synthetic */ String $socialAccessToken;
        final /* synthetic */ String $username;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14462(boolean z11, String str, String str2, String str3, String str4, Continuation<? super C14462> continuation) {
            super(2, continuation);
            this.$force = z11;
            this.$username = str;
            this.$password = str2;
            this.$provider = str3;
            this.$socialAccessToken = str4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y invokeSuspend$lambda$0(OAuthManager oAuthManager, String str, String str2, String str3, String str4) throws IOException {
            y yVarH = OAuthService.DefaultImpls.getSocialLoggedUserToken$default(oAuthManager.getService(), oAuthManager.clientId, oAuthManager.clientSecret, str, str2, oAuthManager.baseSiteId, str3, str4, null, 128, null).h();
            if (yVarH.g()) {
                z30.l lVar = oAuthManager.onSocialCredentials;
                if (lVar != null) {
                    lVar.invoke(new SocialCredentials(str4, str3));
                }
                z30.l lVar2 = oAuthManager.onTokenChanged;
                if (lVar2 != null) {
                    lVar2.invoke(yVarH.a());
                }
            }
            s.f(yVarH);
            return yVarH;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return OAuthManager.this.new C14462(this.$force, this.$username, this.$password, this.$provider, this.$socialAccessToken, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((C14462) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Token storedToken = OAuthManagerExtKt.getStoredToken(OAuthManager.this);
            if (storedToken != null && !TokenExtKt.isTokenInvalid(storedToken) && !TokenExtKt.isGuestToken(storedToken) && !this.$force) {
                ResponseApi responseApi = new ResponseApi();
                responseApi.setResponse(y.k(storedToken));
                return responseApi;
            }
            final OAuthManager oAuthManager = OAuthManager.this;
            final String str = this.$username;
            final String str2 = this.$password;
            final String str3 = this.$provider;
            final String str4 = this.$socialAccessToken;
            return NetworkCallsKt.callNetworkSync(new z30.a() { // from class: com.ovolab.asw.consumer2.network.network.j
                @Override // z30.a
                public final Object invoke() {
                    return OAuthManager.C14462.invokeSuspend$lambda$0(oAuthManager, str, str2, str3, str4);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.OAuthManager$getSocialToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.network.network.OAuthManager$getSocialToken$2", f = "OAuthManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class C14472 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ boolean $force;
        final /* synthetic */ String $provider;
        final /* synthetic */ String $socialAccessToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14472(boolean z11, String str, String str2, Continuation<? super C14472> continuation) {
            super(2, continuation);
            this.$force = z11;
            this.$provider = str;
            this.$socialAccessToken = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y invokeSuspend$lambda$0(OAuthManager oAuthManager, String str, String str2) throws IOException {
            y yVarH = OAuthService.DefaultImpls.getSocialAutoLoggedUserToken$default(oAuthManager.getService(), oAuthManager.clientId, oAuthManager.clientSecret, oAuthManager.baseSiteId, str, str2, null, 32, null).h();
            if (yVarH.g()) {
                z30.l lVar = oAuthManager.onSocialCredentials;
                if (lVar != null) {
                    lVar.invoke(new SocialCredentials(str2, str));
                }
                z30.l lVar2 = oAuthManager.onTokenChanged;
                if (lVar2 != null) {
                    lVar2.invoke(yVarH.a());
                }
            }
            s.f(yVarH);
            return yVarH;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return OAuthManager.this.new C14472(this.$force, this.$provider, this.$socialAccessToken, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((C14472) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Token storedToken = OAuthManagerExtKt.getStoredToken(OAuthManager.this);
            if (storedToken != null && !TokenExtKt.isTokenInvalid(storedToken) && !TokenExtKt.isGuestToken(storedToken) && !this.$force) {
                ResponseApi responseApi = new ResponseApi();
                responseApi.setResponse(y.k(storedToken));
                return responseApi;
            }
            final OAuthManager oAuthManager = OAuthManager.this;
            final String str = this.$provider;
            final String str2 = this.$socialAccessToken;
            return NetworkCallsKt.callNetworkSync(new z30.a() { // from class: com.ovolab.asw.consumer2.network.network.k
                @Override // z30.a
                public final Object invoke() {
                    return OAuthManager.C14472.invokeSuspend$lambda$0(oAuthManager, str, str2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.OAuthManager$revokeToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.network.network.OAuthManager$revokeToken$2", f = "OAuthManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u001c\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Ll30/j0;", "kotlin.jvm.PlatformType", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class C14482 extends m implements p<o0, Continuation<? super ResponseApi<j0, y<j0>>>, Object> {
        final /* synthetic */ String $accessToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14482(String str, Continuation<? super C14482> continuation) {
            super(2, continuation);
            this.$accessToken = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y invokeSuspend$lambda$0(OAuthManager oAuthManager, String str) throws IOException {
            y yVarH = OAuthService.DefaultImpls.revokeToken$default(oAuthManager.getService(), oAuthManager.baseSiteId, oAuthManager.clientId, oAuthManager.clientSecret, str, null, 16, null).h();
            s.f(yVarH);
            return yVarH;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return OAuthManager.this.new C14482(this.$accessToken, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
            return ((C14482) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            final OAuthManager oAuthManager = OAuthManager.this;
            final String str = this.$accessToken;
            return NetworkCallsKt.callNetworkSync(new z30.a() { // from class: com.ovolab.asw.consumer2.network.network.l
                @Override // z30.a
                public final Object invoke() {
                    return OAuthManager.C14482.invokeSuspend$lambda$0(oAuthManager, str);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OAuthManager(String baseUrl, String baseSiteId, String clientId, String clientSecret, z30.l<? super Token, j0> lVar, z30.l<? super Credentials, j0> lVar2, z30.l<? super SocialCredentials, j0> lVar3, String encryptedKey, Context context, ApiManagerType apiManagerType, List<? extends w> customNetworkInterceptors, boolean z11, q<? super b0, ? super d0, ? super Throwable, j0> qVar, q<? super String, ? super String, ? super Continuation<? super Map<String, String>>, ? extends Object> qVar2) {
        s.i(baseUrl, "baseUrl");
        s.i(baseSiteId, "baseSiteId");
        s.i(clientId, "clientId");
        s.i(clientSecret, "clientSecret");
        s.i(encryptedKey, "encryptedKey");
        s.i(context, "context");
        s.i(apiManagerType, "apiManagerType");
        s.i(customNetworkInterceptors, "customNetworkInterceptors");
        this.baseSiteId = baseSiteId;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.onTokenChanged = lVar;
        this.onCredentials = lVar2;
        this.onSocialCredentials = lVar3;
        this.encryptedKey = encryptedKey;
        this.context = context;
        this.apiManagerType = apiManagerType;
        this.customNetworkInterceptors = customNetworkInterceptors;
        this.loggingEnabled = z11;
        this.dispatcher = k0.W1(e1.a(), 1, null, 2, null);
        this.apiErrorInterceptor = new ApiErrorInterceptor(qVar);
        this.appHeadersInterceptor = new AppHeadersInterceptor(qVar2);
        createServices(baseUrl, customNetworkInterceptors);
    }

    private final void createServices(String baseUrl, List<? extends w> customInterceptors) {
        this.apiContainer = ApiFactory.createServices$default(ApiFactory.INSTANCE, baseUrl, u.e(Services.INSTANCE.getOAUTH_SERVICE()), new z30.l() { // from class: com.ovolab.asw.consumer2.network.network.f
            @Override // z30.l
            public final Object invoke(Object obj) {
                return OAuthManager.createServices$lambda$0(this.f21458a, (z.a) obj);
            }
        }, null, customInterceptors, this.loggingEnabled, 8, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void createServices$default(OAuthManager oAuthManager, String str, List list, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list = u.n();
        }
        oAuthManager.createServices(str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 createServices$lambda$0(OAuthManager oAuthManager, z.a builder) {
        s.i(builder, "builder");
        builder.a(oAuthManager.apiErrorInterceptor);
        builder.a(oAuthManager.appHeadersInterceptor);
        return j0.f45804a;
    }

    public static /* synthetic */ Object getGuestToken$default(OAuthManager oAuthManager, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return oAuthManager.getGuestToken(z11, continuation);
    }

    public static /* synthetic */ Object getLoggedUserToken$default(OAuthManager oAuthManager, String str, String str2, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return oAuthManager.getLoggedUserToken(str, str2, z11, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OAuthService getService() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getOAUTH_SERVICE());
        if (obj != null) {
            return (OAuthService) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.OAuthService");
    }

    public static /* synthetic */ Object getSocialLoggedToken$default(OAuthManager oAuthManager, String str, String str2, String str3, String str4, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return oAuthManager.getSocialLoggedToken(str, str2, str3, str4, z11, continuation);
    }

    public static /* synthetic */ Object getSocialToken$default(OAuthManager oAuthManager, String str, String str2, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return oAuthManager.getSocialToken(str, str2, z11, continuation);
    }

    public static /* synthetic */ Object revokeToken$default(OAuthManager oAuthManager, Token token, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            token = OAuthManagerExtKt.getStoredToken(oAuthManager);
        }
        return oAuthManager.revokeToken(token, continuation);
    }

    /* JADX INFO: renamed from: getApiManagerType$network_appRelease, reason: from getter */
    public final ApiManagerType getApiManagerType() {
        return this.apiManagerType;
    }

    /* JADX INFO: renamed from: getContext$network_appRelease, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final List<w> getCustomNetworkInterceptors$network_appRelease() {
        return this.customNetworkInterceptors;
    }

    /* JADX INFO: renamed from: getEncryptedKey$network_appRelease, reason: from getter */
    public final String getEncryptedKey() {
        return this.encryptedKey;
    }

    public final Object getGuestToken(boolean z11, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
        return f70.i.g(this.dispatcher, new AnonymousClass2(z11, null), continuation);
    }

    public final Object getLoggedUserToken(String str, String str2, boolean z11, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
        return f70.i.g(this.dispatcher, new C14442(z11, str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: getLoggingEnabled$network_appRelease, reason: from getter */
    public final boolean getLoggingEnabled() {
        return this.loggingEnabled;
    }

    public final Object getRefreshToken(z30.a<Token> aVar, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
        return f70.i.g(this.dispatcher, new C14452(aVar, this, null), continuation);
    }

    public final Object getSocialLoggedToken(String str, String str2, String str3, String str4, boolean z11, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
        return f70.i.g(this.dispatcher, new C14462(z11, str, str2, str4, str3, null), continuation);
    }

    public final Object getSocialToken(String str, String str2, boolean z11, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
        return f70.i.g(this.dispatcher, new C14472(z11, str2, str, null), continuation);
    }

    public final Object revokeToken(Token token, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        String accessToken;
        if (token == null || (accessToken = token.getAccessToken()) == null) {
            return null;
        }
        return f70.i.g(this.dispatcher, new C14482(accessToken, null), continuation);
    }

    public final void updateServicesConfig(String baseUrl, String baseSiteId, String clientId, String clientSecret) {
        s.i(baseUrl, "baseUrl");
        s.i(baseSiteId, "baseSiteId");
        s.i(clientId, "clientId");
        s.i(clientSecret, "clientSecret");
        this.baseSiteId = baseSiteId;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        createServices(baseUrl, this.customNetworkInterceptors);
    }

    private static /* synthetic */ void getDispatcher$annotations() {
    }

    public /* synthetic */ OAuthManager(String str, String str2, String str3, String str4, z30.l lVar, z30.l lVar2, z30.l lVar3, String str5, Context context, ApiManagerType apiManagerType, List list, boolean z11, q qVar, q qVar2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i11 & 16) != 0 ? null : lVar, (i11 & 32) != 0 ? null : lVar2, (i11 & 64) != 0 ? null : lVar3, str5, context, apiManagerType, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? u.n() : list, z11, (i11 & 4096) != 0 ? null : qVar, (i11 & 8192) != 0 ? null : qVar2);
    }
}
