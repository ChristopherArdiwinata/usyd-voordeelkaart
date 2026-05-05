package jm;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import qm.j;

/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements m, j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f42346d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final qm.j f42348f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f42343a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f42344b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f42345c = new Path();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<m> f42347e = new ArrayList();

    /* JADX INFO: compiled from: MergePathsContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42349a;

        static {
            int[] iArr = new int[j.a.values().length];
            f42349a = iArr;
            try {
                iArr[j.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42349a[j.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42349a[j.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42349a[j.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42349a[j.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(qm.j jVar) {
        this.f42346d = jVar.c();
        this.f42348f = jVar;
    }

    private void a() {
        for (int i11 = 0; i11 < this.f42347e.size(); i11++) {
            this.f42345c.addPath(this.f42347e.get(i11).getPath());
        }
    }

    private void e(Path.Op op2) {
        this.f42344b.reset();
        this.f42343a.reset();
        for (int size = this.f42347e.size() - 1; size >= 1; size--) {
            m mVar = this.f42347e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List<m> listL = dVar.l();
                for (int size2 = listL.size() - 1; size2 >= 0; size2--) {
                    Path path = listL.get(size2).getPath();
                    path.transform(dVar.m());
                    this.f42344b.addPath(path);
                }
            } else {
                this.f42344b.addPath(mVar.getPath());
            }
        }
        m mVar2 = this.f42347e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List<m> listL2 = dVar2.l();
            for (int i11 = 0; i11 < listL2.size(); i11++) {
                Path path2 = listL2.get(i11).getPath();
                path2.transform(dVar2.m());
                this.f42343a.addPath(path2);
            }
        } else {
            this.f42343a.set(mVar2.getPath());
        }
        this.f42345c.op(this.f42343a, this.f42344b, op2);
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < this.f42347e.size(); i11++) {
            this.f42347e.get(i11).b(list, list2);
        }
    }

    @Override // jm.m
    public Path getPath() {
        this.f42345c.reset();
        if (this.f42348f.d()) {
            return this.f42345c;
        }
        int i11 = a.f42349a[this.f42348f.b().ordinal()];
        if (i11 == 1) {
            a();
        } else if (i11 == 2) {
            e(Path.Op.UNION);
        } else if (i11 == 3) {
            e(Path.Op.REVERSE_DIFFERENCE);
        } else if (i11 == 4) {
            e(Path.Op.INTERSECT);
        } else if (i11 == 5) {
            e(Path.Op.XOR);
        }
        return this.f42345c;
    }

    @Override // jm.j
    public void h(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof m) {
                this.f42347e.add((m) cVarPrevious);
                listIterator.remove();
            }
        }
    }
}
