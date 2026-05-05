package com.adyen.checkout.googlepay.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.checkout.googlepay.BillingAddressParameters;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CardParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0081\b\u0018\u0000 E2\u00020\u0001:\u0001FBy\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0094\u0001\u0010\u001e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(J \u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b-\u0010.R,\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010\u0012\"\u0004\b1\u00102R,\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010/\u001a\u0004\b3\u0010\u0012\"\u0004\b4\u00102R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00105\u001a\u0004\b\u0007\u0010\u0015\"\u0004\b6\u00107R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00108\u001a\u0004\b\b\u0010\u0017\"\u0004\b9\u0010:R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010/\u001a\u0004\b;\u0010\u0012\"\u0004\b<\u00102R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010/\u001a\u0004\b=\u0010\u0012\"\u0004\b>\u00102R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00108\u001a\u0004\b\u000b\u0010\u0017\"\u0004\b?\u0010:R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00105\u001a\u0004\b\f\u0010\u0015\"\u0004\b@\u00107R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010A\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", "", CardParameters.ALLOWED_AUTH_METHODS, CardParameters.ALLOWED_CARD_NETWORKS, "", "isAllowPrepaidCards", "isAllowCreditCards", CardParameters.ALLOWED_ISSUER_COUNTRY_CODES, CardParameters.BLOCKED_ISSUER_COUNTRY_CODES, "isAssuranceDetailsRequired", "isBillingAddressRequired", "Lcom/adyen/checkout/googlepay/BillingAddressParameters;", CardParameters.BILLING_ADDRESS_PARAMETERS, "<init>", "(Ljava/util/List;Ljava/util/List;ZLjava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;ZLcom/adyen/checkout/googlepay/BillingAddressParameters;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Z", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "component7", "component8", "component9", "()Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "copy", "(Ljava/util/List;Ljava/util/List;ZLjava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;ZLcom/adyen/checkout/googlepay/BillingAddressParameters;)Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getAllowedAuthMethods", "setAllowedAuthMethods", "(Ljava/util/List;)V", "getAllowedCardNetworks", "setAllowedCardNetworks", "Z", "setAllowPrepaidCards", "(Z)V", "Ljava/lang/Boolean;", "setAllowCreditCards", "(Ljava/lang/Boolean;)V", "getAllowedIssuerCountryCodes", "setAllowedIssuerCountryCodes", "getBlockedIssuerCountryCodes", "setBlockedIssuerCountryCodes", "setAssuranceDetailsRequired", "setBillingAddressRequired", "Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "getBillingAddressParameters", "setBillingAddressParameters", "(Lcom/adyen/checkout/googlepay/BillingAddressParameters;)V", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CardParameters extends b {
    private static final String ALLOWED_AUTH_METHODS = "allowedAuthMethods";
    private static final String ALLOWED_CARD_NETWORKS = "allowedCardNetworks";
    private static final String ALLOWED_ISSUER_COUNTRY_CODES = "allowedIssuerCountryCodes";
    private static final String ALLOW_CREDIT_CARDS = "allowCreditCards";
    private static final String ALLOW_PREPAID_CARDS = "allowPrepaidCards";
    private static final String ASSURANCE_DETAILS_REQUIRED = "assuranceDetailsRequired";
    private static final String BILLING_ADDRESS_PARAMETERS = "billingAddressParameters";
    private static final String BILLING_ADDRESS_REQUIRED = "billingAddressRequired";
    private static final String BLOCKED_ISSUER_COUNTRY_CODES = "blockedIssuerCountryCodes";
    private List<String> allowedAuthMethods;
    private List<String> allowedCardNetworks;
    private List<String> allowedIssuerCountryCodes;
    private BillingAddressParameters billingAddressParameters;
    private List<String> blockedIssuerCountryCodes;
    private Boolean isAllowCreditCards;
    private boolean isAllowPrepaidCards;
    private Boolean isAssuranceDetailsRequired;
    private boolean isBillingAddressRequired;
    public static final Parcelable.Creator<CardParameters> CREATOR = new c();
    public static final b.a<CardParameters> SERIALIZER = new a();

    /* JADX INFO: compiled from: CardParameters.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/internal/data/model/CardParameters$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<CardParameters> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CardParameters b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            List<String> listB = uf.a.b(jsonObject.optJSONArray(CardParameters.ALLOWED_AUTH_METHODS));
            List<String> listB2 = uf.a.b(jsonObject.optJSONArray(CardParameters.ALLOWED_CARD_NETWORKS));
            Boolean boolA = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, CardParameters.ALLOW_PREPAID_CARDS);
            boolean zBooleanValue = boolA != null ? boolA.booleanValue() : false;
            Boolean boolA2 = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, CardParameters.ALLOW_CREDIT_CARDS);
            List<String> listB3 = uf.a.b(jsonObject.optJSONArray(CardParameters.ALLOWED_ISSUER_COUNTRY_CODES));
            List<String> listB4 = uf.a.b(jsonObject.optJSONArray(CardParameters.BLOCKED_ISSUER_COUNTRY_CODES));
            Boolean boolA3 = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, CardParameters.ASSURANCE_DETAILS_REQUIRED);
            Boolean boolA4 = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, CardParameters.BILLING_ADDRESS_REQUIRED);
            return new CardParameters(listB, listB2, zBooleanValue, boolA2, listB3, listB4, boolA3, boolA4 != null ? boolA4.booleanValue() : false, (BillingAddressParameters) com.adyen.checkout.core.internal.data.model.c.a(jsonObject.optJSONObject(CardParameters.BILLING_ADDRESS_PARAMETERS), BillingAddressParameters.SERIALIZER));
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(CardParameters modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(CardParameters.ALLOWED_AUTH_METHODS, uf.a.d(modelObject.getAllowedAuthMethods()));
                jSONObject.putOpt(CardParameters.ALLOWED_CARD_NETWORKS, uf.a.d(modelObject.getAllowedCardNetworks()));
                jSONObject.putOpt(CardParameters.ALLOW_PREPAID_CARDS, Boolean.valueOf(modelObject.isAllowPrepaidCards()));
                jSONObject.putOpt(CardParameters.ALLOW_CREDIT_CARDS, modelObject.isAllowCreditCards());
                jSONObject.putOpt(CardParameters.ALLOWED_ISSUER_COUNTRY_CODES, uf.a.d(modelObject.getAllowedIssuerCountryCodes()));
                jSONObject.putOpt(CardParameters.BLOCKED_ISSUER_COUNTRY_CODES, uf.a.d(modelObject.getBlockedIssuerCountryCodes()));
                jSONObject.putOpt(CardParameters.ASSURANCE_DETAILS_REQUIRED, modelObject.isAssuranceDetailsRequired());
                jSONObject.putOpt(CardParameters.BILLING_ADDRESS_REQUIRED, Boolean.valueOf(modelObject.isBillingAddressRequired()));
                jSONObject.putOpt(CardParameters.BILLING_ADDRESS_PARAMETERS, com.adyen.checkout.core.internal.data.model.c.c(modelObject.getBillingAddressParameters(), BillingAddressParameters.SERIALIZER));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(CardParameters.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: CardParameters.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<CardParameters> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CardParameters createFromParcel(Parcel parcel) {
            boolean z11;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            s.i(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            boolean z12 = false;
            if (parcel.readInt() != 0) {
                z11 = false;
                z12 = true;
            } else {
                z11 = false;
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0 ? true : z11);
            }
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0 ? true : z11);
            }
            if (parcel.readInt() != 0) {
                z11 = true;
            }
            return new CardParameters(arrayListCreateStringArrayList, arrayListCreateStringArrayList2, z12, boolValueOf, arrayListCreateStringArrayList3, arrayListCreateStringArrayList4, boolValueOf2, z11, parcel.readInt() == 0 ? null : BillingAddressParameters.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CardParameters[] newArray(int i11) {
            return new CardParameters[i11];
        }
    }

    public CardParameters(List<String> list, List<String> list2, boolean z11, Boolean bool, List<String> list3, List<String> list4, Boolean bool2, boolean z12, BillingAddressParameters billingAddressParameters) {
        this.allowedAuthMethods = list;
        this.allowedCardNetworks = list2;
        this.isAllowPrepaidCards = z11;
        this.isAllowCreditCards = bool;
        this.allowedIssuerCountryCodes = list3;
        this.blockedIssuerCountryCodes = list4;
        this.isAssuranceDetailsRequired = bool2;
        this.isBillingAddressRequired = z12;
        this.billingAddressParameters = billingAddressParameters;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardParameters copy$default(CardParameters cardParameters, List list, List list2, boolean z11, Boolean bool, List list3, List list4, Boolean bool2, boolean z12, BillingAddressParameters billingAddressParameters, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = cardParameters.allowedAuthMethods;
        }
        if ((i11 & 2) != 0) {
            list2 = cardParameters.allowedCardNetworks;
        }
        if ((i11 & 4) != 0) {
            z11 = cardParameters.isAllowPrepaidCards;
        }
        if ((i11 & 8) != 0) {
            bool = cardParameters.isAllowCreditCards;
        }
        if ((i11 & 16) != 0) {
            list3 = cardParameters.allowedIssuerCountryCodes;
        }
        if ((i11 & 32) != 0) {
            list4 = cardParameters.blockedIssuerCountryCodes;
        }
        if ((i11 & 64) != 0) {
            bool2 = cardParameters.isAssuranceDetailsRequired;
        }
        if ((i11 & 128) != 0) {
            z12 = cardParameters.isBillingAddressRequired;
        }
        if ((i11 & 256) != 0) {
            billingAddressParameters = cardParameters.billingAddressParameters;
        }
        boolean z13 = z12;
        BillingAddressParameters billingAddressParameters2 = billingAddressParameters;
        List list5 = list4;
        Boolean bool3 = bool2;
        List list6 = list3;
        boolean z14 = z11;
        return cardParameters.copy(list, list2, z14, bool, list6, list5, bool3, z13, billingAddressParameters2);
    }

    public final List<String> component1() {
        return this.allowedAuthMethods;
    }

    public final List<String> component2() {
        return this.allowedCardNetworks;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAllowPrepaidCards() {
        return this.isAllowPrepaidCards;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsAllowCreditCards() {
        return this.isAllowCreditCards;
    }

    public final List<String> component5() {
        return this.allowedIssuerCountryCodes;
    }

    public final List<String> component6() {
        return this.blockedIssuerCountryCodes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsAssuranceDetailsRequired() {
        return this.isAssuranceDetailsRequired;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsBillingAddressRequired() {
        return this.isBillingAddressRequired;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BillingAddressParameters getBillingAddressParameters() {
        return this.billingAddressParameters;
    }

    public final CardParameters copy(List<String> allowedAuthMethods, List<String> allowedCardNetworks, boolean isAllowPrepaidCards, Boolean isAllowCreditCards, List<String> allowedIssuerCountryCodes, List<String> blockedIssuerCountryCodes, Boolean isAssuranceDetailsRequired, boolean isBillingAddressRequired, BillingAddressParameters billingAddressParameters) {
        return new CardParameters(allowedAuthMethods, allowedCardNetworks, isAllowPrepaidCards, isAllowCreditCards, allowedIssuerCountryCodes, blockedIssuerCountryCodes, isAssuranceDetailsRequired, isBillingAddressRequired, billingAddressParameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardParameters)) {
            return false;
        }
        CardParameters cardParameters = (CardParameters) other;
        return s.e(this.allowedAuthMethods, cardParameters.allowedAuthMethods) && s.e(this.allowedCardNetworks, cardParameters.allowedCardNetworks) && this.isAllowPrepaidCards == cardParameters.isAllowPrepaidCards && s.e(this.isAllowCreditCards, cardParameters.isAllowCreditCards) && s.e(this.allowedIssuerCountryCodes, cardParameters.allowedIssuerCountryCodes) && s.e(this.blockedIssuerCountryCodes, cardParameters.blockedIssuerCountryCodes) && s.e(this.isAssuranceDetailsRequired, cardParameters.isAssuranceDetailsRequired) && this.isBillingAddressRequired == cardParameters.isBillingAddressRequired && s.e(this.billingAddressParameters, cardParameters.billingAddressParameters);
    }

    public final List<String> getAllowedAuthMethods() {
        return this.allowedAuthMethods;
    }

    public final List<String> getAllowedCardNetworks() {
        return this.allowedCardNetworks;
    }

    public final List<String> getAllowedIssuerCountryCodes() {
        return this.allowedIssuerCountryCodes;
    }

    public final BillingAddressParameters getBillingAddressParameters() {
        return this.billingAddressParameters;
    }

    public final List<String> getBlockedIssuerCountryCodes() {
        return this.blockedIssuerCountryCodes;
    }

    public int hashCode() {
        List<String> list = this.allowedAuthMethods;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.allowedCardNetworks;
        int iHashCode2 = (((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + Boolean.hashCode(this.isAllowPrepaidCards)) * 31;
        Boolean bool = this.isAllowCreditCards;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list3 = this.allowedIssuerCountryCodes;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.blockedIssuerCountryCodes;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool2 = this.isAssuranceDetailsRequired;
        int iHashCode6 = (((iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + Boolean.hashCode(this.isBillingAddressRequired)) * 31;
        BillingAddressParameters billingAddressParameters = this.billingAddressParameters;
        return iHashCode6 + (billingAddressParameters != null ? billingAddressParameters.hashCode() : 0);
    }

    public final Boolean isAllowCreditCards() {
        return this.isAllowCreditCards;
    }

    public final boolean isAllowPrepaidCards() {
        return this.isAllowPrepaidCards;
    }

    public final Boolean isAssuranceDetailsRequired() {
        return this.isAssuranceDetailsRequired;
    }

    public final boolean isBillingAddressRequired() {
        return this.isBillingAddressRequired;
    }

    public final void setAllowCreditCards(Boolean bool) {
        this.isAllowCreditCards = bool;
    }

    public final void setAllowPrepaidCards(boolean z11) {
        this.isAllowPrepaidCards = z11;
    }

    public final void setAllowedAuthMethods(List<String> list) {
        this.allowedAuthMethods = list;
    }

    public final void setAllowedCardNetworks(List<String> list) {
        this.allowedCardNetworks = list;
    }

    public final void setAllowedIssuerCountryCodes(List<String> list) {
        this.allowedIssuerCountryCodes = list;
    }

    public final void setAssuranceDetailsRequired(Boolean bool) {
        this.isAssuranceDetailsRequired = bool;
    }

    public final void setBillingAddressParameters(BillingAddressParameters billingAddressParameters) {
        this.billingAddressParameters = billingAddressParameters;
    }

    public final void setBillingAddressRequired(boolean z11) {
        this.isBillingAddressRequired = z11;
    }

    public final void setBlockedIssuerCountryCodes(List<String> list) {
        this.blockedIssuerCountryCodes = list;
    }

    public String toString() {
        return "CardParameters(allowedAuthMethods=" + this.allowedAuthMethods + ", allowedCardNetworks=" + this.allowedCardNetworks + ", isAllowPrepaidCards=" + this.isAllowPrepaidCards + ", isAllowCreditCards=" + this.isAllowCreditCards + ", allowedIssuerCountryCodes=" + this.allowedIssuerCountryCodes + ", blockedIssuerCountryCodes=" + this.blockedIssuerCountryCodes + ", isAssuranceDetailsRequired=" + this.isAssuranceDetailsRequired + ", isBillingAddressRequired=" + this.isBillingAddressRequired + ", billingAddressParameters=" + this.billingAddressParameters + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeStringList(this.allowedAuthMethods);
        parcel.writeStringList(this.allowedCardNetworks);
        parcel.writeInt(this.isAllowPrepaidCards ? 1 : 0);
        Boolean bool = this.isAllowCreditCards;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeStringList(this.allowedIssuerCountryCodes);
        parcel.writeStringList(this.blockedIssuerCountryCodes);
        Boolean bool2 = this.isAssuranceDetailsRequired;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        parcel.writeInt(this.isBillingAddressRequired ? 1 : 0);
        BillingAddressParameters billingAddressParameters = this.billingAddressParameters;
        if (billingAddressParameters == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            billingAddressParameters.writeToParcel(parcel, flags);
        }
    }
}
