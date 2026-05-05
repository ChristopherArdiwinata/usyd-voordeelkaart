package cj0;

import aj0.t;
import java.util.Iterator;
import java.util.function.Function;
import org.jsoup.nodes.m;

/* JADX INFO: compiled from: Elements.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends j<m> {
    public d() {
    }

    public String i(String str) {
        Iterator<T> it = iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (mVar.B(str)) {
                return mVar.c(str);
            }
        }
        return "";
    }

    @Override // java.util.ArrayList
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public d clone() {
        d dVar = new d(size());
        Iterator<T> it = iterator();
        while (it.hasNext()) {
            dVar.add(((m) it.next()).q());
        }
        return dVar;
    }

    public String l() {
        return (String) stream().map(new Function() { // from class: cj0.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((m) obj).b1();
            }
        }).collect(t.s("\n"));
    }

    @Override // cj0.j
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public d b() {
        super.b();
        return this;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m remove(int i11) {
        return (m) super.remove(i11);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m set(int i11, m mVar) {
        return (m) super.set(i11, mVar);
    }

    public String p() {
        return (String) stream().map(new Function() { // from class: cj0.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((m) obj).w1();
            }
        }).collect(t.s(" "));
    }

    public d(int i11) {
        super(i11);
    }
}
