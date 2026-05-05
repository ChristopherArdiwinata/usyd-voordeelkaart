package b1;

import androidx.camera.core.impl.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CaptureBundles.java */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: compiled from: CaptureBundles.java */
    static final class a implements i1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<androidx.camera.core.impl.j> f9389a;

        a(List<androidx.camera.core.impl.j> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f9389a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // i1.v0
        public List<androidx.camera.core.impl.j> a() {
            return this.f9389a;
        }
    }

    static i1.v0 a(androidx.camera.core.impl.j... jVarArr) {
        return new a(Arrays.asList(jVarArr));
    }

    public static i1.v0 b() {
        return a(new j.a());
    }
}
