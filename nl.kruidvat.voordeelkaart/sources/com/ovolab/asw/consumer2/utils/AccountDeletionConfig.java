package com.ovolab.asw.consumer2.utils;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AccountDeletionConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u0013¨\u0006&"}, d2 = {"Lcom/ovolab/asw/consumer2/utils/AccountDeletionConfig;", "Landroid/os/Parcelable;", "", "collection", "documentPrefix", "emailTo", "templateName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/utils/AccountDeletionConfig;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCollection", "getDocumentPrefix", "getEmailTo", "getTemplateName", "Companion", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AccountDeletionConfig implements Parcelable {
    private final String collection;
    private final String documentPrefix;
    private final String emailTo;
    private final String templateName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<AccountDeletionConfig> CREATOR = new Creator();

    /* JADX INFO: compiled from: AccountDeletionConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\t¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/utils/AccountDeletionConfig$Companion;", "", "<init>", "()V", "initFromMap", "Lcom/ovolab/asw/consumer2/utils/AccountDeletionConfig;", "source", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccountDeletionConfig initFromMap(HashMap<String, Object> source) {
            s.i(source, "source");
            Object obj = source.get("collection");
            s.g(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = source.get("documentPrefix");
            s.g(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = source.get("emailTo");
            s.g(obj3, "null cannot be cast to non-null type kotlin.String");
            Object obj4 = source.get("templateName");
            s.g(obj4, "null cannot be cast to non-null type kotlin.String");
            return new AccountDeletionConfig((String) obj, (String) obj2, (String) obj3, (String) obj4);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AccountDeletionConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<AccountDeletionConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AccountDeletionConfig createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new AccountDeletionConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AccountDeletionConfig[] newArray(int i11) {
            return new AccountDeletionConfig[i11];
        }
    }

    public AccountDeletionConfig(String collection, String documentPrefix, String emailTo, String templateName) {
        s.i(collection, "collection");
        s.i(documentPrefix, "documentPrefix");
        s.i(emailTo, "emailTo");
        s.i(templateName, "templateName");
        this.collection = collection;
        this.documentPrefix = documentPrefix;
        this.emailTo = emailTo;
        this.templateName = templateName;
    }

    public static /* synthetic */ AccountDeletionConfig copy$default(AccountDeletionConfig accountDeletionConfig, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = accountDeletionConfig.collection;
        }
        if ((i11 & 2) != 0) {
            str2 = accountDeletionConfig.documentPrefix;
        }
        if ((i11 & 4) != 0) {
            str3 = accountDeletionConfig.emailTo;
        }
        if ((i11 & 8) != 0) {
            str4 = accountDeletionConfig.templateName;
        }
        return accountDeletionConfig.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCollection() {
        return this.collection;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDocumentPrefix() {
        return this.documentPrefix;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmailTo() {
        return this.emailTo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTemplateName() {
        return this.templateName;
    }

    public final AccountDeletionConfig copy(String collection, String documentPrefix, String emailTo, String templateName) {
        s.i(collection, "collection");
        s.i(documentPrefix, "documentPrefix");
        s.i(emailTo, "emailTo");
        s.i(templateName, "templateName");
        return new AccountDeletionConfig(collection, documentPrefix, emailTo, templateName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountDeletionConfig)) {
            return false;
        }
        AccountDeletionConfig accountDeletionConfig = (AccountDeletionConfig) other;
        return s.e(this.collection, accountDeletionConfig.collection) && s.e(this.documentPrefix, accountDeletionConfig.documentPrefix) && s.e(this.emailTo, accountDeletionConfig.emailTo) && s.e(this.templateName, accountDeletionConfig.templateName);
    }

    public final String getCollection() {
        return this.collection;
    }

    public final String getDocumentPrefix() {
        return this.documentPrefix;
    }

    public final String getEmailTo() {
        return this.emailTo;
    }

    public final String getTemplateName() {
        return this.templateName;
    }

    public int hashCode() {
        return (((((this.collection.hashCode() * 31) + this.documentPrefix.hashCode()) * 31) + this.emailTo.hashCode()) * 31) + this.templateName.hashCode();
    }

    public String toString() {
        return "AccountDeletionConfig(collection=" + this.collection + ", documentPrefix=" + this.documentPrefix + ", emailTo=" + this.emailTo + ", templateName=" + this.templateName + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.collection);
        dest.writeString(this.documentPrefix);
        dest.writeString(this.emailTo);
        dest.writeString(this.templateName);
    }
}
