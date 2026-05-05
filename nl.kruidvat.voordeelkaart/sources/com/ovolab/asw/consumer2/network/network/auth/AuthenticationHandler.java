package com.ovolab.asw.consumer2.network.network.auth;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.network.ApiManagerType;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import com.ovolab.asw.consumer2.utils.Credentials;
import com.ovolab.asw.consumer2.utils.SocialCredentials;
import f70.j;
import f70.o0;
import gk0.y;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import q30.b;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: AuthenticationHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 #2\u00020\u0001:\u0001#B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012*\b\u0002\u0010\t\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012*\b\u0002\u0010\f\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00052\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u0019\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00070\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00182\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J7\u0010\u001a\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00070\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00182\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR6\u0010\t\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR6\u0010\f\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;", "", "Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;", "apiManagerType", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "Ll30/j0;", "onLoginWithCredentials", "", "loggingEnabled", "onLoginWithSocialCredentials", "onInvalidateToken", "<init>", "(Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;Lz30/l;ZLz30/l;Lz30/l;)V", "Lkotlin/Function0;", "token", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oAuthManager", "refreshToken", "(Lz30/a;Lcom/ovolab/asw/consumer2/network/network/OAuthManager;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "getGuestUserToken", "(Lcom/ovolab/asw/consumer2/network/network/OAuthManager;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "getLoggedUserToken", "handleAuthentication", "Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;", "Lz30/l;", "Z", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "getToken", "()Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "setToken", "(Lcom/ovolab/asw/consumer2/network/model/oauth/Token;)V", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AuthenticationHandler {
    public static final String TAG = "AuthenticationHandler";
    private final ApiManagerType apiManagerType;
    private final boolean loggingEnabled;
    private final l<Token, j0> onInvalidateToken;
    private final l<ResponseApi<Token, y<Token>>, j0> onLoginWithCredentials;
    private final l<ResponseApi<Token, y<Token>>, j0> onLoginWithSocialCredentials;
    private Token token;

    /* JADX INFO: compiled from: AuthenticationHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiManagerType.values().length];
            try {
                iArr[ApiManagerType.GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiManagerType.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$getGuestUserToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationHandler.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$getGuestUserToken$1", f = "AuthenticationHandler.kt", l = {R.styleable.AppCompatTheme_dividerVertical}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass1 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ OAuthManager $oAuthManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OAuthManager oAuthManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$oAuthManager = oAuthManager;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$oAuthManager, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((AnonymousClass1) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OAuthManager oAuthManager = this.$oAuthManager;
            this.label = 1;
            Object guestToken$default = OAuthManager.getGuestToken$default(oAuthManager, false, this, 1, null);
            return guestToken$default == objF ? objF : guestToken$default;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$getLoggedUserToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthenticationHandler.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$getLoggedUserToken$1", f = "AuthenticationHandler.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class C14491 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ OAuthManager $oAuthManager;
        final /* synthetic */ String $password;
        final /* synthetic */ String $username;
        int label;
        final /* synthetic */ AuthenticationHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14491(OAuthManager oAuthManager, String str, String str2, AuthenticationHandler authenticationHandler, Continuation<? super C14491> continuation) {
            super(2, continuation);
            this.$oAuthManager = oAuthManager;
            this.$username = str;
            this.$password = str2;
            this.this$0 = authenticationHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C14491(this.$oAuthManager, this.$username, this.$password, this.this$0, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((C14491) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            C14491 c14491;
            Object objF = b.f();
            int i11 = this.label;
            if (i11 == 0) {
                v.b(obj);
                OAuthManager oAuthManager = this.$oAuthManager;
                String str = this.$username;
                String str2 = this.$password;
                this.label = 1;
                c14491 = this;
                obj = OAuthManager.getLoggedUserToken$default(oAuthManager, str, str2, false, c14491, 4, null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                c14491 = this;
            }
            ResponseApi responseApi = (ResponseApi) obj;
            l lVar = c14491.this$0.onLoginWithCredentials;
            if (lVar != null) {
                lVar.invoke(responseApi);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$getLoggedUserToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationHandler.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$getLoggedUserToken$2", f = "AuthenticationHandler.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ OAuthManager $oAuthManager;
        final /* synthetic */ String $providerId;
        final /* synthetic */ String $socialAccessToken;
        int label;
        final /* synthetic */ AuthenticationHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OAuthManager oAuthManager, String str, String str2, AuthenticationHandler authenticationHandler, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$oAuthManager = oAuthManager;
            this.$socialAccessToken = str;
            this.$providerId = str2;
            this.this$0 = authenticationHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$oAuthManager, this.$socialAccessToken, this.$providerId, this.this$0, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((AnonymousClass2) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            Object objF = b.f();
            int i11 = this.label;
            if (i11 == 0) {
                v.b(obj);
                OAuthManager oAuthManager = this.$oAuthManager;
                String str = this.$socialAccessToken;
                String str2 = this.$providerId;
                this.label = 1;
                anonymousClass2 = this;
                obj = OAuthManager.getSocialToken$default(oAuthManager, str, str2, false, anonymousClass2, 4, null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                anonymousClass2 = this;
            }
            ResponseApi responseApi = (ResponseApi) obj;
            l lVar = anonymousClass2.this$0.onLoginWithSocialCredentials;
            if (lVar != null) {
                lVar.invoke(responseApi);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$getLoggedUserToken$3, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationHandler.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$getLoggedUserToken$3", f = "AuthenticationHandler.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleIndicator}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass3 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ OAuthManager $oAuthManager;
        int label;
        final /* synthetic */ AuthenticationHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(OAuthManager oAuthManager, AuthenticationHandler authenticationHandler, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$oAuthManager = oAuthManager;
            this.this$0 = authenticationHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$oAuthManager, this.this$0, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((AnonymousClass3) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 == 0) {
                v.b(obj);
                OAuthManager oAuthManager = this.$oAuthManager;
                this.label = 1;
                obj = OAuthManager.getGuestToken$default(oAuthManager, false, this, 1, null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            ResponseApi responseApi = (ResponseApi) obj;
            l lVar = this.this$0.onLoginWithCredentials;
            if (lVar != null) {
                lVar.invoke(responseApi);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$refreshToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthenticationHandler.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler$refreshToken$1", f = "AuthenticationHandler.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 1, 0})
    static final class C14501 extends m implements p<o0, Continuation<? super ResponseApi<Token, y<Token>>>, Object> {
        final /* synthetic */ OAuthManager $oAuthManager;
        final /* synthetic */ z30.a<Token> $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14501(OAuthManager oAuthManager, z30.a<Token> aVar, Continuation<? super C14501> continuation) {
            super(2, continuation);
            this.$oAuthManager = oAuthManager;
            this.$token = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C14501(this.$oAuthManager, this.$token, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ResponseApi<Token, y<Token>>> continuation) {
            return ((C14501) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OAuthManager oAuthManager = this.$oAuthManager;
            z30.a<Token> aVar = this.$token;
            this.label = 1;
            Object refreshToken = oAuthManager.getRefreshToken(aVar, this);
            return refreshToken == objF ? objF : refreshToken;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AuthenticationHandler(ApiManagerType apiManagerType, l<? super ResponseApi<Token, y<Token>>, j0> lVar, boolean z11, l<? super ResponseApi<Token, y<Token>>, j0> lVar2, l<? super Token, j0> onInvalidateToken) {
        s.i(apiManagerType, "apiManagerType");
        s.i(onInvalidateToken, "onInvalidateToken");
        this.apiManagerType = apiManagerType;
        this.onLoginWithCredentials = lVar;
        this.loggingEnabled = z11;
        this.onLoginWithSocialCredentials = lVar2;
        this.onInvalidateToken = onInvalidateToken;
    }

    private final ResponseApi<Token, y<Token>> getGuestUserToken(OAuthManager oAuthManager) {
        return (ResponseApi) j.b(null, new AnonymousClass1(oAuthManager, null), 1, null);
    }

    private final ResponseApi<? extends Token, ? extends y<? extends Token>> getLoggedUserToken(OAuthManager oAuthManager) {
        Credentials credentials = OAuthManagerExtKt.getCredentials(oAuthManager);
        SocialCredentials socialCredentials = OAuthManagerExtKt.getSocialCredentials(oAuthManager);
        l30.s sVarA = z.a(credentials != null ? credentials.getUsername() : null, credentials != null ? credentials.getPassword() : null);
        String str = (String) sVarA.a();
        String str2 = (String) sVarA.b();
        l30.s sVarA2 = z.a(socialCredentials != null ? socialCredentials.getAccessToken() : null, socialCredentials != null ? socialCredentials.getProviderId() : null);
        String str3 = (String) sVarA2.a();
        String str4 = (String) sVarA2.b();
        return (credentials == null || str == null || str2 == null) ? (str3 == null || r.q0(str3) || str4 == null || r.q0(str4)) ? (ResponseApi) j.b(null, new AnonymousClass3(oAuthManager, this, null), 1, null) : (ResponseApi) j.b(null, new AnonymousClass2(oAuthManager, str3, str4, this, null), 1, null) : (ResponseApi) j.b(null, new C14491(oAuthManager, str, str2, this, null), 1, null);
    }

    private final ResponseApi<Token, y<Token>> refreshToken(z30.a<Token> token, OAuthManager oAuthManager) {
        return (ResponseApi) j.b(null, new C14501(oAuthManager, token, null), 1, null);
    }

    public final Token getToken() {
        return this.token;
    }

    public final ResponseApi<? extends Token, ? extends y<? extends Token>> handleAuthentication(OAuthManager oAuthManager) {
        s.i(oAuthManager, "oAuthManager");
        lk0.a.INSTANCE.a("Called handleAuthentication", new Object[0]);
        ResponseApi<Token, y<Token>> responseApiRefreshToken = this.apiManagerType == ApiManagerType.DEFAULT ? refreshToken(new z30.a() { // from class: com.ovolab.asw.consumer2.network.network.auth.a
            @Override // z30.a
            public final Object invoke() {
                return this.f21453a.token;
            }
        }, oAuthManager) : null;
        Token token = this.token;
        if (responseApiRefreshToken != null && responseApiRefreshToken.isSuccessful() && token != null) {
            return responseApiRefreshToken;
        }
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.apiManagerType.ordinal()];
        if (i11 == 1) {
            return getGuestUserToken(oAuthManager);
        }
        if (i11 == 2) {
            return getLoggedUserToken(oAuthManager);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void setToken(Token token) {
        this.token = token;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AuthenticationHandler(ApiManagerType apiManagerType, l lVar, boolean z11, l lVar2, l lVar3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        l lVar4;
        l lVar5;
        lVar = (i11 & 2) != 0 ? null : lVar;
        if ((i11 & 8) != 0) {
            lVar4 = lVar3;
            lVar5 = null;
        } else {
            lVar4 = lVar3;
            lVar5 = lVar2;
        }
        this(apiManagerType, lVar, z11, lVar5, lVar4);
    }
}
