package qm;

import hm.a0;
import hm.b0;

/* JADX INFO: compiled from: MergePaths.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f63423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f63424c;

    /* JADX INFO: compiled from: MergePaths.java */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a b(int i11) {
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public j(String str, a aVar, boolean z11) {
        this.f63422a = str;
        this.f63423b = aVar;
        this.f63424c = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        if (a0Var.S(b0.MergePathsApi19)) {
            return new jm.l(this);
        }
        vm.e.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public a b() {
        return this.f63423b;
    }

    public String c() {
        return this.f63422a;
    }

    public boolean d() {
        return this.f63424c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f63423b + '}';
    }
}
