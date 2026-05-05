package b1;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraUseCaseAdapterProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001c\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lb1/v;", "Lb1/u;", "Li1/q0;", "cameraRepository", "Lc1/a;", "cameraCoordinator", "Landroidx/camera/core/impl/e0;", "useCaseConfigFactory", "Lm1/k;", "streamSpecsCalculator", "<init>", "(Li1/q0;Lc1/a;Landroidx/camera/core/impl/e0;Lm1/k;)V", "Li1/e0;", "camera", "secondaryCamera", "Li1/d;", "adapterCameraInfo", "secondaryAdapterCameraInfo", "Lb1/e0;", "compositionSettings", "secondaryCompositionSettings", "Landroidx/camera/core/internal/CameraUseCaseAdapter;", "c", "(Li1/e0;Li1/e0;Li1/d;Li1/d;Lb1/e0;Lb1/e0;)Landroidx/camera/core/internal/CameraUseCaseAdapter;", "", "cameraId", "a", "(Ljava/lang/String;)Landroidx/camera/core/internal/CameraUseCaseAdapter;", "b", "Li1/q0;", "Lc1/a;", "Landroidx/camera/core/impl/e0;", "d", "Lm1/k;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i1.q0 cameraRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c1.a cameraCoordinator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final androidx.camera.core.impl.e0 useCaseConfigFactory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m1.k streamSpecsCalculator;

    public v(i1.q0 cameraRepository, c1.a cameraCoordinator, androidx.camera.core.impl.e0 useCaseConfigFactory, m1.k streamSpecsCalculator) {
        kotlin.jvm.internal.s.i(cameraRepository, "cameraRepository");
        kotlin.jvm.internal.s.i(cameraCoordinator, "cameraCoordinator");
        kotlin.jvm.internal.s.i(useCaseConfigFactory, "useCaseConfigFactory");
        kotlin.jvm.internal.s.i(streamSpecsCalculator, "streamSpecsCalculator");
        this.cameraRepository = cameraRepository;
        this.cameraCoordinator = cameraCoordinator;
        this.useCaseConfigFactory = useCaseConfigFactory;
        this.streamSpecsCalculator = streamSpecsCalculator;
    }

    private final CameraUseCaseAdapter c(i1.e0 camera, i1.e0 secondaryCamera, i1.d adapterCameraInfo, i1.d secondaryAdapterCameraInfo, e0 compositionSettings, e0 secondaryCompositionSettings) {
        return new CameraUseCaseAdapter(camera, secondaryCamera, adapterCameraInfo, secondaryAdapterCameraInfo, compositionSettings, secondaryCompositionSettings, this.cameraCoordinator, this.streamSpecsCalculator, this.useCaseConfigFactory);
    }

    static /* synthetic */ CameraUseCaseAdapter d(v vVar, i1.e0 e0Var, i1.e0 e0Var2, i1.d dVar, i1.d dVar2, e0 e0Var3, e0 e0Var4, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            e0Var2 = null;
        }
        if ((i11 & 8) != 0) {
            dVar2 = null;
        }
        if ((i11 & 16) != 0) {
            e0Var3 = e0.f9397d;
        }
        if ((i11 & 32) != 0) {
            e0Var4 = e0.f9397d;
        }
        return vVar.c(e0Var, e0Var2, dVar, dVar2, e0Var3, e0Var4);
    }

    @Override // b1.u
    public CameraUseCaseAdapter a(String cameraId) throws IllegalArgumentException {
        kotlin.jvm.internal.s.i(cameraId, "cameraId");
        i1.e0 e0VarL = this.cameraRepository.l(cameraId);
        kotlin.jvm.internal.s.h(e0VarL, "getCamera(...)");
        return d(this, e0VarL, null, new i1.d(e0VarL.m(), i1.a0.a()), null, null, null, 58, null);
    }

    @Override // b1.u
    public CameraUseCaseAdapter b(i1.e0 camera, i1.e0 secondaryCamera, i1.d adapterCameraInfo, i1.d secondaryAdapterCameraInfo, e0 compositionSettings, e0 secondaryCompositionSettings) {
        kotlin.jvm.internal.s.i(camera, "camera");
        kotlin.jvm.internal.s.i(adapterCameraInfo, "adapterCameraInfo");
        kotlin.jvm.internal.s.i(compositionSettings, "compositionSettings");
        kotlin.jvm.internal.s.i(secondaryCompositionSettings, "secondaryCompositionSettings");
        return c(camera, secondaryCamera, adapterCameraInfo, secondaryAdapterCameraInfo, compositionSettings, secondaryCompositionSettings);
    }
}
