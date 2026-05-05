package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends j implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final List f15567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final List f15568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected t4 f15569e;

    private o(o oVar) {
        super(oVar.f15438a);
        ArrayList arrayList = new ArrayList(oVar.f15567c.size());
        this.f15567c = arrayList;
        arrayList.addAll(oVar.f15567c);
        ArrayList arrayList2 = new ArrayList(oVar.f15568d.size());
        this.f15568d = arrayList2;
        arrayList2.addAll(oVar.f15568d);
        this.f15569e = oVar.f15569e;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final p j(t4 t4Var, List list) {
        t4 t4VarC = this.f15569e.c();
        int i11 = 0;
        while (true) {
            List list2 = this.f15567c;
            if (i11 >= list2.size()) {
                break;
            }
            if (i11 < list.size()) {
                t4VarC.f((String) list2.get(i11), t4Var.a((p) list.get(i11)));
            } else {
                t4VarC.f((String) list2.get(i11), p.f15590w);
            }
            i11++;
        }
        for (p pVar : this.f15568d) {
            p pVarA = t4VarC.a(pVar);
            if (pVarA instanceof q) {
                pVarA = t4VarC.a(pVar);
            }
            if (pVarA instanceof h) {
                return ((h) pVarA).a();
            }
        }
        return p.f15590w;
    }

    @Override // com.google.android.gms.internal.measurement.j, com.google.android.gms.internal.measurement.p
    public final p l() {
        return new o(this);
    }

    public o(String str, List list, List list2, t4 t4Var) {
        super(str);
        this.f15567c = new ArrayList();
        this.f15569e = t4Var;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f15567c.add(((p) it.next()).e());
            }
        }
        this.f15568d = new ArrayList(list2);
    }
}
