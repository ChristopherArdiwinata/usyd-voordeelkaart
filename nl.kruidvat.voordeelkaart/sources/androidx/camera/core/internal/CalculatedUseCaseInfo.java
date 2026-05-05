package androidx.camera.core.internal;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import b1.a2;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import m1.StreamSpecQueryResult;
import v1.g;

/* JADX INFO: renamed from: androidx.camera.core.internal.a, reason: from toString */
/* JADX INFO: compiled from: CalculatedUseCaseInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\"\u0010!R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010%R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b&\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b*\u00103\u001a\u0004\b,\u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b/\u00104¨\u00065"}, d2 = {"Landroidx/camera/core/internal/a;", "", "", "Lb1/a2;", "appUseCases", "cameraUseCases", "", "cameraUseCasesToAttach", "cameraUseCasesToKeep", "cameraUseCasesToDetach", "Lv1/g;", "streamSharing", "placeholderForExtensions", "", "Landroidx/camera/core/internal/CameraUseCaseAdapter$a;", "useCaseConfigs", "Lm1/j;", "primaryStreamSpecResult", "secondaryStreamSpecResult", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lv1/g;Lb1/a2;Ljava/util/Map;Lm1/j;Lm1/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "()Ljava/util/Collection;", "b", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "e", "f", "Lv1/g;", "i", "()Lv1/g;", "g", "Lb1/a2;", "()Lb1/a2;", "h", "Ljava/util/Map;", "j", "()Ljava/util/Map;", "Lm1/j;", "()Lm1/j;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CalculatedUseCaseInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Collection<a2> appUseCases;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Collection<a2> cameraUseCases;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<a2> cameraUseCasesToAttach;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<a2> cameraUseCasesToKeep;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<a2> cameraUseCasesToDetach;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final g streamSharing;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final a2 placeholderForExtensions;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<a2, CameraUseCaseAdapter.a> useCaseConfigs;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final StreamSpecQueryResult primaryStreamSpecResult;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final StreamSpecQueryResult secondaryStreamSpecResult;

    /* JADX WARN: Multi-variable type inference failed */
    public CalculatedUseCaseInfo(Collection<? extends a2> appUseCases, Collection<? extends a2> cameraUseCases, List<? extends a2> cameraUseCasesToAttach, List<? extends a2> cameraUseCasesToKeep, List<? extends a2> cameraUseCasesToDetach, g gVar, a2 a2Var, Map<a2, ? extends CameraUseCaseAdapter.a> useCaseConfigs, StreamSpecQueryResult primaryStreamSpecResult, StreamSpecQueryResult jVar) {
        s.i(appUseCases, "appUseCases");
        s.i(cameraUseCases, "cameraUseCases");
        s.i(cameraUseCasesToAttach, "cameraUseCasesToAttach");
        s.i(cameraUseCasesToKeep, "cameraUseCasesToKeep");
        s.i(cameraUseCasesToDetach, "cameraUseCasesToDetach");
        s.i(useCaseConfigs, "useCaseConfigs");
        s.i(primaryStreamSpecResult, "primaryStreamSpecResult");
        this.appUseCases = appUseCases;
        this.cameraUseCases = cameraUseCases;
        this.cameraUseCasesToAttach = cameraUseCasesToAttach;
        this.cameraUseCasesToKeep = cameraUseCasesToKeep;
        this.cameraUseCasesToDetach = cameraUseCasesToDetach;
        this.streamSharing = gVar;
        this.placeholderForExtensions = a2Var;
        this.useCaseConfigs = useCaseConfigs;
        this.primaryStreamSpecResult = primaryStreamSpecResult;
        this.secondaryStreamSpecResult = jVar;
    }

    public final Collection<a2> a() {
        return this.appUseCases;
    }

    public final Collection<a2> b() {
        return this.cameraUseCases;
    }

    public final List<a2> c() {
        return this.cameraUseCasesToAttach;
    }

    public final List<a2> d() {
        return this.cameraUseCasesToDetach;
    }

    public final List<a2> e() {
        return this.cameraUseCasesToKeep;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculatedUseCaseInfo)) {
            return false;
        }
        CalculatedUseCaseInfo calculatedUseCaseInfo = (CalculatedUseCaseInfo) other;
        return s.e(this.appUseCases, calculatedUseCaseInfo.appUseCases) && s.e(this.cameraUseCases, calculatedUseCaseInfo.cameraUseCases) && s.e(this.cameraUseCasesToAttach, calculatedUseCaseInfo.cameraUseCasesToAttach) && s.e(this.cameraUseCasesToKeep, calculatedUseCaseInfo.cameraUseCasesToKeep) && s.e(this.cameraUseCasesToDetach, calculatedUseCaseInfo.cameraUseCasesToDetach) && s.e(this.streamSharing, calculatedUseCaseInfo.streamSharing) && s.e(this.placeholderForExtensions, calculatedUseCaseInfo.placeholderForExtensions) && s.e(this.useCaseConfigs, calculatedUseCaseInfo.useCaseConfigs) && s.e(this.primaryStreamSpecResult, calculatedUseCaseInfo.primaryStreamSpecResult) && s.e(this.secondaryStreamSpecResult, calculatedUseCaseInfo.secondaryStreamSpecResult);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final a2 getPlaceholderForExtensions() {
        return this.placeholderForExtensions;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final StreamSpecQueryResult getPrimaryStreamSpecResult() {
        return this.primaryStreamSpecResult;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final StreamSpecQueryResult getSecondaryStreamSpecResult() {
        return this.secondaryStreamSpecResult;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.appUseCases.hashCode() * 31) + this.cameraUseCases.hashCode()) * 31) + this.cameraUseCasesToAttach.hashCode()) * 31) + this.cameraUseCasesToKeep.hashCode()) * 31) + this.cameraUseCasesToDetach.hashCode()) * 31;
        g gVar = this.streamSharing;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        a2 a2Var = this.placeholderForExtensions;
        int iHashCode3 = (((((iHashCode2 + (a2Var == null ? 0 : a2Var.hashCode())) * 31) + this.useCaseConfigs.hashCode()) * 31) + this.primaryStreamSpecResult.hashCode()) * 31;
        StreamSpecQueryResult jVar = this.secondaryStreamSpecResult;
        return iHashCode3 + (jVar != null ? jVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final g getStreamSharing() {
        return this.streamSharing;
    }

    public final Map<a2, CameraUseCaseAdapter.a> j() {
        return this.useCaseConfigs;
    }

    public String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.appUseCases + ", cameraUseCases=" + this.cameraUseCases + ", cameraUseCasesToAttach=" + this.cameraUseCasesToAttach + ", cameraUseCasesToKeep=" + this.cameraUseCasesToKeep + ", cameraUseCasesToDetach=" + this.cameraUseCasesToDetach + ", streamSharing=" + this.streamSharing + ", placeholderForExtensions=" + this.placeholderForExtensions + ", useCaseConfigs=" + this.useCaseConfigs + ", primaryStreamSpecResult=" + this.primaryStreamSpecResult + ", secondaryStreamSpecResult=" + this.secondaryStreamSpecResult + ')';
    }
}
