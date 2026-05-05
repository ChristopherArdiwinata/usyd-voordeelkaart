package j$.time.format;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.o f40663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f40664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f40665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i f40666d;

    public q(j$.time.temporal.o oVar, e0 e0Var, a0 a0Var) {
        this.f40663a = oVar;
        this.f40664b = e0Var;
        this.f40665c = a0Var;
    }

    @Override // j$.time.format.e
    public final boolean y(x xVar, StringBuilder sb2) {
        String strC;
        Long lA = xVar.a(this.f40663a);
        DateTimeFormatter dateTimeFormatter = xVar.f40688b;
        if (lA == null) {
            return false;
        }
        j$.time.chrono.j jVar = (j$.time.chrono.j) xVar.f40687a.e(j$.time.temporal.p.f40745b);
        if (jVar == null || jVar == j$.time.chrono.q.f40565c) {
            strC = this.f40665c.c(this.f40663a, lA.longValue(), this.f40664b, dateTimeFormatter.f40590b);
        } else {
            strC = this.f40665c.b(jVar, this.f40663a, lA.longValue(), this.f40664b, dateTimeFormatter.f40590b);
        }
        if (strC != null) {
            sb2.append(strC);
            return true;
        }
        if (this.f40666d == null) {
            this.f40666d = new i(this.f40663a, 1, 19, d0.NORMAL);
        }
        return this.f40666d.y(xVar, sb2);
    }

    @Override // j$.time.format.e
    public final int D(u uVar, CharSequence charSequence, int i11) {
        Iterator itE;
        a0 a0Var = this.f40665c;
        j$.time.temporal.o oVar = this.f40663a;
        int length = charSequence.length();
        if (i11 >= 0 && i11 <= length) {
            boolean z11 = uVar.f40680c;
            DateTimeFormatter dateTimeFormatter = uVar.f40678a;
            e0 e0Var = z11 ? this.f40664b : null;
            j$.time.chrono.j jVar = uVar.c().f40614c;
            if (jVar == null && (jVar = uVar.f40678a.f40593e) == null) {
                jVar = j$.time.chrono.q.f40565c;
            }
            j$.time.chrono.j jVar2 = jVar;
            if (jVar2 == null || jVar2 == j$.time.chrono.q.f40565c) {
                itE = a0Var.e(oVar, e0Var, dateTimeFormatter.f40590b);
            } else {
                itE = a0Var.d(jVar2, oVar, e0Var, dateTimeFormatter.f40590b);
            }
            Iterator it = itE;
            if (it != null) {
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    if (uVar.g(str, 0, charSequence, i11, str.length())) {
                        return uVar.f(this.f40663a, ((Long) entry.getValue()).longValue(), i11, str.length() + i11);
                    }
                }
                if (oVar == j$.time.temporal.a.ERA && !uVar.f40680c) {
                    Iterator it2 = jVar2.C().iterator();
                    while (it2.hasNext()) {
                        String string = ((j$.time.chrono.k) it2.next()).toString();
                        if (uVar.g(string, 0, charSequence, i11, string.length())) {
                            return uVar.f(this.f40663a, r7.getValue(), i11, string.length() + i11);
                        }
                    }
                }
                if (uVar.f40680c) {
                    return ~i11;
                }
            }
            if (this.f40666d == null) {
                this.f40666d = new i(this.f40663a, 1, 19, d0.NORMAL);
            }
            return this.f40666d.D(uVar, charSequence, i11);
        }
        throw new IndexOutOfBoundsException();
    }

    public final String toString() {
        e0 e0Var = e0.FULL;
        j$.time.temporal.o oVar = this.f40663a;
        e0 e0Var2 = this.f40664b;
        if (e0Var2 == e0Var) {
            return "Text(" + oVar + ")";
        }
        return "Text(" + oVar + "," + e0Var2 + ")";
    }
}
