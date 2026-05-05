package t0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.os.Bundle;
import android.util.Size;
import android.view.SurfaceHolder;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.w;
import b1.y0;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import u0.z2;
import v0.b0;
import v0.o0;

/* JADX INFO: compiled from: FeatureCombinationQueryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 C2\u00020\u0001:\u0002D%B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\r*\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u0004*\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001d\u00105\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104R\u001b\u00109\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b7\u00108R\u001d\u0010>\u001a\u0004\u0018\u00010:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010-\u001a\u0004\b<\u0010=R\u001b\u0010B\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010-\u001a\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lt0/q;", "Le1/a;", "Landroid/content/Context;", "context", "", "cameraId", "Lv0/o0;", "cameraManagerCompat", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lv0/o0;)V", "Landroidx/camera/core/impl/w;", "sessionConfig", "", "Lt0/q$a;", "l", "(Landroidx/camera/core/impl/w;)Ljava/util/List;", "Landroidx/camera/core/impl/w$f;", "v", "(Landroidx/camera/core/impl/w$f;)Lt0/q$a;", "w", "Landroid/hardware/camera2/params/OutputConfiguration;", "outputConfig", "Ll30/j0;", "h", "(Landroid/hardware/camera2/params/OutputConfiguration;Landroidx/camera/core/impl/w$f;)V", "outputConfigs", "cameraXSessionConfig", "Landroid/hardware/camera2/params/SessionConfiguration;", "n", "(Ljava/util/List;Landroidx/camera/core/impl/w;)Landroid/hardware/camera2/params/SessionConfiguration;", "x", "(Landroidx/camera/core/impl/w;)Ljava/lang/String;", "", "s", "()Ljava/lang/Boolean;", "b", "(Landroidx/camera/core/impl/w;)Z", "c", "Landroid/content/Context;", "d", "Ljava/lang/String;", "e", "Lv0/o0;", "Lz1/d;", "f", "Ll30/m;", "q", "()Lz1/d;", "cameraDeviceSetupCompat", "Landroid/hardware/camera2/CameraDevice$CameraDeviceSetup;", "g", "p", "()Landroid/hardware/camera2/CameraDevice$CameraDeviceSetup;", "cameraDeviceSetup", "Lv0/b0;", "o", "()Lv0/b0;", "cameraCharacteristics", "Landroid/hardware/camera2/params/DynamicRangeProfiles;", "i", "r", "()Landroid/hardware/camera2/params/DynamicRangeProfiles;", "dynamicRangeProfiles", "j", "t", "()Z", "isDeferredSurfaceSupported", "k", "a", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q implements e1.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f70291l = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String cameraId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final o0 cameraManagerCompat;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l30.m cameraDeviceSetupCompat;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m cameraDeviceSetup;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l30.m cameraCharacteristics;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final l30.m dynamicRangeProfiles;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l30.m isDeferredSurfaceSupported;

    /* JADX INFO: compiled from: FeatureCombinationQueryImpl.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"t0/q$b", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "Landroid/hardware/camera2/CameraCaptureSession;", "p0", "Ll30/j0;", "onConfigured", "(Landroid/hardware/camera2/CameraCaptureSession;)V", "onConfigureFailed", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession p02) {
            s.i(p02, "p0");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession p02) {
            s.i(p02, "p0");
        }
    }

    public q(Context context, String cameraId, o0 cameraManagerCompat) {
        s.i(context, "context");
        s.i(cameraId, "cameraId");
        s.i(cameraManagerCompat, "cameraManagerCompat");
        this.context = context;
        this.cameraId = cameraId;
        this.cameraManagerCompat = cameraManagerCompat;
        this.cameraDeviceSetupCompat = l30.n.b(new z30.a() { // from class: t0.k
            @Override // z30.a
            public final Object invoke() {
                return q.j(this.f70285a);
            }
        });
        this.cameraDeviceSetup = l30.n.b(new z30.a() { // from class: t0.l
            @Override // z30.a
            public final Object invoke() {
                return q.k(this.f70286a);
            }
        });
        this.cameraCharacteristics = l30.n.b(new z30.a() { // from class: t0.m
            @Override // z30.a
            public final Object invoke() {
                return q.i(this.f70287a);
            }
        });
        this.dynamicRangeProfiles = l30.n.b(new z30.a() { // from class: t0.n
            @Override // z30.a
            public final Object invoke() {
                return q.m(this.f70288a);
            }
        });
        this.isDeferredSurfaceSupported = l30.n.b(new z30.a() { // from class: t0.o
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(q.u(this.f70289a));
            }
        });
    }

    private final void h(OutputConfiguration outputConfiguration, w.f fVar) {
        DynamicRangeProfiles dynamicRangeProfilesR = r();
        if (dynamicRangeProfilesR == null) {
            return;
        }
        Long lA = w0.c.a(fVar.b(), dynamicRangeProfilesR);
        if (lA == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        outputConfiguration.setDynamicRangeProfile(lA.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b0 i(q qVar) throws CameraUnavailableException {
        try {
            b0 b0VarC = qVar.cameraManagerCompat.c(qVar.cameraId);
            s.f(b0VarC);
            return b0VarC;
        } catch (CameraAccessExceptionCompat e11) {
            throw z2.a(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z1.d j(q qVar) {
        return new z1.e(qVar.context).a(qVar.cameraId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CameraDevice.CameraDeviceSetup k(q qVar) {
        if (qVar.cameraManagerCompat.i().isCameraDeviceSetupSupported(qVar.cameraId)) {
            return qVar.cameraManagerCompat.i().getCameraDeviceSetup(qVar.cameraId);
        }
        return null;
    }

    private final List<CloseableOutputConfiguration> l(w sessionConfig) {
        CloseableOutputConfiguration closeableOutputConfigurationV;
        List<w.f> listI = sessionConfig.i();
        s.h(listI, "getOutputConfigs(...)");
        ArrayList arrayList = new ArrayList(u.y(listI, 10));
        for (w.f fVar : listI) {
            if (t()) {
                s.f(fVar);
                closeableOutputConfigurationV = w(fVar);
            } else {
                s.f(fVar);
                closeableOutputConfigurationV = v(fVar);
            }
            if (fVar.f().g() != null) {
                h(closeableOutputConfigurationV.getValue(), fVar);
            }
            arrayList.add(closeableOutputConfigurationV);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DynamicRangeProfiles m(q qVar) {
        return w0.e.a(qVar.o()).d();
    }

    private final SessionConfiguration n(List<OutputConfiguration> outputConfigs, w cameraXSessionConfig) {
        f.a();
        SessionConfiguration sessionConfigurationA = e.a(0, outputConfigs, k1.a.a(), f70291l);
        CameraDevice.CameraDeviceSetup cameraDeviceSetupP = p();
        if (cameraDeviceSetupP == null) {
            return null;
        }
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDeviceSetupP.createCaptureRequest(cameraXSessionConfig.q());
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, cameraXSessionConfig.e());
        if (cameraXSessionConfig.l().h() == 2) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        }
        sessionConfigurationA.setSessionParameters(builderCreateCaptureRequest.build());
        return sessionConfigurationA;
    }

    private final b0 o() {
        return (b0) this.cameraCharacteristics.getValue();
    }

    private final CameraDevice.CameraDeviceSetup p() {
        return h.a(this.cameraDeviceSetup.getValue());
    }

    private final z1.d q() {
        return (z1.d) this.cameraDeviceSetupCompat.getValue();
    }

    private final DynamicRangeProfiles r() {
        return g.a(this.dynamicRangeProfiles.getValue());
    }

    private final Boolean s() {
        try {
            ServiceInfo[] serviceInfoArr = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return Boolean.FALSE;
            }
            Iterator itA = kotlin.jvm.internal.c.a(serviceInfoArr);
            while (itA.hasNext()) {
                Bundle bundle = ((ServiceInfo) itA.next()).metaData;
                if (bundle != null && bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final boolean t() {
        return ((Boolean) this.isDeferredSurfaceSupported.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(q qVar) {
        return s.e(qVar.s(), Boolean.FALSE);
    }

    private final CloseableOutputConfiguration v(w.f fVar) {
        Class<?> clsG = fVar.f().g();
        long j11 = s.e(clsG, MediaCodec.class) ? 65536L : s.e(clsG, SurfaceHolder.class) ? ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLSX : s.e(clsG, SurfaceTexture.class) ? 256L : 0L;
        y0.a("FeatureCombinationQueryImpl", "toConcreteOutputConfiguration: surface containerClass = " + fVar.f().g() + ", usageFlag = " + j11);
        ImageReader imageReaderNewInstance = ImageReader.newInstance(fVar.f().h().getWidth(), fVar.f().h().getHeight(), fVar.f().i(), 1, j11);
        s.h(imageReaderNewInstance, "newInstance(...)");
        return new CloseableOutputConfiguration(new OutputConfiguration(imageReaderNewInstance.getSurface()), imageReaderNewInstance);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final CloseableOutputConfiguration w(w.f fVar) {
        OutputConfiguration outputConfigurationA;
        Class<?> clsG = fVar.f().g();
        y0.a("FeatureCombinationQueryImpl", "toDeferredOutputConfiguration: surface containerClass = " + fVar.f().g());
        if (clsG != null) {
            d.a();
            Size sizeH = fVar.f().h();
            if (sizeH == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            outputConfigurationA = t0.b.a(sizeH, clsG);
        } else {
            d.a();
            outputConfigurationA = c.a(fVar.f().i(), fVar.f().h());
        }
        return new CloseableOutputConfiguration(outputConfigurationA, null, 2, 0 == true ? 1 : 0);
    }

    private final String x(w wVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sessionParameters=[");
        sb2.append("fpsRange=" + wVar.e());
        sb2.append(", previewStabilizationMode=" + wVar.l().h());
        sb2.append("], ");
        sb2.append("outputConfigurations=[");
        List<w.f> listI = wVar.i();
        s.h(listI, "getOutputConfigs(...)");
        int i11 = 0;
        for (Object obj : listI) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            w.f fVar = (w.f) obj;
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append("{format=" + fVar.f().i() + ", size=" + fVar.f().h() + ", dynamicRange=" + fVar.b() + ", class=" + fVar.f().g() + '}');
            i11 = i12;
        }
        sb2.append("]");
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }

    @Override // e1.a
    public boolean b(w sessionConfig) throws Exception {
        s.i(sessionConfig, "sessionConfig");
        List<CloseableOutputConfiguration> listL = l(sessionConfig);
        ArrayList arrayList = new ArrayList(u.y(listL, 10));
        Iterator<T> it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(((CloseableOutputConfiguration) it.next()).getValue());
        }
        SessionConfiguration sessionConfigurationN = n(arrayList, sessionConfig);
        if (sessionConfigurationN == null) {
            return false;
        }
        int iA = q().a(sessionConfigurationN).a();
        y0.a("FeatureCombinationQueryImpl", "isSupported: supported = " + iA + " for session config with " + x(sessionConfig));
        boolean z11 = iA == 1;
        Iterator<T> it2 = listL.iterator();
        while (it2.hasNext()) {
            i.a((AutoCloseable) it2.next());
        }
        return z11;
    }

    /* JADX INFO: renamed from: t0.q$a, reason: from toString */
    /* JADX INFO: compiled from: FeatureCombinationQueryImpl.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lt0/q$a;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroid/hardware/camera2/params/OutputConfiguration;", "value", "Landroid/media/ImageReader;", "backingImageReader", "<init>", "(Landroid/hardware/camera2/params/OutputConfiguration;Landroid/media/ImageReader;)V", "Ll30/j0;", "close", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/hardware/camera2/params/OutputConfiguration;", "e", "()Landroid/hardware/camera2/params/OutputConfiguration;", "b", "Landroid/media/ImageReader;", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class CloseableOutputConfiguration implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OutputConfiguration value;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final ImageReader backingImageReader;

        public CloseableOutputConfiguration(OutputConfiguration value, ImageReader imageReader) {
            s.i(value, "value");
            this.value = value;
            this.backingImageReader = imageReader;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            ImageReader imageReader = this.backingImageReader;
            if (imageReader != null) {
                imageReader.close();
            }
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final OutputConfiguration getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloseableOutputConfiguration)) {
                return false;
            }
            CloseableOutputConfiguration closeableOutputConfiguration = (CloseableOutputConfiguration) other;
            return s.e(this.value, closeableOutputConfiguration.value) && s.e(this.backingImageReader, closeableOutputConfiguration.backingImageReader);
        }

        public int hashCode() {
            int iHashCode = this.value.hashCode() * 31;
            ImageReader imageReader = this.backingImageReader;
            return iHashCode + (imageReader == null ? 0 : imageReader.hashCode());
        }

        public String toString() {
            return "CloseableOutputConfiguration(value=" + this.value + ", backingImageReader=" + this.backingImageReader + ')';
        }

        public /* synthetic */ CloseableOutputConfiguration(OutputConfiguration outputConfiguration, ImageReader imageReader, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(outputConfiguration, (i11 & 2) != 0 ? null : imageReader);
        }
    }
}
