package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PDDefaultAttributeObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends a {
    public b() {
    }

    public List<String> m() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<g20.i, g20.b>> it = d0().D0().iterator();
        while (it.hasNext()) {
            g20.i key = it.next().getKey();
            if (!g20.i.I7.equals(key)) {
                arrayList.add(key.A0());
            }
        }
        return arrayList;
    }

    public g20.b n(String str) {
        return d0().W1(str);
    }

    protected g20.b o(String str, g20.b bVar) {
        g20.b bVarW1 = d0().W1(str);
        return bVarW1 == null ? bVar : bVarW1;
    }

    public void p(String str, g20.b bVar) {
        g20.b bVarN = n(str);
        d0().x2(g20.i.D0(str), bVar);
        j(bVarN, bVar);
    }

    @Override // com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", attributes={");
        Iterator<String> it = m().iterator();
        while (it.hasNext()) {
            String next = it.next();
            sb2.append(next);
            sb2.append('=');
            sb2.append(n(next));
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public b(g20.d dVar) {
        super(dVar);
    }
}
