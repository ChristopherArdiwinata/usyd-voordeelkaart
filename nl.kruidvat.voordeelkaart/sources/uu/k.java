package uu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: RolloutAssignmentList.java */
/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<j> f76541a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76542b;

    public k(int i11) {
        this.f76542b = i11;
    }

    public List<f0.e.d.AbstractC1223e> a() {
        List<j> listB = b();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listB.size(); i11++) {
            arrayList.add(listB.get(i11).h());
        }
        return arrayList;
    }

    public synchronized List<j> b() {
        return Collections.unmodifiableList(new ArrayList(this.f76541a));
    }

    public synchronized boolean c(List<j> list) {
        this.f76541a.clear();
        if (list.size() <= this.f76542b) {
            return this.f76541a.addAll(list);
        }
        pu.g.f().k("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f76542b);
        return this.f76541a.addAll(list.subList(0, this.f76542b));
    }
}
