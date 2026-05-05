package androidx.camera.core.impl;

import androidx.camera.core.impl.i;

/* JADX INFO: compiled from: CaptureStage.java */
/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: compiled from: CaptureStage.java */
    public static final class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f3983a = new i.a().h();

        @Override // androidx.camera.core.impl.j
        public i a() {
            return this.f3983a;
        }

        @Override // androidx.camera.core.impl.j
        public int getId() {
            return 0;
        }
    }

    i a();

    int getId();
}
