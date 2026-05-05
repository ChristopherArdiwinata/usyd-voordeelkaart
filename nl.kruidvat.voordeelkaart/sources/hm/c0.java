package hm;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: compiled from: LottieFeatureFlags.java */
/* JADX INFO: loaded from: classes3.dex */
class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashSet<b0> f35398a = new HashSet<>();

    c0() {
    }

    public boolean a(b0 b0Var, boolean z11) {
        if (!z11) {
            return this.f35398a.remove(b0Var);
        }
        if (Build.VERSION.SDK_INT >= b0Var.minRequiredSdkVersion) {
            return this.f35398a.add(b0Var);
        }
        vm.e.c(String.format("%s is not supported pre SDK %d", b0Var.name(), Integer.valueOf(b0Var.minRequiredSdkVersion)));
        return false;
    }

    public boolean b(b0 b0Var) {
        return this.f35398a.contains(b0Var);
    }
}
