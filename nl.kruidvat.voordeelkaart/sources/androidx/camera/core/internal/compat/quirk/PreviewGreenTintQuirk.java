package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import b1.a2;
import com.adyen.threeds2.R;
import i1.z1;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: PreviewGreenTintQuirk.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/camera/core/internal/compat/quirk/PreviewGreenTintQuirk;", "Li1/z1;", "<init>", "()V", "", "e", "()Z", "", "cameraId", "", "Lb1/a2;", "appUseCases", "f", "(Ljava/lang/String;Ljava/util/Collection;)Z", "g", "d", "isMotoE20", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PreviewGreenTintQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PreviewGreenTintQuirk f4073a = new PreviewGreenTintQuirk();

    private PreviewGreenTintQuirk() {
    }

    private final boolean d() {
        return r.H("motorola", Build.BRAND, true) && r.H("moto e20", Build.MODEL, true);
    }

    public static final boolean e() {
        return f4073a.d();
    }

    public static final boolean f(String cameraId, Collection<? extends a2> appUseCases) {
        s.i(cameraId, "cameraId");
        s.i(appUseCases, "appUseCases");
        PreviewGreenTintQuirk previewGreenTintQuirk = f4073a;
        if (previewGreenTintQuirk.d()) {
            return previewGreenTintQuirk.g(cameraId, appUseCases);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean g(java.lang.String r6, java.util.Collection<? extends b1.a2> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "0"
            boolean r6 = kotlin.jvm.internal.s.e(r6, r0)
            r0 = 0
            if (r6 == 0) goto L73
            int r6 = r7.size()
            r1 = 2
            if (r6 == r1) goto L11
            goto L73
        L11:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r6 = r7 instanceof java.util.Collection
            r1 = 1
            if (r6 == 0) goto L23
            r2 = r7
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L23
        L21:
            r2 = r0
            goto L38
        L23:
            java.util.Iterator r2 = r7.iterator()
        L27:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r2.next()
            b1.a2 r3 = (b1.a2) r3
            boolean r3 = r3 instanceof b1.g1
            if (r3 == 0) goto L27
            r2 = r1
        L38:
            if (r6 == 0) goto L45
            r6 = r7
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L45
        L43:
            r6 = r0
            goto L6e
        L45:
            java.util.Iterator r6 = r7.iterator()
        L49:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L43
            java.lang.Object r7 = r6.next()
            b1.a2 r7 = (b1.a2) r7
            androidx.camera.core.impl.d0 r3 = r7.l()
            androidx.camera.core.impl.k$a<androidx.camera.core.impl.e0$b> r4 = androidx.camera.core.impl.d0.G
            boolean r3 = r3.b(r4)
            if (r3 == 0) goto L49
            androidx.camera.core.impl.d0 r7 = r7.l()
            androidx.camera.core.impl.e0$b r7 = r7.W()
            androidx.camera.core.impl.e0$b r3 = androidx.camera.core.impl.e0.b.VIDEO_CAPTURE
            if (r7 != r3) goto L49
            r6 = r1
        L6e:
            if (r2 == 0) goto L73
            if (r6 == 0) goto L73
            return r1
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk.g(java.lang.String, java.util.Collection):boolean");
    }
}
