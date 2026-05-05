package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import gk0.d;
import jk0.c;
import jk0.e;
import jk0.o;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: OAuthService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J=\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJQ\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0003\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u0015\u0010\u0011Je\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0019JQ\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/OAuthService;", "", "", "clientId", "client_secret", "baseSiteId", "grantType", "Lgk0/d;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "getGuestToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lgk0/d;", "username", "password", "getLoggedUserToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lgk0/d;", "refreshToken", "getRefreshToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lgk0/d;", "token", "tokenTypeHing", "Ll30/j0;", "revokeToken", "socialProvider", "socialProfileAccessToken", "getSocialLoggedUserToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lgk0/d;", "getSocialAutoLoggedUserToken", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface OAuthService {

    /* JADX INFO: compiled from: OAuthService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ d getGuestToken$default(OAuthService oAuthService, String str, String str2, String str3, String str4, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGuestToken");
            }
            if ((i11 & 8) != 0) {
                str4 = "client_credentials";
            }
            return oAuthService.getGuestToken(str, str2, str3, str4);
        }

        public static /* synthetic */ d getLoggedUserToken$default(OAuthService oAuthService, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLoggedUserToken");
            }
            if ((i11 & 32) != 0) {
                str6 = "password";
            }
            return oAuthService.getLoggedUserToken(str, str2, str3, str4, str5, str6);
        }

        public static /* synthetic */ d getRefreshToken$default(OAuthService oAuthService, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRefreshToken");
            }
            if ((i11 & 16) != 0) {
                str5 = "refresh_token";
            }
            return oAuthService.getRefreshToken(str, str2, str3, str4, str5);
        }

        public static /* synthetic */ d getSocialAutoLoggedUserToken$default(OAuthService oAuthService, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSocialAutoLoggedUserToken");
            }
            if ((i11 & 32) != 0) {
                str6 = "social_profile";
            }
            return oAuthService.getSocialAutoLoggedUserToken(str, str2, str3, str4, str5, str6);
        }

        public static /* synthetic */ d getSocialLoggedUserToken$default(OAuthService oAuthService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i11, Object obj) {
            if (obj == null) {
                return oAuthService.getSocialLoggedUserToken(str, str2, str3, str4, str5, str6, str7, (i11 & 128) != 0 ? "password_social_profile" : str8);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSocialLoggedUserToken");
        }

        public static /* synthetic */ d revokeToken$default(OAuthService oAuthService, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: revokeToken");
            }
            if ((i11 & 16) != 0) {
                str5 = "access_token";
            }
            return oAuthService.revokeToken(str, str2, str3, str4, str5);
        }
    }

    @o("authorizationserver/oauth/token")
    @e
    d<Token> getGuestToken(@c("client_id") String clientId, @c("client_secret") String client_secret, @c("base_site") String baseSiteId, @c("grant_type") String grantType);

    @o("authorizationserver/oauth/token")
    @e
    d<Token> getLoggedUserToken(@c("client_id") String clientId, @c("client_secret") String client_secret, @c("username") String username, @c("password") String password, @c("base_site") String baseSiteId, @c("grant_type") String grantType);

    @o("authorizationserver/oauth/token")
    @e
    d<Token> getRefreshToken(@c("client_id") String clientId, @c("client_secret") String client_secret, @c("refresh_token") String refreshToken, @c("base_site") String baseSiteId, @c("grant_type") String grantType);

    @o("authorizationserver/oauth/token")
    @e
    d<Token> getSocialAutoLoggedUserToken(@c("client_id") String clientId, @c("client_secret") String client_secret, @c("base_site") String baseSiteId, @c("social_profile_provider_id") String socialProvider, @c("social_profile_access_token") String socialProfileAccessToken, @c("grant_type") String grantType);

    @o("authorizationserver/oauth/token")
    @e
    d<Token> getSocialLoggedUserToken(@c("client_id") String clientId, @c("client_secret") String client_secret, @c("username") String username, @c("password") String password, @c("base_site") String baseSiteId, @c("social_profile_provider_id") String socialProvider, @c("social_profile_access_token") String socialProfileAccessToken, @c("grant_type") String grantType);

    @o("authorizationserver/oauth/revoke")
    @e
    d<j0> revokeToken(@c("base_site") String baseSiteId, @c("client_id") String clientId, @c("client_secret") String client_secret, @c("token") String token, @c("tokenTypeHint") String tokenTypeHing);
}
