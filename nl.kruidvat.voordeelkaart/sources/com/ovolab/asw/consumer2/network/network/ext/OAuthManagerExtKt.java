package com.ovolab.asw.consumer2.network.network.ext;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.utils.Credentials;
import com.ovolab.asw.consumer2.utils.SocialCredentials;
import com.ovolab.asw.consumer2.utils.StorageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OAuthManagerExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0006\u001a\f\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u0006\u001a\f\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u0006\u001a\f\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0006¨\u0006\f"}, d2 = {"isLoggedUser", "", "context", "Landroid/content/Context;", "getCredentials", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "getSocialCredentials", "Lcom/ovolab/asw/consumer2/utils/SocialCredentials;", "getStoredToken", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "getStoredGuestToken", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OAuthManagerExtKt {
    public static final Credentials getCredentials(OAuthManager oAuthManager) {
        s.i(oAuthManager, "<this>");
        return StorageManager.INSTANCE.getCredentials(oAuthManager.getContext(), oAuthManager.getEncryptedKey(), oAuthManager.getLoggingEnabled());
    }

    public static final SocialCredentials getSocialCredentials(OAuthManager oAuthManager) {
        s.i(oAuthManager, "<this>");
        return StorageManager.INSTANCE.getSocialCredentials(oAuthManager.getContext(), oAuthManager.getEncryptedKey());
    }

    public static final Token getStoredGuestToken(OAuthManager oAuthManager) {
        s.i(oAuthManager, "<this>");
        String guestToken = StorageManager.INSTANCE.getGuestToken(oAuthManager.getContext());
        if (guestToken == null) {
            return null;
        }
        try {
            return (Token) new Gson().fromJson(guestToken, Token.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Token getStoredToken(OAuthManager oAuthManager) {
        s.i(oAuthManager, "<this>");
        String token = StorageManager.INSTANCE.getToken(oAuthManager.getContext());
        if (token == null) {
            return null;
        }
        try {
            return (Token) new Gson().fromJson(token, Token.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean isLoggedUser(Context context) {
        if (context == null) {
            return false;
        }
        StorageManager storageManager = StorageManager.INSTANCE;
        return storageManager.hasCredentials(context) || storageManager.hasSocialCredentials(context);
    }
}
