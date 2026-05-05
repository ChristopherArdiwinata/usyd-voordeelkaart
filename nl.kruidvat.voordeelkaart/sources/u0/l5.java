package u0;

import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.core.impl.e0;

/* JADX INFO: compiled from: TemplateTypeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class l5 {

    /* JADX INFO: compiled from: TemplateTypeUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74542a;

        static {
            int[] iArr = new int[e0.b.values().length];
            f74542a = iArr;
            try {
                iArr[e0.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74542a[e0.b.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74542a[e0.b.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74542a[e0.b.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74542a[e0.b.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int a(e0.b bVar, int i11) {
        int i12 = a.f74542a[bVar.ordinal()];
        return i12 != 1 ? (i12 == 2 && androidx.camera.camera2.internal.compat.quirk.b.b(PreviewUnderExposureQuirk.class) == null) ? 3 : 1 : i11 == 2 ? 5 : 2;
    }

    public static int b(e0.b bVar, int i11) {
        int i12 = a.f74542a[bVar.ordinal()];
        return i12 != 1 ? (i12 == 2 && androidx.camera.camera2.internal.compat.quirk.b.b(PreviewUnderExposureQuirk.class) == null) ? 3 : 1 : i11 == 2 ? 5 : 1;
    }
}
