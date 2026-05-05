package xh0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import xh0.g;
import xh0.i;
import xh0.j;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient k f87448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<c> f87450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f87451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f87452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<u> f87453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<Integer, LinkedList<u>> f87454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Stack<u> f87455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<Integer, u> f87456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f87457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f87458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private transient int f87459l;

    a(a aVar) {
        this.f87448a = new k(aVar.f87448a.d());
        this.f87449b = aVar.f87449b;
        this.f87451d = aVar.f87451d;
        this.f87452e = aVar.f87452e;
        ArrayList arrayList = new ArrayList();
        this.f87453f = arrayList;
        arrayList.addAll(aVar.f87453f);
        this.f87454g = new TreeMap();
        for (Integer num : aVar.f87454g.keySet()) {
            this.f87454g.put(num, (LinkedList) aVar.f87454g.get(num).clone());
        }
        Stack<u> stack = new Stack<>();
        this.f87455h = stack;
        stack.addAll(aVar.f87455h);
        this.f87450c = new ArrayList();
        Iterator<c> it = aVar.f87450c.iterator();
        while (it.hasNext()) {
            this.f87450c.add(it.next().clone());
        }
        this.f87456i = new TreeMap(aVar.f87456i);
        this.f87457j = aVar.f87457j;
        this.f87459l = aVar.f87459l;
        this.f87458k = aVar.f87458k;
    }

    private c a() {
        c cVar = null;
        for (c cVar2 : this.f87450c) {
            if (!cVar2.i() && cVar2.j() && (cVar == null || cVar2.b() < cVar.b() || (cVar2.b() == cVar.b() && cVar2.c() < cVar.c()))) {
                cVar = cVar2;
            }
        }
        return cVar;
    }

    private void e(byte[] bArr, byte[] bArr2, j jVar) {
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        i iVar = (i) new i.b().g(jVar.b()).h(jVar.c()).l();
        g gVar = (g) new g.b().g(jVar.b()).h(jVar.c()).k();
        for (int i11 = 0; i11 < (1 << this.f87449b); i11++) {
            jVar = (j) new j.b().g(jVar.b()).h(jVar.c()).p(i11).n(jVar.e()).o(jVar.f()).f(jVar.a()).l();
            k kVar = this.f87448a;
            kVar.h(kVar.g(bArr2, jVar), bArr);
            n nVarE = this.f87448a.e(jVar);
            iVar = (i) new i.b().g(iVar.b()).h(iVar.c()).n(i11).o(iVar.f()).p(iVar.g()).f(iVar.a()).l();
            u uVarA = v.a(this.f87448a, nVarE, iVar);
            gVar = (g) new g.b().g(gVar.b()).h(gVar.c()).n(i11).f(gVar.a()).k();
            while (!this.f87455h.isEmpty() && this.f87455h.peek().a() == uVarA.a()) {
                int iA = i11 / (1 << uVarA.a());
                if (iA == 1) {
                    this.f87453f.add(uVarA);
                }
                if (iA == 3 && uVarA.a() < this.f87449b - this.f87451d) {
                    this.f87450c.get(uVarA.a()).k(uVarA);
                }
                if (iA >= 3 && (iA & 1) == 1 && uVarA.a() >= this.f87449b - this.f87451d && uVarA.a() <= this.f87449b - 2) {
                    if (this.f87454g.get(Integer.valueOf(uVarA.a())) == null) {
                        LinkedList<u> linkedList = new LinkedList<>();
                        linkedList.add(uVarA);
                        this.f87454g.put(Integer.valueOf(uVarA.a()), linkedList);
                    } else {
                        this.f87454g.get(Integer.valueOf(uVarA.a())).add(uVarA);
                    }
                }
                g gVar2 = (g) new g.b().g(gVar.b()).h(gVar.c()).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a()).k();
                u uVarB = v.b(this.f87448a, this.f87455h.pop(), uVarA, gVar2);
                u uVar = new u(uVarB.a() + 1, uVarB.b());
                gVar = (g) new g.b().g(gVar2.b()).h(gVar2.c()).m(gVar2.e() + 1).n(gVar2.f()).f(gVar2.a()).k();
                uVarA = uVar;
            }
            this.f87455h.push(uVarA);
        }
        this.f87452e = this.f87455h.pop();
    }

    private void f(byte[] bArr, byte[] bArr2, j jVar) {
        List<u> list;
        u uVarRemoveFirst;
        byte[] bArr3;
        byte[] bArr4;
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.f87458k) {
            throw new IllegalStateException("index already used");
        }
        int i11 = this.f87457j;
        if (i11 > this.f87459l - 1) {
            throw new IllegalStateException("index out of bounds");
        }
        int iB = a0.b(i11, this.f87449b);
        if (((this.f87457j >> (iB + 1)) & 1) == 0 && iB < this.f87449b - 1) {
            this.f87456i.put(Integer.valueOf(iB), this.f87453f.get(iB));
        }
        i iVar = (i) new i.b().g(jVar.b()).h(jVar.c()).l();
        g gVar = (g) new g.b().g(jVar.b()).h(jVar.c()).k();
        int i12 = 0;
        if (iB == 0) {
            jVar = (j) new j.b().g(jVar.b()).h(jVar.c()).p(this.f87457j).n(jVar.e()).o(jVar.f()).f(jVar.a()).l();
            k kVar = this.f87448a;
            kVar.h(kVar.g(bArr2, jVar), bArr);
            this.f87453f.set(0, v.a(this.f87448a, this.f87448a.e(jVar), (i) new i.b().g(iVar.b()).h(iVar.c()).n(this.f87457j).o(iVar.f()).p(iVar.g()).f(iVar.a()).l()));
        } else {
            int i13 = iB - 1;
            g gVar2 = (g) new g.b().g(gVar.b()).h(gVar.c()).m(i13).n(this.f87457j >> iB).f(gVar.a()).k();
            k kVar2 = this.f87448a;
            kVar2.h(kVar2.g(bArr2, jVar), bArr);
            u uVarB = v.b(this.f87448a, this.f87453f.get(i13), this.f87456i.get(Integer.valueOf(i13)), gVar2);
            this.f87453f.set(iB, new u(uVarB.a() + 1, uVarB.b()));
            this.f87456i.remove(Integer.valueOf(i13));
            for (int i14 = 0; i14 < iB; i14++) {
                if (i14 < this.f87449b - this.f87451d) {
                    list = this.f87453f;
                    uVarRemoveFirst = this.f87450c.get(i14).d();
                } else {
                    list = this.f87453f;
                    uVarRemoveFirst = this.f87454g.get(Integer.valueOf(i14)).removeFirst();
                }
                list.set(i14, uVarRemoveFirst);
            }
            int iMin = Math.min(iB, this.f87449b - this.f87451d);
            for (int i15 = 0; i15 < iMin; i15++) {
                int i16 = this.f87457j + 1 + ((1 << i15) * 3);
                if (i16 < (1 << this.f87449b)) {
                    this.f87450c.get(i15).e(i16);
                }
            }
        }
        j jVar2 = jVar;
        while (i12 < ((this.f87449b - this.f87451d) >> 1)) {
            c cVarA = a();
            if (cVarA != null) {
                bArr3 = bArr;
                bArr4 = bArr2;
                cVarA.l(this.f87455h, this.f87448a, bArr3, bArr4, jVar2);
            } else {
                bArr3 = bArr;
                bArr4 = bArr2;
            }
            i12++;
            bArr = bArr3;
            bArr2 = bArr4;
        }
        this.f87457j++;
    }

    private void g() {
        if (this.f87453f == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.f87454g == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.f87455h == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.f87450c == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.f87456i == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!a0.l(this.f87449b, this.f87457j)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    protected int b() {
        return this.f87457j;
    }

    public int c() {
        return this.f87459l;
    }

    public a d(byte[] bArr, byte[] bArr2, j jVar) {
        return new a(this, bArr, bArr2, jVar);
    }

    public a h(org.bouncycastle.asn1.t tVar) {
        return new a(this, tVar);
    }

    private a(a aVar, org.bouncycastle.asn1.t tVar) {
        this.f87448a = new k(new m(tVar));
        this.f87449b = aVar.f87449b;
        this.f87451d = aVar.f87451d;
        this.f87452e = aVar.f87452e;
        ArrayList arrayList = new ArrayList();
        this.f87453f = arrayList;
        arrayList.addAll(aVar.f87453f);
        this.f87454g = new TreeMap();
        for (Integer num : aVar.f87454g.keySet()) {
            this.f87454g.put(num, (LinkedList) aVar.f87454g.get(num).clone());
        }
        Stack<u> stack = new Stack<>();
        this.f87455h = stack;
        stack.addAll(aVar.f87455h);
        this.f87450c = new ArrayList();
        Iterator<c> it = aVar.f87450c.iterator();
        while (it.hasNext()) {
            this.f87450c.add(it.next().clone());
        }
        this.f87456i = new TreeMap(aVar.f87456i);
        this.f87457j = aVar.f87457j;
        this.f87459l = aVar.f87459l;
        this.f87458k = aVar.f87458k;
        g();
    }

    private a(a aVar, byte[] bArr, byte[] bArr2, j jVar) {
        this.f87448a = new k(aVar.f87448a.d());
        this.f87449b = aVar.f87449b;
        this.f87451d = aVar.f87451d;
        this.f87452e = aVar.f87452e;
        ArrayList arrayList = new ArrayList();
        this.f87453f = arrayList;
        arrayList.addAll(aVar.f87453f);
        this.f87454g = new TreeMap();
        for (Integer num : aVar.f87454g.keySet()) {
            this.f87454g.put(num, (LinkedList) aVar.f87454g.get(num).clone());
        }
        Stack<u> stack = new Stack<>();
        this.f87455h = stack;
        stack.addAll(aVar.f87455h);
        this.f87450c = new ArrayList();
        Iterator<c> it = aVar.f87450c.iterator();
        while (it.hasNext()) {
            this.f87450c.add(it.next().clone());
        }
        this.f87456i = new TreeMap(aVar.f87456i);
        this.f87457j = aVar.f87457j;
        this.f87459l = aVar.f87459l;
        this.f87458k = false;
        f(bArr, bArr2, jVar);
    }

    private a(k kVar, int i11, int i12, int i13) {
        this.f87448a = kVar;
        this.f87449b = i11;
        this.f87459l = i13;
        this.f87451d = i12;
        if (i12 <= i11 && i12 >= 2) {
            int i14 = i11 - i12;
            if (i14 % 2 == 0) {
                this.f87453f = new ArrayList();
                this.f87454g = new TreeMap();
                this.f87455h = new Stack<>();
                this.f87450c = new ArrayList();
                for (int i15 = 0; i15 < i14; i15++) {
                    this.f87450c.add(new c(i15));
                }
                this.f87456i = new TreeMap();
                this.f87457j = 0;
                this.f87458k = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    a(x xVar, int i11, int i12) {
        this(xVar.i(), xVar.b(), xVar.c(), i12);
        this.f87459l = i11;
        this.f87457j = i12;
        this.f87458k = true;
    }

    a(x xVar, byte[] bArr, byte[] bArr2, j jVar) {
        this(xVar.i(), xVar.b(), xVar.c(), (1 << xVar.b()) - 1);
        e(bArr, bArr2, jVar);
    }

    a(x xVar, byte[] bArr, byte[] bArr2, j jVar, int i11) {
        this(xVar.i(), xVar.b(), xVar.c(), (1 << xVar.b()) - 1);
        e(bArr, bArr2, jVar);
        while (this.f87457j < i11) {
            f(bArr, bArr2, jVar);
            this.f87458k = false;
        }
    }
}
