package androidx.camera.extensions.internal.compat.quirk;

import i1.a2;
import i1.z1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DeviceQuirksLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    static List<z1> a(a2 a2Var) {
        ArrayList arrayList = new ArrayList();
        if (a2Var.a(ExtensionDisabledQuirk.class, ExtensionDisabledQuirk.h())) {
            arrayList.add(new ExtensionDisabledQuirk());
        }
        if (a2Var.a(CrashWhenOnDisableTooSoon.class, CrashWhenOnDisableTooSoon.d())) {
            arrayList.add(new CrashWhenOnDisableTooSoon());
        }
        if (a2Var.a(GetAvailableKeysNeedsOnInit.class, GetAvailableKeysNeedsOnInit.d())) {
            arrayList.add(new GetAvailableKeysNeedsOnInit());
        }
        if (a2Var.a(CaptureOutputSurfaceOccupiedQuirk.class, CaptureOutputSurfaceOccupiedQuirk.d())) {
            arrayList.add(new CaptureOutputSurfaceOccupiedQuirk());
        }
        if (a2Var.a(EnsurePostviewFormatEquivalenceQuirk.class, EnsurePostviewFormatEquivalenceQuirk.d())) {
            arrayList.add(new EnsurePostviewFormatEquivalenceQuirk());
        }
        if (a2Var.a(AvoidPostviewAvailabilityCheckQuirk.class, AvoidPostviewAvailabilityCheckQuirk.d())) {
            arrayList.add(new AvoidPostviewAvailabilityCheckQuirk());
        }
        if (a2Var.a(AvoidCaptureProcessProgressAvailabilityCheckQuirk.class, AvoidCaptureProcessProgressAvailabilityCheckQuirk.d())) {
            arrayList.add(new AvoidCaptureProcessProgressAvailabilityCheckQuirk());
        }
        return arrayList;
    }
}
