package com.ovolab.asw.consumer2.network.extension;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.model.oauth.TokenAuthType;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: TokenExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0002¨\u0006\b"}, d2 = {"isUserAndExpired", "", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "isGuestToken", "isGuestAndExpired", "isTokenInvalid", "getTokenAuthType", "Lcom/ovolab/asw/consumer2/network/model/oauth/TokenAuthType;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TokenExtKt {
    public static final TokenAuthType getTokenAuthType(Token token) {
        s.i(token, "<this>");
        TokenAuthType tokenAuthType = token.getTokenAuthType();
        return tokenAuthType == null ? token.getRefreshToken() == null ? TokenAuthType.GUEST : TokenAuthType.USER : tokenAuthType;
    }

    public static final boolean isGuestAndExpired(Token token) {
        s.i(token, "<this>");
        return getTokenAuthType(token) == TokenAuthType.GUEST && isTokenInvalid(token);
    }

    public static final boolean isGuestToken(Token token) {
        s.i(token, "<this>");
        return getTokenAuthType(token) == TokenAuthType.GUEST;
    }

    public static final boolean isTokenInvalid(Token token) {
        s.i(token, "<this>");
        Date expirationDate = token.getExpirationDate();
        if (expirationDate == null) {
            expirationDate = new Date(0L);
        }
        return expirationDate.before(new Date()) || token.getTokenInvalidated();
    }

    public static final boolean isUserAndExpired(Token token) {
        s.i(token, "<this>");
        return getTokenAuthType(token) == TokenAuthType.USER && isTokenInvalid(token);
    }
}
