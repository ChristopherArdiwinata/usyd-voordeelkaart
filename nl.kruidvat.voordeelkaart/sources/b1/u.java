package b1;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraUseCaseAdapterProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006JC\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lb1/u;", "", "", "cameraId", "Landroidx/camera/core/internal/CameraUseCaseAdapter;", "a", "(Ljava/lang/String;)Landroidx/camera/core/internal/CameraUseCaseAdapter;", "Li1/e0;", "camera", "secondaryCamera", "Li1/d;", "adapterCameraInfo", "secondaryAdapterCameraInfo", "Lb1/e0;", "compositionSettings", "secondaryCompositionSettings", "b", "(Li1/e0;Li1/e0;Li1/d;Li1/d;Lb1/e0;Lb1/e0;)Landroidx/camera/core/internal/CameraUseCaseAdapter;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface u {
    CameraUseCaseAdapter a(String cameraId) throws IllegalArgumentException;

    CameraUseCaseAdapter b(i1.e0 camera, i1.e0 secondaryCamera, i1.d adapterCameraInfo, i1.d secondaryAdapterCameraInfo, e0 compositionSettings, e0 secondaryCompositionSettings);
}
