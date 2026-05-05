package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f15213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t4 f15214b;

    a0(j jVar, t4 t4Var) {
        this.f15213a = jVar;
        this.f15214b = t4Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        p pVar = (p) obj;
        p pVar2 = (p) obj2;
        if (pVar instanceof u) {
            return !(pVar2 instanceof u) ? 1 : 0;
        }
        if (pVar2 instanceof u) {
            return -1;
        }
        j jVar = this.f15213a;
        return jVar == null ? pVar.e().compareTo(pVar2.e()) : (int) u5.i(jVar.j(this.f15214b, Arrays.asList(pVar, pVar2)).g().doubleValue());
    }
}
