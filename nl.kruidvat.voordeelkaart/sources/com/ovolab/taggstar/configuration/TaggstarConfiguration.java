package com.ovolab.taggstar.configuration;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: TaggstarConfiguration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/ovolab/taggstar/configuration/TaggstarConfiguration;", "", "baseUrl", "", "apiKey", "experienceId", "experimentId", "groupId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiKey", "()Ljava/lang/String;", "getBaseUrl", "getExperienceId", "getExperimentId", "getGroupId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TaggstarConfiguration {
    public static final int $stable = 0;
    private final String apiKey;
    private final String baseUrl;
    private final String experienceId;
    private final String experimentId;
    private final String groupId;

    public TaggstarConfiguration() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ TaggstarConfiguration copy$default(TaggstarConfiguration taggstarConfiguration, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = taggstarConfiguration.baseUrl;
        }
        if ((i11 & 2) != 0) {
            str2 = taggstarConfiguration.apiKey;
        }
        if ((i11 & 4) != 0) {
            str3 = taggstarConfiguration.experienceId;
        }
        if ((i11 & 8) != 0) {
            str4 = taggstarConfiguration.experimentId;
        }
        if ((i11 & 16) != 0) {
            str5 = taggstarConfiguration.groupId;
        }
        String str6 = str5;
        String str7 = str3;
        return taggstarConfiguration.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExperimentId() {
        return this.experimentId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    public final TaggstarConfiguration copy(String baseUrl, String apiKey, String experienceId, String experimentId, String groupId) {
        s.i(baseUrl, "baseUrl");
        s.i(apiKey, "apiKey");
        s.i(experienceId, "experienceId");
        s.i(experimentId, "experimentId");
        s.i(groupId, "groupId");
        return new TaggstarConfiguration(baseUrl, apiKey, experienceId, experimentId, groupId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaggstarConfiguration)) {
            return false;
        }
        TaggstarConfiguration taggstarConfiguration = (TaggstarConfiguration) other;
        return s.e(this.baseUrl, taggstarConfiguration.baseUrl) && s.e(this.apiKey, taggstarConfiguration.apiKey) && s.e(this.experienceId, taggstarConfiguration.experienceId) && s.e(this.experimentId, taggstarConfiguration.experimentId) && s.e(this.groupId, taggstarConfiguration.groupId);
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getExperienceId() {
        return this.experienceId;
    }

    public final String getExperimentId() {
        return this.experimentId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public int hashCode() {
        return (((((((this.baseUrl.hashCode() * 31) + this.apiKey.hashCode()) * 31) + this.experienceId.hashCode()) * 31) + this.experimentId.hashCode()) * 31) + this.groupId.hashCode();
    }

    public String toString() {
        return "TaggstarConfiguration(baseUrl=" + this.baseUrl + ", apiKey=" + this.apiKey + ", experienceId=" + this.experienceId + ", experimentId=" + this.experimentId + ", groupId=" + this.groupId + ')';
    }

    public TaggstarConfiguration(String baseUrl, String apiKey, String experienceId, String experimentId, String groupId) {
        s.i(baseUrl, "baseUrl");
        s.i(apiKey, "apiKey");
        s.i(experienceId, "experienceId");
        s.i(experimentId, "experimentId");
        s.i(groupId, "groupId");
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
        this.experienceId = experienceId;
        this.experimentId = experimentId;
        this.groupId = groupId;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ TaggstarConfiguration(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r2 = "https://api.taggstar.com/"
        L6:
            r8 = r7 & 2
            java.lang.String r0 = ""
            if (r8 == 0) goto Ld
            r3 = r0
        Ld:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            r4 = r0
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L17
            r5 = r0
        L17:
            r7 = r7 & 16
            if (r7 == 0) goto L22
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L28
        L22:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L28:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.taggstar.configuration.TaggstarConfiguration.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
