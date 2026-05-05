package com.ovolab.asw.consumer2.network.model.oauth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Token.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u000eJ\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u000eJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJR\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010\u0016J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010)R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b*\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b+\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b.\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001dR*\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b2\u00103\u0012\u0004\b8\u00109\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010:\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b:\u0010;\u0012\u0004\b@\u00109\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Landroid/os/Parcelable;", "", "accessToken", "tokenType", "refreshToken", "", "expiresIn", "scope", "Lcom/ovolab/asw/consumer2/network/model/oauth/TokenAuthType;", "tokenAuthType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/ovolab/asw/consumer2/network/model/oauth/TokenAuthType;)V", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "()Lcom/ovolab/asw/consumer2/network/model/oauth/TokenAuthType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/ovolab/asw/consumer2/network/model/oauth/TokenAuthType;)Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessToken", "setAccessToken", "(Ljava/lang/String;)V", "getTokenType", "getRefreshToken", "I", "getExpiresIn", "getScope", "Lcom/ovolab/asw/consumer2/network/model/oauth/TokenAuthType;", "getTokenAuthType", "Ljava/util/Date;", "expirationDate", "Ljava/util/Date;", "getExpirationDate", "()Ljava/util/Date;", "setExpirationDate", "(Ljava/util/Date;)V", "getExpirationDate$annotations", "()V", "tokenInvalidated", "Z", "getTokenInvalidated", "()Z", "setTokenInvalidated", "(Z)V", "getTokenInvalidated$annotations", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Token implements Parcelable {
    public static final Parcelable.Creator<Token> CREATOR = new Creator();

    @SerializedName("access_token")
    private String accessToken;
    private Date expirationDate;

    @SerializedName("expires_in")
    private final int expiresIn;

    @SerializedName("refresh_token")
    private final String refreshToken;

    @SerializedName("scope")
    private final String scope;

    @SerializedName("token_auth_type")
    private final TokenAuthType tokenAuthType;
    private boolean tokenInvalidated;

    @SerializedName("token_type")
    private final String tokenType;

    /* JADX INFO: compiled from: Token.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Token> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Token createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new Token(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : TokenAuthType.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Token[] newArray(int i11) {
            return new Token[i11];
        }
    }

    public Token(String accessToken, String tokenType, String str, int i11, String str2, TokenAuthType tokenAuthType) {
        s.i(accessToken, "accessToken");
        s.i(tokenType, "tokenType");
        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.refreshToken = str;
        this.expiresIn = i11;
        this.scope = str2;
        this.tokenAuthType = tokenAuthType;
    }

    public static /* synthetic */ Token copy$default(Token token, String str, String str2, String str3, int i11, String str4, TokenAuthType tokenAuthType, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = token.accessToken;
        }
        if ((i12 & 2) != 0) {
            str2 = token.tokenType;
        }
        if ((i12 & 4) != 0) {
            str3 = token.refreshToken;
        }
        if ((i12 & 8) != 0) {
            i11 = token.expiresIn;
        }
        if ((i12 & 16) != 0) {
            str4 = token.scope;
        }
        if ((i12 & 32) != 0) {
            tokenAuthType = token.tokenAuthType;
        }
        String str5 = str4;
        TokenAuthType tokenAuthType2 = tokenAuthType;
        return token.copy(str, str2, str3, i11, str5, tokenAuthType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExpiresIn() {
        return this.expiresIn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TokenAuthType getTokenAuthType() {
        return this.tokenAuthType;
    }

    public final Token copy(String accessToken, String tokenType, String refreshToken, int expiresIn, String scope, TokenAuthType tokenAuthType) {
        s.i(accessToken, "accessToken");
        s.i(tokenType, "tokenType");
        return new Token(accessToken, tokenType, refreshToken, expiresIn, scope, tokenAuthType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Token)) {
            return false;
        }
        Token token = (Token) other;
        return s.e(this.accessToken, token.accessToken) && s.e(this.tokenType, token.tokenType) && s.e(this.refreshToken, token.refreshToken) && this.expiresIn == token.expiresIn && s.e(this.scope, token.scope) && this.tokenAuthType == token.tokenAuthType;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    public final int getExpiresIn() {
        return this.expiresIn;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getScope() {
        return this.scope;
    }

    public final TokenAuthType getTokenAuthType() {
        return this.tokenAuthType;
    }

    public final boolean getTokenInvalidated() {
        return this.tokenInvalidated;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        int iHashCode = ((this.accessToken.hashCode() * 31) + this.tokenType.hashCode()) * 31;
        String str = this.refreshToken;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.expiresIn)) * 31;
        String str2 = this.scope;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TokenAuthType tokenAuthType = this.tokenAuthType;
        return iHashCode3 + (tokenAuthType != null ? tokenAuthType.hashCode() : 0);
    }

    public final void setAccessToken(String str) {
        s.i(str, "<set-?>");
        this.accessToken = str;
    }

    public final void setExpirationDate(Date date) {
        this.expirationDate = date;
    }

    public final void setTokenInvalidated(boolean z11) {
        this.tokenInvalidated = z11;
    }

    public String toString() {
        return "[accessToken: " + this.accessToken + ", tokenType: " + this.tokenType + ", refreshToken: " + this.refreshToken + ", expiresIn: " + this.expiresIn + ", scope: " + this.scope + ", tokenAuthType: " + this.tokenAuthType + ']';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.accessToken);
        dest.writeString(this.tokenType);
        dest.writeString(this.refreshToken);
        dest.writeInt(this.expiresIn);
        dest.writeString(this.scope);
        TokenAuthType tokenAuthType = this.tokenAuthType;
        if (tokenAuthType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            tokenAuthType.writeToParcel(dest, flags);
        }
    }

    public static /* synthetic */ void getExpirationDate$annotations() {
    }

    public static /* synthetic */ void getTokenInvalidated$annotations() {
    }
}
