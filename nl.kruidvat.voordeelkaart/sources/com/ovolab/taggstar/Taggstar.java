package com.ovolab.taggstar;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.ovolab.taggstar.configuration.TaggstarConfiguration;
import com.ovolab.taggstar.interactor.TaggstarInteractor;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x00.a;
import y00.c;

/* JADX INFO: compiled from: Taggstar.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R$\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R$\u0010 \u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u000b\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/ovolab/taggstar/Taggstar;", "", "<init>", "()V", "Lcom/ovolab/taggstar/configuration/TaggstarConfiguration;", "configuration", "Ll30/j0;", "setConfiguration", "(Lcom/ovolab/taggstar/configuration/TaggstarConfiguration;)V", "", "baseUrl", "Ljava/lang/String;", "Ly00/c;", "taggstarApi", "Ly00/c;", "La10/a;", "taggstarRepository", "La10/a;", "Lx00/a;", "remoteDataSource", "Lx00/a;", "apiKey", "getApiKey", "()Ljava/lang/String;", "setApiKey", "(Ljava/lang/String;)V", "groupId", "getGroupId", "setGroupId", "experimentId", "getExperimentId", "setExperimentId", "experienceId", "getExperienceId", "setExperienceId", "Lcom/ovolab/taggstar/interactor/TaggstarInteractor;", "taggstarInteractor", "Lcom/ovolab/taggstar/interactor/TaggstarInteractor;", "getTaggstarInteractor", "()Lcom/ovolab/taggstar/interactor/TaggstarInteractor;", "setTaggstarInteractor", "(Lcom/ovolab/taggstar/interactor/TaggstarInteractor;)V", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Taggstar {
    private static String apiKey;
    private static String baseUrl;
    private static String experienceId;
    private static String experimentId;
    private static String groupId;
    private static a remoteDataSource;
    private static c taggstarApi;
    private static TaggstarInteractor taggstarInteractor;
    private static a10.a taggstarRepository;
    public static final Taggstar INSTANCE = new Taggstar();
    public static final int $stable = 8;

    private Taggstar() {
    }

    public final String getApiKey() {
        return apiKey;
    }

    public final String getExperienceId() {
        return experienceId;
    }

    public final String getExperimentId() {
        return experimentId;
    }

    public final String getGroupId() {
        return groupId;
    }

    public final TaggstarInteractor getTaggstarInteractor() {
        return taggstarInteractor;
    }

    public final void setApiKey(String str) {
        apiKey = str;
    }

    public final void setConfiguration(TaggstarConfiguration configuration) {
        s.i(configuration, "configuration");
        baseUrl = configuration.getBaseUrl();
        apiKey = configuration.getApiKey();
        groupId = configuration.getGroupId();
        experimentId = configuration.getExperimentId();
        experienceId = configuration.getExperienceId();
        c cVarB = y00.a.b(new y00.a(), false, configuration.getBaseUrl(), 1, null);
        a aVar = new a(cVarB);
        a10.a aVar2 = new a10.a(aVar);
        TaggstarInteractor taggstarInteractor2 = new TaggstarInteractor(aVar2);
        taggstarApi = cVarB;
        remoteDataSource = aVar;
        taggstarRepository = aVar2;
        taggstarInteractor = taggstarInteractor2;
    }

    public final void setExperienceId(String str) {
        experienceId = str;
    }

    public final void setExperimentId(String str) {
        experimentId = str;
    }

    public final void setGroupId(String str) {
        groupId = str;
    }

    public final void setTaggstarInteractor(TaggstarInteractor taggstarInteractor2) {
        taggstarInteractor = taggstarInteractor2;
    }
}
