package androidx.camera.camera2.internal.compat.quirk;

import b1.y0;
import i1.a2;
import i1.b2;
import i1.d2;
import java.util.ArrayList;
import v0.b0;

/* JADX INFO: compiled from: CameraQuirks.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static d2 a(String str, b0 b0Var) {
        a2 a2VarA = b2.b().a();
        ArrayList arrayList = new ArrayList();
        if (a2VarA.a(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.e(b0Var))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(b0Var));
        }
        if (a2VarA.a(AspectRatioLegacyApi21Quirk.class, AspectRatioLegacyApi21Quirk.e(b0Var))) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (a2VarA.a(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.d(b0Var))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (a2VarA.a(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.d(b0Var))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (a2VarA.a(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.d(b0Var))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(b0Var));
        }
        if (a2VarA.a(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.d(b0Var))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (a2VarA.a(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.d(b0Var))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (a2VarA.a(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.e(b0Var))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (a2VarA.a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.d(b0Var))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (a2VarA.a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.d(b0Var))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (a2VarA.a(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.j(b0Var))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (a2VarA.a(FlashTooSlowQuirk.class, FlashTooSlowQuirk.e(b0Var))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (a2VarA.a(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.d(b0Var))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (a2VarA.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.d(b0Var))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (a2VarA.a(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.d(b0Var))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (a2VarA.a(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.d(b0Var))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (a2VarA.a(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.d(b0Var))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (a2VarA.a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.d(b0Var))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (a2VarA.a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.d(b0Var))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (a2VarA.a(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.d(b0Var))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (a2VarA.a(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.i(b0Var))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(b0Var));
        }
        if (a2VarA.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.j())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (a2VarA.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.d())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (a2VarA.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.k())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (a2VarA.a(TemporalNoiseQuirk.class, TemporalNoiseQuirk.e(b0Var))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (a2VarA.a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.f())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (a2VarA.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class, CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.d(b0Var))) {
            arrayList.add(new CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk());
        }
        if (a2VarA.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.e())) {
            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
        }
        d2 d2Var = new d2(arrayList);
        y0.a("CameraQuirks", "camera2 CameraQuirks = " + d2.d(d2Var));
        return d2Var;
    }
}
