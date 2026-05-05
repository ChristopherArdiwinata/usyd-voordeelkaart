package com.ovolab.asw.consumer2.app;

import com.adyen.threeds2.R;
import com.google.gson.TypeAdapterFactory;
import com.ovolab.asw.consumer2.lang.locale.SupportedEnvironment;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.utils.Credentials;
import com.ovolab.asw.consumer2.utils.SocialCredentials;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConsumerApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009f\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004R\u001a\u0010\u0014\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0010R\u001a\u0010\u001e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0004R \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0004R\u001a\u0010'\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\u0015\u001a\u0004\b(\u0010\u0010R\u001a\u0010)\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010\u0015\u001a\u0004\b*\u0010\u0010R8\u0010/\u001a \u0012\u0004\u0012\u00020,\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0004\u0012\u00020\u0007\u0018\u00010+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102RN\u00106\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0403\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u00010+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00100\u001a\u0004\b7\u00102RN\u00108\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0403\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u00010+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u00102R<\u0010>\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020<\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0=\u0018\u00010;\u0012\u0004\u0012\u00020\u0007\u0018\u00010:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR<\u0010B\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020<\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0=\u0018\u00010;\u0012\u0004\u0012\u00020\u0007\u0018\u00010:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010AR(\u0010E\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010D\u0012\u0004\u0012\u00020\u00070:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010?\u001a\u0004\bF\u0010AR(\u0010H\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010G\u0012\u0004\u0012\u00020\u00070:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010?\u001a\u0004\bI\u0010AR(\u0010K\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020\u00070:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010?\u001a\u0004\bL\u0010AR \u0010N\u001a\b\u0012\u0004\u0012\u00020\u00070M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR(\u0010R\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010<\u0012\u0004\u0012\u00020\u00070:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010?\u001a\u0004\bS\u0010AR \u0010T\u001a\b\u0012\u0004\u0012\u00020\u00070M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010QR(\u0010V\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010<\u0012\u0004\u0012\u00020\u00070:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010?\u001a\u0004\bW\u0010AR\"\u0010Y\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010 8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bY\u0010\"\u001a\u0004\bZ\u0010$R\u001a\u0010[\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b[\u0010\u0012\u001a\u0004\b\\\u0010\u0004R \u0010^\u001a\b\u0012\u0004\u0012\u00020]0 8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b^\u0010\"\u001a\u0004\b_\u0010$¨\u0006`"}, d2 = {"com/ovolab/asw/consumer2/app/ConsumerApp$consumer$2$1", "Lcom/ovolab/asw/consumer2/app/Consumer;", "", "getSandbox", "()Z", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "supportedEnvironment", "Ll30/j0;", "onEnvironmentChanged", "(Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;)V", "onVersionConfigurationLoadCompleted", "()V", "onConfigurationLoadCompleted", "onConfigurationReadable", "", "getConfigPrefixKey", "()Ljava/lang/String;", "useLang", "Z", "getUseLang", "encryptedKey", "Ljava/lang/String;", "getEncryptedKey", "", "buildVersion", "I", "getBuildVersion", "()I", "buildName", "getBuildName", "enableAppCheck", "getEnableAppCheck", "", "supportedLanguage", "Ljava/util/List;", "getSupportedLanguage", "()Ljava/util/List;", "loggingEnabled", "getLoggingEnabled", "localConfigPath", "getLocalConfigPath", "userAgent", "getUserAgent", "Lkotlin/Function3;", "Lve0/b0;", "Lve0/d0;", "", "onApiCallError", "Lz30/q;", "getOnApiCallError", "()Lz30/q;", "Lkotlin/coroutines/Continuation;", "", "", "requestOAuthAppHeaders", "getRequestOAuthAppHeaders", "requestApiAppHeaders", "getRequestApiAppHeaders", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "onLoginWithCredentials", "Lz30/l;", "getOnLoginWithCredentials", "()Lz30/l;", "onLoginWithSocialCredentials", "getOnLoginWithSocialCredentials", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "onCredentials", "getOnCredentials", "Lcom/ovolab/asw/consumer2/utils/SocialCredentials;", "onSocialCredentials", "getOnSocialCredentials", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "onUserUpdated", "getOnUserUpdated", "Lkotlin/Function0;", "onInvalidateToken", "Lz30/a;", "getOnInvalidateToken", "()Lz30/a;", "onGuestTokenChanged", "getOnGuestTokenChanged", "onInvalidateGuestToken", "getOnInvalidateGuestToken", "onTokenChanged", "getOnTokenChanged", "Lcom/google/gson/TypeAdapterFactory;", "applicationTypeAdapters", "getApplicationTypeAdapters", "getPersistedEnvironment", "getGetPersistedEnvironment", "Lve0/w;", "customNetworkInterceptors", "getCustomNetworkInterceptors", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ConsumerApp$consumer$2$1 extends Consumer {
    private final List<TypeAdapterFactory> applicationTypeAdapters;
    private final String buildName;
    private final int buildVersion;
    private final List<ve0.w> customNetworkInterceptors;
    private final boolean enableAppCheck;
    private final String encryptedKey;
    private final boolean getPersistedEnvironment;
    private final String localConfigPath;
    private final boolean loggingEnabled;
    private final z30.q<ve0.b0, ve0.d0, Throwable, l30.j0> onApiCallError;
    private final z30.l<Credentials, l30.j0> onCredentials;
    private final z30.l<Token, l30.j0> onGuestTokenChanged;
    private final z30.a<l30.j0> onInvalidateGuestToken;
    private final z30.a<l30.j0> onInvalidateToken;
    private final z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> onLoginWithCredentials;
    private final z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> onLoginWithSocialCredentials;
    private final z30.l<SocialCredentials, l30.j0> onSocialCredentials;
    private final z30.l<Token, l30.j0> onTokenChanged;
    private final z30.l<User, l30.j0> onUserUpdated;
    private final z30.q<String, String, Continuation<? super Map<String, String>>, Object> requestApiAppHeaders;
    private final z30.q<String, String, Continuation<? super Map<String, String>>, Object> requestOAuthAppHeaders;
    private final List<SupportedEnvironment> supportedLanguage;
    final /* synthetic */ ConsumerApp this$0;
    private final boolean useLang;
    private final String userAgent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConsumerApp$consumer$2$1(final ConsumerApp consumerApp) {
        super(consumerApp);
        this.this$0 = consumerApp;
        this.useLang = consumerApp.getUseLang();
        this.encryptedKey = consumerApp.getEncryptedKey();
        this.buildVersion = consumerApp.getBuildVersion();
        this.buildName = consumerApp.getBuildName();
        this.enableAppCheck = consumerApp.getEnableAppCheck();
        this.supportedLanguage = consumerApp.getSupportedLanguage();
        this.loggingEnabled = consumerApp.getLoggingEnabled();
        this.localConfigPath = consumerApp.getLocalConfigPath();
        this.userAgent = consumerApp.getUserAgent();
        this.onApiCallError = consumerApp.getOnApiCallError();
        this.requestOAuthAppHeaders = consumerApp.getRequestOAuthAppHeaders();
        this.requestApiAppHeaders = consumerApp.getRequestApiAppHeaders();
        this.onLoginWithCredentials = consumerApp.getOnLoginWithCredentials();
        this.onLoginWithSocialCredentials = consumerApp.getOnLoginWithSocialCredentials();
        this.onCredentials = new z30.l() { // from class: com.ovolab.asw.consumer2.app.m0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp$consumer$2$1.onCredentials$lambda$0(this.f21306a, consumerApp, (Credentials) obj);
            }
        };
        this.onSocialCredentials = new z30.l() { // from class: com.ovolab.asw.consumer2.app.n0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp$consumer$2$1.onSocialCredentials$lambda$1(this.f21309a, consumerApp, (SocialCredentials) obj);
            }
        };
        this.onUserUpdated = new z30.l() { // from class: com.ovolab.asw.consumer2.app.o0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp$consumer$2$1.onUserUpdated$lambda$2(this.f21312a, consumerApp, (User) obj);
            }
        };
        this.onInvalidateToken = new z30.a() { // from class: com.ovolab.asw.consumer2.app.p0
            @Override // z30.a
            public final Object invoke() {
                return ConsumerApp$consumer$2$1.onInvalidateToken$lambda$3(this.f21315a, consumerApp);
            }
        };
        this.onGuestTokenChanged = new z30.l() { // from class: com.ovolab.asw.consumer2.app.q0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp$consumer$2$1.onGuestTokenChanged$lambda$4(this.f21318a, consumerApp, (Token) obj);
            }
        };
        this.onInvalidateGuestToken = new z30.a() { // from class: com.ovolab.asw.consumer2.app.r0
            @Override // z30.a
            public final Object invoke() {
                return ConsumerApp$consumer$2$1.onInvalidateGuestToken$lambda$5(this.f21321a, consumerApp);
            }
        };
        this.onTokenChanged = new z30.l() { // from class: com.ovolab.asw.consumer2.app.s0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp$consumer$2$1.onTokenChanged$lambda$6(this.f21324a, consumerApp, (Token) obj);
            }
        };
        this.applicationTypeAdapters = consumerApp.getApplicationTypeAdapters();
        this.getPersistedEnvironment = consumerApp.getGetPersistedEnvironment();
        this.customNetworkInterceptors = consumerApp.getCustomNetworkInterceptors();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onCredentials$lambda$0(ConsumerApp$consumer$2$1 consumerApp$consumer$2$1, ConsumerApp consumerApp, Credentials credentials) {
        super.getOnCredentials().invoke(credentials);
        consumerApp.getOnCredentials().invoke(credentials);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onGuestTokenChanged$lambda$4(ConsumerApp$consumer$2$1 consumerApp$consumer$2$1, ConsumerApp consumerApp, Token token) {
        super.getOnGuestTokenChanged().invoke(token);
        consumerApp.getOnGuestTokenChanged().invoke(token);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onInvalidateGuestToken$lambda$5(ConsumerApp$consumer$2$1 consumerApp$consumer$2$1, ConsumerApp consumerApp) {
        super.getOnInvalidateGuestToken().invoke();
        consumerApp.getOnInvalidateGuestToken().invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onInvalidateToken$lambda$3(ConsumerApp$consumer$2$1 consumerApp$consumer$2$1, ConsumerApp consumerApp) {
        super.getOnInvalidateToken().invoke();
        consumerApp.getOnInvalidateToken().invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onSocialCredentials$lambda$1(ConsumerApp$consumer$2$1 consumerApp$consumer$2$1, ConsumerApp consumerApp, SocialCredentials socialCredentials) {
        super.getOnSocialCredentials().invoke(socialCredentials);
        consumerApp.getOnSocialCredentials().invoke(socialCredentials);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onTokenChanged$lambda$6(ConsumerApp$consumer$2$1 consumerApp$consumer$2$1, ConsumerApp consumerApp, Token token) {
        super.getOnTokenChanged().invoke(token);
        consumerApp.getOnTokenChanged().invoke(token);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onUserUpdated$lambda$2(ConsumerApp$consumer$2$1 consumerApp$consumer$2$1, ConsumerApp consumerApp, User user) {
        super.getOnUserUpdated().invoke(user);
        consumerApp.getOnUserUpdated().invoke(user);
        return l30.j0.f45804a;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    protected List<TypeAdapterFactory> getApplicationTypeAdapters() {
        return this.applicationTypeAdapters;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public String getBuildName() {
        return this.buildName;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public int getBuildVersion() {
        return this.buildVersion;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public String getConfigPrefixKey() {
        return this.this$0.getConfigPrefixKey();
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    protected List<ve0.w> getCustomNetworkInterceptors() {
        return this.customNetworkInterceptors;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public boolean getEnableAppCheck() {
        return this.enableAppCheck;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public String getEncryptedKey() {
        return this.encryptedKey;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    protected boolean getGetPersistedEnvironment() {
        return this.getPersistedEnvironment;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public String getLocalConfigPath() {
        return this.localConfigPath;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public boolean getLoggingEnabled() {
        return this.loggingEnabled;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.q<ve0.b0, ve0.d0, Throwable, l30.j0> getOnApiCallError() {
        return this.onApiCallError;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.l<Credentials, l30.j0> getOnCredentials() {
        return this.onCredentials;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.l<Token, l30.j0> getOnGuestTokenChanged() {
        return this.onGuestTokenChanged;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.a<l30.j0> getOnInvalidateGuestToken() {
        return this.onInvalidateGuestToken;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.a<l30.j0> getOnInvalidateToken() {
        return this.onInvalidateToken;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> getOnLoginWithCredentials() {
        return this.onLoginWithCredentials;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> getOnLoginWithSocialCredentials() {
        return this.onLoginWithSocialCredentials;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.l<SocialCredentials, l30.j0> getOnSocialCredentials() {
        return this.onSocialCredentials;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.l<Token, l30.j0> getOnTokenChanged() {
        return this.onTokenChanged;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.l<User, l30.j0> getOnUserUpdated() {
        return this.onUserUpdated;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.q<String, String, Continuation<? super Map<String, String>>, Object> getRequestApiAppHeaders() {
        return this.requestApiAppHeaders;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public z30.q<String, String, Continuation<? super Map<String, String>>, Object> getRequestOAuthAppHeaders() {
        return this.requestOAuthAppHeaders;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public boolean getSandbox() {
        return this.this$0.getSandbox();
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public List<SupportedEnvironment> getSupportedLanguage() {
        return this.supportedLanguage;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public boolean getUseLang() {
        return this.useLang;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public String getUserAgent() {
        return this.userAgent;
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public void onConfigurationLoadCompleted() {
        super.onConfigurationLoadCompleted();
        this.this$0.onConfigurationLoadCompleted();
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public void onConfigurationReadable() {
        super.onConfigurationReadable();
        this.this$0.onConfigurationReadable();
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public void onEnvironmentChanged(SupportedEnvironment supportedEnvironment) {
        kotlin.jvm.internal.s.i(supportedEnvironment, "supportedEnvironment");
        super.onEnvironmentChanged(supportedEnvironment);
        this.this$0.onEnvironmentChanged(supportedEnvironment);
    }

    @Override // com.ovolab.asw.consumer2.app.Consumer
    public void onVersionConfigurationLoadCompleted() {
        super.onVersionConfigurationLoadCompleted();
        this.this$0.onVersionConfigurationLoadCompleted();
    }
}
