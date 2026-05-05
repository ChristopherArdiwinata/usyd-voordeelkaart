package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.g;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;

/* JADX INFO: compiled from: JsonFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends q implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final int f14794k = a.h();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final int f14795l = g.a.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final int f14796m = e.b.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final l f14797n = qo.e.f63524h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final transient oo.b f14798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final transient oo.a f14799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f14800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f14801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f14802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected j f14803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected n f14804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected l f14805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f14806i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final char f14807j;

    /* JADX INFO: compiled from: JsonFactory.java */
    public enum a implements qo.h {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true),
        CHARSET_DETECTION(true);

        private final boolean _defaultState;

        a(boolean z11) {
            this._defaultState = z11;
        }

        public static int h() {
            int iB = 0;
            for (a aVar : values()) {
                if (aVar.a()) {
                    iB |= aVar.b();
                }
            }
            return iB;
        }

        @Override // qo.h
        public boolean a() {
            return this._defaultState;
        }

        @Override // qo.h
        public int b() {
            return 1 << ordinal();
        }

        @Override // qo.h
        public boolean c(int i11) {
            return (i11 & b()) != 0;
        }
    }

    public d() {
        this(null);
    }

    protected ko.e a(Object obj) {
        return ko.e.i(!i(), obj);
    }

    protected ko.f b(ko.e eVar, boolean z11) {
        if (eVar == null) {
            eVar = ko.e.q();
        }
        return new ko.f(this.f14804g, h(), eVar, z11);
    }

    protected e c(Writer writer, ko.f fVar) throws IOException {
        no.g gVar = new no.g(fVar, this.f14802e, this.f14803f, writer, this.f14807j);
        int i11 = this.f14806i;
        if (i11 > 0) {
            gVar.o0(i11);
        }
        l lVar = this.f14805h;
        if (lVar != f14797n) {
            gVar.r0(lVar);
        }
        return gVar;
    }

    protected g d(Reader reader, ko.f fVar) throws IOException {
        return new no.f(fVar, this.f14801d, reader, this.f14803f, this.f14798a.n(this.f14800c));
    }

    protected g e(char[] cArr, int i11, int i12, ko.f fVar, boolean z11) throws IOException {
        return new no.f(fVar, this.f14801d, null, this.f14803f, this.f14798a.n(this.f14800c), cArr, i11, i11 + i12, z11);
    }

    public qo.a h() {
        return a.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING.c(this.f14800c) ? qo.b.a() : new qo.a();
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        return true;
    }

    public e k(Writer writer) throws IOException {
        ko.f fVarB = b(a(writer), false);
        return c(g(writer, fVarB), fVarB);
    }

    public g l(Reader reader) throws IOException {
        ko.f fVarB = b(a(reader), false);
        return d(f(reader, fVarB), fVarB);
    }

    public g m(String str) throws IOException {
        int length = str.length();
        if (length > 32768 || !j()) {
            return l(new StringReader(str));
        }
        ko.f fVarB = b(a(str), true);
        char[] cArrH = fVarB.h(length);
        str.getChars(0, length, cArrH, 0);
        return e(cArrH, 0, length, fVarB, true);
    }

    public j n() {
        return this.f14803f;
    }

    public boolean o() {
        return false;
    }

    public d p(j jVar) {
        this.f14803f = jVar;
        return this;
    }

    public d(j jVar) {
        this.f14798a = oo.b.j();
        this.f14799b = oo.a.c();
        this.f14800c = f14794k;
        this.f14801d = f14795l;
        this.f14802e = f14796m;
        this.f14805h = f14797n;
        this.f14803f = jVar;
        this.f14807j = '\"';
        this.f14804g = n.a();
    }

    protected final Reader f(Reader reader, ko.f fVar) throws IOException {
        return reader;
    }

    protected final Writer g(Writer writer, ko.f fVar) throws IOException {
        return writer;
    }
}
