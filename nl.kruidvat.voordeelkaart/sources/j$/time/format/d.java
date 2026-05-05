package j$.time.format;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e[] f40620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f40621b;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(List list, boolean z11) {
        ArrayList arrayList = (ArrayList) list;
        this((e[]) arrayList.toArray(new e[arrayList.size()]), z11);
    }

    public d(e[] eVarArr, boolean z11) {
        this.f40620a = eVarArr;
        this.f40621b = z11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r2 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        return true;
     */
    @Override // j$.time.format.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y(j$.time.format.x r8, java.lang.StringBuilder r9) {
        /*
            r7 = this;
            int r0 = r9.length()
            r1 = 1
            boolean r2 = r7.f40621b
            if (r2 == 0) goto Le
            int r3 = r8.f40689c
            int r3 = r3 + r1
            r8.f40689c = r3
        Le:
            j$.time.format.e[] r3 = r7.f40620a     // Catch: java.lang.Throwable -> L27
            int r4 = r3.length     // Catch: java.lang.Throwable -> L27
            r5 = 0
        L12:
            if (r5 >= r4) goto L2c
            r6 = r3[r5]     // Catch: java.lang.Throwable -> L27
            boolean r6 = r6.y(r8, r9)     // Catch: java.lang.Throwable -> L27
            if (r6 != 0) goto L29
            r9.setLength(r0)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L2f
        L21:
            int r9 = r8.f40689c
            int r9 = r9 - r1
            r8.f40689c = r9
            return r1
        L27:
            r9 = move-exception
            goto L30
        L29:
            int r5 = r5 + 1
            goto L12
        L2c:
            if (r2 == 0) goto L2f
            goto L21
        L2f:
            return r1
        L30:
            if (r2 == 0) goto L37
            int r0 = r8.f40689c
            int r0 = r0 - r1
            r8.f40689c = r0
        L37:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.d.y(j$.time.format.x, java.lang.StringBuilder):boolean");
    }

    @Override // j$.time.format.e
    public final int D(u uVar, CharSequence charSequence, int i11) {
        boolean z11 = this.f40621b;
        e[] eVarArr = this.f40620a;
        int i12 = 0;
        if (z11) {
            ArrayList arrayList = uVar.f40681d;
            c0 c0VarC = uVar.c();
            c0VarC.getClass();
            c0 c0Var = new c0();
            ((HashMap) c0Var.f40612a).putAll(c0VarC.f40612a);
            c0Var.f40613b = c0VarC.f40613b;
            c0Var.f40614c = c0VarC.f40614c;
            c0Var.f40615d = c0VarC.f40615d;
            arrayList.add(c0Var);
            int length = eVarArr.length;
            int iD = i11;
            while (i12 < length) {
                iD = eVarArr[i12].D(uVar, charSequence, iD);
                if (iD < 0) {
                    uVar.f40681d.remove(r8.size() - 1);
                    return i11;
                }
                i12++;
            }
            uVar.f40681d.remove(r8.size() - 2);
            return iD;
        }
        int length2 = eVarArr.length;
        while (i12 < length2) {
            i11 = eVarArr[i12].D(uVar, charSequence, i11);
            if (i11 < 0) {
                return i11;
            }
            i12++;
        }
        return i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        e[] eVarArr = this.f40620a;
        if (eVarArr != null) {
            boolean z11 = this.f40621b;
            sb2.append(z11 ? "[" : "(");
            for (e eVar : eVarArr) {
                sb2.append(eVar);
            }
            sb2.append(z11 ? "]" : ")");
        }
        return sb2.toString();
    }
}
