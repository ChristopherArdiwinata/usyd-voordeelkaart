package qo;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: DefaultPrettyPrinter.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements com.fasterxml.jackson.core.k, f<e>, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ko.k f63524h = new ko.k(" ");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f63525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b f63526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.l f63527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f63528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f63529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected o f63530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f63531g;

    /* JADX INFO: compiled from: DefaultPrettyPrinter.java */
    public static class a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f63532b = new a();

        @Override // qo.e.c, qo.e.b
        public void a(com.fasterxml.jackson.core.e eVar, int i11) throws IOException {
            eVar.h2(' ');
        }

        @Override // qo.e.c, qo.e.b
        public boolean h() {
            return true;
        }
    }

    /* JADX INFO: compiled from: DefaultPrettyPrinter.java */
    public interface b {
        void a(com.fasterxml.jackson.core.e eVar, int i11) throws IOException;

        boolean h();
    }

    public e() {
        this(f63524h);
    }

    @Override // com.fasterxml.jackson.core.k
    public void a(com.fasterxml.jackson.core.e eVar) throws IOException {
        eVar.h2('{');
        if (this.f63526b.h()) {
            return;
        }
        this.f63529e++;
    }

    @Override // com.fasterxml.jackson.core.k
    public void b(com.fasterxml.jackson.core.e eVar) throws IOException {
        com.fasterxml.jackson.core.l lVar = this.f63527c;
        if (lVar != null) {
            eVar.i2(lVar);
        }
    }

    @Override // com.fasterxml.jackson.core.k
    public void c(com.fasterxml.jackson.core.e eVar) throws IOException {
        eVar.h2(this.f63530f.b());
        this.f63525a.a(eVar, this.f63529e);
    }

    @Override // com.fasterxml.jackson.core.k
    public void d(com.fasterxml.jackson.core.e eVar) throws IOException {
        this.f63526b.a(eVar, this.f63529e);
    }

    @Override // com.fasterxml.jackson.core.k
    public void e(com.fasterxml.jackson.core.e eVar) throws IOException {
        this.f63525a.a(eVar, this.f63529e);
    }

    @Override // com.fasterxml.jackson.core.k
    public void f(com.fasterxml.jackson.core.e eVar) throws IOException {
        eVar.h2(this.f63530f.c());
        this.f63526b.a(eVar, this.f63529e);
    }

    @Override // com.fasterxml.jackson.core.k
    public void g(com.fasterxml.jackson.core.e eVar, int i11) throws IOException {
        if (!this.f63525a.h()) {
            this.f63529e--;
        }
        if (i11 > 0) {
            this.f63525a.a(eVar, this.f63529e);
        } else {
            eVar.h2(' ');
        }
        eVar.h2(']');
    }

    @Override // com.fasterxml.jackson.core.k
    public void h(com.fasterxml.jackson.core.e eVar) throws IOException {
        if (this.f63528d) {
            eVar.j2(this.f63531g);
        } else {
            eVar.h2(this.f63530f.d());
        }
    }

    @Override // com.fasterxml.jackson.core.k
    public void j(com.fasterxml.jackson.core.e eVar, int i11) throws IOException {
        if (!this.f63526b.h()) {
            this.f63529e--;
        }
        if (i11 > 0) {
            this.f63526b.a(eVar, this.f63529e);
        } else {
            eVar.h2(' ');
        }
        eVar.h2('}');
    }

    @Override // com.fasterxml.jackson.core.k
    public void k(com.fasterxml.jackson.core.e eVar) throws IOException {
        if (!this.f63525a.h()) {
            this.f63529e++;
        }
        eVar.h2('[');
    }

    @Override // qo.f
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public e i() {
        if (getClass() == e.class) {
            return new e(this);
        }
        throw new IllegalStateException("Failed `createInstance()`: " + getClass().getName() + " does not override method; it has to");
    }

    public e m(o oVar) {
        this.f63530f = oVar;
        this.f63531g = " " + oVar.d() + " ";
        return this;
    }

    public e(com.fasterxml.jackson.core.l lVar) {
        this.f63525a = a.f63532b;
        this.f63526b = d.f63520f;
        this.f63528d = true;
        this.f63527c = lVar;
        m(com.fasterxml.jackson.core.k.f14830u);
    }

    public e(e eVar) {
        this(eVar, eVar.f63527c);
    }

    public e(e eVar, com.fasterxml.jackson.core.l lVar) {
        this.f63525a = a.f63532b;
        this.f63526b = d.f63520f;
        this.f63528d = true;
        this.f63525a = eVar.f63525a;
        this.f63526b = eVar.f63526b;
        this.f63528d = eVar.f63528d;
        this.f63529e = eVar.f63529e;
        this.f63530f = eVar.f63530f;
        this.f63531g = eVar.f63531g;
        this.f63527c = lVar;
    }

    /* JADX INFO: compiled from: DefaultPrettyPrinter.java */
    public static class c implements b, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f63533a = new c();

        @Override // qo.e.b
        public boolean h() {
            return true;
        }

        @Override // qo.e.b
        public void a(com.fasterxml.jackson.core.e eVar, int i11) throws IOException {
        }
    }
}
