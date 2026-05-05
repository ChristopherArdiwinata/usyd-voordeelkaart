package androidx.camera.core.impl;

import android.content.Context;
import androidx.camera.core.InitializationException;

/* JADX INFO: compiled from: UseCaseConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f3946a = new a();

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    class a implements e0 {
        a() {
        }

        @Override // androidx.camera.core.impl.e0
        public k a(b bVar, int i11) {
            return null;
        }
    }

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public interface c {
        e0 a(Context context) throws InitializationException;
    }

    k a(b bVar, int i11);
}
