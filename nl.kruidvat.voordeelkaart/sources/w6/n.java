package w6;

import java.util.ArrayList;

/* JADX INFO: compiled from: WidgetContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends e {
    public ArrayList<e> V0;

    public n() {
        this.V0 = new ArrayList<>();
    }

    public void A1() {
        ArrayList<e> arrayList = this.V0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            e eVar = this.V0.get(i11);
            if (eVar instanceof n) {
                ((n) eVar).A1();
            }
        }
    }

    @Override // w6.e
    public void B0(p6.c cVar) {
        super.B0(cVar);
        int size = this.V0.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.V0.get(i11).B0(cVar);
        }
    }

    public void B1(e eVar) {
        this.V0.remove(eVar);
        eVar.x0();
    }

    public void C1() {
        this.V0.clear();
    }

    public void c(e eVar) {
        this.V0.add(eVar);
        if (eVar.N() != null) {
            ((n) eVar.N()).B1(eVar);
        }
        eVar.j1(this);
    }

    @Override // w6.e
    public void x0() {
        this.V0.clear();
        super.x0();
    }

    public void y1(e... eVarArr) {
        for (e eVar : eVarArr) {
            c(eVar);
        }
    }

    public ArrayList<e> z1() {
        return this.V0;
    }

    public n(int i11, int i12) {
        super(i11, i12);
        this.V0 = new ArrayList<>();
    }
}
