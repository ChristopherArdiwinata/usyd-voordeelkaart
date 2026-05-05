package com.tom_roush.pdfbox.contentstream.operator.state;

import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import g20.k;
import java.util.List;

/* JADX INFO: compiled from: SetMatrix.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends e20.c {
    @Override // e20.c
    public String b() {
        return "Tm";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws MissingOperandException {
        if (list.size() < 6) {
            throw new MissingOperandException(bVar, list);
        }
        if (a(list, k.class)) {
            a30.c cVar = new a30.c(((k) list.get(0)).r0(), ((k) list.get(1)).r0(), ((k) list.get(2)).r0(), ((k) list.get(3)).r0(), ((k) list.get(4)).r0(), ((k) list.get(5)).r0());
            this.f24709a.C(cVar);
            this.f24709a.B(cVar.clone());
        }
    }
}
