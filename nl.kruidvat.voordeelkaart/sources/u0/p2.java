package u0;

import android.hardware.camera2.CameraManager;
import android.util.Log;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.concurrent.futures.c;
import b1.o;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Camera2PresenceSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lu0/p2;", "Li1/b;", "", "", "initialCameraIds", "Lv0/o0;", "cameraManager", "Ljava/util/concurrent/Executor;", "systemCallbackExecutor", "<init>", "(Ljava/util/List;Lv0/o0;Ljava/util/concurrent/Executor;)V", "Lcom/google/common/util/concurrent/f;", "Ll30/j0;", "p", "(Lcom/google/common/util/concurrent/f;)V", "f", "()V", "g", "Lb1/o;", "b", "()Lcom/google/common/util/concurrent/f;", "Lv0/o0;", "Ljava/util/concurrent/Executor;", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "h", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "systemAvailabilityCallback", "i", "a", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p2 extends i1.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f74594i = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final v0.o0 cameraManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Executor systemCallbackExecutor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private CameraManager.AvailabilityCallback systemAvailabilityCallback;

    /* JADX INFO: compiled from: Camera2PresenceSource.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lu0/p2$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: Camera2PresenceSource.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"u0/p2$b", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "", "cameraId", "Ll30/j0;", "onCameraAvailable", "(Ljava/lang/String;)V", "onCameraUnavailable", "onCameraAccessPrioritiesChanged", "()V", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends CameraManager.AvailabilityCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            Log.d("Camera2PresenceSrc", "System onCameraAccessPrioritiesChanged.");
            p2 p2Var = p2.this;
            p2Var.p(p2Var.b());
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String cameraId) {
            kotlin.jvm.internal.s.i(cameraId, "cameraId");
            Log.d("Camera2PresenceSrc", "System onCameraAvailable: " + cameraId);
            p2 p2Var = p2.this;
            p2Var.p(p2Var.b());
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String cameraId) {
            kotlin.jvm.internal.s.i(cameraId, "cameraId");
            Log.d("Camera2PresenceSrc", "System onCameraUnavailable: " + cameraId);
            p2 p2Var = p2.this;
            p2Var.p(p2Var.b());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(List<String> initialCameraIds, v0.o0 cameraManager, Executor systemCallbackExecutor) {
        super(initialCameraIds);
        kotlin.jvm.internal.s.i(initialCameraIds, "initialCameraIds");
        kotlin.jvm.internal.s.i(cameraManager, "cameraManager");
        kotlin.jvm.internal.s.i(systemCallbackExecutor, "systemCallbackExecutor");
        this.cameraManager = cameraManager;
        this.systemCallbackExecutor = systemCallbackExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object n(final p2 p2Var, final c.a completer) {
        kotlin.jvm.internal.s.i(completer, "completer");
        p2Var.systemCallbackExecutor.execute(new Runnable() { // from class: u0.o2
            @Override // java.lang.Runnable
            public final void run() {
                p2.o(this.f74583a, completer);
            }
        });
        return "FetchData for CameraAvailability";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(p2 p2Var, c.a aVar) {
        try {
            String[] strArrD = p2Var.cameraManager.d();
            kotlin.jvm.internal.s.h(strArrD, "getCameraIdList(...)");
            ArrayList arrayList = new ArrayList(strArrD.length);
            for (String str : strArrD) {
                o.Companion companion = b1.o.INSTANCE;
                kotlin.jvm.internal.s.f(str);
                arrayList.add(o.Companion.d(companion, str, null, null, 6, null));
            }
            Log.d("Camera2PresenceSrc", "[FetchData] Refreshed camera list: " + kotlin.collections.u.C0(arrayList, null, null, null, 0, null, null, 63, null));
            p2Var.h(arrayList);
            aVar.c(arrayList);
        } catch (CameraAccessExceptionCompat e11) {
            Log.e("Camera2PresenceSrc", "[FetchData] Failed to get camera list for refresh.", e11);
            CameraUnavailableException cameraUnavailableExceptionA = z2.a(e11);
            kotlin.jvm.internal.s.h(cameraUnavailableExceptionA, "createFrom(...)");
            p2Var.i(cameraUnavailableExceptionA);
            aVar.f(cameraUnavailableExceptionA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(com.google.common.util.concurrent.f<?> fVar) {
        l1.n.z(fVar);
    }

    @Override // i1.v1
    public com.google.common.util.concurrent.f<List<b1.o>> b() {
        com.google.common.util.concurrent.f<List<b1.o>> fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.n2
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return p2.n(this.f74556a, aVar);
            }
        });
        kotlin.jvm.internal.s.h(fVarA, "getFuture(...)");
        return fVarA;
    }

    @Override // i1.b
    public void f() {
        if (this.systemAvailabilityCallback != null) {
            Log.w("Camera2PresenceSrc", "Monitoring already started. Unregistering existing callback.");
            g();
        }
        Log.i("Camera2PresenceSrc", "Starting system availability monitoring.");
        b bVar = new b();
        this.systemAvailabilityCallback = bVar;
        v0.o0 o0Var = this.cameraManager;
        Executor executor = this.systemCallbackExecutor;
        kotlin.jvm.internal.s.f(bVar);
        o0Var.g(executor, bVar);
        p(b());
    }

    @Override // i1.b
    public void g() {
        Log.i("Camera2PresenceSrc", "Stopping system availability monitoring.");
        CameraManager.AvailabilityCallback availabilityCallback = this.systemAvailabilityCallback;
        if (availabilityCallback != null) {
            try {
                try {
                    this.cameraManager.h(availabilityCallback);
                    l30.j0 j0Var = l30.j0.f45804a;
                } catch (Exception e11) {
                    Log.w("Camera2PresenceSrc", "Failed to unregister system availability callback.", e11);
                }
            } finally {
                this.systemAvailabilityCallback = null;
            }
        }
    }
}
