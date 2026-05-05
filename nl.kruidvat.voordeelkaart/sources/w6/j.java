package w6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import x6.o;

/* JADX INFO: compiled from: HelperWidget.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends e implements i {
    public e[] V0 = new e[4];
    public int W0 = 0;

    @Override // w6.i
    public void b() {
        this.W0 = 0;
        Arrays.fill(this.V0, (Object) null);
    }

    @Override // w6.i
    public void c(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i11 = this.W0 + 1;
        e[] eVarArr = this.V0;
        if (i11 > eVarArr.length) {
            this.V0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.V0;
        int i12 = this.W0;
        eVarArr2[i12] = eVar;
        this.W0 = i12 + 1;
    }

    @Override // w6.e
    public void n(e eVar, HashMap<e, e> map) {
        super.n(eVar, map);
        j jVar = (j) eVar;
        this.W0 = 0;
        int i11 = jVar.W0;
        for (int i12 = 0; i12 < i11; i12++) {
            c(map.get(jVar.V0[i12]));
        }
    }

    public void y1(ArrayList<o> arrayList, int i11, o oVar) {
        for (int i12 = 0; i12 < this.W0; i12++) {
            oVar.a(this.V0[i12]);
        }
        for (int i13 = 0; i13 < this.W0; i13++) {
            x6.i.a(this.V0[i13], i11, arrayList, oVar);
        }
    }

    public int z1(int i11) {
        int i12;
        int i13;
        for (int i14 = 0; i14 < this.W0; i14++) {
            e eVar = this.V0[i14];
            if (i11 == 0 && (i13 = eVar.S0) != -1) {
                return i13;
            }
            if (i11 == 1 && (i12 = eVar.T0) != -1) {
                return i12;
            }
        }
        return -1;
    }

    @Override // w6.i
    public void a(f fVar) {
    }
}
