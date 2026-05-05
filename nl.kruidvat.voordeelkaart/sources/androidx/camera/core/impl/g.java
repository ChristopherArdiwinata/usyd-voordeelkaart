package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraValidator;
import b1.i1;

/* JADX INFO: compiled from: CameraProviderExecutionState.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Throwable f3959d;

    public g(long j11, int i11, Throwable th2) {
        this.f3958c = SystemClock.elapsedRealtime() - j11;
        this.f3957b = i11;
        if (th2 instanceof CameraValidator.CameraIdListIncorrectException) {
            this.f3956a = 2;
            this.f3959d = th2;
            return;
        }
        if (!(th2 instanceof InitializationException)) {
            this.f3956a = 0;
            this.f3959d = th2;
            return;
        }
        Throwable cause = th2.getCause();
        th2 = cause != null ? cause : th2;
        this.f3959d = th2;
        if (th2 instanceof CameraUnavailableException) {
            this.f3956a = 2;
        } else if (th2 instanceof IllegalArgumentException) {
            this.f3956a = 1;
        } else {
            this.f3956a = 0;
        }
    }

    @Override // b1.i1.b
    public int a() {
        return this.f3956a;
    }

    @Override // b1.i1.b
    public Throwable b() {
        return this.f3959d;
    }

    @Override // b1.i1.b
    public long c() {
        return this.f3958c;
    }
}
