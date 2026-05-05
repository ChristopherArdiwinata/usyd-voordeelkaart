package jm;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CompoundTrimPathContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<u> f42280a = new ArrayList();

    void a(u uVar) {
        this.f42280a.add(uVar);
    }

    public void b(Path path) {
        for (int size = this.f42280a.size() - 1; size >= 0; size--) {
            vm.m.b(path, this.f42280a.get(size));
        }
    }
}
