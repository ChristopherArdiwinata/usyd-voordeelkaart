package org.jsoup.select;

import aj0.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToIntFunction;
import org.jsoup.nodes.m;
import org.jsoup.nodes.s;

/* JADX INFO: compiled from: CombiningEvaluator.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<d> f58957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<d> f58958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f58959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f58960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f58961e;

    /* JADX INFO: compiled from: CombiningEvaluator.java */
    public static final class a extends c {
        public a(Collection<d> collection) {
            super(collection);
        }

        @Override // org.jsoup.select.d
        public boolean f(m mVar, m mVar2) {
            for (int i11 = 0; i11 < this.f58959c; i11++) {
                if (!this.f58958b.get(i11).f(mVar, mVar2)) {
                    return false;
                }
            }
            return true;
        }

        @Override // org.jsoup.select.d
        public boolean g(m mVar, s sVar) {
            for (int i11 = 0; i11 < this.f58959c; i11++) {
                if (!this.f58958b.get(i11).g(mVar, sVar)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return t.p(this.f58957a, "");
        }

        a(d... dVarArr) {
            this(Arrays.asList(dVarArr));
        }
    }

    c() {
        this.f58959c = 0;
        this.f58960d = 0;
        this.f58957a = new ArrayList<>();
        this.f58958b = new ArrayList();
    }

    @Override // org.jsoup.select.d
    protected int e() {
        return this.f58960d;
    }

    @Override // org.jsoup.select.d
    protected void i() {
        Iterator<d> it = this.f58957a.iterator();
        while (it.hasNext()) {
            it.next().i();
        }
        super.i();
    }

    @Override // org.jsoup.select.d
    boolean j() {
        return this.f58961e;
    }

    public void k(d dVar) {
        this.f58957a.add(dVar);
        l();
    }

    void l() {
        this.f58959c = this.f58957a.size();
        this.f58960d = 0;
        Iterator<d> it = this.f58957a.iterator();
        while (it.hasNext()) {
            this.f58960d += it.next().e();
        }
        this.f58958b.clear();
        this.f58958b.addAll(this.f58957a);
        this.f58958b.sort(Comparator.comparingInt(new ToIntFunction() { // from class: org.jsoup.select.b
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((d) obj).e();
            }
        }));
        Iterator<d> it2 = this.f58957a.iterator();
        while (it2.hasNext()) {
            if (it2.next().j()) {
                this.f58961e = true;
                return;
            }
        }
    }

    /* JADX INFO: compiled from: CombiningEvaluator.java */
    public static final class b extends c {
        public b(Collection<d> collection) {
            if (this.f58959c > 1) {
                this.f58957a.add(new a(collection));
            } else {
                this.f58957a.addAll(collection);
            }
            l();
        }

        @Override // org.jsoup.select.d
        public boolean f(m mVar, m mVar2) {
            for (int i11 = 0; i11 < this.f58959c; i11++) {
                if (this.f58958b.get(i11).f(mVar, mVar2)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.jsoup.select.d
        public boolean g(m mVar, s sVar) {
            for (int i11 = 0; i11 < this.f58959c; i11++) {
                if (this.f58958b.get(i11).g(mVar, sVar)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return t.p(this.f58957a, ", ");
        }

        b(d... dVarArr) {
            this(Arrays.asList(dVarArr));
        }
    }

    c(Collection<d> collection) {
        this();
        this.f58957a.addAll(collection);
        l();
    }
}
