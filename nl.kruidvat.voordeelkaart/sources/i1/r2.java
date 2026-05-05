package i1;

import androidx.camera.core.internal.CalculatedUseCaseInfo;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import com.adyen.threeds2.R;
import e1.ResolvedFeatureGroup;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: UseCaseAdditionSimulator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\u0014¨\u0006\u0017"}, d2 = {"Li1/r2;", "", "<init>", "()V", "Li1/d0;", "cameraInfoInternal", "Lb1/m1;", "sessionConfig", "", "findMaxSupportedFrameRate", "Le1/b;", "resolvedFeatureGroup", "Landroidx/camera/core/internal/a;", "c", "(Li1/d0;Lb1/m1;ZLe1/b;)Landroidx/camera/core/internal/a;", "Lb1/u;", "b", "Lb1/u;", "a", "()Lb1/u;", "(Lb1/u;)V", "getCameraUseCaseAdapterProvider$annotations", "cameraUseCaseAdapterProvider", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r2 f35977a = new r2();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static b1.u cameraUseCaseAdapterProvider;

    private r2() {
    }

    public static final b1.u a() {
        b1.u uVar = cameraUseCaseAdapterProvider;
        if (uVar != null) {
            return uVar;
        }
        kotlin.jvm.internal.s.y("cameraUseCaseAdapterProvider");
        return null;
    }

    public static final void b(b1.u uVar) {
        kotlin.jvm.internal.s.i(uVar, "<set-?>");
        cameraUseCaseAdapterProvider = uVar;
    }

    public static final CalculatedUseCaseInfo c(d0 cameraInfoInternal, b1.m1 sessionConfig, boolean findMaxSupportedFrameRate, ResolvedFeatureGroup resolvedFeatureGroup) throws IllegalStateException, CameraUseCaseAdapter.CameraException {
        kotlin.jvm.internal.s.i(cameraInfoInternal, "cameraInfoInternal");
        kotlin.jvm.internal.s.i(sessionConfig, "sessionConfig");
        if (cameraUseCaseAdapterProvider == null) {
            throw new IllegalStateException("mCameraUseCaseAdapterProvider must be initialized first!");
        }
        b1.u uVarA = a();
        String strF = cameraInfoInternal.f();
        kotlin.jvm.internal.s.h(strF, "getCameraId(...)");
        CameraUseCaseAdapter cameraUseCaseAdapterA = uVarA.a(strF);
        cameraUseCaseAdapterA.l0(sessionConfig.getViewPort());
        cameraUseCaseAdapterA.h0(sessionConfig.c());
        cameraUseCaseAdapterA.k0(sessionConfig.getSessionType());
        cameraUseCaseAdapterA.j0(sessionConfig.f());
        List<b1.a2> listK = sessionConfig.k();
        if (resolvedFeatureGroup == null) {
            resolvedFeatureGroup = ResolvedFeatureGroup.Companion.c(ResolvedFeatureGroup.INSTANCE, sessionConfig, cameraInfoInternal, null, 2, null);
        }
        CalculatedUseCaseInfo calculatedUseCaseInfoN0 = cameraUseCaseAdapterA.n0(listK, resolvedFeatureGroup, findMaxSupportedFrameRate);
        kotlin.jvm.internal.s.h(calculatedUseCaseInfoN0, "simulateAddUseCases(...)");
        return calculatedUseCaseInfoN0;
    }
}
