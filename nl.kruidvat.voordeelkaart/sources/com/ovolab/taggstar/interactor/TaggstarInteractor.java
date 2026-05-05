package com.ovolab.taggstar.interactor;

import android.content.SharedPreferences;
import android.os.CountDownTimer;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.ovolab.taggstar.Taggstar;
import com.ovolab.taggstar.network.model.SocialProofProduct;
import com.ovolab.taggstar.network.model.TaggstarBasket;
import com.ovolab.taggstar.network.model.TaggstarClient;
import com.ovolab.taggstar.network.model.TaggstarResult;
import com.ovolab.taggstar.network.model.TaggstarVisitor;
import f70.e1;
import f70.k;
import f70.o0;
import f70.w2;
import gk0.y;
import i70.b0;
import i70.i;
import i70.p0;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import z00.TaggstarExperience;
import z00.TaggstarExperiment;
import z00.TaggstarOrder;
import z30.p;

/* JADX INFO: compiled from: TaggstarInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020&0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/ovolab/taggstar/interactor/TaggstarInteractor;", "", "La10/a;", "taggstarRepository", "<init>", "(La10/a;)V", "Ll30/j0;", "generateSessionId", "()V", "Landroid/content/SharedPreferences;", "sharedPreferences", "generateVisitorId", "(Landroid/content/SharedPreferences;)V", "Lcom/ovolab/taggstar/network/model/SocialProofProduct;", "product", "productVisit", "(Lcom/ovolab/taggstar/network/model/SocialProofProduct;)V", "", "category", "", "products", "categoryVisit", "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/ovolab/taggstar/network/model/TaggstarBasket;", "basket", "basketVisit", "(Lcom/ovolab/taggstar/network/model/TaggstarBasket;)V", "Lz00/d;", "order", "createOrder", "(Lz00/d;)V", "getSessionId", "", "forceReset", "getVisitorId", "(Landroid/content/SharedPreferences;Z)V", "La10/a;", "Li70/b0;", "Lcom/ovolab/taggstar/interactor/TaggstarInteractor$TaggstarUiState;", "_uiState", "Li70/b0;", "Li70/p0;", "uiState", "Li70/p0;", "getUiState", "()Li70/p0;", "currentCategory", "Ljava/lang/String;", "Lf70/o0;", "coroutineScope", "Lf70/o0;", "TaggstarUiState", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TaggstarInteractor {
    public static final int $stable = 8;
    private final b0<TaggstarUiState> _uiState;
    private final o0 coroutineScope;
    private String currentCategory;
    private final a10.a taggstarRepository;
    private final p0<TaggstarUiState> uiState;

    /* JADX INFO: compiled from: TaggstarInteractor.kt */
    @Keep
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0010\u0010!\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b#\u0010\"J|\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b6\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b8\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b9\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b:\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b;\u0010\u001dR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\b\u0010\u0010\"R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b=\u0010\"¨\u0006>"}, d2 = {"Lcom/ovolab/taggstar/interactor/TaggstarInteractor$TaggstarUiState;", "", "Lcom/ovolab/taggstar/network/model/TaggstarVisitor;", "visitor", "Lz00/c;", "experiment", "Lz00/b;", "experience", "Lcom/ovolab/taggstar/network/model/TaggstarClient;", "client", "Lcom/ovolab/taggstar/network/model/TaggstarResult;", "taggstarPdpResult", "taggstarPlpResult", "taggstarBasketResult", "taggstarOrderResult", "", "isLoading", "hasError", "<init>", "(Lcom/ovolab/taggstar/network/model/TaggstarVisitor;Lz00/c;Lz00/b;Lcom/ovolab/taggstar/network/model/TaggstarClient;Lcom/ovolab/taggstar/network/model/TaggstarResult;Lcom/ovolab/taggstar/network/model/TaggstarResult;Lcom/ovolab/taggstar/network/model/TaggstarResult;Lcom/ovolab/taggstar/network/model/TaggstarResult;ZZ)V", "component1", "()Lcom/ovolab/taggstar/network/model/TaggstarVisitor;", "component2", "()Lz00/c;", "component3", "()Lz00/b;", "component4", "()Lcom/ovolab/taggstar/network/model/TaggstarClient;", "component5", "()Lcom/ovolab/taggstar/network/model/TaggstarResult;", "component6", "component7", "component8", "component9", "()Z", "component10", "copy", "(Lcom/ovolab/taggstar/network/model/TaggstarVisitor;Lz00/c;Lz00/b;Lcom/ovolab/taggstar/network/model/TaggstarClient;Lcom/ovolab/taggstar/network/model/TaggstarResult;Lcom/ovolab/taggstar/network/model/TaggstarResult;Lcom/ovolab/taggstar/network/model/TaggstarResult;Lcom/ovolab/taggstar/network/model/TaggstarResult;ZZ)Lcom/ovolab/taggstar/interactor/TaggstarInteractor$TaggstarUiState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/taggstar/network/model/TaggstarVisitor;", "getVisitor", "Lz00/c;", "getExperiment", "Lz00/b;", "getExperience", "Lcom/ovolab/taggstar/network/model/TaggstarClient;", "getClient", "Lcom/ovolab/taggstar/network/model/TaggstarResult;", "getTaggstarPdpResult", "getTaggstarPlpResult", "getTaggstarBasketResult", "getTaggstarOrderResult", "Z", "getHasError", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class TaggstarUiState {
        public static final int $stable = 8;
        private final TaggstarClient client;
        private final TaggstarExperience experience;
        private final TaggstarExperiment experiment;
        private final boolean hasError;
        private final boolean isLoading;
        private final TaggstarResult taggstarBasketResult;
        private final TaggstarResult taggstarOrderResult;
        private final TaggstarResult taggstarPdpResult;
        private final TaggstarResult taggstarPlpResult;
        private final TaggstarVisitor visitor;

        public TaggstarUiState() {
            this(null, null, null, null, null, null, null, null, false, false, 1023, null);
        }

        public static /* synthetic */ TaggstarUiState copy$default(TaggstarUiState taggstarUiState, TaggstarVisitor taggstarVisitor, TaggstarExperiment taggstarExperiment, TaggstarExperience taggstarExperience, TaggstarClient taggstarClient, TaggstarResult taggstarResult, TaggstarResult taggstarResult2, TaggstarResult taggstarResult3, TaggstarResult taggstarResult4, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                taggstarVisitor = taggstarUiState.visitor;
            }
            if ((i11 & 2) != 0) {
                taggstarExperiment = taggstarUiState.experiment;
            }
            if ((i11 & 4) != 0) {
                taggstarExperience = taggstarUiState.experience;
            }
            if ((i11 & 8) != 0) {
                taggstarClient = taggstarUiState.client;
            }
            if ((i11 & 16) != 0) {
                taggstarResult = taggstarUiState.taggstarPdpResult;
            }
            if ((i11 & 32) != 0) {
                taggstarResult2 = taggstarUiState.taggstarPlpResult;
            }
            if ((i11 & 64) != 0) {
                taggstarResult3 = taggstarUiState.taggstarBasketResult;
            }
            if ((i11 & 128) != 0) {
                taggstarResult4 = taggstarUiState.taggstarOrderResult;
            }
            if ((i11 & 256) != 0) {
                z11 = taggstarUiState.isLoading;
            }
            if ((i11 & 512) != 0) {
                z12 = taggstarUiState.hasError;
            }
            boolean z13 = z11;
            boolean z14 = z12;
            TaggstarResult taggstarResult5 = taggstarResult3;
            TaggstarResult taggstarResult6 = taggstarResult4;
            TaggstarResult taggstarResult7 = taggstarResult;
            TaggstarResult taggstarResult8 = taggstarResult2;
            return taggstarUiState.copy(taggstarVisitor, taggstarExperiment, taggstarExperience, taggstarClient, taggstarResult7, taggstarResult8, taggstarResult5, taggstarResult6, z13, z14);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TaggstarVisitor getVisitor() {
            return this.visitor;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getHasError() {
            return this.hasError;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TaggstarExperiment getExperiment() {
            return this.experiment;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TaggstarExperience getExperience() {
            return this.experience;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TaggstarClient getClient() {
            return this.client;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TaggstarResult getTaggstarPdpResult() {
            return this.taggstarPdpResult;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TaggstarResult getTaggstarPlpResult() {
            return this.taggstarPlpResult;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final TaggstarResult getTaggstarBasketResult() {
            return this.taggstarBasketResult;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final TaggstarResult getTaggstarOrderResult() {
            return this.taggstarOrderResult;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        public final TaggstarUiState copy(TaggstarVisitor visitor, TaggstarExperiment experiment, TaggstarExperience experience, TaggstarClient client, TaggstarResult taggstarPdpResult, TaggstarResult taggstarPlpResult, TaggstarResult taggstarBasketResult, TaggstarResult taggstarOrderResult, boolean isLoading, boolean hasError) {
            s.i(visitor, "visitor");
            s.i(experiment, "experiment");
            s.i(experience, "experience");
            s.i(client, "client");
            return new TaggstarUiState(visitor, experiment, experience, client, taggstarPdpResult, taggstarPlpResult, taggstarBasketResult, taggstarOrderResult, isLoading, hasError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaggstarUiState)) {
                return false;
            }
            TaggstarUiState taggstarUiState = (TaggstarUiState) other;
            return s.e(this.visitor, taggstarUiState.visitor) && s.e(this.experiment, taggstarUiState.experiment) && s.e(this.experience, taggstarUiState.experience) && s.e(this.client, taggstarUiState.client) && s.e(this.taggstarPdpResult, taggstarUiState.taggstarPdpResult) && s.e(this.taggstarPlpResult, taggstarUiState.taggstarPlpResult) && s.e(this.taggstarBasketResult, taggstarUiState.taggstarBasketResult) && s.e(this.taggstarOrderResult, taggstarUiState.taggstarOrderResult) && this.isLoading == taggstarUiState.isLoading && this.hasError == taggstarUiState.hasError;
        }

        public final TaggstarClient getClient() {
            return this.client;
        }

        public final TaggstarExperience getExperience() {
            return this.experience;
        }

        public final TaggstarExperiment getExperiment() {
            return this.experiment;
        }

        public final boolean getHasError() {
            return this.hasError;
        }

        public final TaggstarResult getTaggstarBasketResult() {
            return this.taggstarBasketResult;
        }

        public final TaggstarResult getTaggstarOrderResult() {
            return this.taggstarOrderResult;
        }

        public final TaggstarResult getTaggstarPdpResult() {
            return this.taggstarPdpResult;
        }

        public final TaggstarResult getTaggstarPlpResult() {
            return this.taggstarPlpResult;
        }

        public final TaggstarVisitor getVisitor() {
            return this.visitor;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v17, types: [int] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v4 */
        public int hashCode() {
            int iHashCode = ((((((this.visitor.hashCode() * 31) + this.experiment.hashCode()) * 31) + this.experience.hashCode()) * 31) + this.client.hashCode()) * 31;
            TaggstarResult taggstarResult = this.taggstarPdpResult;
            int iHashCode2 = (iHashCode + (taggstarResult == null ? 0 : taggstarResult.hashCode())) * 31;
            TaggstarResult taggstarResult2 = this.taggstarPlpResult;
            int iHashCode3 = (iHashCode2 + (taggstarResult2 == null ? 0 : taggstarResult2.hashCode())) * 31;
            TaggstarResult taggstarResult3 = this.taggstarBasketResult;
            int iHashCode4 = (iHashCode3 + (taggstarResult3 == null ? 0 : taggstarResult3.hashCode())) * 31;
            TaggstarResult taggstarResult4 = this.taggstarOrderResult;
            int iHashCode5 = (iHashCode4 + (taggstarResult4 != null ? taggstarResult4.hashCode() : 0)) * 31;
            boolean z11 = this.isLoading;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            int i11 = (iHashCode5 + r12) * 31;
            boolean z12 = this.hasError;
            return i11 + (z12 ? 1 : z12);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public String toString() {
            return "TaggstarUiState(visitor=" + this.visitor + ", experiment=" + this.experiment + ", experience=" + this.experience + ", client=" + this.client + ", taggstarPdpResult=" + this.taggstarPdpResult + ", taggstarPlpResult=" + this.taggstarPlpResult + ", taggstarBasketResult=" + this.taggstarBasketResult + ", taggstarOrderResult=" + this.taggstarOrderResult + ", isLoading=" + this.isLoading + ", hasError=" + this.hasError + ')';
        }

        public TaggstarUiState(TaggstarVisitor visitor, TaggstarExperiment experiment, TaggstarExperience experience, TaggstarClient client, TaggstarResult taggstarResult, TaggstarResult taggstarResult2, TaggstarResult taggstarResult3, TaggstarResult taggstarResult4, boolean z11, boolean z12) {
            s.i(visitor, "visitor");
            s.i(experiment, "experiment");
            s.i(experience, "experience");
            s.i(client, "client");
            this.visitor = visitor;
            this.experiment = experiment;
            this.experience = experience;
            this.client = client;
            this.taggstarPdpResult = taggstarResult;
            this.taggstarPlpResult = taggstarResult2;
            this.taggstarBasketResult = taggstarResult3;
            this.taggstarOrderResult = taggstarResult4;
            this.isLoading = z11;
            this.hasError = z12;
        }

        public /* synthetic */ TaggstarUiState(TaggstarVisitor taggstarVisitor, TaggstarExperiment taggstarExperiment, TaggstarExperience taggstarExperience, TaggstarClient taggstarClient, TaggstarResult taggstarResult, TaggstarResult taggstarResult2, TaggstarResult taggstarResult3, TaggstarResult taggstarResult4, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            taggstarVisitor = (i11 & 1) != 0 ? new TaggstarVisitor(null, null, 3, null) : taggstarVisitor;
            if ((i11 & 2) != 0) {
                Taggstar taggstar = Taggstar.INSTANCE;
                taggstarExperiment = new TaggstarExperiment(taggstar.getExperimentId(), taggstar.getGroupId());
            }
            this(taggstarVisitor, taggstarExperiment, (i11 & 4) != 0 ? new TaggstarExperience(Taggstar.INSTANCE.getExperienceId()) : taggstarExperience, (i11 & 8) != 0 ? new TaggstarClient("en_GB", "application") : taggstarClient, (i11 & 16) != 0 ? null : taggstarResult, (i11 & 32) != 0 ? null : taggstarResult2, (i11 & 64) != 0 ? null : taggstarResult3, (i11 & 128) == 0 ? taggstarResult4 : null, (i11 & 256) != 0 ? false : z11, (i11 & 512) != 0 ? false : z12);
        }
    }

    /* JADX INFO: compiled from: TaggstarInteractor.kt */
    @f(c = "com.ovolab.taggstar.interactor.TaggstarInteractor$basketVisit$1", f = "TaggstarInteractor.kt", l = {147}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21526a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TaggstarBasket f21528c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(TaggstarBasket taggstarBasket, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21528c = taggstarBasket;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return TaggstarInteractor.this.new a(this.f21528c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x017a  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 448
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ovolab.taggstar.interactor.TaggstarInteractor.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: TaggstarInteractor.kt */
    @f(c = "com.ovolab.taggstar.interactor.TaggstarInteractor$categoryVisit$1", f = "TaggstarInteractor.kt", l = {104}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21529a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f21531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<String> f21532d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, List<String> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f21531c = str;
            this.f21532d = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return TaggstarInteractor.this.new b(this.f21531c, this.f21532d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:64:0x019b  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 483
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ovolab.taggstar.interactor.TaggstarInteractor.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: TaggstarInteractor.kt */
    @f(c = "com.ovolab.taggstar.interactor.TaggstarInteractor$createOrder$1", f = "TaggstarInteractor.kt", l = {190}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21533a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TaggstarOrder f21535c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(TaggstarOrder taggstarOrder, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f21535c = taggstarOrder;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return TaggstarInteractor.this.new c(this.f21535c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objC;
            Object value2;
            Object value3;
            Object objF = q30.b.f();
            int i11 = this.f21533a;
            if (i11 == 0) {
                v.b(obj);
                b0 b0Var = TaggstarInteractor.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, TaggstarUiState.copy$default((TaggstarUiState) value, null, null, null, null, null, null, null, null, true, false, 127, null)));
                Map<String, ? extends Object> mapL = r0.l(z.a("visitor", TaggstarInteractor.this.getUiState().getValue().getVisitor()), z.a("experience", TaggstarInteractor.this.getUiState().getValue().getExperience().getId() == null ? null : TaggstarInteractor.this.getUiState().getValue().getExperience()), z.a("experiment", TaggstarInteractor.this.getUiState().getValue().getExperience().getId() == null ? TaggstarInteractor.this.getUiState().getValue().getExperiment() : null), z.a("client", TaggstarInteractor.this.getUiState().getValue().getClient()), z.a("order", this.f21535c));
                a10.a aVar = TaggstarInteractor.this.taggstarRepository;
                this.f21533a = 1;
                objC = aVar.c(mapL, this);
                if (objC == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objC = obj;
            }
            TaggstarInteractor taggstarInteractor = TaggstarInteractor.this;
            y yVar = (y) objC;
            if (yVar.g()) {
                b0 b0Var2 = taggstarInteractor._uiState;
                do {
                    value3 = b0Var2.getValue();
                } while (!b0Var2.d(value3, TaggstarUiState.copy$default((TaggstarUiState) value3, null, null, null, null, null, null, null, (TaggstarResult) yVar.a(), false, false, 127, null)));
            } else {
                b0 b0Var3 = taggstarInteractor._uiState;
                do {
                    value2 = b0Var3.getValue();
                } while (!b0Var3.d(value2, TaggstarUiState.copy$default((TaggstarUiState) value2, null, null, null, null, null, null, null, null, false, true, 127, null)));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TaggstarInteractor.kt */
    @f(c = "com.ovolab.taggstar.interactor.TaggstarInteractor$productVisit$1", f = "TaggstarInteractor.kt", l = {R.styleable.AppCompatTheme_colorControlNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21537a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SocialProofProduct f21539c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(SocialProofProduct socialProofProduct, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f21539c = socialProofProduct;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return TaggstarInteractor.this.new e(this.f21539c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x018a  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01a9  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 464
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ovolab.taggstar.interactor.TaggstarInteractor.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public TaggstarInteractor(a10.a taggstarRepository) {
        s.i(taggstarRepository, "taggstarRepository");
        this.taggstarRepository = taggstarRepository;
        b0<TaggstarUiState> b0VarA = i70.r0.a(new TaggstarUiState(null, null, null, null, null, null, null, null, false, false, 1023, null));
        this._uiState = b0VarA;
        this.uiState = i.b(b0VarA);
        this.coroutineScope = f70.p0.a(w2.b(null, 1, null).plus(e1.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void generateSessionId() {
        TaggstarUiState value;
        TaggstarUiState taggstarUiState;
        b0<TaggstarUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            taggstarUiState = value;
        } while (!b0Var.d(value, TaggstarUiState.copy$default(taggstarUiState, TaggstarVisitor.copy$default(taggstarUiState.getVisitor(), null, UUID.randomUUID().toString(), 1, null), null, null, null, null, null, null, null, false, false, 1022, null)));
    }

    private final void generateVisitorId(SharedPreferences sharedPreferences) {
        TaggstarUiState value;
        TaggstarUiState taggstarUiState;
        String string = UUID.randomUUID().toString();
        s.h(string, "randomUUID().toString()");
        sharedPreferences.edit().putString("visitorId", string).apply();
        b0<TaggstarUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            taggstarUiState = value;
        } while (!b0Var.d(value, TaggstarUiState.copy$default(taggstarUiState, TaggstarVisitor.copy$default(taggstarUiState.getVisitor(), string, null, 2, null), null, null, null, null, null, null, null, false, false, 1022, null)));
    }

    public static /* synthetic */ void getVisitorId$default(TaggstarInteractor taggstarInteractor, SharedPreferences sharedPreferences, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        taggstarInteractor.getVisitorId(sharedPreferences, z11);
    }

    public final void basketVisit(TaggstarBasket basket) {
        s.i(basket, "basket");
        k.d(this.coroutineScope, e1.a(), null, new a(basket, null), 2, null);
    }

    public final void categoryVisit(String category, List<String> products) {
        s.i(category, "category");
        s.i(products, "products");
        k.d(this.coroutineScope, e1.a(), null, new b(category, products, null), 2, null);
    }

    public final void createOrder(TaggstarOrder order) {
        s.i(order, "order");
        k.d(this.coroutineScope, e1.a(), null, new c(order, null), 2, null);
    }

    public final void getSessionId() {
        if (this.uiState.getValue().getVisitor().getSessionId() == null) {
            generateSessionId();
        }
        new d().start();
    }

    public final p0<TaggstarUiState> getUiState() {
        return this.uiState;
    }

    public final void getVisitorId(SharedPreferences sharedPreferences, boolean forceReset) {
        TaggstarUiState value;
        TaggstarUiState taggstarUiState;
        TaggstarVisitor visitor;
        String string;
        s.i(sharedPreferences, "sharedPreferences");
        if (!sharedPreferences.contains("visitorId") || forceReset) {
            generateVisitorId(sharedPreferences);
            return;
        }
        b0<TaggstarUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            taggstarUiState = value;
            visitor = taggstarUiState.getVisitor();
            string = sharedPreferences.getString("visitorId", "");
        } while (!b0Var.d(value, TaggstarUiState.copy$default(taggstarUiState, TaggstarVisitor.copy$default(visitor, string != null ? string : "", null, 2, null), null, null, null, null, null, null, null, false, false, 1022, null)));
    }

    public final void productVisit(SocialProofProduct product) {
        s.i(product, "product");
        k.d(this.coroutineScope, e1.a(), null, new e(product, null), 2, null);
    }

    /* JADX INFO: compiled from: TaggstarInteractor.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/ovolab/taggstar/interactor/TaggstarInteractor$d", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "Ll30/j0;", "onTick", "(J)V", "onFinish", "()V", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends CountDownTimer {
        d() {
            super(180000L, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            TaggstarInteractor.this.generateSessionId();
            TaggstarInteractor.this.getSessionId();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }
    }
}
