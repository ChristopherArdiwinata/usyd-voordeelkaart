package qm;

import hm.a0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public class q implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f63458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f63459c;

    public q(String str, List<c> list, boolean z11) {
        this.f63457a = str;
        this.f63458b = list;
        this.f63459c = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.d(a0Var, bVar, this, fVar);
    }

    public List<c> b() {
        return this.f63458b;
    }

    public String c() {
        return this.f63457a;
    }

    public boolean d() {
        return this.f63459c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f63457a + "' Shapes: " + Arrays.toString(this.f63458b.toArray()) + '}';
    }
}
