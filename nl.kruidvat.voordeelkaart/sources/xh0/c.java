package xh0;

import java.io.Serializable;
import java.util.Stack;
import xh0.g;
import xh0.i;
import xh0.j;

/* JADX INFO: loaded from: classes6.dex */
class c implements Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f87465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f87468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f87469e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f87470f = false;

    c(int i11) {
        this.f87466b = i11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c(this.f87466b);
        cVar.f87465a = this.f87465a;
        cVar.f87467c = this.f87467c;
        cVar.f87468d = this.f87468d;
        cVar.f87469e = this.f87469e;
        cVar.f87470f = this.f87470f;
        return cVar;
    }

    int b() {
        if (!this.f87469e || this.f87470f) {
            return Integer.MAX_VALUE;
        }
        return this.f87467c;
    }

    int c() {
        return this.f87468d;
    }

    public u d() {
        return this.f87465a;
    }

    void e(int i11) {
        this.f87465a = null;
        this.f87467c = this.f87466b;
        this.f87468d = i11;
        this.f87469e = true;
        this.f87470f = false;
    }

    boolean i() {
        return this.f87470f;
    }

    boolean j() {
        return this.f87469e;
    }

    void k(u uVar) {
        this.f87465a = uVar;
        int iA = uVar.a();
        this.f87467c = iA;
        if (iA == this.f87466b) {
            this.f87470f = true;
        }
    }

    void l(Stack<u> stack, k kVar, byte[] bArr, byte[] bArr2, j jVar) {
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.f87470f || !this.f87469e) {
            throw new IllegalStateException("finished or not initialized");
        }
        j jVar2 = (j) new j.b().g(jVar.b()).h(jVar.c()).p(this.f87468d).n(jVar.e()).o(jVar.f()).f(jVar.a()).l();
        i iVar = (i) new i.b().g(jVar2.b()).h(jVar2.c()).n(this.f87468d).l();
        g gVar = (g) new g.b().g(jVar2.b()).h(jVar2.c()).n(this.f87468d).k();
        kVar.h(kVar.g(bArr2, jVar2), bArr);
        u uVarA = v.a(kVar, kVar.e(jVar2), iVar);
        while (!stack.isEmpty() && stack.peek().a() == uVarA.a() && stack.peek().a() != this.f87466b) {
            g gVar2 = (g) new g.b().g(gVar.b()).h(gVar.c()).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a()).k();
            u uVarB = v.b(kVar, stack.pop(), uVarA, gVar2);
            u uVar = new u(uVarB.a() + 1, uVarB.b());
            gVar = (g) new g.b().g(gVar2.b()).h(gVar2.c()).m(gVar2.e() + 1).n(gVar2.f()).f(gVar2.a()).k();
            uVarA = uVar;
        }
        u uVar2 = this.f87465a;
        if (uVar2 == null) {
            this.f87465a = uVarA;
        } else if (uVar2.a() == uVarA.a()) {
            g gVar3 = (g) new g.b().g(gVar.b()).h(gVar.c()).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a()).k();
            uVarA = new u(this.f87465a.a() + 1, v.b(kVar, this.f87465a, uVarA, gVar3).b());
            this.f87465a = uVarA;
        } else {
            stack.push(uVarA);
        }
        if (this.f87465a.a() == this.f87466b) {
            this.f87470f = true;
        } else {
            this.f87467c = uVarA.a();
            this.f87468d++;
        }
    }
}
