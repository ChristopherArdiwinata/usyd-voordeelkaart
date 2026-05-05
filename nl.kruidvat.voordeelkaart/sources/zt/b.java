package zt;

import android.content.Context;
import com.google.firebase.abt.AbtException;
import cu.a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FirebaseABTesting.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yv.b<cu.a> f93585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f93586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f93587c = null;

    public b(Context context, yv.b<cu.a> bVar, String str) {
        this.f93585a = bVar;
        this.f93586b = str;
    }

    private void a(a.c cVar) {
        this.f93585a.get().a(cVar);
    }

    private void b(List<a> list) {
        ArrayDeque arrayDeque = new ArrayDeque(f());
        int i11 = i();
        for (a aVar : list) {
            while (arrayDeque.size() >= i11) {
                k(((a.c) arrayDeque.pollFirst()).f22762b);
            }
            a.c cVarF = aVar.f(this.f93586b);
            a(cVarF);
            arrayDeque.offer(cVarF);
        }
    }

    private static List<a> c(List<Map<String, String>> list) throws AbtException {
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, String>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a.b(it.next()));
        }
        return arrayList;
    }

    private boolean d(List<a> list, a aVar) {
        String strC = aVar.c();
        String strE = aVar.e();
        for (a aVar2 : list) {
            if (aVar2.c().equals(strC) && aVar2.e().equals(strE)) {
                return true;
            }
        }
        return false;
    }

    private List<a.c> f() {
        return this.f93585a.get().g(this.f93586b, "");
    }

    private ArrayList<a> g(List<a> list, List<a> list2) {
        ArrayList<a> arrayList = new ArrayList<>();
        for (a aVar : list) {
            if (!d(list2, aVar)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private ArrayList<a.c> h(List<a> list, List<a> list2) {
        ArrayList<a.c> arrayList = new ArrayList<>();
        for (a aVar : list) {
            if (!d(list2, aVar)) {
                arrayList.add(aVar.f(this.f93586b));
            }
        }
        return arrayList;
    }

    private int i() {
        if (this.f93587c == null) {
            this.f93587c = Integer.valueOf(this.f93585a.get().e(this.f93586b));
        }
        return this.f93587c.intValue();
    }

    private void k(String str) {
        this.f93585a.get().clearConditionalUserProperty(str, null, null);
    }

    private void l(Collection<a.c> collection) {
        Iterator<a.c> it = collection.iterator();
        while (it.hasNext()) {
            k(it.next().f22762b);
        }
    }

    private void n(List<a> list) throws AbtException {
        if (list.isEmpty()) {
            j();
            return;
        }
        List<a> listE = e();
        l(h(listE, list));
        b(g(list, listE));
    }

    private void o() throws AbtException {
        if (this.f93585a.get() == null) {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }

    public List<a> e() throws AbtException {
        o();
        List<a.c> listF = f();
        ArrayList arrayList = new ArrayList();
        Iterator<a.c> it = listF.iterator();
        while (it.hasNext()) {
            arrayList.add(a.a(it.next()));
        }
        return arrayList;
    }

    public void j() throws AbtException {
        o();
        l(f());
    }

    public void m(List<Map<String, String>> list) throws AbtException {
        o();
        if (list == null) {
            throw new IllegalArgumentException("The replacementExperiments list is null.");
        }
        n(c(list));
    }
}
